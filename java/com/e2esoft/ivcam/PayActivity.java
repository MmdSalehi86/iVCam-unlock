package com.e2esoft.ivcam;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import p000.c53;
import p000.e53;
import p000.ek;
import p000.f8;
import p000.m53;
import p000.q42;
import p000.r42;
import p000.s42;
import p000.t42;
import p000.w02;
import p000.x02;
import p000.xj;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class PayActivity extends f8 {
    public static final /* synthetic */ int m0 = 0;
    public CardView T;
    public CardView U;
    public CardView V;
    public RadioButton W;
    public RadioButton X;
    public RadioButton Y;
    public ProgressBar Z;
    public TextView a0;
    public TextView b0;
    public TextView c0;
    public TextView d0;
    public TextView e0;
    public LinearLayout f0;
    public Button g0;
    public ek h0;
    public int i0 = -1;
    public final int j0 = 536971142;
    public boolean k0 = false;
    public Animation l0;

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
        ek ekVarG;
        super.onCreate(bundle);
        setContentView(2131558430);
        try {
            LocaleApp localeApp = (LocaleApp) getApplication();
            localeApp.getClass();
            ekVarG = ek.g(localeApp);
        } catch (Exception unused) {
            ekVarG = ek.g(getApplication());
        }
        this.h0 = ekVarG;
        this.Z = (ProgressBar) findViewById(2131362460);
        this.T = (CardView) findViewById(2131362257);
        this.U = (CardView) findViewById(2131362259);
        this.V = (CardView) findViewById(2131362258);
        this.W = (RadioButton) findViewById(2131362270);
        this.X = (RadioButton) findViewById(2131362272);
        this.Y = (RadioButton) findViewById(2131362271);
        this.a0 = (TextView) findViewById(2131362284);
        this.b0 = (TextView) findViewById(2131362286);
        this.c0 = (TextView) findViewById(2131362285);
        this.d0 = (TextView) findViewById(2131362263);
        this.g0 = (Button) findViewById(2131362262);
        this.e0 = (TextView) findViewById(2131362266);
        Button button = (Button) findViewById(2131361922);
        if (button != null) {
            button.setOnClickListener(new x02(this, (byte) 4));
        }
        if (this.e0 != null) {
            this.l0 = AnimationUtils.loadAnimation(this, 2130772012);
        }
        RadioButton radioButton = this.W;
        if (radioButton != null) {
            radioButton.setOnClickListener(new x02(this, (byte) 5));
        }
        RadioButton radioButton2 = this.X;
        if (radioButton2 != null) {
            radioButton2.setOnClickListener(new x02(this, (byte) 6));
        }
        RadioButton radioButton3 = this.Y;
        if (radioButton3 != null) {
            radioButton3.setOnClickListener(new x02(this, (byte) 7));
        }
        CardView cardView = this.T;
        if (cardView != null) {
            cardView.setOnClickListener(new x02(this, (byte) 8));
        }
        CardView cardView2 = this.U;
        if (cardView2 != null) {
            cardView2.setOnClickListener(new x02(this, (byte) 9));
        }
        CardView cardView3 = this.V;
        if (cardView3 != null) {
            cardView3.setOnClickListener(new x02(this, (byte) 0));
        }
        Button button2 = this.g0;
        if (button2 != null) {
            button2.setOnClickListener(new x02(this, (byte) 1));
        }
        TextView textView = (TextView) findViewById(2131362397);
        if (textView != null) {
            textView.setOnClickListener(new x02(this, (byte) 2));
        }
        TextView textView2 = (TextView) findViewById(2131362288);
        if (textView2 != null) {
            textView2.setOnClickListener(new x02(this, (byte) 3));
        }
        LinearLayout linearLayout = (LinearLayout) findViewById(2131362396);
        this.f0 = linearLayout;
        if (linearLayout != null) {
            w02 w02Var = new w02(this, (byte) 3);
            WeakHashMap weakHashMap = m53.a;
            e53.k(linearLayout, w02Var);
            c53.c(this.f0);
        }
        this.h0.C.g(this, new w02(this, (byte) 0));
        this.h0.D.g(this, new w02(this, (byte) 1));
        this.h0.E.g(this, new w02(this, (byte) 2));
        ek ekVar = this.h0;
        xj xjVar = ekVar.A;
        if (xjVar != null) {
            if (xjVar.H()) {
                ekVar.u();
            } else {
                ekVar.v = true;
                ekVar.A.M(ekVar);
            }
        }
        try {
            setRequestedOrientation(7);
        } catch (Exception unused2) {
        }
    }

    @Override // p000.f8, android.app.Activity
    public final void onPause() {
        this.k0 = true;
        super.onPause();
    }

    @Override // p000.f8, android.app.Activity
    public final void onResume() {
        super.onResume();
        if (this.k0) {
            this.k0 = false;
            ek ekVar = this.h0;
            if (ekVar != null) {
                ekVar.v();
            }
        }
    }

    public final void v(int i) {
        RadioButton radioButton = this.W;
        if (radioButton != null) {
            radioButton.setChecked(i == 1);
        }
        RadioButton radioButton2 = this.X;
        if (radioButton2 != null) {
            radioButton2.setChecked(i == 2);
        }
        RadioButton radioButton3 = this.Y;
        if (radioButton3 != null) {
            radioButton3.setChecked(i == 3);
        }
        CardView cardView = this.T;
        int i2 = this.j0;
        if (cardView != null) {
            cardView.setCardBackgroundColor(i == 1 ? i2 : 0);
        }
        CardView cardView2 = this.U;
        if (cardView2 != null) {
            cardView2.setCardBackgroundColor(i == 2 ? i2 : 0);
        }
        CardView cardView3 = this.V;
        if (cardView3 != null) {
            cardView3.setCardBackgroundColor(i == 3 ? i2 : 0);
        }
        if (i == 1) {
            if (this.h0.n("ivcam.basic")) {
                this.g0.setText(2131886398);
            } else {
                boolean zP = this.h0.p("ivcam.basic");
                Button button = this.g0;
                if (zP) {
                    button.setText(2131886405);
                } else {
                    button.setText(2131886395);
                }
            }
        } else if (i == 2) {
            if (this.h0.n("ivcam.premium")) {
                this.g0.setText(2131886398);
            } else {
                boolean zP2 = this.h0.p("ivcam.premium");
                Button button2 = this.g0;
                if (zP2) {
                    button2.setText(2131886405);
                } else {
                    button2.setText(this.h0.n("ivcam.basic") ? 2131886407 : 2131886395);
                }
            }
        } else if (i == 3) {
            this.g0.setText(this.h0.n("ivcam.full") ? 2131886398 : 2131886395);
        }
        Animation animation = this.l0;
        if (animation != null) {
            TextView textView = this.e0;
            if (i == 2) {
                textView.startAnimation(animation);
            } else {
                textView.clearAnimation();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x008e  */
    public final void w(TextView textView, t42 t42Var) {
        CharSequence charSequence;
        if (textView != null) {
            ek ekVar = this.h0;
            String str = t42Var.c;
            String str2 = t42Var.d;
            if (ekVar.n(str)) {
                textView.setText(2131886398);
                textView.setTextColor(this.d0.getTextColors().getDefaultColor());
                return;
            }
            if ("inapp".equals(str2)) {
                q42 q42VarB = t42Var.b();
                if (q42VarB != null) {
                    charSequence = q42VarB.a;
                } else {
                    charSequence = null;
                }
            } else {
                ArrayList arrayList = t42Var.h;
                if (arrayList != null) {
                    int size = arrayList.size();
                    int i = 0;
                    String string = null;
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        Iterator it = ((s42) obj).b.b.iterator();
                        if (it.hasNext()) {
                            string = ((r42) it.next()).a;
                            if ("subs".equals(str2)) {
                                StringBuilder sb = new StringBuilder(string + " / ");
                                sb.append(getString(2131886458));
                                string = sb.toString();
                            }
                        }
                    }
                    charSequence = string;
                } else {
                    charSequence = null;
                }
            }
            CharSequence charSequence2 = TextUtils.isEmpty(charSequence) ? null : charSequence;
            if (TextUtils.isEmpty(charSequence2)) {
                return;
            }
            textView.setText(charSequence2);
            textView.setTextColor(-13388315);
        }
    }
}
