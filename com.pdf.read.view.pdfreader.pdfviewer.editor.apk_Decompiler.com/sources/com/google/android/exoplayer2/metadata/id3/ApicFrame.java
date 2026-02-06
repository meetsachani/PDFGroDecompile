package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import oOOO0O0O.o0OOo0O.C4185OoooOoo;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class ApicFrame extends Id3Frame {
    public static final Parcelable.Creator<ApicFrame> CREATOR = new C4487HISPj7KHQ7(9);
    public final String o0000OO;
    public final String o0000OOO;
    public final int o0000OOo;
    public final byte[] o0000Oo0;

    public ApicFrame(String str, String str2, int i, byte[] bArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ApicFrame.ID);
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OOo = i;
        this.o0000Oo0 = bArr;
    }

    public final void OooOOOo(C4185OoooOoo ooooOoo) {
        ooooOoo.OooOo0o(this.o0000OOo, this.o0000Oo0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ApicFrame.class != obj.getClass()) {
            return false;
        }
        ApicFrame apicFrame = (ApicFrame) obj;
        return this.o0000OOo == apicFrame.o0000OOo && C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, apicFrame.o0000OO) && C4650Oooo0o0.HISPj7KHQ7(this.o0000OOO, apicFrame.o0000OOO) && Arrays.equals(this.o0000Oo0, apicFrame.o0000Oo0);
    }

    public final int hashCode() {
        int i = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.o0000OOo) * 31;
        int i2 = 0;
        String str = this.o0000OO;
        int hashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.o0000OOO;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return Arrays.hashCode(this.o0000Oo0) + ((hashCode + i2) * 31);
    }

    public final String toString() {
        return this.o0000OO0 + ": mimeType=" + this.o0000OO + ", description=" + this.o0000OOO;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO);
        parcel.writeString(this.o0000OOO);
        parcel.writeInt(this.o0000OOo);
        parcel.writeByteArray(this.o0000Oo0);
    }

    public ApicFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.ApicFrame.ID);
        String readString = parcel.readString();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        this.o0000OO = readString;
        this.o0000OOO = parcel.readString();
        this.o0000OOo = parcel.readInt();
        this.o0000Oo0 = parcel.createByteArray();
    }
}
