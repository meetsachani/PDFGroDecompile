package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.o00oO0o.C3040OoooO00;
import oOOO0O0O.o00oO0o.oo000o;

public final class ParcelableSnapshotMutableDoubleState extends oo000o implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableDoubleState> CREATOR = new C3040OoooO00(0);

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeDouble(OooO00o());
    }
}
