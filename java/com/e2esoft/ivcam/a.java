package com.e2esoft.ivcam;

import android.text.TextUtils;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.SwitchPreferenceCompat;
import p000.bf3;
import p000.m22;
import p000.we3;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public final class a implements m22 {
    public final /* synthetic */ SettingsActivity.SettingsFragment v;

    public a(SettingsActivity.SettingsFragment settingsFragment) {
        this.v = settingsFragment;
    }

    @Override // p000.m22
    public final boolean e(Preference preference, Serializable serializable) {
        String str = preference.G;
        if (!TextUtils.isEmpty(str)) {
            if (preference instanceof ListPreference) {
                int iY = ((ListPreference) preference).y(serializable.toString());
                boolean zEquals = str.equals("pre_video_size");
                SettingsActivity.SettingsFragment settingsFragment = this.v;
                if (zEquals) {
                    we3 we3Var = we3.U;
                    we3Var.w(0);
                    if (we3Var.o() && iY > 1) {
                        settingsFragment.T();
                        return false;
                    }
                    we3Var.c(iY);
                    we3Var.b.z.m = iY;
                    we3Var.s.c = false;
                    ListPreference listPreference = (ListPreference) settingsFragment.Q("pre_video_fps");
                    if (listPreference != null && iY > 7) {
                        we3Var.y(1);
                        listPreference.A();
                        ListPreference listPreference2 = (ListPreference) settingsFragment.Q("pre_video_quality");
                        if (listPreference2 != null) {
                            we3Var.z(1);
                            listPreference2.A();
                            return true;
                        }
                    }
                } else if (str.equals("pre_video_fps")) {
                    we3 we3Var2 = we3.U;
                    we3Var2.w(0);
                    if (!we3Var2.y(iY)) {
                        settingsFragment.T();
                        return false;
                    }
                } else if (str.equals("pre_video_quality")) {
                    if (!we3.U.z(iY)) {
                        settingsFragment.T();
                        return false;
                    }
                } else {
                    if (str.equals("pre_video_portrait")) {
                        we3 we3Var3 = we3.U;
                        bf3 bf3Var = we3Var3.b.z;
                        we3Var3.j.b = iY;
                        bf3Var.i = iY;
                        we3Var3.s.c = false;
                        return true;
                    }
                    if (str.equals("pre_codec")) {
                        we3 we3Var4 = we3.U;
                        if (we3Var4.o()) {
                            settingsFragment.T();
                            return false;
                        }
                        bf3 bf3Var2 = we3Var4.b.z;
                        we3Var4.j.a = iY;
                        bf3Var2.k = iY;
                        return true;
                    }
                }
            } else if (preference instanceof SwitchPreferenceCompat) {
                boolean zBooleanValue = ((Boolean) serializable).booleanValue();
                if (str.equals("pre_audio_enable")) {
                    we3 we3Var5 = we3.U;
                    we3Var5.j.k = zBooleanValue;
                    we3Var5.b.z.l = zBooleanValue ? 1 : 0;
                    return true;
                }
                if (str.equals("pre_auto_connect")) {
                    we3 we3Var6 = we3.U;
                    we3Var6.D = zBooleanValue;
                    if (!zBooleanValue) {
                        we3Var6.E.set(false);
                        return true;
                    }
                } else if (str.equals("pre_physical_cameras")) {
                    we3.U.s.a = zBooleanValue;
                }
            }
        }
        return true;
    }
}
