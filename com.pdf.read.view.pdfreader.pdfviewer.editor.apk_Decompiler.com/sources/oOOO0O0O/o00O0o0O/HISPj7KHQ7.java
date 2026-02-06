package oOOO0O0O.o00O0o0O;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2172OooO0O0;
import oOOO0O0O.o00O0OoO.C2173OooO0OO;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.OooOo;
import oOOO0O0O.o00O0OoO.OooOo00;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class HISPj7KHQ7 implements C2173OooO0OO {
    private final OooOo flacStreamMetadata;
    private final int frameStartMarker;
    private final OooOo00 sampleNumberHolder = new Object();

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o00O0OoO.OooOo00, java.lang.Object] */
    public HISPj7KHQ7(OooOo oooOo, int i) {
        this.flacStreamMetadata = oooOo;
        this.frameStartMarker = i;
    }

    public final C2172OooO0O0 Wja3o2vx62(C2187OooOOo0 oooOOo0, long j) {
        long position = oooOOo0.getPosition();
        long eyd3OXAZgV = eyd3OXAZgV(oooOOo0);
        long peekPosition = oooOOo0.getPeekPosition();
        oooOOo0.advancePeekPosition(Math.max(6, this.flacStreamMetadata.eyd3OXAZgV));
        long eyd3OXAZgV2 = eyd3OXAZgV(oooOOo0);
        return (eyd3OXAZgV > j || eyd3OXAZgV2 <= j) ? eyd3OXAZgV2 <= j ? new C2172OooO0O0(-2, eyd3OXAZgV2, oooOOo0.getPeekPosition()) : new C2172OooO0O0(-1, eyd3OXAZgV, position) : new C2172OooO0O0(0, C.TIME_UNSET, peekPosition);
    }

    public final long eyd3OXAZgV(C2187OooOOo0 oooOOo0) {
        int HISPj7KHQ7;
        while (oooOOo0.getPeekPosition() < oooOOo0.getLength() - 6) {
            OooOo oooOo = this.flacStreamMetadata;
            int i = this.frameStartMarker;
            OooOo00 oooOo00 = this.sampleNumberHolder;
            long peekPosition = oooOOo0.getPeekPosition();
            byte[] bArr = new byte[2];
            int i2 = 0;
            oooOOo0.peekFully(bArr, 0, 2);
            if ((((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) != i) {
                oooOOo0.resetPeekPosition();
                oooOOo0.advancePeekPosition((int) (peekPosition - oooOOo0.getPosition()));
            } else {
                C1913OooOOOo oooOOOo = new C1913OooOOOo(16);
                System.arraycopy(bArr, 0, oooOOOo.DxDJysLV5r(), 0, 2);
                byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
                while (i2 < 14 && (HISPj7KHQ7 = oooOOo0.HISPj7KHQ7(2 + i2, 14 - i2, DxDJysLV5r)) != -1) {
                    i2 += HISPj7KHQ7;
                }
                oooOOOo.OooOoo(i2);
                oooOOo0.resetPeekPosition();
                oooOOo0.advancePeekPosition((int) (peekPosition - oooOOo0.getPosition()));
                i2 = C8368OooOo0o.OooOOO(oooOOOo, oooOo, i, oooOo00);
            }
            if (i2 != 0) {
                break;
            }
            oooOOo0.advancePeekPosition(1);
        }
        if (oooOOo0.getPeekPosition() < oooOOo0.getLength() - 6) {
            return this.sampleNumberHolder.HISPj7KHQ7;
        }
        oooOOo0.advancePeekPosition((int) (oooOOo0.getLength() - oooOOo0.getPeekPosition()));
        return this.flacStreamMetadata.OooO00o;
    }
}
