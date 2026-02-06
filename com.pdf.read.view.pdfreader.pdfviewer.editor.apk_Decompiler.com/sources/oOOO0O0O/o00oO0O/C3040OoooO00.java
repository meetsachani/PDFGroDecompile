package oOOO0O0O.o00oO0o;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.ParcelableSnapshotMutableDoubleState;
import androidx.compose.runtime.ParcelableSnapshotMutableFloatState;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.ParcelableSnapshotMutableLongState;

/* renamed from: oOOO0O0O.o00oO0o.OoooO00  reason: case insensitive filesystem */
public final class C3040OoooO00 implements Parcelable.Creator {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C3040OoooO00(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final Object createFromParcel(Parcel parcel) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new oo000o(parcel.readDouble());
            case 1:
                return new o00oO0O(parcel.readFloat());
            case 2:
                return new o0ooOOo(parcel.readInt());
            default:
                return new o0OOO0o(parcel.readLong());
        }
    }

    public final Object[] newArray(int i) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return new ParcelableSnapshotMutableDoubleState[i];
            case 1:
                return new ParcelableSnapshotMutableFloatState[i];
            case 2:
                return new ParcelableSnapshotMutableIntState[i];
            default:
                return new ParcelableSnapshotMutableLongState[i];
        }
    }
}
