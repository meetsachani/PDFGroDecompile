package com.google.android.exoplayer2.metadata.id3;

import android.os.Parcel;
import android.os.Parcelable;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public final class PrivFrame extends Id3Frame {
    public static final Parcelable.Creator<PrivFrame> CREATOR = new C4487HISPj7KHQ7(17);
    public final String o0000OO;
    public final byte[] o0000OOO;

    public PrivFrame(String str, byte[] bArr) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.PrivFrame.ID);
        this.o0000OO = str;
        this.o0000OOO = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PrivFrame.class != obj.getClass()) {
            return false;
        }
        PrivFrame privFrame = (PrivFrame) obj;
        return C4650Oooo0o0.HISPj7KHQ7(this.o0000OO, privFrame.o0000OO) && Arrays.equals(this.o0000OOO, privFrame.o0000OOO);
    }

    public final int hashCode() {
        String str = this.o0000OO;
        return Arrays.hashCode(this.o0000OOO) + ((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return this.o0000OO0 + ": owner=" + this.o0000OO;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO);
        parcel.writeByteArray(this.o0000OOO);
    }

    public PrivFrame(Parcel parcel) {
        super(com.mbridge.msdk.playercommon.exoplayer2.metadata.id3.PrivFrame.ID);
        String readString = parcel.readString();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        this.o0000OO = readString;
        this.o0000OOO = parcel.createByteArray();
    }
}
