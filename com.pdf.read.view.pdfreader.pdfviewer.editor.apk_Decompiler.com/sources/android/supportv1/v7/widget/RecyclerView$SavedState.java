package android.supportv1.v7.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.supportv1.v4.view.AbsSavedState;
import oOOO0O0O.OooO0oO.C0401HISPj7KHQ7;
import oOOO0O0O.OooOooo.C0554OooooOo;

public class RecyclerView$SavedState extends AbsSavedState {
    public static final Parcelable.Creator<RecyclerView$SavedState> CREATOR = new C0401HISPj7KHQ7(8);
    public final Parcelable o0000OO;

    public RecyclerView$SavedState(Parcel parcel, ClassLoader classLoader) {
        super(parcel, classLoader);
        this.o0000OO = parcel.readParcelable(classLoader == null ? C0554OooooOo.class.getClassLoader() : classLoader);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.o0000OO, 0);
    }
}
