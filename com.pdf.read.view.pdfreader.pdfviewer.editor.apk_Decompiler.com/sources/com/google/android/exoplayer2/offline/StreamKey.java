package com.google.android.exoplayer2.offline;

import android.os.Parcel;
import android.os.Parcelable;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;

public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new C4487HISPj7KHQ7(27);
    public final int o0000OO;
    public final int o0000OO0;
    public final int o0000OOO;

    public StreamKey(Parcel parcel) {
        this.o0000OO0 = parcel.readInt();
        this.o0000OO = parcel.readInt();
        this.o0000OOO = parcel.readInt();
    }

    public final int compareTo(Object obj) {
        StreamKey streamKey = (StreamKey) obj;
        int i = this.o0000OO0 - streamKey.o0000OO0;
        if (i != 0) {
            return i;
        }
        int i2 = this.o0000OO - streamKey.o0000OO;
        return i2 == 0 ? this.o0000OOO - streamKey.o0000OOO : i2;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || StreamKey.class != obj.getClass()) {
            return false;
        }
        StreamKey streamKey = (StreamKey) obj;
        return this.o0000OO0 == streamKey.o0000OO0 && this.o0000OO == streamKey.o0000OO && this.o0000OOO == streamKey.o0000OOO;
    }

    public final int hashCode() {
        return (((this.o0000OO0 * 31) + this.o0000OO) * 31) + this.o0000OOO;
    }

    public final String toString() {
        return this.o0000OO0 + "." + this.o0000OO + "." + this.o0000OOO;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OO0);
        parcel.writeInt(this.o0000OO);
        parcel.writeInt(this.o0000OOO);
    }
}
