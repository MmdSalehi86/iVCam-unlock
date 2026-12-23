package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;

public final class mp2 extends View.BaseSavedState {
    public static final Parcelable.Creator<mp2> CREATOR = new y12((byte) 8);
    public float v;
    public float w;
    public float x;
    public float y;
    public boolean z;

    public mp2(Parcelable parcelable) {
        super(parcelable);
    }

    public mp2(Parcel parcel) {
        super(parcel);
    }

    @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeFloat(this.v);
        parcel.writeFloat(this.w);
        parcel.writeFloat(this.x);
        parcel.writeFloat(this.y);
        parcel.writeBooleanArray(new boolean[]{this.z});
    }
}
