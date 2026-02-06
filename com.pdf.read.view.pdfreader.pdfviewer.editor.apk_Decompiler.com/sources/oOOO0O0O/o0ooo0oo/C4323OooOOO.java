package oOOO0O0O.o0OOo0oO;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Collections;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOOO  reason: case insensitive filesystem */
public final class C4323OooOOO {
    private static final String TAG = "FlacStreamMetadata";
    public final int BsUTWEAMAI;
    public final int DxDJysLV5r;
    public final int HISPj7KHQ7;
    public final long OooO00o;
    public final C4324OooOOO0 OooO0O0;
    public final int OyIbF7L6XB;
    public final int R7N8DF4OVS;
    public final int SJowARcXwM;
    public final int Wja3o2vx62;
    public final int cWbN6pumKk;
    public final int eyd3OXAZgV;
    @Nullable
    private final Metadata metadata;

    public C4323OooOOO(byte[] bArr, int i) {
        C4641OooOoOO oooOoOO = new C4641OooOoOO(bArr, bArr.length);
        oooOoOO.OooO0OO(i * 8);
        this.HISPj7KHQ7 = oooOoOO.SJowARcXwM(16);
        this.Wja3o2vx62 = oooOoOO.SJowARcXwM(16);
        this.eyd3OXAZgV = oooOoOO.SJowARcXwM(24);
        this.DxDJysLV5r = oooOoOO.SJowARcXwM(24);
        int SJowARcXwM2 = oooOoOO.SJowARcXwM(20);
        this.BsUTWEAMAI = SJowARcXwM2;
        this.R7N8DF4OVS = R7N8DF4OVS(SJowARcXwM2);
        this.cWbN6pumKk = oooOoOO.SJowARcXwM(3) + 1;
        int SJowARcXwM3 = oooOoOO.SJowARcXwM(5) + 1;
        this.SJowARcXwM = SJowARcXwM3;
        this.OyIbF7L6XB = Wja3o2vx62(SJowARcXwM3);
        int SJowARcXwM4 = oooOoOO.SJowARcXwM(4);
        int SJowARcXwM5 = oooOoOO.SJowARcXwM(32);
        int i2 = C4650Oooo0o0.HISPj7KHQ7;
        this.OooO00o = ((((long) SJowARcXwM4) & 4294967295L) << 32) | (((long) SJowARcXwM5) & 4294967295L);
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

    public final Oooo000 DxDJysLV5r(byte[] bArr, Metadata metadata2) {
        bArr[4] = Byte.MIN_VALUE;
        int i = this.DxDJysLV5r;
        if (i <= 0) {
            i = -1;
        }
        Metadata BsUTWEAMAI2 = BsUTWEAMAI(metadata2);
        C4166OooOooo oooOooo = new C4166OooOooo();
        oooOooo.OoooOO0(MimeTypes.AUDIO_FLAC);
        oooOooo.Oooo0o(i);
        oooOooo.OooOo(this.cWbN6pumKk);
        oooOooo.o000oOoO(this.BsUTWEAMAI);
        oooOooo.Oooo0O0(Collections.singletonList(bArr));
        oooOooo.Oooo0oO(BsUTWEAMAI2);
        return new Oooo000(oooOooo);
    }

    public final C4323OooOOO HISPj7KHQ7(C4324OooOOO0 oooOOO0) {
        Metadata metadata2 = this.metadata;
        return new C4323OooOOO(this.HISPj7KHQ7, this.Wja3o2vx62, this.eyd3OXAZgV, this.DxDJysLV5r, this.BsUTWEAMAI, this.cWbN6pumKk, this.SJowARcXwM, this.OooO00o, oooOOO0, metadata2);
    }

    public final long eyd3OXAZgV() {
        long j = this.OooO00o;
        return j == 0 ? C.TIME_UNSET : (j * 1000000) / ((long) this.BsUTWEAMAI);
    }

    public C4323OooOOO(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, C4324OooOOO0 oooOOO0, Metadata metadata2) {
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
        this.OooO0O0 = oooOOO0;
        this.metadata = metadata2;
    }
}
