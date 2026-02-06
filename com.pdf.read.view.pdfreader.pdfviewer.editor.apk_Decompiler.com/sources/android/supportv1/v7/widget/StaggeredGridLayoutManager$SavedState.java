package android.supportv1.v7.widget;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

public class StaggeredGridLayoutManager$SavedState implements Parcelable {
    public static final Parcelable.Creator<StaggeredGridLayoutManager$SavedState> CREATOR = new HISPj7KHQ7(2);
    public int o0000OO;
    public boolean o0000OO0;
    public ArrayList o0000OOO;
    public boolean o0000OOo;
    public int[] o0000Oo;
    public boolean o0000Oo0;
    public int o0000OoO;
    public int[] o0000o0;
    public int o0000o0O;
    public int o0000o0o;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OO);
        parcel.writeInt(this.o0000o0o);
        int i2 = this.o0000o0O;
        parcel.writeInt(i2);
        if (i2 > 0) {
            parcel.writeIntArray(this.o0000o0);
        }
        int i3 = this.o0000OoO;
        parcel.writeInt(i3);
        if (i3 > 0) {
            parcel.writeIntArray(this.o0000Oo);
        }
        parcel.writeInt(this.o0000Oo0 ? 1 : 0);
        parcel.writeInt(this.o0000OO0 ? 1 : 0);
        parcel.writeInt(this.o0000OOo ? 1 : 0);
        parcel.writeList(this.o0000OOO);
    }
}
