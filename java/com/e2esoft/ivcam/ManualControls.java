package com.e2esoft.ivcam;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import p000.ic4;
import p000.k01;
import p000.lp2;
import p000.m01;
import p000.mi1;
import p000.n01;
import p000.oi1;
import p000.pi1;
import p000.qe2;
import p000.rm1;
import p000.ro;
import p000.s10;
import p000.ul;
import p000.yc2;
import p000.zo;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class ManualControls extends ConstraintLayout implements lp2 {
    public static final /* synthetic */ int C0 = 0;
    public int A0;
    public int B0;
    public int L;
    public int M;
    public int N;
    public int O;
    public ic4 P;
    public final ul Q;
    public GestureDetector R;
    public final oi1 S;
    public final n01 T;
    public final qe2 U;
    public final k01 V;
    public final m01 W;
    public final pi1 a0;
    public ro b0;
    public boolean c0;
    public Slider d0;
    public Slider e0;
    public Slider f0;
    public ViewGroup g0;
    public ViewGroup h0;
    public ViewGroup i0;
    public ViewGroup j0;
    public ViewGroup k0;
    public ViewGroup l0;
    public ViewGroup m0;
    public ViewGroup n0;
    public TextView o0;
    public TextView p0;
    public TextView q0;
    public TextView r0;
    public TextView s0;
    public TextView t0;
    public Button u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public int z0;

    public ManualControls(Context context) {
        super(context);
        this.L = -1;
        this.M = -256;
        this.N = -32768;
        this.O = 1047210;
        this.Q = new ul(this, (byte) 2);
        this.S = new oi1();
        this.T = new n01((byte) 6);
        this.U = new qe2((byte) 14, false);
        this.V = new k01((byte) 7);
        this.W = new m01((byte) 6);
        this.a0 = new pi1();
        this.B0 = 7;
    }

    public final void A(boolean z) {
        if ((this.g0.getVisibility() == 0) != z) {
            this.g0.setVisibility(z ? 0 : 4);
            this.e0.setVisibility(z ? 4 : 0);
            this.f0 = z ? this.d0 : this.e0;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.R.onTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Resources resources = getResources();
        ThreadLocal threadLocal = yc2.a;
        this.L = resources.getColor(2131100636, null);
        this.M = getResources().getColor(2131100633, null);
        this.N = getResources().getColor(2131100635, null);
        this.O = getResources().getColor(2131100634, null);
        int i = this.L;
        this.v0 = i;
        this.w0 = i;
        this.x0 = i;
        this.y0 = i;
        this.z0 = i;
        this.A0 = Math.max(ViewConfiguration.get(getContext()).getScaledTouchSlop(), 10);
        this.u0 = (Button) findViewById(2131362127);
        this.d0 = (Slider) findViewById(2131362129);
        this.e0 = (Slider) findViewById(2131362130);
        this.f0 = this.d0;
        this.g0 = (ViewGroup) findViewById(2131361897);
        this.i0 = (ViewGroup) findViewById(2131362039);
        this.l0 = (ViewGroup) findViewById(2131362102);
        this.j0 = (ViewGroup) findViewById(2131362040);
        this.n0 = (ViewGroup) findViewById(2131361889);
        this.k0 = (ViewGroup) findViewById(2131362115);
        this.m0 = (ViewGroup) findViewById(2131362471);
        this.o0 = (TextView) findViewById(2131362042);
        this.q0 = (TextView) findViewById(2131362103);
        this.p0 = (TextView) findViewById(2131362041);
        this.r0 = (TextView) findViewById(2131361890);
        this.t0 = (TextView) findViewById(2131362116);
        this.s0 = (TextView) findViewById(2131362472);
        this.R = new GestureDetector(getContext(), this.Q);
        this.d0.setChangeListener(this);
        this.e0.setChangeListener(this);
        this.u0.setOnClickListener(new mi1(this, (byte) 0));
        this.i0.setOnClickListener(new mi1(this, (byte) 1));
        this.l0.setOnClickListener(new mi1(this, (byte) 2));
        this.j0.setOnClickListener(new mi1(this, (byte) 3));
        this.n0.setOnClickListener(new mi1(this, (byte) 4));
        this.k0.setOnClickListener(new mi1(this, (byte) 5));
        this.m0.setOnClickListener(new mi1(this, (byte) 6));
    }

    public final void p() {
        int i;
        ro roVar = this.b0;
        if (roVar != null) {
            rm1 rm1Var = rm1.y0;
            long jG = roVar.g();
            long jH = this.b0.h();
            TextView textView = this.o0;
            if (jG > jH) {
                zo zoVar = this.b0.l;
                float f = zoVar != null ? zoVar.l.get() : 0L;
                this.S.getClass();
                textView.setText(oi1.a(f));
            } else {
                textView.setText(rm1Var.t0 ? 2131886236 : 2131886117);
            }
            int iL = this.b0.l();
            int iM = this.b0.m();
            TextView textView2 = this.q0;
            if (iL > iM) {
                textView2.setText(this.U.n(this.b0.k()));
            } else {
                textView2.setText(rm1Var.t0 ? 2131886236 : 2131886117);
            }
            TextView textView3 = this.p0;
            zo zoVar2 = this.b0.l;
            textView3.setText(this.T.n(zoVar2 != null ? zoVar2.h.get() : 0));
            boolean zR = this.b0.r();
            TextView textView4 = this.r0;
            if (zR) {
                zo zoVar3 = this.b0.l;
                textView4.setText(this.V.n(zoVar3 != null ? zoVar3.f.get() : 5000));
            } else {
                textView4.setText(rm1Var.v0 ? 2131886236 : 2131886117);
            }
            float fJ = this.b0.j();
            TextView textView5 = this.t0;
            if (fJ > 0.0f) {
                textView5.setText(this.W.n(this.b0.i()));
            } else {
                textView5.setText(rm1Var.u0 ? 2131886236 : 2131886117);
            }
            this.s0.setText(this.a0.a(this.b0.n()));
            if (this.c0) {
                this.c0 = false;
                i = 7;
            } else {
                i = this.B0;
            }
            if (i == 7) {
                zo zoVar4 = this.b0.l;
                boolean z = zoVar4 != null ? zoVar4.s : true;
                this.i0.setEnabled(z);
                this.o0.setEnabled(z);
                if (z) {
                    i = 1;
                }
                boolean z2 = this.b0.l() > this.b0.m();
                this.l0.setEnabled(z2);
                this.q0.setEnabled(z2);
                if (z2 && i == 7) {
                    i = 2;
                }
                zo zoVar5 = this.b0.l;
                boolean z3 = (zoVar5 != null ? zoVar5.z : 0) > (zoVar5 != null ? zoVar5.y : 0);
                this.j0.setEnabled(z3);
                this.p0.setEnabled(z3);
                if (z3 && i == 7) {
                    i = 3;
                }
                zo zoVar6 = this.b0.l;
                boolean z4 = (zoVar6 != null ? zoVar6.D : 0) > 0;
                this.n0.setEnabled(z4);
                this.r0.setEnabled(z4);
                if (z4 && i == 7) {
                    i = 4;
                }
                zo zoVar7 = this.b0.l;
                boolean z5 = (zoVar7 != null ? (float) zoVar7.t : 1.0f) > 0.0f;
                this.k0.setEnabled(z5);
                this.t0.setEnabled(z5);
                if (z5 && i == 7) {
                    i = 5;
                }
                boolean z6 = this.b0.o() > 0;
                this.m0.setEnabled(z6);
                if (z6 && i == 7) {
                    i = 6;
                }
                z(i, true);
                w();
                y();
                v();
                u();
                x();
            }
        }
    }

    public final void q(int i) {
        if (this.b0 == null) {
            return;
        }
        if (i == 2) {
            i = 0;
        }
        boolean z = rm1.y0.t0;
        if (this.B0 == 1) {
            Button button = this.u0;
            if (i == 1) {
                button.setText(2131886200);
                this.u0.setSelected(false);
            } else {
                button.setText(z ? 2131886219 : 2131886209);
                this.u0.setSelected(z);
            }
        }
        if (this.b0.g() <= this.b0.h()) {
            this.o0.setText(z ? 2131886236 : 2131886117);
        }
        if (this.b0.l() <= this.b0.m()) {
            this.q0.setText(z ? 2131886236 : 2131886117);
        }
        this.j0.setEnabled(i == 1);
        this.p0.setEnabled(i == 1);
        w();
        y();
        v();
    }

    public final void r(int i) {
        if (this.b0 == null) {
            return;
        }
        if (i == 2) {
            i = 0;
        }
        boolean z = rm1.y0.u0;
        if (this.B0 == 5) {
            Button button = this.u0;
            if (i == 1) {
                button.setText(2131886200);
                this.u0.setSelected(false);
            } else {
                button.setText(z ? 2131886219 : 2131886209);
                this.u0.setSelected(z);
            }
        }
        if (this.b0.j() <= 0.0f) {
            this.t0.setText(z ? 2131886236 : 2131886117);
        }
        x();
    }

    public final void s(int i) {
        if (this.b0 == null) {
            return;
        }
        if (i == 2) {
            i = 0;
        }
        boolean z = rm1.y0.v0;
        if (this.B0 == 4) {
            Button button = this.u0;
            if (i == 1) {
                button.setText(2131886200);
                this.u0.setSelected(false);
            } else {
                button.setText(z ? 2131886219 : 2131886209);
                this.u0.setSelected(z);
            }
        }
        if (!this.b0.r()) {
            this.r0.setText(z ? 2131886236 : 2131886117);
        }
        u();
    }

    public void setCameraCapture(ro roVar) {
        this.c0 = true;
        this.U.w = roVar;
        this.b0 = roVar;
        if (roVar == null || getVisibility() != 0) {
            return;
        }
        p();
    }

    public final void t(int i) {
        if (this.b0 == null || getVisibility() != 0 || this.f0.isPressed()) {
            return;
        }
        float f = i;
        this.s0.setText(this.a0.a(f));
        if (this.B0 == 6) {
            this.f0.setValue(f);
        }
    }

    public final void u() {
        int i;
        if (!this.r0.isEnabled()) {
            i = this.O;
        } else if (rm1.y0.v0) {
            i = this.N;
        } else {
            i = this.B0 == 4 ? this.M : this.L;
        }
        if (i != this.y0) {
            this.y0 = i;
            this.r0.setTextColor(i);
        }
    }

    public final void v() {
        int i;
        if (!this.p0.isEnabled()) {
            i = this.O;
        } else if (rm1.y0.t0) {
            i = this.N;
        } else {
            i = this.B0 == 3 ? this.M : this.L;
        }
        if (i != this.w0) {
            this.w0 = i;
            this.p0.setTextColor(i);
        }
    }

    public final void w() {
        int i;
        if (!this.o0.isEnabled()) {
            i = this.O;
        } else if (rm1.y0.t0) {
            i = this.N;
        } else {
            i = this.B0 == 1 ? this.M : this.L;
        }
        if (i != this.v0) {
            this.v0 = i;
            this.o0.setTextColor(i);
        }
    }

    public final void x() {
        int i;
        if (!this.t0.isEnabled()) {
            i = this.O;
        } else if (rm1.y0.u0) {
            i = this.N;
        } else {
            i = this.B0 == 5 ? this.M : this.L;
        }
        if (i != this.z0) {
            this.z0 = i;
            this.t0.setTextColor(i);
        }
    }

    public final void y() {
        int i;
        if (!this.q0.isEnabled()) {
            i = this.O;
        } else if (rm1.y0.t0) {
            i = this.N;
        } else {
            i = this.B0 == 2 ? this.M : this.L;
        }
        if (i != this.x0) {
            this.x0 = i;
            this.q0.setTextColor(i);
        }
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0116  */
    public final void z(int i, boolean z) {
        long[] jArr;
        int i2;
        int i3;
        if (this.b0 != null) {
            if (i != this.B0) {
                ViewGroup viewGroup = this.h0;
                if (viewGroup != null) {
                    viewGroup.setSelected(false);
                }
            } else if (!z) {
                return;
            }
            this.B0 = i;
            int iX = s10.x(i);
            if (iX == 0) {
                this.h0 = this.i0;
                A(true);
                if (this.b0.g() > this.b0.h()) {
                    long jH = this.b0.h();
                    oi1 oi1Var = this.S;
                    oi1Var.getClass();
                    int i4 = 8;
                    while (true) {
                        jArr = oi1.x;
                        i2 = -1;
                        if (i4 < 0) {
                            i4 = -1;
                            break;
                        } else if (jH >= jArr[i4] && i4 != 8) {
                            break;
                        } else {
                            i4--;
                        }
                    }
                    long jG = this.b0.g();
                    for (int i5 = 0; i5 < 9; i5++) {
                        if (jG <= jArr[i5]) {
                            i2 = i5;
                            break;
                        }
                    }
                    if (i4 < 0 || i2 < 0 || (i3 = i2 - i4) < 1) {
                        this.f0.setEnabled(false);
                    } else {
                        oi1Var.w = i4;
                        this.f0.e(0.0f, i3 * 100, 0.0f, 100, oi1Var, 0.0f);
                        this.f0.setEnabled(true);
                    }
                } else {
                    this.f0.setEnabled(false);
                }
                q(this.b0.d());
            } else if (iX == 1) {
                this.h0 = this.l0;
                A(false);
                if (this.b0.l() > this.b0.m()) {
                    boolean zR = this.b0.r();
                    Slider slider = this.f0;
                    ro roVar = this.b0;
                    if (zR) {
                        slider.e(roVar.m(), this.b0.l(), this.b0.k(), 100, this.U, 0.0f);
                    } else {
                        slider.e(roVar.m(), this.b0.l(), this.b0.k(), 0, this.U, 0.0f);
                    }
                    this.f0.setEnabled(true);
                } else {
                    this.f0.setEnabled(false);
                }
                q(this.b0.d());
            } else if (iX == 2) {
                this.h0 = this.j0;
                A(false);
                zo zoVar = this.b0.l;
                int i6 = zoVar != null ? zoVar.z : 0;
                int i7 = zoVar != null ? zoVar.y : 0;
                Slider slider2 = this.f0;
                if (i6 > i7) {
                    slider2.e(zoVar != null ? zoVar.y : 0, zoVar != null ? zoVar.z : 0, zoVar != null ? zoVar.h.get() : 0, 0, this.T, 0.0f);
                    this.f0.setEnabled(true);
                } else {
                    slider2.setEnabled(false);
                }
            } else if (iX == 3) {
                this.h0 = this.n0;
                A(true);
                if (this.b0.r()) {
                    zo zoVar2 = this.b0.l;
                    if ((zoVar2 != null ? zoVar2.D : 0) > 0) {
                        this.f0.e(2000.0f, 8000.0f, zoVar2 != null ? zoVar2.f.get() : 5000, 1000, this.V, 0.0f);
                        this.f0.setEnabled(true);
                    } else {
                        this.f0.setEnabled(false);
                    }
                } else {
                    this.f0.setEnabled(false);
                }
                s(this.b0.f());
            } else if (iX == 4) {
                this.h0 = this.k0;
                A(true);
                float fJ = this.b0.j();
                Slider slider3 = this.f0;
                if (fJ > 0.0f) {
                    slider3.e(0.0f, 100.0f, this.b0.i(), 10, this.W, 0.0f);
                    this.f0.setEnabled(true);
                } else {
                    slider3.setEnabled(false);
                }
                r(this.b0.e());
            } else if (iX != 5) {
                this.h0 = null;
            } else {
                this.h0 = this.m0;
                A(false);
                if (this.b0.o() > 0) {
                    zo zoVar3 = this.b0.l;
                    float fMax = Math.max(1.0f, zoVar3 != null ? zoVar3.G : 1.0f);
                    float f = ((float) this.b0.p()) / fMax < 1.0f ? fMax * 1.0f : -1.0f;
                    this.b0.p();
                    this.b0.o();
                    ro roVar2 = this.b0;
                    zo zoVar4 = roVar2.l;
                    this.a0.v = zoVar4 != null ? zoVar4.G : 1.0f;
                    this.f0.e(roVar2.p(), this.b0.o(), this.b0.n(), 10, this.a0, f);
                    this.f0.setEnabled(true);
                } else {
                    this.f0.setEnabled(false);
                }
            }
            ViewGroup viewGroup2 = this.h0;
            if (viewGroup2 != null) {
                viewGroup2.setSelected(true);
                w();
                v();
                y();
                u();
                x();
            }
        }
    }

    public ManualControls(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L = -1;
        this.M = -256;
        this.N = -32768;
        this.O = 1047210;
        this.Q = new ul(this, (byte) 2);
        this.S = new oi1();
        this.T = new n01((byte) 6);
        this.U = new qe2((byte) 14, false);
        this.V = new k01((byte) 7);
        this.W = new m01((byte) 6);
        this.a0 = new pi1();
        this.B0 = 7;
    }

    public ManualControls(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.L = -1;
        this.M = -256;
        this.N = -32768;
        this.O = 1047210;
        this.Q = new ul(this, (byte) 2);
        this.S = new oi1();
        this.T = new n01((byte) 6);
        this.U = new qe2((byte) 14, false);
        this.V = new k01((byte) 7);
        this.W = new m01((byte) 6);
        this.a0 = new pi1();
        this.B0 = 7;
    }
}
