package com.e2esoft.ivcam;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import p000.g32;
import p000.yf1;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class LongClickablePreference extends Preference {
    public LongClickablePreference(Context context) {
        super(context, null);
    }

    @Override // androidx.preference.Preference
    public final void l(g32 g32Var) {
        super.l(g32Var);
        try {
            View view = g32Var.a;
            view.setLongClickable(true);
            view.setOnLongClickListener(new yf1(this));
        } catch (Exception unused) {
        }
    }

    public LongClickablePreference(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public LongClickablePreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LongClickablePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
