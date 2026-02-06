package android.supportv1.v7.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.supportv1.v4.view.AbsSavedState;
import oOOO0O0O.OooO0oO.C0401HISPj7KHQ7;

public class Toolbar$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<Toolbar$SavedState> CREATOR = new C0401HISPj7KHQ7(9);
    public final int o0000OO;
    public final boolean o0000OOO;

    public Toolbar$SavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.o0000OO = parcel.readInt();
        this.o0000OOO = parcel.readInt() != 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.o0000OO);
        parcel.writeInt(this.o0000OOO ? 1 : 0);
    }
}
