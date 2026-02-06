package androidx.media3.container;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.mediationsdk.logger.IronSourceError;
import java.util.Arrays;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o0OoOOoO.C5063DxDJysLV5r;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public final class MdtaMetadataEntry implements Metadata.Entry {
    public static final Parcelable.Creator<MdtaMetadataEntry> CREATOR = new C5063DxDJysLV5r(10);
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
        String str;
        byte[] bArr = this.o0000OO;
        int i = this.o0000OOo;
        if (i == 1) {
            str = C1919OooOo0o.OooO0o0(bArr);
        } else if (i == 23) {
            C5505OooOOO0.Oooo0O0(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            str = String.valueOf(Float.intBitsToFloat(((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | (bArr[0] << 24) | ((bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)));
        } else if (i != 67) {
            str = C1919OooOo0o.OooOooo(bArr);
        } else {
            C5505OooOOO0.Oooo0O0(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
            str = String.valueOf(((bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | (bArr[0] << 24) | ((bArr[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED));
        }
        return C0810OooO0o.OooOO0O(new StringBuilder("mdta: key="), this.o0000OO0, ", value=", str);
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeByteArray(this.o0000OO);
        parcel.writeInt(this.o0000OOO);
        parcel.writeInt(this.o0000OOo);
    }

    public MdtaMetadataEntry(Parcel parcel) {
        String readString = parcel.readString();
        int i = C1919OooOo0o.HISPj7KHQ7;
        this.o0000OO0 = readString;
        this.o0000OO = parcel.createByteArray();
        this.o0000OOO = parcel.readInt();
        this.o0000OOo = parcel.readInt();
    }
}
