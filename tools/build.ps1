# Rebuilds the APK on Windows with the Java sources in ./java overlaid on the ORIGINAL bytecode of input/original.apk.
# Mirrors tools/build.sh + signs/zipaligns with .build-tools/uber-apk-signer-1.3.0.jar if present.
param(
    [string]$Apk = "",
    [switch]$SkipSign
)

$ErrorActionPreference = "Stop"
$Root = (Resolve-Path (Join-Path $PSScriptRoot "..")).Path
if (-not $Apk) { $Apk = Join-Path $Root "input\original.apk" }
$Work = Join-Path $Root "build\rebuild"
$Out = Join-Path $Root "out"
$Cache = Join-Path $Root ".cache"
$BuildTools = Join-Path $Root ".build-tools"
$ApktoolVersion = "3.0.3"
$Dex2JarVersion = "2.4.39"

if (-not (Test-Path $Apk)) {
    throw "Missing $Apk (put the original APK there or pass -Apk <path>)"
}

New-Item -ItemType Directory -Force -Path $Work, $Out, $Cache | Out-Null
Get-ChildItem $Work -ErrorAction SilentlyContinue | Remove-Item -Recurse -Force

# ---------- tools ----------
$Apktool = Join-Path $Cache "apktool-$ApktoolVersion.jar"
if (-not (Test-Path $Apktool)) {
    $localApktool = Join-Path $BuildTools "apktool_$ApktoolVersion.jar"
    if (Test-Path $localApktool) {
        Copy-Item $localApktool $Apktool -Force
    } else {
        curl.exe -fsSL -o $Apktool "https://github.com/iBotPeaches/Apktool/releases/download/v$ApktoolVersion/apktool_$ApktoolVersion.jar"
    }
}

$D2J = Join-Path $Cache "dex-tools-$Dex2JarVersion"
if (-not (Test-Path $D2J)) {
    $d2jZip = Join-Path $Cache "dex-tools.zip"
    curl.exe -fsSL -o $d2jZip "https://github.com/ThexXTURBOXx/dex2jar/releases/download/$Dex2JarVersion/dex-tools-$Dex2JarVersion.zip"
    $tmpD2j = Join-Path $Cache "_d2j"
    Expand-Archive -Path $d2jZip -DestinationPath $tmpD2j -Force
    Move-Item (Join-Path $tmpD2j "dex-tools-$Dex2JarVersion") $D2J
    Remove-Item -Recurse -Force $tmpD2j
}

$Lib = Join-Path $D2J "lib"
$AsmCp = @(
    (Join-Path $Lib "d2j-external-$Dex2JarVersion.jar"),
    (Join-Path $Lib "asm-commons-9.11.1.jar"),
    (Join-Path $Lib "asm-tree-9.11.1.jar"),
    (Join-Path $Lib "asm-analysis-9.11.1.jar")
) -join ";"

$AndroidJar = $env:ANDROID_JAR
if (-not $AndroidJar -and $env:ANDROID_HOME) {
    $cand = Get-ChildItem (Join-Path $env:ANDROID_HOME "platforms\android-*\android.jar") -ErrorAction SilentlyContinue | Sort-Object FullName | Select-Object -Last 1
    if ($cand) { $AndroidJar = $cand.FullName }
}
if (-not $AndroidJar) {
    $AndroidJar = Join-Path $Cache "android-35.jar"
    if (-not (Test-Path $AndroidJar)) {
        curl.exe -fsSL -o $AndroidJar "https://raw.githubusercontent.com/Sable/android-platforms/master/android-35/android.jar"
    }
}
Write-Output "android.jar: $AndroidJar"

# Helper to run external commands without PowerShell aborting on stderr warnings
function Invoke-Tool {
    param([string]$File, [string[]]$Arguments, [string]$LogFile = "")
    $prev = $ErrorActionPreference
    $ErrorActionPreference = "Continue"
    try {
        if ($LogFile) {
            & $File @Arguments 2>&1 | Out-File -FilePath $LogFile -Encoding utf8
        } else {
            & $File @Arguments 2>&1 | ForEach-Object { "$_" }
        }
        $code = $LASTEXITCODE
    } finally {
        $ErrorActionPreference = $prev
    }
    if ($code -ne 0) {
        if ($LogFile -and (Test-Path $LogFile)) {
            Get-Content $LogFile -Tail 40
        }
        throw "Command failed with exit code ${code}: $File $($Arguments -join ' ')"
    }
}

# ---------- 1. decode the original APK (smali only; keep binary resources untouched for API 37 compatibility) ----------
Write-Output "[1/7] Decoding original APK smali with apktool (--no-res)..."
Invoke-Tool "java" @("-jar", $Apktool, "d", "--no-res", "-f", "-o", "$Work\proj", $Apk) "$Work\apktool-d.log"

# ---------- 2. original bytecode as a JAR, default-package classes moved to p000 ----------
Write-Output "[2/7] Running dex2jar and RemapTool forward..."
Invoke-Tool (Join-Path $D2J "d2j-dex2jar.bat") @("-f", "-o", "$Work\orig.jar", $Apk) "$Work\dex2jar.log"
New-Item -ItemType Directory -Force -Path "$Work\tools_bin" | Out-Null
Invoke-Tool "javac" @("-nowarn", "-cp", $AsmCp, "-d", "$Work\tools_bin", (Join-Path $Root "tools\RemapTool.java"))
Invoke-Tool "java" @("-cp", "$Work\tools_bin;$AsmCp", "RemapTool", "forward", "$Work\orig.jar", "$Work\orig_p.jar", "$Work\noinit.txt")

