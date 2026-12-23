package com.e2esoft.ivcam;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Parcelable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.SeekBar;
import android.widget.TextView;
import p000.bb1;
import p000.lp2;
import p000.mp2;
import p000.of0;
import p000.oi1;
import p000.qg6;
import p000.ro;
import p000.s10;
import p000.zo;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class Slider extends View {
    public String A;
    public bb1 B;
    public lp2 C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;
    public final int I;
    public final int J;
    public final int K;
    public int L;
    public boolean M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public short R;
    public float S;
    public float T;
    public final float[] U;
    public float[] V;
    public float[] W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public float e0;
    public int f0;
    public int g0;
    public int h0;
    public boolean i0;
    public boolean j0;
    public boolean k0;
    public final Paint v;
    public final Paint w;
    public final Paint x;
    public final TextPaint y;
    public String z;

    public Slider(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.v = paint;
        Paint paint2 = new Paint();
        this.w = paint2;
        Paint paint3 = new Paint();
        this.x = paint3;
        TextPaint textPaint = new TextPaint(1);
        this.y = textPaint;
        this.M = false;
        this.O = 0.0f;
        this.P = 100.0f;
        this.Q = 0.0f;
        this.R = (short) 0;
        this.S = 0.0f;
        this.T = 1.0f;
        this.U = new float[8];
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = 0;
        this.e0 = 0.0f;
        this.i0 = false;
        this.j0 = false;
        this.k0 = false;
        Context context2 = getContext();
        Resources resources = context2.getResources();
        this.E = (int) TypedValue.applyDimension(1, 52.0f, resources.getDisplayMetrics());
        this.F = (int) TypedValue.applyDimension(1, 16.0f, resources.getDisplayMetrics());
        this.H = (int) TypedValue.applyDimension(1, 34.0f, resources.getDisplayMetrics());
        this.I = (int) TypedValue.applyDimension(1, 10.0f, resources.getDisplayMetrics());
        this.J = (int) TypedValue.applyDimension(1, 5.0f, resources.getDisplayMetrics());
        this.G = (int) TypedValue.applyDimension(2, 14.0f, resources.getDisplayMetrics());
        this.K = (int) TypedValue.applyDimension(2, 7.0f, resources.getDisplayMetrics());
        int iApplyDimension = (int) TypedValue.applyDimension(1, 2.0f, resources.getDisplayMetrics());
        int iApplyDimension2 = (int) TypedValue.applyDimension(1, 3.0f, resources.getDisplayMetrics());
        int iMin = Math.min(4, iApplyDimension);
        int iMin2 = Math.min(6, iApplyDimension2);
        Paint.Style style = Paint.Style.FILL_AND_STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        paint.setStrokeWidth(iMin);
        paint.setColor(-2236963);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        float f = iMin2;
        paint2.setStrokeWidth(f);
        paint2.setColor(-3355444);
        paint3.setStyle(style);
        paint3.setStrokeCap(cap);
        paint3.setStrokeWidth(f);
        paint3.setColor(-256);
        textPaint.setColor(-3355444);
        textPaint.setTextSize(TypedValue.applyDimension(2, 12.0f, resources.getDisplayMetrics()));
        textPaint.setTextAlign(Paint.Align.CENTER);
        setFocusable(true);
        setClickable(true);
        this.D = ViewConfiguration.get(context2).getScaledTouchSlop();
    }

    private void setValuesInternal(float f) {
        this.S = f;
        this.j0 = true;
        postInvalidate();
    }

    /* JADX WARN: Code duplicated, block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0053  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:29:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:53:0x0103  */
    /* JADX WARN: Code duplicated, block: B:54:0x0112  */
    /* JADX WARN: Code duplicated, block: B:56:0x0116  */
    /* JADX WARN: Code duplicated, block: B:57:0x0122  */
    /* JADX WARN: Code duplicated, block: B:59:0x012a  */
    /* JADX WARN: Code duplicated, block: B:60:0x014d  */
    /* JADX WARN: Code duplicated, block: B:62:0x015d  */
    /* JADX WARN: Code duplicated, block: B:63:0x0161  */
    /* JADX WARN: Code duplicated, block: B:66:0x0173 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:67:0x0175  */
    public final void a() {
        float[] fArr;
        int i;
        char c;
        boolean z = false;
        int i2;
        float fRound;
        float f;
        int iRound;
        int iRound2;
        int i3;
        float[] fArr2;
        char c2;
        float[] fArr3;
        float f2;
        float f3;
        int i4;
        int i5;
        int i6;
        float fRound2;
        char c3;
        int i7;
        float[] fArr4;
        int i8;
        int i9;
        float f4 = this.T;
        if (f4 > 0.0f) {
            char c4 = 0;
            this.j0 = false;
            if (this.k0) {
                this.k0 = false;
                this.d0 = 0;
                this.b0 = 0;
                this.a0 = 0;
                this.c0 = 0;
                short s = this.R;
                int i10 = this.H;
                int i11 = this.K;
                int i12 = this.J;
                float[] fArr5 = this.U;
                int i13 = this.I;
                int i14 = 10;
                float f5 = 0.0f;
                char c5 = 2;
                if (s > 0) {
                    if (s >= 1) {
                        this.d0 = 10;
                        float f6 = this.Q;
                        if (f6 > 0.0f) {
                            c = 1;
                            if (f6 > this.O && f6 < this.P) {
                                z = true;
                            }
                            if (!z) {
                                f6 = this.O;
                            }
                            int i15 = (int) (this.P - f6);
                            i2 = i15 / s;
                            int i16 = i15 - (s * i2);
                            fRound = i11;
                            if (i2 <= 10 && isEnabled()) {
                                fRound = Math.round(fRound * 1.5f);
                            }
                            f = this.d0 * fRound;
                            float fRound3 = Math.round((i16 * f) / this.R);
                            if (z) {
                                float fRound4 = Math.round(((this.Q - this.O) * f) / this.R);
                                iRound = Math.round(fRound4 / fRound);
                                f5 = fRound4;
                            } else {
                                iRound = 0;
                            }
                            int iRound3 = Math.round((f * i2) + fRound3 + f5);
                            this.h0 = iRound3;
                            this.g0 = -iRound3;
                            iRound2 = Math.round(fRound3 / fRound) + (this.d0 * i2) + iRound;
                            i3 = iRound2 + 1;
                            if (i3 <= 4096) {
                                fArr2 = this.V;
                                if (fArr2 != null) {
                                    c2 = 4;
                                    if (fArr2.length < (i3 << 2)) {
                                    }
                                    fArr3 = this.W;
                                    if (fArr3 != null || fArr3.length < ((i2 + 1) << 2)) {
                                        this.W = new float[(i2 + 1) << 2];
                                    }
                                    f2 = i10;
                                    f3 = this.L;
                                    i4 = (i13 + i12) / 2;
                                    if (d() || iRound <= 0) {
                                        i5 = iRound2;
                                    } else {
                                        i5 = (i3 - iRound) - 1;
                                        iRound = 0;
                                    }
                                    i6 = 0;
                                    while (i6 < i3) {
                                        fRound2 = Math.round((i6 * fRound) + f3);
                                        if (i6 == iRound) {
                                            fArr5[c4] = fRound2;
                                            c3 = c5;
                                            fArr5[c] = f2 - i13;
                                            fArr5[c3] = fRound2;
                                            fArr5[3] = f2;
                                        } else {
                                            c3 = c5;
                                            if (i6 == i5) {
                                                fArr5[c2] = fRound2;
                                                fArr5[5] = f2 - i13;
                                                fArr5[6] = fRound2;
                                                fArr5[7] = f2;
                                            } else {
                                                i7 = i6 - iRound;
                                                if (i7 % this.d0 == 0) {
                                                    int i17 = this.a0;
                                                    int i18 = i17 << 2;
                                                    float[] fArr6 = this.W;
                                                    fArr6[i18] = fRound2;
                                                    fArr6[i18 + 1] = f2 - i13;
                                                    fArr6[i18 + 2] = fRound2;
                                                    fArr6[i18 + 3] = f2;
                                                    this.b0 = 0;
                                                    this.a0 = i17 + 1;
                                                } else {
                                                    int i19 = this.c0;
                                                    int i20 = i19 << 2;
                                                    fArr4 = this.V;
                                                    fArr4[i20] = fRound2;
                                                    i8 = i20 + 1;
                                                    if (i7 % 5 == 0) {
                                                        i9 = i4;
                                                    } else {
                                                        i9 = i12;
                                                    }
                                                    fArr4[i8] = f2 - i9;
                                                    fArr4[i20 + 2] = fRound2;
                                                    fArr4[i20 + 3] = f2;
                                                    if (i6 != 0 || i6 == iRound2) {
                                                        fArr4[i8] = f2 - i13;
                                                    }
                                                    this.b0++;
                                                    this.c0 = i19 + 1;
                                                }
                                            }
                                        }
                                        i6++;
                                        c5 = c3;
                                        c4 = 0;
                                    }
                                    f();
                                    return;
                                }
                                c2 = 4;
                                this.V = new float[i3 << 2];
                                fArr3 = this.W;
                                if (fArr3 != null) {
                                    this.W = new float[(i2 + 1) << 2];
                                } else {
                                    this.W = new float[(i2 + 1) << 2];
                                }
                                f2 = i10;
                                f3 = this.L;
                                i4 = (i13 + i12) / 2;
                                if (d()) {
                                    i5 = iRound2;
                                } else {
                                    i5 = iRound2;
                                }
                                i6 = 0;
                                while (i6 < i3) {
                                    fRound2 = Math.round((i6 * fRound) + f3);
                                    if (i6 == iRound) {
                                        fArr5[c4] = fRound2;
                                        c3 = c5;
                                        fArr5[c] = f2 - i13;
                                        fArr5[c3] = fRound2;
                                        fArr5[3] = f2;
                                    } else {
                                        c3 = c5;
                                        if (i6 == i5) {
                                            fArr5[c2] = fRound2;
                                            fArr5[5] = f2 - i13;
                                            fArr5[6] = fRound2;
                                            fArr5[7] = f2;
                                        } else {
                                            i7 = i6 - iRound;
                                            if (i7 % this.d0 == 0) {
                                                int i110 = this.a0;
                                                int i111 = i110 << 2;
                                                float[] fArr7 = this.W;
                                                fArr7[i111] = fRound2;
                                                fArr7[i111 + 1] = f2 - i13;
                                                fArr7[i111 + 2] = fRound2;
                                                fArr7[i111 + 3] = f2;
                                                this.b0 = 0;
                                                this.a0 = i110 + 1;
                                            } else {
                                                int i112 = this.c0;
                                                int i21 = i112 << 2;
                                                fArr4 = this.V;
                                                fArr4[i21] = fRound2;
                                                i8 = i21 + 1;
                                                if (i7 % 5 == 0) {
                                                    i9 = i4;
                                                } else {
                                                    i9 = i12;
                                                }
                                                fArr4[i8] = f2 - i9;
                                                fArr4[i21 + 2] = fRound2;
                                                fArr4[i21 + 3] = f2;
                                                if (i6 != 0) {
                                                    fArr4[i8] = f2 - i13;
                                                } else {
                                                    fArr4[i8] = f2 - i13;
                                                }
                                                this.b0++;
                                                this.c0 = i112 + 1;
                                            }
                                        }
                                    }
                                    i6++;
                                    c5 = c3;
                                    c4 = 0;
                                }
                                f();
                                return;
                            }
                            return;
                        }
                        c = 1;
                        z = false;
                        if (!z) {
                            f6 = this.O;
                        }
                        int i113 = (int) (this.P - f6);
                        i2 = i113 / s;
                        int i114 = i113 - (s * i2);
                        fRound = i11;
                        if (i2 <= 10) {
                            fRound = Math.round(fRound * 1.5f);
                        }
                        f = this.d0 * fRound;
                        float fRound5 = Math.round((i114 * f) / this.R);
                        if (z) {
                            float fRound6 = Math.round(((this.Q - this.O) * f) / this.R);
                            iRound = Math.round(fRound6 / fRound);
                            f5 = fRound6;
                        } else {
                            iRound = 0;
                        }
                        int iRound4 = Math.round((f * i2) + fRound5 + f5);
                        this.h0 = iRound4;
                        this.g0 = -iRound4;
                        iRound2 = Math.round(fRound5 / fRound) + (this.d0 * i2) + iRound;
                        i3 = iRound2 + 1;
                        if (i3 <= 4096) {
                            fArr2 = this.V;
                            if (fArr2 != null) {
                                c2 = 4;
                                if (fArr2.length < (i3 << 2)) {
                                }
                                fArr3 = this.W;
                                if (fArr3 != null) {
                                    this.W = new float[(i2 + 1) << 2];
                                } else {
                                    this.W = new float[(i2 + 1) << 2];
                                }
                                f2 = i10;
                                f3 = this.L;
                                i4 = (i13 + i12) / 2;
                                if (d()) {
                                    i5 = iRound2;
                                } else {
                                    i5 = iRound2;
                                }
                                i6 = 0;
                                while (i6 < i3) {
                                    fRound2 = Math.round((i6 * fRound) + f3);
                                    if (i6 == iRound) {
                                        fArr5[c4] = fRound2;
                                        c3 = c5;
                                        fArr5[c] = f2 - i13;
                                        fArr5[c3] = fRound2;
                                        fArr5[3] = f2;
                                    } else {
                                        c3 = c5;
                                        if (i6 == i5) {
                                            fArr5[c2] = fRound2;
                                            fArr5[5] = f2 - i13;
                                            fArr5[6] = fRound2;
                                            fArr5[7] = f2;
                                        } else {
                                            i7 = i6 - iRound;
                                            if (i7 % this.d0 == 0) {
                                                int i115 = this.a0;
                                                int i116 = i115 << 2;
                                                float[] fArr8 = this.W;
                                                fArr8[i116] = fRound2;
                                                fArr8[i116 + 1] = f2 - i13;
                                                fArr8[i116 + 2] = fRound2;
                                                fArr8[i116 + 3] = f2;
                                                this.b0 = 0;
                                                this.a0 = i115 + 1;
                                            } else {
                                                int i117 = this.c0;
                                                int i22 = i117 << 2;
                                                fArr4 = this.V;
                                                fArr4[i22] = fRound2;
                                                i8 = i22 + 1;
                                                if (i7 % 5 == 0) {
                                                    i9 = i4;
                                                } else {
                                                    i9 = i12;
                                                }
                                                fArr4[i8] = f2 - i9;
                                                fArr4[i22 + 2] = fRound2;
                                                fArr4[i22 + 3] = f2;
                                                if (i6 != 0) {
                                                    fArr4[i8] = f2 - i13;
                                                } else {
                                                    fArr4[i8] = f2 - i13;
                                                }
                                                this.b0++;
                                                this.c0 = i117 + 1;
                                            }
                                        }
                                    }
                                    i6++;
                                    c5 = c3;
                                    c4 = 0;
                                }
                                f();
                                return;
                            }
                            c2 = 4;
                            this.V = new float[i3 << 2];
                            fArr3 = this.W;
                            if (fArr3 != null) {
                                this.W = new float[(i2 + 1) << 2];
                            } else {
                                this.W = new float[(i2 + 1) << 2];
                            }
                            f2 = i10;
                            f3 = this.L;
                            i4 = (i13 + i12) / 2;
                            if (d()) {
                                i5 = iRound2;
                            } else {
                                i5 = iRound2;
                            }
                            i6 = 0;
                            while (i6 < i3) {
                                fRound2 = Math.round((i6 * fRound) + f3);
                                if (i6 == iRound) {
                                    fArr5[c4] = fRound2;
                                    c3 = c5;
                                    fArr5[c] = f2 - i13;
                                    fArr5[c3] = fRound2;
                                    fArr5[3] = f2;
                                } else {
                                    c3 = c5;
                                    if (i6 == i5) {
                                        fArr5[c2] = fRound2;
                                        fArr5[5] = f2 - i13;
                                        fArr5[6] = fRound2;
                                        fArr5[7] = f2;
                                    } else {
                                        i7 = i6 - iRound;
                                        if (i7 % this.d0 == 0) {
                                            int i118 = this.a0;
                                            int i119 = i118 << 2;
                                            float[] fArr9 = this.W;
                                            fArr9[i119] = fRound2;
                                            fArr9[i119 + 1] = f2 - i13;
                                            fArr9[i119 + 2] = fRound2;
                                            fArr9[i119 + 3] = f2;
                                            this.b0 = 0;
                                            this.a0 = i118 + 1;
                                        } else {
                                            int i1110 = this.c0;
                                            int i23 = i1110 << 2;
                                            fArr4 = this.V;
                                            fArr4[i23] = fRound2;
                                            i8 = i23 + 1;
                                            if (i7 % 5 == 0) {
                                                i9 = i4;
                                            } else {
                                                i9 = i12;
                                            }
                                            fArr4[i8] = f2 - i9;
                                            fArr4[i23 + 2] = fRound2;
                                            fArr4[i23 + 3] = f2;
                                            if (i6 != 0) {
                                                fArr4[i8] = f2 - i13;
                                            } else {
                                                fArr4[i8] = f2 - i13;
                                            }
                                            this.b0++;
                                            this.c0 = i1110 + 1;
                                        }
                                    }
                                }
                                i6++;
                                c5 = c3;
                                c4 = 0;
                            }
                            f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                int i24 = (int) (((this.P - this.O) / f4) + 1.0f);
                if (i24 < 2) {
                    return;
                }
                int i25 = this.f0;
                int i26 = i24 - 1;
                if (i25 / i26 < i11) {
                    i25 <<= 1;
                    this.h0 = i25;
                } else {
                    this.h0 = i25;
                }
                this.g0 = -i25;
                if (i24 < 2) {
                    return;
                }
                if (i25 / i26 < i11) {
                    int i27 = i25 / i11;
                    if (i27 > 10 && (i = i27 % 10) != 0) {
                        i27 -= i;
                    }
                    i24 = i27 + 1;
                }
                int i28 = i24 - 1;
                float f7 = i25 / i28;
                float[] fArr10 = this.V;
                if (fArr10 == null || fArr10.length != (i24 << 2)) {
                    this.V = new float[i24 << 2];
                }
                if (i28 > 10) {
                    if (i28 >= 30 || i28 % 10 == 0) {
                        this.d0 = 10;
                    } else if (i28 % 5 == 0) {
                        this.d0 = 5;
                        i14 = 5;
                    } else {
                        i14 = i28 / 2;
                        this.d0 = i14;
                    }
                    int i29 = (i28 / i14) << 2;
                    if (i29 > 0 && ((fArr = this.W) == null || fArr.length != i29)) {
                        this.W = new float[i29];
                    }
                }
                float f8 = i10;
                float f9 = this.L;
                for (int i30 = 0; i30 < i24; i30++) {
                    float fRound7 = Math.round((i30 * f7) + f9);
                    if (i30 == 0) {
                        fArr5[0] = fRound7;
                        fArr5[1] = f8 - i13;
                        fArr5[2] = fRound7;
                        fArr5[3] = f8;
                    } else if (i30 == i28) {
                        fArr5[4] = fRound7;
                        fArr5[5] = f8 - i13;
                        fArr5[6] = fRound7;
                        fArr5[7] = f8;
                    } else {
                        int i31 = this.d0;
                        if (i31 == 0 || i30 % i31 != 0) {
                            int i32 = this.c0;
                            int i33 = i32 << 2;
                            float[] fArr11 = this.V;
                            fArr11[i33] = fRound7;
                            fArr11[i33 + 1] = f8 - i12;
                            fArr11[i33 + 2] = fRound7;
                            fArr11[i33 + 3] = f8;
                            this.b0++;
                            this.c0 = i32 + 1;
                        } else {
                            int i34 = this.a0;
                            int i35 = i34 << 2;
                            float[] fArr12 = this.W;
                            fArr12[i35] = fRound7;
                            fArr12[i35 + 1] = f8 - i13;
                            fArr12[i35 + 2] = fRound7;
                            fArr12[i35 + 3] = f8;
                            this.b0 = 0;
                            this.a0 = i34 + 1;
                        }
                    }
                }
            }
            f();
        }
    }

    public final String b(float f) {
        bb1 bb1Var = this.B;
        if (bb1Var != null) {
            return bb1Var.n(f);
        }
        Locale locale = Locale.US;
        return String.valueOf((int) Math.ceil(f));
    }

    public final boolean c() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    public final boolean d() {
        return getLayoutDirection() == 1;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void e(float f, float f2, float f3, int i, bb1 bb1Var, float f4) {
        this.B = bb1Var;
        this.O = f;
        this.P = f2;
        if (f4 <= f) {
            f4 = 0.0f;
        }
        this.Q = f4;
        this.S = Math.max(f, Math.min(f3, f2));
        this.R = (short) i;
        float f5 = this.Q;
        if (f5 > 0.0f) {
            f = f5;
        }
        this.z = b(f);
        this.A = b(f2);
        this.j0 = true;
        this.k0 = true;
        this.e0 = 0.0f;
        postInvalidate();
    }

    public final void f() {
        float f = this.P;
        float f2 = this.O;
        int i = (int) ((f - f2) / this.T);
        float f3 = (this.S - f2) / (f - f2);
        if (d()) {
            f3 = 1.0f - f3;
        }
        float f4 = i;
        this.e0 = -Math.round((Math.round(f3 * f4) / f4) * this.h0);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        if (this.j0) {
            a();
        }
        super.onDraw(canvas);
        if (this.c0 > 0) {
            float f3 = this.T;
            if (f3 > 0.0f) {
                float f4 = this.P - this.O;
                int i = (int) (f4 / f3);
                float width = getWidth();
                float f5 = this.e0;
                float f6 = width - f5;
                float f7 = -f5;
                canvas.save();
                canvas.translate((int) this.e0, 0.0f);
                float[] fArr = this.U;
                Paint paint = this.w;
                canvas.drawLines(fArr, 0, 8, paint);
                boolean zIsEnabled = isEnabled();
                TextPaint textPaint = this.y;
                int i2 = this.G;
                if (zIsEnabled && !TextUtils.isEmpty(this.z)) {
                    canvas.drawText(this.z, fArr[!d() ? (char) 0 : (char) 4], i2, textPaint);
                }
                if (isEnabled() && !TextUtils.isEmpty(this.A)) {
                    canvas.drawText(this.A, fArr[d() ? (char) 0 : (char) 4], i2, textPaint);
                }
                int i3 = this.a0;
                if (i3 > 0) {
                    canvas.drawLines(this.W, 0, i3 << 2, paint);
                    int i4 = 0;
                    int i5 = 0;
                    while (true) {
                        int i6 = this.a0;
                        if (i4 >= i6) {
                            break;
                        }
                        if (i5 < (i6 << 2)) {
                            if (i4 == i6 - 1) {
                                int i7 = this.b0;
                                int i8 = this.d0;
                                if (i7 >= i8 / 2 || i8 < 10) {
                                    f = this.W[i5];
                                    if (f >= f7 && f <= f6) {
                                        f2 = (f - this.L) / this.h0;
                                        if (d()) {
                                            f2 = 1.0f - f2;
                                        }
                                        float f8 = i;
                                        canvas.drawText(b(((Math.round(f2 * f8) / f8) * f4) + this.O), f, i2, textPaint);
                                    }
                                }
                            } else {
                                f = this.W[i5];
                                if (f >= f7) {
                                    f2 = (f - this.L) / this.h0;
                                    if (d()) {
                                        f2 = 1.0f - f2;
                                    }
                                    float f9 = i;
                                    canvas.drawText(b(((Math.round(f2 * f9) / f9) * f4) + this.O), f, i2, textPaint);
                                }
                            }
                            i5 += 4;
                        }
                        i4++;
                    }
                }
                int i9 = this.c0;
                if (i9 > 0) {
                    canvas.drawLines(this.V, 0, i9 << 2, this.v);
                }
                canvas.restore();
            }
        }
        if (isEnabled()) {
            float f10 = this.L;
            int i10 = this.I;
            int i11 = this.H;
            canvas.drawLine(f10, i11 - i10, f10, i11, this.x);
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        Float fValueOf;
        long j;
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        boolean zIsLongPress = this.i0 | keyEvent.isLongPress();
        this.i0 = zIsLongPress;
        float fRound = this.T;
        if (zIsLongPress) {
            if (fRound == 0.0f) {
                fRound = 1.0f;
            }
            float f = (this.P - this.O) / fRound;
            if (f > 20.0f) {
                fRound *= Math.round(f / 20.0f);
            }
        } else if (fRound == 0.0f) {
            fRound = 1.0f;
        }
        if (i == 21) {
            if (!d()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i == 22) {
            if (d()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i != 69) {
            fValueOf = (i == 70 || i == 81) ? Float.valueOf(fRound) : null;
        } else {
            fValueOf = Float.valueOf(-fRound);
        }
        if (fValueOf == null) {
            return super.onKeyDown(i, keyEvent);
        }
        float fFloatValue = fValueOf.floatValue() + this.S;
        if (Math.abs(fFloatValue - this.S) >= 1.0E-4d) {
            float fC = qg6.c(fFloatValue, this.O, this.P);
            this.S = fC;
            lp2 lp2Var = this.C;
            if (lp2Var != null) {
                ManualControls manualControls = (ManualControls) lp2Var;
                if (manualControls.b0 != null) {
                    int iX = s10.x(manualControls.B0);
                    if (iX == 0) {
                        oi1 oi1Var = manualControls.S;
                        if (manualControls.b0.r()) {
                            ro roVar = manualControls.b0;
                            int i2 = (int) fC;
                            int i3 = i2 / 100;
                            int i4 = i2 - (i3 * 100);
                            int i5 = i3 + oi1Var.w;
                            if (i5 >= 9 || i5 < 0) {
                                j = 0;
                            } else {
                                long[] jArr = oi1.x;
                                if (i4 <= 0) {
                                    j = jArr[i5];
                                } else {
                                    long j2 = jArr[i5];
                                    if (i5 < 8) {
                                        j = ((long) (((jArr[i5 + 1] - j2) * ((long) i4)) / 100.0f)) + j2;
                                    } else {
                                        j = j2;
                                    }
                                }
                            }
                            zo zoVar = roVar.l;
                            if (zoVar != null) {
                                zoVar.h(j, 1);
                            }
                            TextView textView = manualControls.o0;
                            Locale locale = Locale.US;
                            textView.setText(oi1Var.n(fC) + "S");
                        }
                    } else if (iX == 1) {
                        int i6 = (int) fC;
                        zo zoVar2 = manualControls.b0.l;
                        if (zoVar2 != null) {
                            zoVar2.m(i6, 1);
                        }
                        manualControls.q0.setText(manualControls.U.n(fC));
                    } else if (iX == 2) {
                        int i7 = (int) fC;
                        zo zoVar3 = manualControls.b0.l;
                        if (zoVar3 != null) {
                            zoVar3.i(i7, 1);
                        }
                        manualControls.p0.setText(manualControls.T.n(fC));
                    } else if (iX == 3) {
                        int i8 = (int) fC;
                        zo zoVar4 = manualControls.b0.l;
                        if (zoVar4 != null) {
                            zoVar4.o(i8, 1);
                        }
                        manualControls.r0.setText(manualControls.V.n(fC));
                    } else if (iX == 4) {
                        int i9 = (int) fC;
                        zo zoVar5 = manualControls.b0.l;
                        if (zoVar5 != null) {
                            zoVar5.l(i9, 1);
                        }
                        manualControls.t0.setText(manualControls.W.n(fC));
                    } else if (iX == 5) {
                        int i10 = (int) fC;
                        zo zoVar6 = manualControls.b0.l;
                        if (zoVar6 != null) {
                            zoVar6.p(i10, 1);
                        }
                        manualControls.s0.setText(manualControls.a0.a(fC));
                    }
                }
            }
            f();
            postInvalidate();
        }
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.i0 = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(this.E, 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        mp2 mp2Var = (mp2) parcelable;
        super.onRestoreInstanceState(mp2Var.getSuperState());
        this.O = mp2Var.v;
        this.P = mp2Var.w;
        setValuesInternal(mp2Var.x);
        this.T = mp2Var.y;
        if (mp2Var.z) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        mp2 mp2Var = new mp2(super.onSaveInstanceState());
        mp2Var.v = this.O;
        mp2Var.w = this.P;
        mp2Var.x = this.S;
        mp2Var.y = this.T;
        mp2Var.z = hasFocus();
        return mp2Var;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        int iMax = Math.max(i - (this.F << 1), 0);
        this.f0 = iMax;
        this.h0 = iMax;
        this.g0 = -iMax;
        this.L = i / 2;
        this.j0 = true;
        this.k0 = true;
        a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        long j;
        if (isEnabled()) {
            float x = motionEvent.getX();
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                float f = 0.0f;
                if (actionMasked == 1) {
                    this.M = false;
                    float f2 = this.e0;
                    float f3 = this.g0;
                    if (f2 < f3) {
                        this.e0 = f3;
                    } else if (f2 > 0.0f) {
                        this.e0 = 0.0f;
                    }
                    invalidate();
                } else if (actionMasked == 2) {
                    if (!this.M) {
                        if (!c() || Math.abs(x - this.N) >= this.D) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    this.M = true;
                    float f4 = x - this.N;
                    this.e0 = f4;
                    float f5 = this.g0;
                    if (f4 < f5) {
                        this.e0 = f5;
                        f = f5;
                    } else if (f4 > 0.0f) {
                        this.e0 = 0.0f;
                    } else {
                        f = f4;
                    }
                    float f6 = (int) ((this.P - this.O) / this.T);
                    float fRound = Math.round((f / this.h0) * f6) / f6;
                    this.e0 = Math.round(this.h0 * fRound);
                    float f7 = -fRound;
                    if (d()) {
                        f7 = 1.0f - f7;
                    }
                    float f8 = this.P;
                    float f9 = this.O;
                    float fC = of0.c(f8, f9, f7, f9);
                    if (Math.abs(fC - this.S) >= 1.0E-4d) {
                        float fC2 = qg6.c(fC, this.O, this.P);
                        this.S = fC2;
                        lp2 lp2Var = this.C;
                        if (lp2Var != null) {
                            ManualControls manualControls = (ManualControls) lp2Var;
                            if (manualControls.b0 != null) {
                                int iX = s10.x(manualControls.B0);
                                if (iX == 0) {
                                    oi1 oi1Var = manualControls.S;
                                    if (manualControls.b0.r()) {
                                        ro roVar = manualControls.b0;
                                        int i = (int) fC2;
                                        int i2 = i / 100;
                                        int i3 = i - (i2 * 100);
                                        int i4 = i2 + oi1Var.w;
                                        if (i4 >= 9 || i4 < 0) {
                                            j = 0;
                                        } else {
                                            long[] jArr = oi1.x;
                                            if (i3 <= 0) {
                                                j = jArr[i4];
                                            } else {
                                                long j2 = jArr[i4];
                                                if (i4 < 8) {
                                                    j = ((long) (((jArr[i4 + 1] - j2) * ((long) i3)) / 100.0f)) + j2;
                                                } else {
                                                    j = j2;
                                                }
                                            }
                                        }
                                        zo zoVar = roVar.l;
                                        if (zoVar != null) {
                                            zoVar.h(j, 1);
                                        }
                                        TextView textView = manualControls.o0;
                                        Locale locale = Locale.US;
                                        textView.setText(oi1Var.n(fC2) + "S");
                                    }
                                } else if (iX == 1) {
                                    int i5 = (int) fC2;
                                    zo zoVar2 = manualControls.b0.l;
                                    if (zoVar2 != null) {
                                        zoVar2.m(i5, 1);
                                    }
                                    manualControls.q0.setText(manualControls.U.n(fC2));
                                } else if (iX == 2) {
                                    int i6 = (int) fC2;
                                    zo zoVar3 = manualControls.b0.l;
                                    if (zoVar3 != null) {
                                        zoVar3.i(i6, 1);
                                    }
                                    manualControls.p0.setText(manualControls.T.n(fC2));
                                } else if (iX == 3) {
                                    int i7 = (int) fC2;
                                    zo zoVar4 = manualControls.b0.l;
                                    if (zoVar4 != null) {
                                        zoVar4.o(i7, 1);
                                    }
                                    manualControls.r0.setText(manualControls.V.n(fC2));
                                } else if (iX == 4) {
                                    int i8 = (int) fC2;
                                    zo zoVar5 = manualControls.b0.l;
                                    if (zoVar5 != null) {
                                        zoVar5.l(i8, 1);
                                    }
                                    manualControls.t0.setText(manualControls.W.n(fC2));
                                } else if (iX == 5) {
                                    int i9 = (int) fC2;
                                    zo zoVar6 = manualControls.b0.l;
                                    if (zoVar6 != null) {
                                        zoVar6.p(i9, 1);
                                    }
                                    manualControls.s0.setText(manualControls.a0.a(fC2));
                                }
                            }
                        }
                    }
                    invalidate();
                }
            } else if (!c()) {
                this.N = x - this.e0;
                getParent().requestDisallowInterceptTouchEvent(true);
                requestFocus();
                this.M = true;
            }
            setPressed(this.M);
            return true;
        }
        return false;
    }

    public void setChangeListener(lp2 lp2Var) {
        this.C = lp2Var;
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        int i;
        super.setEnabled(z);
        if (z) {
            i = -2236963;
        } else {
            this.B = null;
            this.O = 0.0f;
            this.P = 100.0f;
            this.S = 50.0f;
            this.R = (short) 10;
            this.Q = 0.0f;
            this.j0 = true;
            this.k0 = true;
            this.e0 = 0.0f;
            i = -2135904080;
        }
        this.v.setColor(i);
        int i2 = z ? -3355444 : -2135904080;
        this.w.setColor(i2);
        this.y.setColor(i2);
        setLayerType(z ? 0 : 2, null);
    }

    public void setValue(float f) {
        if (!isEnabled() || Math.abs(f - this.S) < 1.0E-4d) {
            return;
        }
        setValuesInternal(Math.max(this.O, Math.min(f, this.P)));
    }

    public Slider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 2130969777);
    }

    public Slider(Context context) {
        this(context, null);
    }
}
