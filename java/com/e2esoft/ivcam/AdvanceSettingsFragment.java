package com.e2esoft.ivcam;

import android.content.Context;
import android.os.Build;
import android.os.PowerManager;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.SwitchPreferenceCompat;
import p000.m5;
import p000.y22;
import p000.zg0;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class AdvanceSettingsFragment extends y22 {
    public final zg0 x0 = new zg0((byte) 10);

    @Override // p000.y22
    public final void R(String str) {
        Context contextJ;
        S(2132082696, str);
        ListPreference listPreference = (ListPreference) Q("pre_antibanding");
        zg0 zg0Var = this.x0;
        if (listPreference != null) {
            listPreference.z = zg0Var;
        }
        SwitchPreferenceCompat switchPreferenceCompat = (SwitchPreferenceCompat) Q("pre_video_size_force");
        if (switchPreferenceCompat != null) {
            switchPreferenceCompat.z = zg0Var;
        }
        SwitchPreferenceCompat switchPreferenceCompat2 = (SwitchPreferenceCompat) Q("pre_thirds_rule");
        if (switchPreferenceCompat2 != null) {
            switchPreferenceCompat2.z = zg0Var;
        }
        SwitchPreferenceCompat switchPreferenceCompat3 = (SwitchPreferenceCompat) Q("pre_display_night");
        if (switchPreferenceCompat3 != null) {
            if (Build.VERSION.SDK_INT >= 29) {
                switchPreferenceCompat3.v(false);
            } else {
                switchPreferenceCompat3.z = zg0Var;
            }
        }
        try {
            Preference preferenceQ = Q("pre_power_optimization");
            if (preferenceQ == null || (contextJ = j()) == null) {
                return;
            }
            String packageName = contextJ.getPackageName();
            PowerManager powerManager = (PowerManager) contextJ.getSystemService(PowerManager.class);
            if (powerManager.isIgnoringBatteryOptimizations(packageName)) {
                return;
            }
            preferenceQ.v(true);
            preferenceQ.A = new m5(this, powerManager, packageName, (byte) 0);
        } catch (Exception unused) {
        }
    }
}
