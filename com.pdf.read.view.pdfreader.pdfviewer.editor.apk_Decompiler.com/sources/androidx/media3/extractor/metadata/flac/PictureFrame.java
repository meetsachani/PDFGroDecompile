package androidx.media3.extractor.metadata.flac;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.eyd3OXAZgV;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O.BsUTWEAMAI;
import oOOO0O0O.o00O000.C1886Oooo00O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB;

public final class PictureFrame implements Metadata.Entry {
    public static final Parcelable.Creator<PictureFrame> CREATOR = new BsUTWEAMAI(9);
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

    public static PictureFrame HISPj7KHQ7(C1913OooOOOo oooOOOo) {
        int OooO0OO = oooOOOo.OooO0OO();
        String OyIbF7L6XB = C1886Oooo00O.OyIbF7L6XB(oooOOOo.OooOOOo(oooOOOo.OooO0OO(), C5391OyIbF7L6XB.HISPj7KHQ7));
        String OooOOOo = oooOOOo.OooOOOo(oooOOOo.OooO0OO(), C5391OyIbF7L6XB.eyd3OXAZgV);
        int OooO0OO2 = oooOOOo.OooO0OO();
        int OooO0OO3 = oooOOOo.OooO0OO();
        int OooO0OO4 = oooOOOo.OooO0OO();
        int OooO0OO5 = oooOOOo.OooO0OO();
        int OooO0OO6 = oooOOOo.OooO0OO();
        byte[] bArr = new byte[OooO0OO6];
        oooOOOo.OooO00o(bArr, 0, OooO0OO6);
        return new PictureFrame(OooO0OO, OyIbF7L6XB, OooOOOo, OooO0OO2, OooO0OO3, OooO0OO4, OooO0OO5, bArr);
    }

    public final void Oooo0o0(eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.OooOo(this.o0000OO0, this.o0000o0);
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
        int i = C1919OooOo0o.HISPj7KHQ7;
        this.o0000OO = readString;
        this.o0000OOO = parcel.readString();
        this.o0000OOo = parcel.readInt();
        this.o0000Oo0 = parcel.readInt();
        this.o0000Oo = parcel.readInt();
        this.o0000OoO = parcel.readInt();
        this.o0000o0 = parcel.createByteArray();
    }
}
