package android.supportv1.v4.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.supportv1.v4.view.AbsSavedState;
import oOOO0O0O.OooO0oO.C0401HISPj7KHQ7;

public class DrawerLayout$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<DrawerLayout$SavedState> CREATOR = new C0401HISPj7KHQ7(5);
    public final int o0000OO;
    public final int o0000OOO;
    public final int o0000OOo;
    public final int o0000Oo = 0;
    public final int o0000Oo0;

    public DrawerLayout$SavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.o0000Oo = parcel.readInt();
        this.o0000OOO = parcel.readInt();
        this.o0000OOo = parcel.readInt();
        this.o0000Oo0 = parcel.readInt();
        this.o0000OO = parcel.readInt();
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.o0000Oo);
        parcel.writeInt(this.o0000OOO);
        parcel.writeInt(this.o0000OOo);
        parcel.writeInt(this.o0000Oo0);
        parcel.writeInt(this.o0000OO);
    }
}
