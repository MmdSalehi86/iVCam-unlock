package com.e2esoft.ivcam;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.AttributeSet;
import android.widget.TextView;
import androidx.preference.PreferenceCategory;
import p000.g32;

/* JADX INFO: compiled from: r8-map-id-799a75c38d5191ff91e4970b1830076de6030d5cfb82befef3344dc8174be305 */
/* JADX INFO: loaded from: classes.dex */
public class AboutPreferenceCategory extends PreferenceCategory {
    public AboutPreferenceCategory(Context context) {
        super(context);
    }

    @Override // androidx.preference.PreferenceCategory, androidx.preference.Preference
    public final void l(g32 g32Var) {
        ColorStateList textColors;
        super.l(g32Var);
        TextView textView = (TextView) g32Var.q(16908310);
        if (textView != null) {
            TextView textView2 = (TextView) g32Var.q(16908304);
            textView.setTextColor((textView2 == null || (textColors = textView2.getTextColors()) == null) ? -3355444 : textColors.getDefaultColor());
            textView.setTextAlignment(4);
            textView.setTextIsSelectable(true);
            textView.setLongClickable(true);
            textView.setFocusable(true);
            textView.setFocusableInTouchMode(true);
        }
    }

    public AboutPreferenceCategory(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public AboutPreferenceCategory(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public AboutPreferenceCategory(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
