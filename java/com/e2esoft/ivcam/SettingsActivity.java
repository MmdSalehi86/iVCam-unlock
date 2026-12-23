package com.e2esoft.ivcam;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.MenuItem;
import androidx.preference.ListPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceCategory;
import androidx.preference.SwitchPreferenceCompat;
import p000.bv0;
import p000.cv0;
import p000.f8;
import p000.fv0;
import p000.ha;
import p000.ic1;
import p000.iv0;
import p000.jy2;
import p000.kh;
import p000.rm1;
import p000.su0;
import p000.t5;
import p000.td3;
import p000.tl;
import p000.vg1;
import p000.w83;
import p000.wb1;
import p000.we3;
import p000.x22;
import p000.y22;
import p000.yl2;
import p000.zl2;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class SettingsActivity extends f8 implements x22 {
    public static final /* synthetic */ int T = 0;

    /* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
    public static class SettingsFragment extends y22 {
        public static final /* synthetic */ int y0 = 0;
        public final a x0 = new a(this);

        @Override // p000.y22
        public final void R(String str) {
            S(2132082697, str);
            try {
                PreferenceCategory preferenceCategory = (PreferenceCategory) Q("pre_version_category");
                if (preferenceCategory != null) {
                    String strConcat = "iVCam 7.5.4.1689".concat(" (Android " + Build.VERSION.RELEASE + ")");
                    rm1 rm1Var = rm1.y0;
                    InetAddress inetAddress = rm1Var.w0;
                    Inet6Address inet6Address = rm1Var.x0;
                    if (inetAddress != null) {
                        if (inet6Address != null) {
                            strConcat = (strConcat.concat(" IPv4: ") + inetAddress.getHostAddress()).concat(" IPv6: ") + inet6Address.getHostAddress();
                        } else {
                            strConcat = strConcat.concat(" IPv4: ") + inetAddress.getHostAddress();
                        }
                    } else if (inet6Address != null) {
                        strConcat = strConcat.concat(" IPv6: ") + inet6Address.getHostAddress();
                    }
                    if (!TextUtils.equals(strConcat, preferenceCategory.C)) {
                        preferenceCategory.C = strConcat;
                        preferenceCategory.h();
                    }
                }
            } catch (Exception unused) {
            }
            ListPreference listPreference = (ListPreference) Q("pre_video_portrait");
            a aVar = this.x0;
            if (listPreference != null) {
                listPreference.z = aVar;
            }
            ListPreference listPreference2 = (ListPreference) Q("pre_video_size");
            if (listPreference2 != null) {
                listPreference2.z = aVar;
            }
            ListPreference listPreference3 = (ListPreference) Q("pre_video_fps");
            if (listPreference3 != null) {
                listPreference3.z = aVar;
            }
            ListPreference listPreference4 = (ListPreference) Q("pre_video_quality");
            if (listPreference4 != null) {
                listPreference4.z = aVar;
            }
            ListPreference listPreference5 = (ListPreference) Q("pre_codec");
            if (listPreference5 != null) {
                listPreference5.z = aVar;
            }
            SwitchPreferenceCompat switchPreferenceCompat = (SwitchPreferenceCompat) Q("pre_audio_enable");
            if (switchPreferenceCompat != null) {
                switchPreferenceCompat.z = aVar;
            }
            Preference preferenceQ = Q("pre_pay");
            if (preferenceQ != null) {
                we3 we3Var = we3.U;
                if ((we3Var.u.get() > 0 ? 2 : we3Var.t.get()) > 0) {
                    String string = preferenceQ.v.getString(2131886398);
                    if (!TextUtils.equals(string, preferenceQ.C)) {
                        preferenceQ.C = string;
                        preferenceQ.h();
                    }
                }
                preferenceQ.A = new zl2(this, (byte) 0);
            }
            Preference preferenceQ2 = Q("pre_subscription");
            if (preferenceQ2 != null) {
                AtomicInteger atomicInteger = we3.U.t;
                if (atomicInteger.get() == 1 || atomicInteger.get() == 2) {
                    preferenceQ2.A = new zl2(this, (byte) 1);
                } else {
                    preferenceQ2.v(false);
                }
            }
            Preference preferenceQ3 = Q("pre_review");
            if (preferenceQ3 != null) {
                preferenceQ3.A = new zl2(this, (byte) 2);
            }
            Preference preferenceQ4 = Q("pre_share");
            if (preferenceQ4 != null) {
                preferenceQ4.A = new zl2(this, (byte) 3);
            }
            Preference preferenceQ5 = Q("pre_contact_us");
            if (preferenceQ5 != null) {
                preferenceQ5.A = new zl2(this, (byte) 4);
            }
            Preference preferenceQ6 = Q("pre_help");
            if (preferenceQ6 != null) {
                preferenceQ6.A = new zl2(this, (byte) 5);
            }
            ListPreference listPreference6 = (ListPreference) Q("pre_language");
            if (listPreference6 != null) {
                if (Build.VERSION.SDK_INT < 33) {
                    listPreference6.z = new zl2(this, (byte) 6);
                } else {
                    listPreference6.v(false);
                }
            }
            SwitchPreferenceCompat switchPreferenceCompat2 = (SwitchPreferenceCompat) Q("pre_auto_connect");
            if (switchPreferenceCompat2 != null) {
                switchPreferenceCompat2.z = aVar;
            }
            SwitchPreferenceCompat switchPreferenceCompat3 = (SwitchPreferenceCompat) Q("pre_physical_cameras");
            if (switchPreferenceCompat3 != null) {
                switchPreferenceCompat3.z = aVar;
            }
        }

        public final void T() {
            f8 f8VarH = h();
            if (f8VarH == null) {
                return;
            }
            String string = f8VarH.getString(2131886396);
            td3 td3Var = new td3(f8VarH);
            t5 t5Var = (t5) td3Var.x;
            t5Var.f = string;
            td3Var.k(2131886384, new ha(f8VarH, (byte) 2));
            td3Var.j(new vg1((byte) 2));
            t5Var.k = false;
            td3Var.c().show();
        }
    }

    @Override // p000.f8, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        try {
            Locale locale = LocaleApp.v;
            if (locale != null) {
                if (Build.VERSION.SDK_INT >= 25) {
                    Configuration configuration = context.getResources().getConfiguration();
                    configuration.setLocale(locale);
                    super.attachBaseContext(context.createConfigurationContext(configuration));
                    return;
                } else {
                    Resources resources = context.getResources();
                    Configuration configuration2 = resources.getConfiguration();
                    configuration2.setLocale(locale);
                    resources.updateConfiguration(configuration2, resources.getDisplayMetrics());
                    super.attachBaseContext(context);
                    return;
                }
            }
        } catch (Exception unused) {
        }
        super.attachBaseContext(context);
    }

    @Override // p000.f8, p000.zw, p000.yw, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRequestedOrientation(4);
        setContentView(2131558562);
        if (bundle == null) {
            kh khVar = new kh(n());
            khVar.i(2131362336, new SettingsFragment());
            khVar.e(false);
        }
        setTitle(2131886438);
        iv0 iv0VarN = n();
        yl2 yl2Var = new yl2(this);
        ArrayList arrayList = iv0VarN.m;
        if (arrayList == null) {
            arrayList = new ArrayList();
            iv0VarN.m = arrayList;
        }
        arrayList.add(yl2Var);
        w83 w83VarM = m();
        if (w83VarM != null) {
            jy2 jy2Var = (jy2) w83VarM.e;
            int i = jy2Var.b;
            w83VarM.h = true;
            jy2Var.a(4 | (i & (-5)));
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        i().a();
        return true;
    }

    public final void v(Preference preference) {
        Bundle bundle = preference.J;
        if (bundle == null) {
            bundle = new Bundle();
            preference.J = bundle;
        }
        bv0 bv0VarC = n().C();
        getClassLoader();
        String str = preference.I;
        Objects.requireNonNull(str);
        su0 su0VarA = bv0VarC.a(str);
        su0VarA.N(bundle);
        iv0 iv0VarN = n();
        tl tlVar = new tl(this, (byte) 18);
        ic1 ic1Var = su0VarA.i0;
        if (ic1Var.h != wb1.v) {
            cv0 cv0Var = new cv0(iv0VarN, tlVar, ic1Var);
            fv0 fv0Var = (fv0) iv0VarN.l.put("requestKey", new fv0(ic1Var, tlVar, cv0Var));
            if (fv0Var != null) {
                fv0Var.a.f(fv0Var.c);
            }
            if (iv0.F(2)) {
                Log.v("FragmentManager", "Setting FragmentResultListener with key requestKey lifecycleOwner " + ic1Var + " and listener " + tlVar);
            }
            ic1Var.a(cv0Var);
        }
        kh khVar = new kh(n());
        khVar.i(2131362336, su0VarA);
        khVar.c();
        khVar.e(false);
        setTitle(preference.C);
    }
}
