package android.supportv1.v7.widget;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OooO00o.Wja3o2vx62;

public class LinearLayoutManager$SavedState implements Parcelable {
    public static final Parcelable.Creator<LinearLayoutManager$SavedState> CREATOR = new Wja3o2vx62(15);
    public int o0000OO;
    public boolean o0000OO0;
    public int o0000OOO;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OOO);
        parcel.writeInt(this.o0000OO);
        parcel.writeInt(this.o0000OO0 ? 1 : 0);
    }
}
