package android.supportv1.design.bottomappbar;

import android.os.Parcel;
import android.os.Parcelable;
import android.supportv1.v4.view.AbsSavedState;

class BottomAppBar$a extends AbsSavedState {
    public static final Parcelable.Creator<BottomAppBar$a> CREATOR = new Object();
    public final int o0000OO;
    public final boolean o0000OOO;

    public BottomAppBar$a(Parcel parcel, ClassLoader classLoader) {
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
