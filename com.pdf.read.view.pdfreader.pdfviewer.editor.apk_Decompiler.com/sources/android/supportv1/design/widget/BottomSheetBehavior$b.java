package android.supportv1.design.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.supportv1.v4.view.AbsSavedState;
import oOOO0O0O.OooO0oO.C0401HISPj7KHQ7;

public class BottomSheetBehavior$b extends AbsSavedState {
    public static final Parcelable.Creator<BottomSheetBehavior$b> CREATOR = new C0401HISPj7KHQ7(2);
    public final int o0000OO;

    public BottomSheetBehavior$b(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.o0000OO = parcel.readInt();
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.o0000OO);
    }
}
