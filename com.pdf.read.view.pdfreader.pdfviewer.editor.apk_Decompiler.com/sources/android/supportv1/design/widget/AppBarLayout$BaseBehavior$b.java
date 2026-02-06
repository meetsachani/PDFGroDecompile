package android.supportv1.design.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.supportv1.v4.view.AbsSavedState;
import oOOO0O0O.OooO0oO.C0401HISPj7KHQ7;

public class AppBarLayout$BaseBehavior$b extends AbsSavedState {
    public static final Parcelable.Creator<AppBarLayout$BaseBehavior$b> CREATOR = new C0401HISPj7KHQ7(1);
    public final int o0000OO;
    public final float o0000OOO;
    public final boolean o0000OOo;

    public AppBarLayout$BaseBehavior$b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.o0000OO = parcel.readInt();
        this.o0000OOO = parcel.readFloat();
        this.o0000OOo = parcel.readByte() != 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.o0000OO);
        parcel.writeFloat(this.o0000OOO);
        parcel.writeByte(this.o0000OOo ? (byte) 1 : 0);
    }
}
