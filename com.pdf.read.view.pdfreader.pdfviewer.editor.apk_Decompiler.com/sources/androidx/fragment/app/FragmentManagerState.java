package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;

final class FragmentManagerState implements Parcelable {
    public static final Parcelable.Creator<FragmentManagerState> CREATOR = new Wja3o2vx62(3);
    public ArrayList o0000OO;
    public ArrayList o0000OO0;
    public BackStackRecordState[] o0000OOO;
    public int o0000OOo;
    public ArrayList o0000Oo;
    public String o0000Oo0;
    public ArrayList o0000OoO;
    public ArrayList o0000o0;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeStringList(this.o0000OO0);
        parcel.writeStringList(this.o0000OO);
        parcel.writeTypedArray(this.o0000OOO, i);
        parcel.writeInt(this.o0000OOo);
        parcel.writeString(this.o0000Oo0);
        parcel.writeStringList(this.o0000Oo);
        parcel.writeTypedList(this.o0000OoO);
        parcel.writeTypedList(this.o0000o0);
    }
}
