package androidx.compose.foundation.lazy.layout;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 implements Parcelable.Creator {
    public final Object createFromParcel(Parcel parcel) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        return new DefaultLazyKey(parcel.readInt());
    }

    public final Object[] newArray(int i) {
        return new DefaultLazyKey[i];
    }
}
