package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.o00oO0o.C3040OoooO00;
import oOOO0O0O.o00oO0o.o0ooOOo;

public final class ParcelableSnapshotMutableIntState extends o0ooOOo implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableIntState> CREATOR = new C3040OoooO00(2);

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(OooO00o());
    }
}
