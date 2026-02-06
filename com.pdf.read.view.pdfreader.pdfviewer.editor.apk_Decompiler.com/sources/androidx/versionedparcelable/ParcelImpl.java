package androidx.versionedparcelable;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.o00O.BsUTWEAMAI;
import oOOO0O0O.o00o000O.C2693Wja3o2vx62;
import oOOO0O0O.o00o000O.C2694eyd3OXAZgV;

public class ParcelImpl implements Parcelable {
    public static final Parcelable.Creator<ParcelImpl> CREATOR = new BsUTWEAMAI(23);
    private final C2694eyd3OXAZgV mParcel;

    public ParcelImpl(Parcel parcel) {
        this.mParcel = new C2693Wja3o2vx62(parcel).OooO0Oo();
    }

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        new C2693Wja3o2vx62(parcel).OooOOO0(this.mParcel);
    }
}
