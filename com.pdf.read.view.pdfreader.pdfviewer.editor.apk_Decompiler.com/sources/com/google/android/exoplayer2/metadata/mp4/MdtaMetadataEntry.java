package com.google.android.exoplayer2.metadata.mp4;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new C4487HISPj7KHQ7(6);
    public final byte[] o0000OO;
    public final String o0000OO0;
    public final int o0000OOO;
    public final int o0000OOo;

    public MdtaMetadataEntry(String str, byte[] bArr, int i, int i2) {
        this.o0000OO0 = str;
        this.o0000OO = bArr;
        this.o0000OOO = i;
        this.o0000OOo = i2;
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || MdtaMetadataEntry.class != obj.getClass()) {
            return false;
        }
        MdtaMetadataEntry mdtaMetadataEntry = (MdtaMetadataEntry) obj;
        return this.o0000OO0.equals(mdtaMetadataEntry.o0000OO0) && Arrays.equals(this.o0000OO, mdtaMetadataEntry.o0000OO) && this.o0000OOO == mdtaMetadataEntry.o0000OOO && this.o0000OOo == mdtaMetadataEntry.o0000OOo;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.o0000OO) + OooOOO0.HISPj7KHQ7(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 31, this.o0000OO0)) * 31) + this.o0000OOO) * 31) + this.o0000OOo;
    }

    public final String toString() {
        return "mdta: key=" + this.o0000OO0;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeByteArray(this.o0000OO);
        parcel.writeInt(this.o0000OOO);
        parcel.writeInt(this.o0000OOo);
    }

    public MdtaMetadataEntry(Parcel parcel) {
        String readString = parcel.readString();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        this.o0000OO0 = readString;
        this.o0000OO = parcel.createByteArray();
        this.o0000OOO = parcel.readInt();
        this.o0000OOo = parcel.readInt();
    }
}