# ---------- 3. compile the Java sources ----------
Write-Output "[3/7] Compiling Java sources in ./java..."
New-Item -ItemType Directory -Force -Path "$Work\classes" | Out-Null
$sources = Get-ChildItem (Join-Path $Root "java") -Recurse -File -Filter "*.java" | Sort-Object FullName | ForEach-Object { $_.FullName.Replace("\", "/") }
if ($sources.Count -eq 0) { throw "No .java files found in ./java" }
[System.IO.File]::WriteAllLines("$Work\sources.txt", $sources, [System.Text.UTF8Encoding]::new($false))
Invoke-Tool "javac" @("-proc:none", "-nowarn", "-source", "8", "-target", "8", "-Xlint:-options", "-XDstringConcat=inline", "-encoding", "UTF-8", "-cp", "$Work\orig_p.jar;$AndroidJar", "-d", "$Work\classes", "@$Work\sources.txt")
Invoke-Tool "jar" @("cfM", "$Work\compiled.jar", "-C", "$Work\classes", ".")

# ---------- 4. back to original names, to dex, to smali ----------
Write-Output "[4/7] Running RemapTool reverse, jar2dex, and baksmali..."
Invoke-Tool "java" @("-cp", "$Work\tools_bin;$AsmCp", "RemapTool", "reverse", "$Work\compiled.jar", "$Work\compiled_orig.jar", "$Work\noinit.txt")
Invoke-Tool (Join-Path $D2J "d2j-jar2dex.bat") @("-f", "-o", "$Work\app.dex", "$Work\compiled_orig.jar") "$Work\jar2dex.log"
New-Item -ItemType Directory -Force -Path "$Work\mini" | Out-Null
Copy-Item "$Work\app.dex" "$Work\mini\classes.dex" -Force
Invoke-Tool "jar" @("cfM", "$Work\mini.apk", "-C", "$Work\mini", "classes.dex")
Invoke-Tool "java" @("-jar", $Apktool, "d", "--no-res", "-f", "-o", "$Work\newsmali", "$Work\mini.apk") "$Work\apktool-mini.log"

# ---------- 5. replace the smali of the recompiled classes ----------
Write-Output "[5/7] Overlaying recompiled smali files..."
$newSmaliRoot = (Resolve-Path "$Work\newsmali\smali").Path
$smaliDirs = Get-ChildItem "$Work\proj" -Directory -Filter "smali*" | Sort-Object Name
$n = 0
Get-ChildItem $newSmaliRoot -Recurse -File -Filter "*.smali" | ForEach-Object {
    $rel = $_.FullName.Substring($newSmaliRoot.Length + 1)
    $target = $null
    foreach ($sd in $smaliDirs) {
        $cand = Join-Path $sd.FullName $rel
        if (Test-Path $cand) { $target = $cand; break }
    }
    if (-not $target) { $target = Join-Path "$Work\proj\smali" $rel }
    New-Item -ItemType Directory -Force -Path (Split-Path $target -Parent) | Out-Null
    Copy-Item $_.FullName $target -Force
    $n++
}
Write-Output "replaced $n smali files"

# ---------- 6. build (+ optional sign) ----------
Write-Output "[6/7] Building APK with apktool..."
$unsignedApk = Join-Path $Out "app-unsigned.apk"
Invoke-Tool "java" @("-jar", $Apktool, "b", "$Work\proj", "-o", $unsignedApk) "$Work\apktool-b.log"
Write-Output "built $unsignedApk"

if (-not $SkipSign) {
    $signer = Join-Path $BuildTools "uber-apk-signer-1.3.0.jar"
    if (Test-Path $signer) {
        Write-Output "[6b] Signing & zipaligning with uber-apk-signer..."
        $signDir = Join-Path $Work "signed"
        New-Item -ItemType Directory -Force -Path $signDir | Out-Null
        Invoke-Tool "java" @("-jar", $signer, "-a", $unsignedApk, "-o", $signDir, "--allowResign") "$Work\sign.log"
        $signedFile = Get-ChildItem $signDir -Filter "*Signed*.apk" | Select-Object -First 1
        if ($signedFile) {
            $finalSigned = Join-Path $Out "app-signed.apk"
            Copy-Item $signedFile.FullName $finalSigned -Force
            Write-Output "signed $finalSigned"
        }
    }
}

# ---------- 7. report: compiled vs original bytecode, per method ----------
Write-Output "[7/7] Verifying bytecode ops..."
$classesRoot = (Resolve-Path "$Work\classes").Path
$classNames = Get-ChildItem $classesRoot -Recurse -File -Filter "*.class" | ForEach-Object {
    $rel = $_.FullName.Substring($classesRoot.Length + 1)
    ($rel -replace '\.class$', '') -replace '\\', '.'
} | Sort-Object
# Map p000.<Cls> back to <Cls> for verify_ops.py against orig.jar
$origClassNames = $classNames | ForEach-Object { $_ -replace '^p000\.([^.]+)$', '$1' }
$verifyReport = Join-Path $Out "verify-report.txt"
Invoke-Tool "python" (@((Join-Path $Root "tools\verify_ops.py"), "$Work\orig.jar", "$Work\compiled_orig.jar;$Work\orig.jar;$AndroidJar", $verifyReport) + $origClassNames)
