package android.supportv1.v4.widget;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

class NestedScrollView$SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<NestedScrollView$SavedState> CREATOR = new Object();
    public int o0000OO0;

    public final String toString() {
        StringBuilder sb = new StringBuilder("HorizontalScrollView.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" scrollPosition=");
        return C2371HISPj7KHQ7.OooO0o0(sb, this.o0000OO0, "}");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.o0000OO0);
    }
}
