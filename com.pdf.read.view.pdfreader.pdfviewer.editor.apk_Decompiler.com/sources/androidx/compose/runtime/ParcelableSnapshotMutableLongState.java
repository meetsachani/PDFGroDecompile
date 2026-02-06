package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.o00oO0o.C3040OoooO00;
import oOOO0O0O.o00oO0o.o0OOO0o;

public final class ParcelableSnapshotMutableLongState extends o0OOO0o implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableLongState> CREATOR = new C3040OoooO00(3);

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(OooO00o());
    }
}
