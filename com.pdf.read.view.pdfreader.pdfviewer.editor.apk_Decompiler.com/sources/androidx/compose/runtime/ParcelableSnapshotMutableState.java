package androidx.compose.runtime;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.o0OO00O;
import oOOO0O0O.o00oO0o.oo0o0Oo;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class ParcelableSnapshotMutableState<T> extends o0OO00O implements Parcelable {
    public static final Parcelable.Creator<ParcelableSnapshotMutableState<Object>> CREATOR = new Object();
    private static final int PolicyNeverEquals = 0;
    private static final int PolicyReferentialEquality = 2;
    private static final int PolicyStructuralEquality = 1;

    public final int describeContents() {
        return 0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        int i2;
        parcel.writeValue(getValue());
        oo0o0Oo SJowARcXwM = SJowARcXwM();
        if (C8255OooO0o0.OooO0o(SJowARcXwM, C3031Oooo00o.o0000OOO)) {
            i2 = 0;
        } else if (C8255OooO0o0.OooO0o(SJowARcXwM, C3031Oooo00o.o0000Oo)) {
            i2 = 1;
        } else if (C8255OooO0o0.OooO0o(SJowARcXwM, C3031Oooo00o.o0000OOo)) {
            i2 = 2;
        } else {
            throw new IllegalStateException("Only known types of MutableState's SnapshotMutationPolicy are supported");
        }
        parcel.writeInt(i2);
    }
}
