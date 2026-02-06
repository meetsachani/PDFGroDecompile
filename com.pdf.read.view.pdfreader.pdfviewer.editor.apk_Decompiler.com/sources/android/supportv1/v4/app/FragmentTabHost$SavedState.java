package android.supportv1.v4.app;

import android.os.Parcel;
import android.os.Parcelable;
import android.view.View;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

class FragmentTabHost$SavedState extends View.BaseSavedState {
    public static final Parcelable.Creator<FragmentTabHost$SavedState> CREATOR = new HISPj7KHQ7(3);
    public String o0000OO0;

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentTabHost.SavedState{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" curTab=");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.o0000OO0, "}");
    }

    public final void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.o0000OO0);
    }
}
