package androidx.preference;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import p000.g32;
import p000.y90;
import p000.yj2;

public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, yj2.f(context, 2130969659, 16842892));
    }

    @Override // androidx.preference.Preference
    public final boolean g() {
        return false;
    }

    @Override // androidx.preference.Preference
    public void l(g32 g32Var) {
        super.l(g32Var);
        if (Build.VERSION.SDK_INT >= 28) {
            y90.q(g32Var.a);
        }
    }

    @Override // androidx.preference.Preference
    public final boolean w() {
        return !super.g();
    }

    public PreferenceCategory(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, 0);
    }

    public PreferenceCategory(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public PreferenceCategory(Context context) {
        this(context, null);
    }
}
