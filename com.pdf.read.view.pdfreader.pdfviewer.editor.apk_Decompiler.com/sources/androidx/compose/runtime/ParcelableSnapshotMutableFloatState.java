package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.o00oO0o.C3040OoooO00;
import oOOO0O0O.o00oO0o.o00oO0O;

public final class ParcelableSnapshotMutableFloatState extends o00oO0O implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableFloatState> CREATOR = new C3040OoooO00(1);

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeFloat(OooO00o());
    }
}
