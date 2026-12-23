package com.e2esoft.ivcam;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.SurfaceView;
import p000.bp;
import p000.cp;
import p000.dp;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class CameraView extends SurfaceView {
    public bp v;
    public float w;
    public final GestureDetector x;
    public long y;
    public final ScaleGestureDetector z;

    public CameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.w = 1.0f;
        this.y = 0L;
        ScaleGestureDetector scaleGestureDetector = new ScaleGestureDetector(context, new dp(this));
        this.z = scaleGestureDetector;
        scaleGestureDetector.setQuickScaleEnabled(false);
        GestureDetector gestureDetector = new GestureDetector(context, new cp(this));
        this.x = gestureDetector;
        gestureDetector.setIsLongpressEnabled(true);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.x.onTouchEvent(motionEvent);
        this.z.onTouchEvent(motionEvent);
        return true;
    }

    public void setObserver(bp bpVar) {
        this.v = bpVar;
    }

    public void setZoom(float f) {
        this.w = f;
    }
}
