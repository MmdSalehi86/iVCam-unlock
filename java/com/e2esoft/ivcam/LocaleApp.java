package com.e2esoft.ivcam;

import android.app.Application;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.net.nsd.NsdManager;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;
import p000.ap;
import p000.bf3;
import p000.ed3;
import p000.f2;
import p000.i83;
import p000.k5;
import p000.l8;
import p000.or2;
import p000.qv2;
import p000.rm1;
import p000.se3;
import p000.uj;
import p000.ve3;
import p000.vj;
import p000.we3;
import p000.xe3;
import p000.zx;

public class LocaleApp extends Application {
    public static Locale v;

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        rm1.y0.b(getApplicationContext());
        we3 we3Var = we3.U;
        ve3 ve3Var = we3Var.j;
        qv2 qv2Var = we3Var.b;
        ap apVar = we3Var.s;
        SharedPreferences prefs = getSharedPreferences(getPackageName() + "_preferences", 0);
        we3Var.i = prefs;
        vj vjVar = new vj();
        we3Var.Q = vjVar;
        vjVar.z = new WeakReference<>(this);
        try {
            String snId = prefs.getString("pre_sn_id", "");
            vjVar.w = snId;
            if (TextUtils.isEmpty(snId)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    String androidId = Settings.Secure.getString(getContentResolver(), "android_id");
                    if (!"9774d56d682e549c".equals(androidId)) {
                        vjVar.w = androidId;
                    }
                }
                if (TextUtils.isEmpty((String) vjVar.w)) {
                    vjVar.w = UUID.randomUUID().toString();
                }
                SharedPreferences.Editor editor = prefs.edit();
                editor.putString("pre_sn_id", (String) vjVar.w);
                editor.apply();
            }
            String snVal = prefs.getString("pre_sn_val", "");
            if (!TextUtils.isEmpty((String) vjVar.w) && !TextUtils.isEmpty(snVal)) {
                boolean valid = vjVar.e(snVal);
                int snFeature = prefs.getInt("pre_sn_feature", 0);
                int status;
                if (valid) {
                    status = snFeature != 4 ? 1 : 4;
                } else {
                    status = 0;
                }
                we3Var.x(status);
                if (valid) {
                    long now = System.currentTimeMillis() / 1000L;
                    if (Math.abs(now - prefs.getLong("pre_run", 0L)) >= 86400L) {
                        SharedPreferences.Editor editor = prefs.edit();
                        editor.putLong("pre_run", now);
                        editor.apply();
                        String snKey = vj.l(prefs);
                        if (!TextUtils.isEmpty(snKey)) {
                            new Thread(new uj(vjVar, snKey, (byte) 0)).start();
                        } else {
                            we3Var.x(0);
                            vj.g(prefs);
                        }
                    }
                } else {
                    vj.g(prefs);
                }
            }
        } catch (Exception unused) {
        }

        we3Var.t.set(we3Var.i.getInt("pre_phone", 0));
        we3Var.v.set(we3Var.i.getBoolean("pre_pc", false));
        we3Var.k = we3Var.i.getString("pre_language", "-1");
        ve3Var.g = we3Var.i.getBoolean("pre_video_mirror", false);
        ve3Var.j = we3Var.i.getInt("pre_beauty_intensity", 0);
        we3Var.J = we3Var.i.getBoolean("pre_display_night", false);
        we3Var.I = we3Var.i.getBoolean("pre_thirds_rule", false);

        int videoSize = Integer.parseInt(we3Var.i.getString("pre_video_size", "4"));
        if (!we3Var.o() || videoSize <= 1) {
            we3Var.c(videoSize);
            qv2Var.z.m = videoSize;
            apVar.c = false;
        }
        ve3Var.i = we3Var.i.getBoolean("pre_video_size_force", false);
        we3Var.y(Integer.parseInt(we3Var.i.getString("pre_video_fps", "3")));

        int portrait = Integer.parseInt(we3Var.i.getString("pre_video_portrait", "0"));
        bf3 bf3Var = qv2Var.z;
        ve3Var.b = portrait;
        bf3Var.i = portrait;
        apVar.c = false;

        we3Var.z(Integer.parseInt(we3Var.i.getString("pre_video_quality", "1")));

        int codec = Integer.parseInt(we3Var.i.getString("pre_codec", "0"));
        if (!we3Var.o()) {
            bf3 bf3Var2 = qv2Var.z;
            ve3Var.a = codec;
            bf3Var2.k = codec;
        }

        boolean audioEnable = we3Var.i.getBoolean("pre_audio_enable", true);
        ve3Var.k = audioEnable;
        qv2Var.z.l = audioEnable ? 1 : 0;

        boolean autoConnect = we3Var.i.getBoolean("pre_auto_connect", true);
        we3Var.D = autoConnect;
        we3Var.E.set(autoConnect);

        we3Var.l = we3Var.i.getString("pre_camera", null);
        apVar.h = Integer.parseInt(we3Var.i.getString("pre_antibanding", "0"));
        apVar.o = false;
        apVar.d = we3Var.i.getInt("pre_camera_ae", 1);
        apVar.e = we3Var.i.getInt("pre_camera_af", 1);
        apVar.f = we3Var.i.getInt("pre_camera_wb", 1);
        apVar.g = we3Var.i.getInt("pre_camera_flash", 0);
        apVar.i = we3Var.i.getLong("pre_camera_exposure", 0L);
        apVar.j = we3Var.i.getInt("pre_camera_ev", 0);
        apVar.k = we3Var.i.getInt("pre_camera_iso", 0);
        apVar.l = we3Var.i.getInt("pre_camera_distance", 0);
        apVar.m = we3Var.i.getInt("pre_camera_zoom", 0);
        apVar.n = we3Var.i.getInt("pre_camera_temperature", 0);
        apVar.c = we3Var.i.getBoolean("pre_camera_valid", false);
        apVar.p = we3Var.i.getFloat("pre_camera_gain_r", 0.0f);
        apVar.q = we3Var.i.getFloat("pre_camera_gain_e", 0.0f);
        apVar.r = we3Var.i.getFloat("pre_camera_gain_o", 0.0f);
        apVar.s = we3Var.i.getFloat("pre_camera_gain_b", 0.0f);
        apVar.a = we3Var.i.getBoolean("pre_physical_cameras", false);
        apVar.t = we3Var.i.getString("pre_physical_camera_id", null);

        String displayName = we3Var.i.getString("pre_display_name", "");
        if (TextUtils.isEmpty(displayName)) {
            String resolved = null;
            try {
                String btName = Settings.Secure.getString(getApplicationContext().getContentResolver(), "bluetooth_name");
                if (btName != null && !btName.isEmpty()) {
                    resolved = btName.length() > 32 ? btName.substring(0, 32) : btName;
                }
            } catch (Exception unused2) {
            }
            if (resolved == null && Build.VERSION.SDK_INT >= 25) {
                try {
                    String devName = Settings.Global.getString(getApplicationContext().getContentResolver(), "device_name");
                    if (devName != null && !devName.isEmpty()) {
                        resolved = devName.length() > 32 ? devName.substring(0, 32) : devName;
                    }
                } catch (Exception unused3) {
                }
            }
            if (resolved == null) {
                String model = Build.MODEL;
                String manufacturer = Build.MANUFACTURER;
                if (model.startsWith(manufacturer)) {
                    resolved = we3.f(model);
                } else {
                    resolved = we3.f(manufacturer) + " " + model;
                }
            }
            displayName = resolved;
            if (!TextUtils.isEmpty(displayName)) {
                SharedPreferences.Editor editor2 = we3Var.i.edit();
                editor2.putString("pre_display_name", displayName);
                editor2.apply();
            }
        }
        if (!displayName.isEmpty()) {
            qv2Var.getClass();
            try {
                if (!displayName.isEmpty()) {
                    xe3 xe3Var = qv2Var.o;
                    if (displayName.length() > 32) {
                        xe3Var.e(displayName.substring(0, 32));
                    } else {
                        xe3Var.e(displayName);
                    }
                }
            } catch (Exception unused4) {
            }
        }

        try {
            if (Build.MANUFACTURER.toLowerCase().contains("samsung") && Build.MODEL.startsWith("SM-A51")) {
                apVar.o = true;
            }
        } catch (Exception unused5) {
        }

        we3Var.m = we3Var.i.getString("pre_connected_ip", "");
        we3Var.n = we3Var.i.getInt("pre_connected_port", 0);

        k5 history = we3Var.M;
        SharedPreferences historyPrefs = we3Var.i;
        history.a = false;
        try {
            String historyStr = historyPrefs.getString("pre_history", null);
            if (historyStr != null && !historyStr.isEmpty()) {
                JSONArray arr = new JSONArray(historyStr);
                for (int i = 0; i < arr.length(); i++) {
                    JSONObject obj = arr.getJSONObject(i);
                    String name = obj.optString("name");
                    String address = obj.getString("address");
                    history.a(obj.getInt("port"), name, address);
                }
            }
        } catch (Exception unused6) {
        }

        if (we3Var.i != null) {
            we3Var.z.set(we3Var.i.getInt("pre_trial", 0));
            if (we3Var.o()) {
                we3Var.q();
            }
            we3Var.K = we3Var.i.getBoolean("pre_rate", false);
        }

        long sigSum = 0L;
        try {
            Signature[] signatures = null;
            int sdk = Build.VERSION.SDK_INT;
            if (sdk >= 28) {
                PackageInfo pkgInfo;
                if (sdk >= 33) {
                    pkgInfo = f2.f(getPackageManager(), getPackageName(), f2.g());
                } else {
                    pkgInfo = getPackageManager().getPackageInfo(getPackageName(), 0x8000000);
                }
                if (se3.g(se3.c(pkgInfo))) {
                    signatures = se3.h(se3.i(pkgInfo));
                } else {
                    signatures = se3.j(se3.i(pkgInfo));
                }
            } else {
                try {
                    signatures = getPackageManager().getPackageInfo(getPackageName(), 64).signatures;
                } catch (Exception unused7) {
                }
            }
            if (signatures != null) {
                for (int i = 0; i < signatures.length; i++) {
                    byte[] certBytes = signatures[i].toByteArray();
                    X509Certificate cert = (X509Certificate) CertificateFactory.getInstance("X509")
                            .generateCertificate(new ByteArrayInputStream(certBytes));
                    byte[] digest = MessageDigest.getInstance("SHA1").digest(cert.getEncoded());
                    for (int j = 0; j < digest.length; j++) {
                        String hex = Integer.toHexString(digest[j]);
                        int len = hex.length();
                        if (len == 1) {
                            hex = "0" + hex;
                        }
                        if (len > 2) {
                            hex = hex.substring(len - 2, len);
                        }
                        sigSum += Integer.valueOf(hex, 16);
                    }
                }
            }
        } catch (Exception unused8) {
        }

        we3Var.L = (sigSum == 2447L);
        i83 i83Var = rm1.y0.Q;
        we3Var.a = i83Var;
        qv2Var.s = i83Var;
        or2 or2Var = we3Var.e;
        or2Var.f = we3Var.h;
        byte[] buf = (byte[]) or2Var.g;
        byte[] nameBytes = "iVCam".getBytes(StandardCharsets.UTF_8);
        int idx = 0;
        for (int i = 0; i < nameBytes.length; i++) {
            buf[idx] = nameBytes[i];
            idx++;
        }
        buf[idx] = 0;
        try {
            or2Var.h = ed3.h();
        } catch (Exception unused9) {
        }

        zx nsd = we3Var.d;
        nsd.w = we3Var.g;
        nsd.x = (NsdManager) getSystemService("servicediscovery");
        we3Var.P = new Handler(Looper.getMainLooper());

        int sdkInt = Build.VERSION.SDK_INT;
        if (sdkInt >= 29) {
            l8.k(-1);
        } else {
            l8.k(we3Var.J ? 2 : 1);
        }
        if (sdkInt < 33) {
            try {
                int langIdx = Integer.parseInt(we3.U.k);
                if (langIdx >= 0 && langIdx < 25) {
                    Locale.Builder builder = new Locale.Builder();
                    builder.setLanguage(new String[]{
                        "en", "zh", "de", "ru", "ja", "ko", "es", "pt", "it", "fr",
                        "fi", "th", "sv", "sk", "zh", "vi", "tr", "hu", "ar", "bg",
                        "pl", "ca", "nl", "in", "hr"
                    }[langIdx]);
                    if (langIdx == 14) {
                        builder.setRegion("TW");
                    }
                    v = builder.build();
                }
            } catch (Exception unused10) {
            }
        }
    }
}
