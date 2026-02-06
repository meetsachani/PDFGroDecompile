package androidx.media3.extractor.metadata.emsg;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.Metadata;
import androidx.media3.common.Wja3o2vx62;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import oOOO0O0O.o00O.BsUTWEAMAI;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;

public final class EventMessage implements Metadata.Entry {
    public static final Parcelable.Creator<EventMessage> CREATOR = new BsUTWEAMAI(11);
    private static final Wja3o2vx62 ID3_FORMAT;
    private static final String ID3_SCHEME_ID_APPLE = "https://developer.apple.com/streaming/emsg-id3";
    private static final Wja3o2vx62 SCTE35_FORMAT;
    private int hashCode;
    public final String o0000OO;
    public final String o0000OO0;
    public final long o0000OOO;
    public final long o0000OOo;
    public final byte[] o0000Oo0;

    static {
        OooOO0O oooOO0O = new OooOO0O();
        oooOO0O.OooooOo(MimeTypes.APPLICATION_ID3);
        ID3_FORMAT = new Wja3o2vx62(oooOO0O);
        OooOO0O oooOO0O2 = new OooOO0O();
        oooOO0O2.OooooOo(MimeTypes.APPLICATION_SCTE35);
        SCTE35_FORMAT = new Wja3o2vx62(oooOO0O2);
    }

    public EventMessage(String str, String str2, long j, long j2, byte[] bArr) {
        this.o0000OO0 = str;
        this.o0000OO = str2;
        this.o0000OOO = j;
        this.o0000OOo = j2;
        this.o0000Oo0 = bArr;
    }

    public final byte[] DxDJysLV5r() {
        if (Wja3o2vx62() != null) {
            return this.o0000Oo0;
        }
        return null;
    }

    public final Wja3o2vx62 Wja3o2vx62() {
        String str = this.o0000OO0;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1468477611:
                if (str.equals("urn:scte:scte35:2014:bin")) {
                    c = 0;
                    break;
                }
                break;
            case -795945609:
                if (str.equals("https://aomedia.org/emsg/ID3")) {
                    c = 1;
                    break;
                }
                break;
            case 1303648457:
                if (str.equals(ID3_SCHEME_ID_APPLE)) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return SCTE35_FORMAT;
            case 1:
            case 2:
                return ID3_FORMAT;
            default:
                return null;
        }
    }

    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EventMessage.class != obj.getClass()) {
            return false;
        }
        EventMessage eventMessage = (EventMessage) obj;
        return this.o0000OOO == eventMessage.o0000OOO && this.o0000OOo == eventMessage.o0000OOo && C1919OooOo0o.HISPj7KHQ7(this.o0000OO0, eventMessage.o0000OO0) && C1919OooOo0o.HISPj7KHQ7(this.o0000OO, eventMessage.o0000OO) && Arrays.equals(this.o0000Oo0, eventMessage.o0000Oo0);
    }

    public final int hashCode() {
        if (this.hashCode == 0) {
            int i = 0;
            String str = this.o0000OO0;
            int hashCode2 = (IronSourceError.ERROR_NON_EXISTENT_INSTANCE + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.o0000OO;
            if (str2 != null) {
                i = str2.hashCode();
            }
            long j = this.o0000OOO;
            long j2 = this.o0000OOo;
            this.hashCode = Arrays.hashCode(this.o0000Oo0) + ((((((hashCode2 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31);
        }
        return this.hashCode;
    }

    public final String toString() {
        return "EMSG: scheme=" + this.o0000OO0 + ", id=" + this.o0000OOo + ", durationMs=" + this.o0000OOO + ", value=" + this.o0000OO;
    }

    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.o0000OO0);
        parcel.writeString(this.o0000OO);
        parcel.writeLong(this.o0000OOO);
        parcel.writeLong(this.o0000OOo);
        parcel.writeByteArray(this.o0000Oo0);
    }

    public EventMessage(Parcel parcel) {
        String readString = parcel.readString();
        int i = C1919OooOo0o.HISPj7KHQ7;
        this.o0000OO0 = readString;
        this.o0000OO = parcel.readString();
        this.o0000OOO = parcel.readLong();
        this.o0000OOo = parcel.readLong();
        this.o0000Oo0 = parcel.createByteArray();
    }
}
