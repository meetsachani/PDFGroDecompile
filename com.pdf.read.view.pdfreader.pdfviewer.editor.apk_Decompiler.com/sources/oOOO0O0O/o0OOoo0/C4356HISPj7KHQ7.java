package oOOO0O0O.o0OOoO0;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o0OOo0oO.C4308BsUTWEAMAI;
import oOOO0O0O.o0OOo0oO.C4309DxDJysLV5r;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4320OooOO0;
import oOOO0O0O.o0OOo0oO.C4323OooOOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4356HISPj7KHQ7 implements C4308BsUTWEAMAI {
    private final C4323OooOOO flacStreamMetadata;
    private final int frameStartMarker;
    private final C4320OooOO0 sampleNumberHolder = new Object();

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.o0OOo0oO.OooOO0, java.lang.Object] */
    public C4356HISPj7KHQ7(C4323OooOOO oooOOO, int i) {
        this.flacStreamMetadata = oooOOO;
        this.frameStartMarker = i;
    }

    public final C4309DxDJysLV5r Wja3o2vx62(C4318OooO0oO oooO0oO, long j) {
        long position = oooO0oO.getPosition();
        long eyd3OXAZgV = eyd3OXAZgV(oooO0oO);
        long peekPosition = oooO0oO.getPeekPosition();
        oooO0oO.advancePeekPosition(Math.max(6, this.flacStreamMetadata.eyd3OXAZgV));
        long eyd3OXAZgV2 = eyd3OXAZgV(oooO0oO);
        return (eyd3OXAZgV > j || eyd3OXAZgV2 <= j) ? eyd3OXAZgV2 <= j ? new C4309DxDJysLV5r(-2, eyd3OXAZgV2, oooO0oO.getPeekPosition()) : new C4309DxDJysLV5r(-1, eyd3OXAZgV, position) : new C4309DxDJysLV5r(0, C.TIME_UNSET, peekPosition);
    }

    public final long eyd3OXAZgV(C4318OooO0oO oooO0oO) {
        int HISPj7KHQ7;
        while (oooO0oO.getPeekPosition() < oooO0oO.getLength() - 6) {
            C4323OooOOO oooOOO = this.flacStreamMetadata;
            int i = this.frameStartMarker;
            C4320OooOO0 oooOO0 = this.sampleNumberHolder;
            long peekPosition = oooO0oO.getPeekPosition();
            byte[] bArr = new byte[2];
            int i2 = 0;
            oooO0oO.peekFully(bArr, 0, 2);
            if ((((bArr[0] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (bArr[1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) != i) {
                oooO0oO.resetPeekPosition();
                oooO0oO.advancePeekPosition((int) (peekPosition - oooO0oO.getPosition()));
            } else {
                C4643OooOoo0 oooOoo0 = new C4643OooOoo0(16);
                System.arraycopy(bArr, 0, oooOoo0.DxDJysLV5r(), 0, 2);
                byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
                while (i2 < 14 && (HISPj7KHQ7 = oooO0oO.HISPj7KHQ7(2 + i2, 14 - i2, DxDJysLV5r)) != -1) {
                    i2 += HISPj7KHQ7;
                }
                oooOoo0.OooOoO(i2);
                oooO0oO.resetPeekPosition();
                oooO0oO.advancePeekPosition((int) (peekPosition - oooO0oO.getPosition()));
                i2 = Wja3o2vx62.OooO(oooOoo0, oooOOO, i, oooOO0);
            }
            if (i2 != 0) {
                break;
            }
            oooO0oO.advancePeekPosition(1);
        }
        if (oooO0oO.getPeekPosition() < oooO0oO.getLength() - 6) {
            return this.sampleNumberHolder.HISPj7KHQ7;
        }
        oooO0oO.advancePeekPosition((int) (oooO0oO.getLength() - oooO0oO.getPeekPosition()));
        return this.flacStreamMetadata.OooO00o;
    }
}
