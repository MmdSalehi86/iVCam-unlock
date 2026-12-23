package com.android.grafika;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import p000.t52;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class AspectFrameLayout extends FrameLayout {
    public double v;

    public AspectFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.v = -1.0d;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0055  */
    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        if (this.v > 0.0d) {
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            int paddingRight = getPaddingRight() + getPaddingLeft();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int i3 = size - paddingRight;
            int i4 = size2 - paddingBottom;
            double d = i3;
            double d2 = i4;
            double d3 = (this.v / (d / d2)) - 1.0d;
            if (Math.abs(d3) >= 0.01d) {
                double d4 = this.v;
                if (d3 > 0.0d) {
                    i4 = (int) (d / d4);
                } else {
                    i3 = (int) (d2 * d4);
                }
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3 + paddingRight, 1073741824);
                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i4 + paddingBottom, 1073741824);
            } else {
                iMakeMeasureSpec = i;
                iMakeMeasureSpec2 = i2;
            }
        } else {
            iMakeMeasureSpec = i;
            iMakeMeasureSpec2 = i2;
        }
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec2);
    }

    public void setAspectRatio(double d) {
        if (d < 0.0d) {
            t52.b();
        } else if (this.v != d) {
            this.v = d;
            requestLayout();
        }
    }
}
