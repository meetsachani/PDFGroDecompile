package android.supportv1.v4.app;

import android.os.Parcel;
import android.os.Parcelable;

final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new HISPj7KHQ7(1);
    public int[] o0000OO;
    public FragmentState[] o0000OO0;
    public BackStackState[] o0000OOO;
    public int o0000OOo;
    public int o0000Oo0;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeTypedArray(this.o0000OO0, i);
        parcel.writeIntArray(this.o0000OO);
        parcel.writeTypedArray(this.o0000OOO, i);
        parcel.writeInt(this.o0000Oo0);
        parcel.writeInt(this.o0000OOo);
    }
}
