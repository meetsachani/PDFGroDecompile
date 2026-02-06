package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;

class FragmentManager$LaunchedFragmentInfo implements Parcelable {
    public static final Parcelable.Creator<FragmentManager$LaunchedFragmentInfo> CREATOR = new Wja3o2vx62(2);
    public int o0000OO;
    public String o0000OO0;

    public FragmentManager$LaunchedFragmentInfo(String str, int i) {
        this.o0000OO0 = str;
        this.o0000OO = i;
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeInt(this.o0000OO);
    }
}
