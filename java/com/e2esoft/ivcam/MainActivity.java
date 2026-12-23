package com.e2esoft.ivcam;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Menu;
import android.view.Surface;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import com.android.grafika.AspectFrameLayout;
import com.google.android.gms.ads.MobileAds;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.firebase.FirebaseApp;
import p000.ah1;
import p000.bb2;
import p000.bh1;
import p000.bq2;
import p000.c53;
import p000.cf3;
import p000.ch1;
import p000.d2;
import p000.e4;
import p000.e53;
import p000.ek;
import p000.f8;
import p000.g95;
import p000.he0;
import p000.hz0;
import p000.i83;
import p000.ia;
import p000.ic0;
import p000.ic4;
import p000.kp0;
import p000.lh1;
import p000.m53;
import p000.m7;
import p000.ng1;
import p000.no0;
import p000.no4;
import p000.og1;
import p000.or2;
import p000.pg1;
import p000.qg1;
import p000.qk5;
import p000.re3;
import p000.rg1;
import p000.rm1;
import p000.ro;
import p000.sg1;
import p000.sl;
import p000.t4;
import p000.t5;
import p000.td3;
import p000.u1;
import p000.u5;
import p000.uj;
import p000.vj;
import p000.vy0;
import p000.w43;
import p000.we3;
import p000.wg1;
import p000.x5;
import p000.yo;
import p000.zg1;
import p000.zo;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends f8 {
    public static final /* synthetic */ int V0 = 0;
    public MediaService Y;
    public ScanView Z;
    public ViewGroup a0;
    public ViewGroup b0;
    public ImageView c0;
    public ViewGroup d0;
    public TextView e0;
    public TextView f0;
    public Button g0;
    public Button h0;
    public Button i0;
    public Button j0;
    public Button k0;
    public Button l0;
    public Button m0;
    public Button n0;
    public Button o0;
    public ViewGroup p0;
    public ViewGroup q0;
    public ManualControls r0;
    public ProgressBar s0;
    public g95 t0;
    public kp0 u0;
    public AspectFrameLayout v0;
    public CameraView w0;
    public yo x0;
    public final ah1 T = new ah1(this, (byte) 0);
    public final ah1 U = new ah1(this, (byte) 1);
    public final ah1 V = new ah1(this, (byte) 2);
    public final bh1 W = new bh1(this);
    public final ch1 X = new ch1(this, (byte) 0);
    public final no4 y0 = new no4(this, (byte) 11);
    public final qk5 z0 = new qk5(this, (byte) 15);
    public final ic4 A0 = new ic4(this, (byte) 13);
    public final lh1 B0 = new lh1(this, (byte) 0);
    public final hz0 C0 = new hz0(this);
    public rm1 D0 = null;
    public volatile boolean E0 = false;
    public volatile boolean F0 = false;
    public volatile byte G0 = 0;
    public boolean H0 = true;
    public boolean I0 = false;
    public boolean J0 = false;
    public boolean K0 = false;
    public boolean L0 = true;
    public int U0 = 1;
    public long M0 = 0;
    public long N0 = 0;
    public long O0 = 0;
    public long P0 = 0;
    public int Q0 = 0;
    public int R0 = 0;
    public sl S0 = null;
    public x5 T0 = null;

    public final void A() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.P0 < 3000) {
            return;
        }
        this.L0 = true;
        v();
        this.P0 = jCurrentTimeMillis;
        we3 we3Var = we3.U;
        we3Var.v(true);
        we3Var.C(true);
        this.Z.b(0, this.J0);
        Q(0, false);
    }

    public final void B() {
        we3 we3Var = we3.U;
        t4 t4Var = we3Var.O;
        if (t4Var != null) {
            t4Var.b = false;
        }
        if (this.f0.getVisibility() != 4) {
            this.f0.setVisibility(4);
        }
        I(true);
        this.N0 = 0L;
        this.O0 = 0L;
        this.G0 = (byte) 0;
        this.E0 = false;
        this.U0 = 1;
        this.M0 = 0L;
        this.r0.setCameraCapture(null);
        rm1.y0.x();
        this.D0.F();
        getWindow().clearFlags(128);
        M();
        setRequestedOrientation(4);
        this.a0.setVisibility(0);
        int iK = we3Var.k();
        this.Z.b(iK, this.J0);
        Q(iK, false);
    }

    public final void C() {
        this.U0 = 1;
        this.M0 = 0L;
        rm1 rm1Var = this.D0;
        if (rm1Var.p != null) {
            this.I0 = false;
            rm1Var.i.obtainMessage(18, 0).sendToTarget();
            we3.U.s.c = false;
            rm1 rm1Var2 = this.D0;
            if (rm1Var2.e.get()) {
                ro roVar = rm1Var2.p;
                roVar.g.post(new u1(roVar, rm1Var2.a, (byte) 3));
            }
        }
    }

    public final void D() {
        td3 td3Var = new td3(this);
        t5 t5Var = (t5) td3Var.x;
        t5Var.f = t5Var.a.getText(2131886115);
        td3Var.k(2131886384, new rg1(this, this, (byte) 0));
        td3Var.j(new sg1(this, (byte) 0));
        t5Var.k = false;
        td3Var.c().show();
    }

    public final void E() {
        G(new String[]{"android.permission.CAMERA", "android.permission.RECORD_AUDIO"}, 1, getString(2131886409));
    }

    public final void F() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.K0 = vy0.c(getApplicationContext(), "android.permission.POST_NOTIFICATIONS") == 0;
        } else {
            this.K0 = true;
        }
        if (!y()) {
            E();
            return;
        }
        if (i < 37 || vy0.c(getApplicationContext(), "android.permission.ACCESS_LOCAL_NETWORK") == 0) {
            if (this.K0) {
                return;
            }
            G(new String[]{"android.permission.POST_NOTIFICATIONS"}, 3, getString(2131886411));
        } else {
            if (!y() || i < 37) {
                return;
            }
            G(new String[]{"android.permission.ACCESS_LOCAL_NETWORK"}, 2, getString(2131886410));
        }
    }

    public final void G(String[] strArr, int i, String str) {
        if (isFinishing() || isDestroyed() || findViewById(16908290) == null) {
            return;
        }
        x5 x5Var = this.T0;
        if (x5Var == null || !x5Var.isShowing()) {
            for (String str2 : strArr) {
                if (vy0.n(this, str2)) {
                    td3 td3Var = new td3(this);
                    t5 t5Var = (t5) td3Var.x;
                    t5Var.f = str;
                    td3Var.k(17039370, null);
                    t5Var.k = false;
                    x5 x5VarC = td3Var.c();
                    this.T0 = x5VarC;
                    x5VarC.setOnShowListener(new qg1(this, strArr, i));
                    this.T0.show();
                    return;
                }
            }
            vy0.m(this, strArr, i);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final boolean H(float f, float f2) {
        if (this.H0) {
            x();
        }
        rm1 rm1Var = this.D0;
        if (rm1Var.u0 || !rm1Var.e.get()) {
            return false;
        }
        if (this.U0 == 2) {
            if (System.currentTimeMillis() - this.M0 < 5000) {
                return false;
            }
        } else if (System.currentTimeMillis() - this.M0 < 500) {
            return false;
        }
        rm1 rm1Var2 = this.D0;
        if (!rm1Var2.B(f, f2, rm1Var2.t0 ? 1 : 0)) {
            return false;
        }
        this.M0 = System.currentTimeMillis();
        this.U0 = 2;
        return true;
    }

    public final void I(boolean z) {
        if (z && this.b0.getVisibility() != 4) {
            this.b0.setVisibility(4);
        }
        cf3 cf3Var = this.D0.u;
        synchronized (cf3Var.e) {
            byte[] bArr = cf3Var.b;
            if (z) {
                bArr[12] = (byte) (bArr[12] & (-17));
            } else {
                bArr[12] = (byte) (bArr[12] | 16);
            }
        }
        try {
            Window window = getWindow();
            if (window != null) {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (!z) {
                    attributes.screenBrightness = 0.0f;
                    window.setAttributes(attributes);
                } else if (attributes.screenBrightness != -1.0f) {
                    attributes.screenBrightness = -1.0f;
                    window.setAttributes(attributes);
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void J(String str) {
        if (n().A("iVCamPermissionSettingsDialog") == null) {
            ia iaVar = new ia();
            Bundle bundle = new Bundle();
            bundle.putString("arg_message", str);
            iaVar.N(bundle);
            iaVar.S(n(), "iVCamPermissionSettingsDialog");
        }
    }

    public final void K() {
        u5 u5Var;
        v();
        we3 we3Var = we3.U;
        if (we3Var.m()) {
            this.E0 = true;
            if (!this.F0) {
                this.E0 = false;
                return;
            }
            ScanView scanView = this.Z;
            if (scanView != null && (u5Var = scanView.v) != null) {
                u5Var.removeMessages(1);
            }
            this.j0.setVisibility((we3Var.j.b == 0 || this.Q0 >= 380) ? 0 : 4);
            setRequestedOrientation(we3Var.j.b == 0 ? 6 : 7);
            x();
            this.a0.setVisibility(4);
            this.M0 = 0L;
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.N0 = jCurrentTimeMillis;
            this.O0 = jCurrentTimeMillis;
            this.G0 = (byte) 0;
            this.I0 = false;
            this.M0 = System.currentTimeMillis();
            this.U0 = 1;
            Surface surface = this.x0.v;
            if (surface != null) {
                this.D0.C(surface);
            }
            this.D0.i.obtainMessage(32, getApplication()).sendToTarget();
        }
    }

    public final void L() {
        if (!this.F0 || this.E0 || this.D0.e.get()) {
            return;
        }
        try {
            CharSequence[] charSequenceArrL = we3.U.l();
            if (charSequenceArrL.length != 0) {
                sl slVar = new sl(this);
                this.S0 = slVar;
                slVar.setContentView(2131558454);
                ArrayAdapter arrayAdapter = new ArrayAdapter(this, 2131558456, 2131362080);
                for (CharSequence charSequence : charSequenceArrL) {
                    arrayAdapter.add(charSequence.toString());
                }
                TextView textView = (TextView) this.S0.findViewById(2131361939);
                if (textView != null) {
                    textView.setOnClickListener(new ng1(this, (byte) 11));
                }
                ListView listView = (ListView) this.S0.findViewById(2131362081);
                if (listView != null) {
                    listView.setAdapter((ListAdapter) arrayAdapter);
                    listView.setOnItemClickListener(new wg1(this));
                    sl slVar2 = this.S0;
                    if (slVar2.A == null) {
                        slVar2.g();
                    }
                    BottomSheetBehavior bottomSheetBehavior = slVar2.A;
                    DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
                    int iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
                    float f = displayMetrics.density;
                    if (f <= 1.0f) {
                        f = 1.0f;
                    }
                    int iRound = Math.round(32.0f * f);
                    if (iMin > (iRound << 1)) {
                        iMin -= iRound;
                    }
                    bottomSheetBehavior.G = iMin;
                    bottomSheetBehavior.O(3);
                    this.S0.show();
                }
            }
        } catch (Exception unused) {
        }
    }

    public final void M() {
        if (Build.VERSION.SDK_INT < 30) {
            getWindow().getDecorView().setSystemUiVisibility(0);
            return;
        }
        WindowInsetsController windowInsetsControllerI = d2.i(getWindow().getDecorView());
        if (windowInsetsControllerI != null) {
            d2.p(windowInsetsControllerI, bq2.t());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v6 */
    public final void N() {
        zo zoVar = this.D0.p.l;
        boolean z = zoVar != null && zoVar.C;
        boolean z2 = (zoVar != null ? zoVar.g.get() : 0) != 0;
        this.m0.setEnabled(z);
        Button button = this.m0;
        if (z) {
            button.setText(z2 ? 2131886214 : 2131886213);
        } else {
            button.setText(2131886214);
        }
        if (this.m0.isSelected() != z2) {
            this.m0.setSelected(z2);
        }
    }

    public final void O() {
        boolean z = this.D0.O;
        this.o0.setText(z ? 2131886226 : 2131886225);
        this.o0.setTextColor(z ? -65536 : -1);
    }

    public final void P(int i, boolean z) {
        if (this.E0 || this.D0.e.get()) {
            return;
        }
        Q(i, z);
        this.Z.setStatus(i);
    }

    public final void Q(int i, boolean z) {
        String str;
        String string;
        if (z) {
            this.e0.setText(getString(2131886166));
            this.e0.setTextColor(-65536);
            return;
        }
        if (i <= 0) {
            rm1 rm1Var = this.D0;
            if (!(rm1Var.M | rm1Var.L)) {
                this.e0.setText(getString(2131886168));
                this.e0.setTextColor(-65536);
                this.h0.setEnabled(false);
                this.i0.setText("\ue612");
                this.i0.setEnabled(false);
                return;
            }
        }
        TextView textView = this.e0;
        if (i == 0) {
            string = getString(2131886431);
        } else if (i > 1) {
            string = getString(2131886433, Integer.valueOf(i));
        } else {
            we3 we3Var = we3.U;
            if (((List) we3Var.c.g).size() > 0) {
                or2 or2Var = we3Var.c;
                synchronized (((List) or2Var.g)) {
                    str = ((List) or2Var.g).size() > 0 ? ((re3) ((List) or2Var.g).get(0)).y : "";
                }
            } else {
                synchronized (we3Var.F) {
                    str = we3Var.F.isEmpty() ? "" : ((re3) we3Var.F.get(0)).y;
                }
            }
            string = getString(2131886432, str);
        }
        textView.setText(string);
        this.e0.setTextColor(-7829368);
        this.h0.setEnabled(true);
        this.i0.setText(i > 0 ? "\ue65d" : "\ue612");
        this.i0.setEnabled(true);
    }

    public final void R() {
        ro roVar = this.D0.p;
        if (roVar != null) {
            if (roVar.d() == 1 || roVar.e() == 1) {
                this.f0.setVisibility(4);
                return;
            }
            this.f0.requestLayout();
            if (this.r0.getVisibility() != 0) {
                TextView textView = this.f0;
                rm1 rm1Var = this.D0;
                textView.setSelected(rm1Var.t0 && rm1Var.u0);
                this.f0.setVisibility(0);
            }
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
        ek ekVarG;
        super.onCreate(bundle);
        MediaService.b(getApplicationContext());
        rm1 rm1Var = rm1.y0;
        this.D0 = rm1Var;
        Context applicationContext = getApplicationContext();
        lh1 lh1Var = this.B0;
        if (rm1Var.i == null) {
            rm1Var.b(applicationContext);
        }
        rm1Var.i.sendMessageAtFrontOfQueue(rm1Var.i.obtainMessage(4, lh1Var));
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        if (f <= 1.0f) {
            f = 1.0f;
        }
        this.R0 = Math.round(f * 36.0f);
        int i = Build.VERSION.SDK_INT;
        int i2 = displayMetrics.widthPixels;
        if (i >= 34) {
            this.Q0 = Math.min(Math.round(e4.a(i2, displayMetrics)), displayMetrics.widthPixels);
        } else {
            float f2 = i2;
            float f3 = displayMetrics.scaledDensity;
            this.Q0 = Math.round(f2 / (f3 > 1.0f ? f3 : 1.0f));
        }
        setContentView(2131558429);
        this.d0 = (ViewGroup) findViewById(2131362423);
        this.a0 = (ViewGroup) findViewById(2131362451);
        this.v0 = (AspectFrameLayout) findViewById(2131361937);
        this.Z = (ScanView) findViewById(2131362310);
        this.e0 = (TextView) findViewById(2131362411);
        this.g0 = (Button) findViewById(2131361920);
        this.h0 = (Button) findViewById(2131361931);
        this.i0 = (Button) findViewById(2131361926);
        this.j0 = (Button) findViewById(2131361934);
        this.m0 = (Button) findViewById(2131361924);
        this.k0 = (Button) findViewById(2131361928);
        this.l0 = (Button) findViewById(2131361921);
        this.f0 = (TextView) findViewById(2131362441);
        this.n0 = (Button) findViewById(2131361929);
        this.o0 = (Button) findViewById(2131361930);
        this.c0 = (ImageView) findViewById(2131362111);
        this.b0 = (ViewGroup) findViewById(2131362110);
        this.p0 = (ViewGroup) findViewById(2131362311);
        this.q0 = (ViewGroup) findViewById(2131362312);
        this.r0 = (ManualControls) findViewById(2131362128);
        this.s0 = (ProgressBar) findViewById(2131361967);
        this.r0.P = this.A0;
        this.b0.setOnClickListener(new ng1(this, (byte) 12));
        this.g0.setOnClickListener(new ng1(this, (byte) 2));
        this.j0.setOnClickListener(new ng1(this, (byte) 3));
        this.m0.setOnClickListener(new ng1(this, (byte) 4));
        this.l0.setOnClickListener(new ng1(this, (byte) 5));
        this.k0.setOnClickListener(new ng1(this, (byte) 6));
        this.n0.setOnClickListener(new ng1(this, (byte) 7));
        this.o0.setOnClickListener(new ng1(this, (byte) 8));
        this.Z.setOnClickListener(new ng1(this, (byte) 9));
        this.h0.setOnClickListener(new ng1(this, (byte) 10));
        this.i0.setOnClickListener(new ng1(this, (byte) 13));
        this.i0.setOnLongClickListener(new zg1(this));
        ((Button) findViewById(2131361923)).setOnClickListener(new ng1(this, (byte) 14));
        ((Button) findViewById(2131361922)).setOnClickListener(new ng1(this, (byte) 15));
        ((Button) findViewById(2131361927)).setOnClickListener(new ng1(this, (byte) 16));
        ((Button) findViewById(2131361933)).setOnClickListener(new ng1(this, (byte) 17));
        ((Button) findViewById(2131361932)).setOnClickListener(new ng1(this, (byte) 0));
        ((Button) findViewById(2131361925)).setOnClickListener(new ng1(this, (byte) 1));
        ViewGroup viewGroup = this.p0;
        if (viewGroup != null) {
            og1 og1Var = new og1(this);
            WeakHashMap weakHashMap = m53.a;
            e53.k(viewGroup, og1Var);
            c53.c(this.p0);
        }
        F();
        this.x0 = new yo(this.z0);
        CameraView cameraView = (CameraView) findViewById(2131361938);
        this.w0 = cameraView;
        cameraView.setObserver(this.y0);
        this.w0.getHolder().addCallback(this.x0);
        if (i < 30) {
            getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new pg1(this));
        }
        try {
            LocaleApp localeApp = (LocaleApp) getApplication();
            localeApp.getClass();
            ekVarG = ek.g(localeApp);
        } catch (Exception unused) {
            ekVarG = ek.g(getApplication());
        }
        this.y.a(ekVarG);
        this.t0 = new g95(this, this);
        if (we3.U.d(true)) {
            try {
                MobileAds.a(getApplicationContext(), this.W);
            } catch (Exception unused2) {
            }
        }
        try {
            kp0 kp0VarA = ((bb2) FirebaseApp.getInstance().get(bb2.class)).a();
            this.u0 = kp0VarA;
            kp0VarA.e();
            this.u0.a().b(this, new og1(this));
        } catch (Exception unused3) {
        }
        we3.U.getClass();
        try {
            no0 no0Var = (no0) FirebaseApp.getInstance().get(no0.class);
            i83 i83Var = new i83(this, (byte) 12);
            HashMap map = no0Var.b.b;
            ic0 ic0Var = new ic0();
            ic0Var.a = i83Var;
            map.put(i83Var, ic0Var);
        } catch (Exception unused4) {
        }
        w(getIntent());
    }

    @Override // android.app.Activity
    public final boolean onCreateOptionsMenu(Menu menu) {
        return true;
    }

    @Override // p000.f8, android.app.Activity
    public final void onDestroy() {
        int i;
        x5 x5Var = this.T0;
        if (x5Var != null && x5Var.isShowing()) {
            this.T0.dismiss();
        }
        this.T0 = null;
        we3 we3Var = we3.U;
        if (we3Var.O != null) {
            we3Var.O = null;
        }
        rm1 rm1Var = rm1.y0;
        if (!rm1Var.f.get()) {
            synchronized (rm1Var.g) {
                i = 0;
                rm1Var.j = false;
            }
            if (rm1Var.i != null) {
                rm1Var.i.sendEmptyMessage(3);
            }
            synchronized (rm1Var.g) {
                while (!rm1Var.j && i < 3) {
                    try {
                        rm1Var.g.wait(1000L);
                        i++;
                    } catch (Exception unused) {
                    }
                }
            }
            if (rm1Var.i != null) {
                try {
                    rm1Var.i.getLooper().quit();
                } catch (Exception unused2) {
                }
                rm1Var.i = null;
            }
        }
        super.onDestroy();
    }

    @Override // p000.zw, android.app.Activity
    public final void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        w(intent);
    }

    @Override // p000.f8, android.app.Activity
    public final void onPause() {
        this.F0 = false;
        this.Z.setScanResume(false);
        ((he0) this.t0.w).disable();
        v();
        this.E0 = false;
        this.U0 = 1;
        this.M0 = 0L;
        this.r0.setCameraCapture(null);
        if (rm1.y0.e.get() && this.K0) {
            try {
                this.D0.C(null);
                MediaService mediaService = this.Y;
                if (mediaService != null) {
                    mediaService.c();
                } else {
                    try {
                        Intent intent = new Intent(getApplicationContext(), (Class<?>) MediaService.class);
                        intent.setAction("start");
                        Context applicationContext = getApplicationContext();
                        if (Build.VERSION.SDK_INT >= 26) {
                            m7.v(applicationContext, intent);
                        } else {
                            applicationContext.startService(intent);
                        }
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
            }
        } else {
            this.D0.F();
        }
        getWindow().clearFlags(128);
        super.onPause();
        if (rm1.y0.e.get()) {
            return;
        }
        we3.U.C(true);
    }

    @Override // p000.f8, p000.zw, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (strArr.length == 0 || iArr.length == 0) {
            return;
        }
        if (i == 1) {
            for (int i2 : iArr) {
                if (i2 != 0) {
                    for (String str : strArr) {
                        if (!vy0.n(this, str)) {
                            J(getString(2131886413));
                            return;
                        }
                    }
                    Toast.makeText(this, getString(2131886409), 1).show();
                    return;
                }
            }
            F();
            return;
        }
        if (i != 2) {
            if (i != 3 || iArr.length == 0 || strArr.length == 0 || iArr[0] == 0) {
                return;
            }
            Toast.makeText(this, getString(2131886411), 1).show();
            return;
        }
        if (iArr.length == 0 || strArr.length == 0) {
            return;
        }
        boolean z = iArr[0] == 0;
        this.L0 = z;
        if (z) {
            F();
        } else if (vy0.n(this, strArr[0])) {
            Toast.makeText(this, getString(2131886410), 1).show();
        } else {
            J(getString(2131886410));
        }
    }

    @Override // p000.f8, android.app.Activity
    public final void onResume() {
        ek ekVarG;
        MediaService mediaService;
        super.onResume();
        this.F0 = true;
        this.G0 = (byte) 0;
        this.O0 = 0L;
        if (Build.VERSION.SDK_INT >= 33) {
            this.K0 = vy0.c(getApplicationContext(), "android.permission.POST_NOTIFICATIONS") == 0;
        }
        try {
            LocaleApp localeApp = (LocaleApp) getApplication();
            localeApp.getClass();
            ekVarG = ek.g(localeApp);
        } catch (Exception unused) {
            ekVarG = ek.g(getApplication());
        }
        ekVarG.v();
        rm1 rm1Var = rm1.y0;
        this.D0 = rm1Var;
        Context applicationContext = getApplicationContext();
        lh1 lh1Var = this.B0;
        if (rm1Var.i == null) {
            rm1Var.b(applicationContext);
        }
        rm1Var.i.sendMessageAtFrontOfQueue(rm1Var.i.obtainMessage(4, lh1Var));
        Surface surface = this.x0.v;
        if (surface != null && surface.isValid()) {
            this.D0.C(surface);
            this.Z.setRenderReady(true);
        }
        try {
            if (this.D0.f.get() && (mediaService = this.Y) != null) {
                rm1Var.f.set(false);
                mediaService.stopForeground(1);
            }
        } catch (Exception unused2) {
        }
        if (this.D0.e.get()) {
            z();
        }
        I(true);
        if (rm1Var.e.get()) {
            setRequestedOrientation(we3.U.j.b == 0 ? 6 : 7);
            this.a0.setVisibility(4);
        } else {
            setRequestedOrientation(4);
            this.a0.setVisibility(0);
            we3 we3Var = we3.U;
            if (we3Var.u.get() > 0) {
                vj vjVar = we3Var.Q;
                SharedPreferences sharedPreferences = we3Var.i;
                vjVar.getClass();
                try {
                    if (!TextUtils.isEmpty((String) vjVar.w)) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        if (Math.abs(jCurrentTimeMillis - sharedPreferences.getLong("pre_run", 0L)) >= 86400) {
                            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                            editorEdit.putLong("pre_run", jCurrentTimeMillis);
                            editorEdit.apply();
                            String strL = vj.l(sharedPreferences);
                            if (TextUtils.isEmpty(strL)) {
                                we3Var.x(0);
                                vj.g(sharedPreferences);
                            } else {
                                new Thread(new uj(vjVar, strL, (byte) 0)).start();
                            }
                        }
                    }
                } catch (Exception unused3) {
                }
            }
        }
        we3 we3Var2 = we3.U;
        boolean z = we3Var2.J;
        int i = Build.VERSION.SDK_INT;
        if (i >= 29) {
            z = (getResources().getConfiguration().uiMode & 48) != 16;
        }
        if (this.J0 != z) {
            this.J0 = z;
            ScanView scanView = this.Z;
            if (z) {
                scanView.setBackgroundColor(-16777216);
            } else {
                scanView.setBackgroundColor(-1);
            }
        }
        this.Z.setScanResume(true);
        if (!rm1.y0.e.get()) {
            int iK = we3Var2.k();
            this.Z.b(iK, this.J0);
            Q(iK, false);
        }
        g95 g95Var = this.t0;
        if (i >= 30) {
            Display displayH = d2.h(this);
            he0 he0Var = (he0) g95Var.w;
            if (he0Var.canDetectOrientation()) {
                he0Var.enable();
            }
            g95Var.I(displayH.getRotation());
        } else {
            Display defaultDisplay = getWindowManager().getDefaultDisplay();
            he0 he0Var2 = (he0) g95Var.w;
            if (he0Var2.canDetectOrientation()) {
                he0Var2.enable();
            }
            g95Var.I(defaultDisplay.getRotation());
        }
        int i2 = we3Var2.p() ? 4 : 0;
        if (i2 != this.n0.getVisibility()) {
            this.n0.setVisibility(i2);
        }
    }

    @Override // p000.f8, android.app.Activity
    public final void onStart() {
        super.onStart();
        try {
            Context applicationContext = getApplicationContext();
            applicationContext.startService(new Intent(applicationContext, (Class<?>) MediaService.class));
        } catch (Exception unused) {
        }
        try {
            bindService(new Intent(this, (Class<?>) MediaService.class), this.X, 0);
        } catch (Exception unused2) {
        }
    }

    @Override // p000.f8, android.app.Activity
    public final void onStop() {
        super.onStop();
        try {
            unbindService(this.X);
        } catch (Exception unused) {
        }
    }

    public final void v() {
        try {
            sl slVar = this.S0;
            if (slVar != null) {
                if (slVar.isShowing()) {
                    this.S0.cancel();
                }
                this.S0 = null;
            }
            this.s0.setVisibility(4);
        } catch (Exception unused) {
        }
    }

    public final void w(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("url");
            if (TextUtils.isEmpty(stringExtra)) {
                return;
            }
            startActivity(new Intent("android.intent.action.VIEW", Uri.parse(stringExtra)));
        } catch (Exception unused) {
        }
    }

    public final void x() {
        if (Build.VERSION.SDK_INT < 30) {
            getWindow().getDecorView().setSystemUiVisibility(3846);
            return;
        }
        WindowInsetsController windowInsetsControllerI = d2.i(getWindow().getDecorView());
        if (windowInsetsControllerI != null) {
            bq2.q(windowInsetsControllerI, bq2.t());
        }
    }

    public final boolean y() {
        String[] strArr = {"android.permission.CAMERA", "android.permission.RECORD_AUDIO"};
        Context applicationContext = getApplicationContext();
        for (int i = 0; i < 2; i++) {
            if (vy0.c(applicationContext, strArr[i]) != 0) {
                return false;
            }
        }
        return true;
    }

    public final void z() {
        ro roVar = this.D0.p;
        if (roVar == null) {
            return;
        }
        this.w0.setZoom(roVar.q(roVar.n()));
        w43 w43Var = this.D0.r;
        this.v0.setAspectRatio(((double) w43Var.x) / ((double) w43Var.y));
        we3 we3Var = we3.U;
        boolean z = we3Var.j.j != 0;
        this.l0.setText(z ? "\ue67d" : "\ue680");
        if (this.l0.isSelected() != z) {
            this.l0.setSelected(z);
        }
        boolean z2 = we3Var.j.g;
        this.k0.setText(z2 ? "\ue668" : "\ue66a");
        if (this.k0.isSelected() != z2) {
            this.k0.setSelected(z2);
        }
        N();
        O();
        R();
        this.r0.setCameraCapture(roVar);
    }
}
