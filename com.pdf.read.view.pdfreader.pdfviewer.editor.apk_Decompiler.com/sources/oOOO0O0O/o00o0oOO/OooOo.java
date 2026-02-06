package oOOO0O0O.o00O0OoO;

import androidx.media3.common.Metadata;
import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.OooOOOO;

public final class OooOo {
    private static final String TAG = "FlacStreamMetadata";
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final long OooO00o;
    public final C2191OooOo0o OooO0O0;
    public final int OyIbF7L6XB;
    public final int R7N8DF4OVS;
    public final int SJowARcXwM;
    public final int Wja3o2vx62;
    public final int cWbN6pumKk;
    public final int eyd3OXAZgV;
    private final Metadata metadata;

    public OooOo(byte[] bArr, int i) {
        OooOOOO oooOOOO = new OooOOOO(bArr, bArr.length);
        oooOOOO.OooO0o0(i * 8);
        this.HISPj7KHQ7 = oooOOOO.SJowARcXwM(16);
        this.Wja3o2vx62 = oooOOOO.SJowARcXwM(16);
        this.eyd3OXAZgV = oooOOOO.SJowARcXwM(24);
        this.DxDJysLV5r = oooOOOO.SJowARcXwM(24);
        int SJowARcXwM2 = oooOOOO.SJowARcXwM(20);
        this.BsUTWEAMAI = SJowARcXwM2;
        this.R7N8DF4OVS = R7N8DF4OVS(SJowARcXwM2);
        this.cWbN6pumKk = oooOOOO.SJowARcXwM(3) + 1;
        int SJowARcXwM3 = oooOOOO.SJowARcXwM(5) + 1;
        this.SJowARcXwM = SJowARcXwM3;
        this.OyIbF7L6XB = Wja3o2vx62(SJowARcXwM3);
        this.OooO00o = oooOOOO.OooO00o(36);
        this.OooO0O0 = null;
        this.metadata = null;
    }

    public static int R7N8DF4OVS(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public static int Wja3o2vx62(int i) {
        if (i == 8) {
            return 1;
        }
        if (i == 12) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i != 20) {
            return i != 24 ? -1 : 6;
        }
        return 5;
    }

    public final Metadata BsUTWEAMAI(Metadata metadata2) {
        Metadata metadata3 = this.metadata;
        return metadata3 == null ? metadata2 : metadata3.eyd3OXAZgV(metadata2);
    }

    public final Wja3o2vx62 DxDJysLV5r(byte[] bArr, Metadata metadata2) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.DxDJysLV5r;
        if (i <= 0) {
            i = -1;
        }
        Metadata BsUTWEAMAI2 = BsUTWEAMAI(metadata2);
        OooOO0O oooOO0O = new OooOO0O();
        oooOO0O.OooooOo(MimeTypes.AUDIO_FLAC);
        oooOO0O.OoooOOO(i);
        oooOO0O.OooOooo(this.cWbN6pumKk);
        oooOO0O.Oooooo0(this.BsUTWEAMAI);
        oooOO0O.OoooOoO(C1919OooOo0o.OooOO0o(this.SJowARcXwM));
        oooOO0O.OoooO0O(Collections.singletonList(bArr));
        oooOO0O.OoooOo0(BsUTWEAMAI2);
        return new Wja3o2vx62(oooOO0O);
    }

    public final OooOo HISPj7KHQ7(C2191OooOo0o oooOo0o) {
        Metadata metadata2 = this.metadata;
        return new OooOo(this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV, this.DxDJysLV5r, this.BsUTWEAMAI, this.cWbN6pumKk, this.SJowARcXwM, this.OooO00o, oooOo0o, metadata2);
    }

    public final long eyd3OXAZgV() {
        long j = this.OooO00o;
        return j == 0 ? C.TIME_UNSET : (j * 1000000) / ((long) this.BsUTWEAMAI);
    }

    public OooOo(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, C2191OooOo0o oooOo0o, Metadata metadata2) {
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = i2;
        this.eyd3OXAZgV = i3;
        this.DxDJysLV5r = i4;
        this.BsUTWEAMAI = i5;
        this.R7N8DF4OVS = R7N8DF4OVS(i5);
        this.cWbN6pumKk = i6;
        this.SJowARcXwM = i7;
        this.OyIbF7L6XB = Wja3o2vx62(i7);
        this.OooO00o = j;
        this.OooO0O0 = oooOo0o;
        this.metadata = metadata2;
    }
}
