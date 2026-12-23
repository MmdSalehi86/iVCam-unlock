package com.e2esoft.ivcam;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import p000.f8;
import p000.jy2;
import p000.w83;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class HelpActivity extends f8 {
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
        setContentView(2131558428);
        String str = getString(2131886198, "https://www.e2esoft.com/ivcam") + "<b><a href='https://www.e2esoft.com/ivcam'>e2eSoft iVCam</a></b>";
        TextView textView = (TextView) findViewById(2131362405);
        textView.setText(Html.fromHtml(str, 0));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        w83 w83VarM = m();
        if (w83VarM != null) {
            jy2 jy2Var = (jy2) w83VarM.e;
            int i = jy2Var.b;
            w83VarM.h = true;
            jy2Var.a(4 | (i & (-5)));
            jy2 jy2Var2 = (jy2) w83VarM.e;
            jy2Var2.a(2 | (jy2Var2.b & (-3)));
        }
        setTitle(2131886197);
    }

    @Override // p000.f8
    public final boolean u() {
        finish();
        return true;
    }
}
