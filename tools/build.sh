#!/usr/bin/env bash
# Rebuilds the APK with the Java sources in ./java overlaid on the ORIGINAL bytecode of input/original.apk.
#   decode APK (apktool) -> dex2jar -> move default-package classes into p000 (RemapTool) -> javac ./java
#   -> move back -> jar2dex -> baksmali (apktool) -> replace smali of the recompiled classes -> apktool b
# Output: out/app-unsigned.apk  (sign + zipalign afterwards)  and out/verify-report.txt
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
APK="${APK:-$ROOT/input/original.apk}"
WORK="${WORK:-$ROOT/build}"
OUT="${OUT:-$ROOT/out}"
CACHE="${CACHE:-$ROOT/.cache}"
APKTOOL_VERSION="${APKTOOL_VERSION:-3.0.3}"
DEX2JAR_VERSION="${DEX2JAR_VERSION:-2.4.39}"

[ -f "$APK" ] || { echo "missing $APK (put the original APK there or set APK=...)"; exit 1; }
mkdir -p "$WORK" "$OUT" "$CACHE"
rm -rf "$WORK"/*

# ---------- tools ----------
APKTOOL="$CACHE/apktool-$APKTOOL_VERSION.jar"
[ -f "$APKTOOL" ] || curl -fsSL -o "$APKTOOL" "https://github.com/iBotPeaches/Apktool/releases/download/v$APKTOOL_VERSION/apktool_$APKTOOL_VERSION.jar"
D2J="$CACHE/dex-tools-$DEX2JAR_VERSION"
if [ ! -d "$D2J" ]; then
  curl -fsSL -o "$CACHE/dex-tools.zip" "https://github.com/ThexXTURBOXx/dex2jar/releases/download/$DEX2JAR_VERSION/dex-tools-$DEX2JAR_VERSION.zip"
  unzip -q "$CACHE/dex-tools.zip" -d "$CACHE/_d2j" && mv "$CACHE/_d2j/dex-tools-$DEX2JAR_VERSION" "$D2J" && rm -rf "$CACHE/_d2j"
fi
LIB="$D2J/lib"
ASM_CP="$LIB/d2j-external-$DEX2JAR_VERSION.jar:$LIB/asm-commons-9.11.1.jar:$LIB/asm-tree-9.11.1.jar:$LIB/asm-analysis-9.11.1.jar"
# android.jar: $ANDROID_JAR, else newest platform of the SDK, else download android-35 stubs
if [ -z "${ANDROID_JAR:-}" ]; then
  ANDROID_JAR="$(ls -d "${ANDROID_HOME:-/nonexistent}"/platforms/android-*/android.jar 2>/dev/null | sort -V | tail -1 || true)"
fi
if [ -z "${ANDROID_JAR:-}" ]; then
  ANDROID_JAR="$CACHE/android-35.jar"
  [ -f "$ANDROID_JAR" ] || curl -fsSL -o "$ANDROID_JAR" "https://raw.githubusercontent.com/Sable/android-platforms/master/android-35/android.jar"
fi
echo "android.jar: $ANDROID_JAR"

# ---------- 1. decode the original APK (smali only; preserve binary resources for API 37 compatibility) ----------
java -jar "$APKTOOL" d --no-res -f -o "$WORK/proj" "$APK" >"$WORK/apktool-d.log" 2>&1

# ---------- 2. original bytecode as a JAR, default-package classes moved to p000 ----------
bash "$D2J/d2j-dex2jar.sh" -f -o "$WORK/orig.jar" "$APK" >"$WORK/dex2jar.log" 2>&1
mkdir -p "$WORK/tools_bin"
javac -nowarn -cp "$ASM_CP" -d "$WORK/tools_bin" "$ROOT/tools/RemapTool.java" 2>&1 | grep -v '^Note' || true
java -cp "$WORK/tools_bin:$ASM_CP" RemapTool forward "$WORK/orig.jar" "$WORK/orig_p.jar" "$WORK/noinit.txt"

# ---------- 3. compile the Java sources ----------
mkdir -p "$WORK/classes"
find "$ROOT/java" -name '*.java' >"$WORK/sources.txt"
javac -proc:none -nowarn -source 8 -target 8 -Xlint:-options -XDstringConcat=inline -encoding UTF-8 \
      -cp "$WORK/orig_p.jar:$ANDROID_JAR" -d "$WORK/classes" @"$WORK/sources.txt"
(cd "$WORK/classes" && rm -f ../compiled.jar && zip -qr ../compiled.jar .)

# ---------- 4. back to original names, to dex, to smali ----------
java -cp "$WORK/tools_bin:$ASM_CP" RemapTool reverse "$WORK/compiled.jar" "$WORK/compiled_orig.jar" "$WORK/noinit.txt"
bash "$D2J/d2j-jar2dex.sh" -f -o "$WORK/app.dex" "$WORK/compiled_orig.jar" >"$WORK/jar2dex.log" 2>&1
mkdir -p "$WORK/mini" && cp "$WORK/app.dex" "$WORK/mini/classes.dex" && (cd "$WORK/mini" && zip -q ../mini.apk classes.dex)
java -jar "$APKTOOL" d --no-res -f -o "$WORK/newsmali" "$WORK/mini.apk" >"$WORK/apktool-mini.log" 2>&1

# ---------- 5. replace the smali of the recompiled classes ----------
n=0
while IFS= read -r f; do
  rel="${f#$WORK/newsmali/smali/}"
  target="$(ls -d "$WORK"/proj/smali*/"$rel" 2>/dev/null | head -1 || true)"
  [ -n "$target" ] || target="$WORK/proj/smali/$rel"; mkdir -p "$(dirname "$target")"
  cp "$f" "$target"; n=$((n+1))
done < <(find "$WORK/newsmali/smali" -name '*.smali')
echo "replaced $n smali files"

# ---------- 6. build ----------
java -jar "$APKTOOL" b "$WORK/proj" -o "$OUT/app-unsigned.apk" >"$WORK/apktool-b.log" 2>&1
echo "built $OUT/app-unsigned.apk"

# ---------- 7. report: compiled vs original bytecode, per method ----------
CLASSES="$(cd "$WORK/classes" && find . -name '*.class' | sed 's#^\./##; s#\.class$##; s#/#.#g' | sort | tr '\n' ' ')"
# shellcheck disable=SC2086
python3 "$ROOT/tools/verify_ops.py" "$WORK/orig.jar" "$WORK/compiled_orig.jar:$WORK/orig.jar:$ANDROID_JAR" "$OUT/verify-report.txt" $CLASSES || true
