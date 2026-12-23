package com.e2esoft.ivcam;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import p000.ed3;
import p000.rm1;
import p000.u5;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class ScanView extends View {
    public static final /* synthetic */ int W = 0;
    public final Paint A;
    public final Paint B;
    public int C;
    public int D;
    public int E;
    public int F;
    public float G;
    public float H;
    public float I;
    public final Rect J;
    public final Rect K;
    public final Rect L;
    public final Rect M;
    public final Rect N;
    public Bitmap O;
    public Bitmap P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public int T;
    public final TextPaint U;
    public String V;
    public u5 v;
    public boolean w;
    public boolean x;
    public boolean y;
    public final Paint z;

    public ScanView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.w = true;
        this.x = false;
        this.y = false;
        this.C = 320;
        this.D = 240;
        this.E = 48;
        this.F = 0;
        this.G = 0.0f;
        this.H = 0.0f;
        this.I = 0.0f;
        this.J = new Rect();
        this.K = new Rect();
        Rect rect = new Rect();
        this.L = rect;
        this.M = new Rect();
        Rect rect2 = new Rect();
        this.N = rect2;
        this.Q = false;
        this.R = false;
        this.S = false;
        this.T = 1;
        TextPaint textPaint = new TextPaint(1);
        this.U = textPaint;
        rect.top = 0;
        rect.left = 0;
        rect2.top = 0;
        rect2.left = 0;
        Paint paint = new Paint(1);
        this.B = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.B.setARGB(255, 92, 181, 217);
        Paint paint2 = new Paint(1);
        this.z = paint2;
        paint2.setStyle(style);
        this.z.setARGB(255, 255, 255, 255);
        Paint paint3 = new Paint(1);
        this.A = paint3;
        paint3.setStyle(style);
        this.A.setARGB(255, 0, 0, 0);
        textPaint.setTextSize(Math.round(TypedValue.applyDimension(2, 16.0f, getResources().getDisplayMetrics())));
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    public static Bitmap a(Resources resources, int i, int i2, int i3) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i4 = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeResource(resources, i, options);
        int i5 = options.outHeight;
        int i6 = options.outWidth;
        if (i5 > i3 || i6 > i2) {
            int i7 = i5 / 2;
            int i8 = i6 / 2;
            while (i7 / i4 >= i3 && i8 / i4 >= i2) {
                i4 <<= 1;
            }
        }
        options.inSampleSize = i4;
        options.inJustDecodeBounds = false;
        options.inScaled = false;
        return BitmapFactory.decodeResource(resources, i, options);
    }

    public final void b(int i, boolean z) {
        int i2;
        if (i > 0) {
            i2 = 2;
        } else {
            rm1 rm1Var = rm1.y0;
            i2 = rm1Var.M | rm1Var.L ? 1 : 3;
        }
        if (this.T != i2) {
            this.T = i2;
            this.Q = true;
            this.R = true;
        }
        if (this.S != z) {
            this.S = z;
            this.Q = true;
            this.R = true;
        }
        if (this.v == null) {
            this.v = new u5(this);
        }
        String strI = ed3.i();
        if (TextUtils.isEmpty(strI)) {
            this.V = "";
        } else {
            boolean z2 = this.S;
            TextPaint textPaint = this.U;
            if (z2) {
                textPaint.setColor(-1);
            } else {
                textPaint.setColor(-7829368);
            }
            this.V = strI;
        }
        this.v.removeMessages(1);
        this.y = false;
        this.v.obtainMessage(1).sendToTarget();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap bitmapA;
        Bitmap bitmapA2;
        boolean z = this.Q;
        Rect rect = this.K;
        Rect rect2 = this.L;
        Rect rect3 = this.J;
        if (z || this.O == null) {
            this.Q = false;
            try {
                Bitmap bitmap = this.O;
                if (bitmap != null) {
                    bitmap.recycle();
                    this.O = null;
                }
            } catch (Exception unused) {
            }
            boolean z2 = this.S;
            int i = this.T;
            if (z2) {
                if (i == 1) {
                    bitmapA = a(getResources(), 2131231051, rect3.width(), rect3.height());
                    this.O = bitmapA;
                } else if (i == 2) {
                    bitmapA = a(getResources(), 2131231050, rect.width(), rect.height());
                    this.O = bitmapA;
                } else {
                    bitmapA = a(getResources(), 2131231053, rect.width(), rect.height());
                    this.O = bitmapA;
                }
            } else if (i == 1) {
                bitmapA = a(getResources(), 2131231048, rect3.width(), rect3.height());
                this.O = bitmapA;
            } else if (i == 2) {
                bitmapA = a(getResources(), 2131231049, rect.width(), rect.height());
                this.O = bitmapA;
            } else {
                bitmapA = a(getResources(), 2131231052, rect.width(), rect.height());
                this.O = bitmapA;
            }
            if (bitmapA != null) {
                rect2.right = bitmapA.getWidth();
                rect2.bottom = this.O.getHeight();
            }
        }
        boolean z3 = this.R;
        Rect rect4 = this.M;
        Rect rect5 = this.N;
        if (z3 || this.P == null) {
            this.R = false;
            try {
                Bitmap bitmap2 = this.P;
                if (bitmap2 != null) {
                    bitmap2.recycle();
                    this.P = null;
                }
            } catch (Exception unused2) {
            }
            boolean z4 = this.S;
            int i2 = this.T;
            if (z4) {
                if (i2 != 2) {
                    bitmapA2 = a(getResources(), 2131230909, rect4.width(), rect4.height());
                    this.P = bitmapA2;
                } else {
                    bitmapA2 = a(getResources(), 2131230910, rect4.width(), rect4.height());
                    this.P = bitmapA2;
                }
            } else if (i2 != 2) {
                bitmapA2 = a(getResources(), 2131230908, rect4.width(), rect4.height());
                this.P = bitmapA2;
            } else {
                bitmapA2 = a(getResources(), 2131230911, rect4.width(), rect4.height());
                this.P = bitmapA2;
            }
            if (bitmapA2 != null) {
                rect5.right = bitmapA2.getWidth();
                rect5.bottom = this.P.getHeight();
            }
        }
        int i3 = this.F;
        float f = i3 * 0.0125f;
        int i4 = this.T;
        Paint paint = this.z;
        if (i4 == 1) {
            float f2 = this.G;
            int i5 = this.E;
            float f3 = i5;
            float f4 = i3 - i5;
            this.G = ((f2 - f3) % f4) + f3;
            this.H = ((this.H - f3) % f4) + f3;
            float f5 = ((this.I - f3) % f4) + f3;
            this.I = f5;
            Paint paint2 = this.B;
            if (f5 > f3) {
                paint2.setAlpha((int) ((1.0f - ((f5 - f3) / f4)) * 255.0f));
                canvas.drawCircle(this.C, this.D, this.I, paint2);
            }
            float f6 = this.H;
            int i6 = this.E;
            float f7 = i6;
            if (f6 > f7) {
                paint2.setAlpha((int) ((1.0f - ((f6 - f7) / (this.F - i6))) * 255.0f));
                canvas.drawCircle(this.C, this.D, this.H, paint2);
            }
            float f8 = this.G;
            int i7 = this.E;
            float f9 = i7;
            if (f8 > f9) {
                paint2.setAlpha((int) ((1.0f - ((f8 - f9) / (this.F - i7))) * 255.0f));
                canvas.drawCircle(this.C, this.D, this.G, paint2);
            }
            canvas.drawCircle(this.C, this.D, this.E, this.S ? this.A : paint);
        }
        Bitmap bitmap3 = this.O;
        if (bitmap3 != null) {
            if (this.T == 1) {
                canvas.drawBitmap(bitmap3, rect2, rect3, paint);
                if (!TextUtils.isEmpty(this.V)) {
                    canvas.drawText(this.V, (rect3.right + rect3.left) / 2, rect3.bottom + 2, this.U);
                }
            } else {
                canvas.drawBitmap(bitmap3, rect2, rect, paint);
            }
        }
        Bitmap bitmap4 = this.P;
        if (bitmap4 != null) {
            canvas.drawBitmap(bitmap4, rect5, rect4, paint);
        }
        this.G += f;
        this.H += f;
        this.I += f;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        boolean z = measuredHeight > measuredWidth;
        int i3 = (int) ((z ? measuredHeight : measuredWidth) * 0.2f);
        this.F = i3;
        int i4 = (int) (i3 * 0.2f);
        this.E = i4;
        float f = i4;
        this.G = f;
        float f2 = ((i3 - i4) / 3.0f) + f;
        this.H = f2;
        this.I = ((i3 - i4) / 3.0f) + f2;
        float f3 = (z ? measuredHeight : measuredWidth) / 640.0f;
        int iRound = Math.round(64.0f * f3);
        int iRound2 = Math.round(f3 * 96.0f);
        float f4 = iRound;
        int iRound3 = Math.round(2.0f * f4);
        float f5 = iRound3;
        int iRound4 = Math.round((598.0f * f5) / 570.0f);
        Rect rect = this.J;
        Rect rect2 = this.K;
        Rect rect3 = this.M;
        float f6 = measuredWidth;
        if (z) {
            float f7 = f6 * 0.5f;
            float f8 = f4 * 0.5f;
            rect.left = Math.round(f7 - f8);
            float f9 = measuredHeight;
            float f10 = 0.3f * f9;
            rect.top = Math.round(f10 - f8);
            float f11 = iRound2 * 0.5f;
            rect2.left = Math.round(f7 - f11);
            rect2.top = Math.round(f10 - f11);
            rect3.left = Math.round(f7 - (f5 * 0.5f));
            float f12 = iRound4;
            rect3.top = Math.round((f9 * 0.7f) - (0.5f * f12));
            int iMin = Math.min(64, Math.round(f12 / 8.0f));
            if (iMin / 2 != 0) {
                iMin++;
            }
            rect3.top -= iMin;
            this.C = (int) f7;
            this.D = (int) f10;
        } else {
            float f13 = 0.3f * f6;
            float f14 = f4 * 0.5f;
            rect.left = Math.round(f13 - f14);
            float f15 = measuredHeight * 0.5f;
            rect.top = Math.round(f15 - f14);
            float f16 = iRound2 * 0.5f;
            rect2.left = Math.round(f13 - f16);
            rect2.top = Math.round(f15 - f16);
            rect3.left = Math.round((f6 * 0.7f) - (f5 * 0.5f));
            rect3.top = Math.round(f15 - (iRound4 * 0.5f));
            this.C = (int) f13;
            this.D = (int) f15;
        }
        rect.right = rect.left + iRound;
        rect.bottom = rect.top + iRound;
        rect2.right = rect2.left + iRound2;
        rect2.bottom = rect2.top + iRound2;
        rect3.right = rect3.left + iRound3;
        rect3.bottom = rect3.top + iRound4;
    }

    public void setRenderReady(boolean z) {
        this.x = z;
    }

    public void setScanResume(boolean z) {
        this.w = z;
    }

    public void setStatus(int i) {
        int i2;
        if (i > 0) {
            i2 = 2;
        } else {
            rm1 rm1Var = rm1.y0;
            i2 = rm1Var.M | rm1Var.L ? 1 : 3;
        }
        if (this.T == i2 || !this.w) {
            return;
        }
        u5 u5Var = this.v;
        if (u5Var != null) {
            u5Var.removeMessages(1);
        }
        this.T = i2;
        this.Q = true;
        this.R = true;
        u5 u5Var2 = this.v;
        if (u5Var2 != null) {
            u5Var2.obtainMessage(1).sendToTarget();
        }
    }
}
