package com.google.android.exoplayer2.metadata.icy;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import java.util.Arrays;
import oOOO0O0O.o0OOo0O.C4185OoooOoo;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;

public final class IcyInfo implements Metadata.Entry {
    public static final Parcelable.Creator<IcyInfo> CREATOR = new C4487HISPj7KHQ7(5);
    public final String o0000OO;
    public final byte[] o0000OO0;
    public final String o0000OOO;

    public IcyInfo(byte[] bArr, String str, String str2) {
        this.o0000OO0 = bArr;
        this.o0000OO = str;
        this.o0000OOO = str2;
    }

    public final void OooOOOo(C4185OoooOoo ooooOoo) {
        String str = this.o0000OO;
        if (str != null) {
            ooooOoo.OoooOOO(str);
        }
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || IcyInfo.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.o0000OO0, ((IcyInfo) obj).o0000OO0);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.o0000OO0);
    }

    public final String toString() {
        int length = this.o0000OO0.length;
        return "ICY: title=\"" + this.o0000OO + "\", url=\"" + this.o0000OOO + "\", rawMetadata.length=\"" + length + "\"";
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeByteArray(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeString(this.o0000OOO);
    }

    public IcyInfo(Parcel parcel) {
        byte[] createByteArray = parcel.createByteArray();
        createByteArray.getClass();
        this.o0000OO0 = createByteArray;
        this.o0000OO = parcel.readString();
        this.o0000OOO = parcel.readString();
    }
}
