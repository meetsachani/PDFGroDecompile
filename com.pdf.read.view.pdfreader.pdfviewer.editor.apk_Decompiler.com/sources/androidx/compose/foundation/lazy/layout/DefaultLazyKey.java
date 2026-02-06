package androidx.compose.foundation.lazy.layout;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class DefaultLazyKey implements Parcelable {
    public static final Parcelable.Creator<DefaultLazyKey> CREATOR = new Object();
    private final int index;

    public DefaultLazyKey(int i) {
        this.index = i;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DefaultLazyKey) && this.index == ((DefaultLazyKey) obj).index;
    }

    public final int hashCode() {
        return Integer.hashCode(this.index);
    }

    public final String toString() {
        return C2371HISPj7KHQ7.OooO0Oo(new StringBuilder("DefaultLazyKey(index="), this.index, ')');
    }

    public final void writeToParcel(Parcel parcel, int i) {
        C8255OooO0o0.OooOOO0(parcel, "parcel");
        parcel.writeInt(this.index);
    }
}
