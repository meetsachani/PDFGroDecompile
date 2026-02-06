package com.google.android.exoplayer2.metadata;

import android.os.Parcel;
import android.os.Parcelable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Arrays;
import java.util.List;
import oOOO0O0O.o0OOo0O.C4185OoooOoo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final class Metadata implements Parcelable {
    public static final Parcelable.Creator<Metadata> CREATOR = new C4487HISPj7KHQ7(0);
    private final Entry[] entries;
    public final long o0000OO0;

    public interface Entry extends Parcelable {
        byte[] DxDJysLV5r() {
            return null;
        }

        void OooOOOo(C4185OoooOoo ooooOoo) {
        }

        Oooo000 Wja3o2vx62() {
            return null;
        }
    }

    public Metadata(Entry... entryArr) {
        this(C.TIME_UNSET, entryArr);
    }

    public final Metadata BsUTWEAMAI(long j) {
        return this.o0000OO0 == j ? this : new Metadata(j, this.entries);
    }

    public final Metadata HISPj7KHQ7(Entry... entryArr) {
        if (entryArr.length == 0) {
            return this;
        }
        Entry[] entryArr2 = this.entries;
        int i = C4650Oooo0o0.HISPj7KHQ7;
        Object[] copyOf = Arrays.copyOf(entryArr2, entryArr2.length + entryArr.length);
        System.arraycopy(entryArr, 0, copyOf, entryArr2.length, entryArr.length);
        return new Metadata(this.o0000OO0, (Entry[]) copyOf);
    }

    public final Entry R7N8DF4OVS(int i) {
        return this.entries[i];
    }

    public final int cWbN6pumKk() {
        return this.entries.length;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Metadata.class != obj.getClass()) {
            return false;
        }
        Metadata metadata = (Metadata) obj;
        return Arrays.equals(this.entries, metadata.entries) && this.o0000OO0 == metadata.o0000OO0;
    }

    public final Metadata eyd3OXAZgV(Metadata metadata) {
        return metadata == null ? this : HISPj7KHQ7(metadata.entries);
    }

    public final int hashCode() {
        return C8275HISPj7KHQ7.Oooo0(this.o0000OO0) + (Arrays.hashCode(this.entries) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("entries=");
        sb.append(Arrays.toString(this.entries));
        long j = this.o0000OO0;
        if (j == C.TIME_UNSET) {
            str = "";
        } else {
            str = ", presentationTimeUs=" + j;
        }
        sb.append(str);
        return sb.toString();
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.entries.length);
        for (Entry writeParcelable : this.entries) {
            parcel.writeParcelable(writeParcelable, 0);
        }
        parcel.writeLong(this.o0000OO0);
    }

    public Metadata(long j, Entry... entryArr) {
        this.o0000OO0 = j;
        this.entries = entryArr;
    }

    public Metadata(List list) {
        this((Entry[]) list.toArray(new Entry[0]));
    }

    public Metadata(Parcel parcel) {
        this.entries = new Entry[parcel.readInt()];
        int i = 0;
        while (true) {
            Entry[] entryArr = this.entries;
            if (i < entryArr.length) {
                entryArr[i] = (Entry) parcel.readParcelable(Entry.class.getClassLoader());
                i++;
            } else {
                this.o0000OO0 = parcel.readLong();
                return;
            }
        }
    }
}
