package android.supportv1.v4.media.session;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.OooO00o.Wja3o2vx62;

public class ParcelableVolumeInfo implements Parcelable {
    public static final Parcelable.Creator<ParcelableVolumeInfo> CREATOR = new Wja3o2vx62(13);
    public int o0000OO;
    public int o0000OO0;
    public int o0000OOO;
    public int o0000OOo;
    public int o0000Oo0;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000Oo0);
        parcel.writeInt(this.o0000OO);
        parcel.writeInt(this.o0000OOo);
        parcel.writeInt(this.o0000OOO);
        parcel.writeInt(this.o0000OO0);
    }
}
