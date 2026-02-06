package com.google.android.exoplayer2.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OOo0O.C4185OoooOoo;
import oOOO0O0O.o0OOoo0o.C4487HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new C4487HISPj7KHQ7(2);
    public final String o0000OO;
    public final int o0000OO0;
    public final String o0000OOO;
    public final int o0000OOo;
    public final int o0000Oo;
    public final int o0000Oo0;
    public final int o0000OoO;
    public final byte[] o0000o0;

    public PictureFrame(int i, String str, String str2, int i2, int i3, int i4, int i5, byte[] bArr) {
        this.o0000OO0 = i;
        this.o0000OO = str;
        this.o0000OOO = str2;
        this.o0000OOo = i2;
        this.o0000Oo0 = i3;
        this.o0000Oo = i4;
        this.o0000OoO = i5;
        this.o0000o0 = bArr;
    }

    public static PictureFrame HISPj7KHQ7(C4643OooOoo0 oooOoo0) {
        int OooO00o = oooOoo0.OooO00o();
        String OooOOO = oooOoo0.OooOOO(oooOoo0.OooO00o(), C5391OyIbF7L6XB.HISPj7KHQ7);
        String OooOOO2 = oooOoo0.OooOOO(oooOoo0.OooO00o(), C5391OyIbF7L6XB.eyd3OXAZgV);
        int OooO00o2 = oooOoo0.OooO00o();
        int OooO00o3 = oooOoo0.OooO00o();
        int OooO00o4 = oooOoo0.OooO00o();
        int OooO00o5 = oooOoo0.OooO00o();
        int OooO00o6 = oooOoo0.OooO00o();
        byte[] bArr = new byte[OooO00o6];
        oooOoo0.OyIbF7L6XB(bArr, 0, OooO00o6);
        return new PictureFrame(OooO00o, OooOOO, OooOOO2, OooO00o2, OooO00o3, OooO00o4, OooO00o5, bArr);
    }

    public final void OooOOOo(C4185OoooOoo ooooOoo) {
        ooooOoo.OooOo0o(this.o0000OO0, this.o0000o0);
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || PictureFrame.class != obj.getClass()) {
            return false;
        }
        PictureFrame pictureFrame = (PictureFrame) obj;
        return this.o0000OO0 == pictureFrame.o0000OO0 && this.o0000OO.equals(pictureFrame.o0000OO) && this.o0000OOO.equals(pictureFrame.o0000OOO) && this.o0000OOo == pictureFrame.o0000OOo && this.o0000Oo0 == pictureFrame.o0000Oo0 && this.o0000Oo == pictureFrame.o0000Oo && this.o0000OoO == pictureFrame.o0000OoO && Arrays.equals(this.o0000o0, pictureFrame.o0000o0);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.o0000o0) + ((((((((OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.o0000OO0) * 31, 31, this.o0000OO), 31, this.o0000OOO) + this.o0000OOo) * 31) + this.o0000Oo0) * 31) + this.o0000Oo) * 31) + this.o0000OoO) * 31);
    }

    public final String toString() {
        return "Picture: mimeType=" + this.o0000OO + ", description=" + this.o0000OOO;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeString(this.o0000OOO);
        parcel.writeInt(this.o0000OOo);
        parcel.writeInt(this.o0000Oo0);
        parcel.writeInt(this.o0000Oo);
        parcel.writeInt(this.o0000OoO);
        parcel.writeByteArray(this.o0000o0);
    }

    public PictureFrame(Parcel parcel) {
        this.o0000OO0 = parcel.readInt();
        String readString = parcel.readString();
        int i = C4650Oooo0o0.HISPj7KHQ7;
        this.o0000OO = readString;
        this.o0000OOO = parcel.readString();
        this.o0000OOo = parcel.readInt();
        this.o0000Oo0 = parcel.readInt();
        this.o0000Oo = parcel.readInt();
        this.o0000OoO = parcel.readInt();
        this.o0000o0 = parcel.createByteArray();
    }
}
