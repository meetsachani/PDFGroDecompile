package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV;
import oOOO0O0O.o0OOo0oO.C4308BsUTWEAMAI;
import oOOO0O0O.o0OOo0oO.C4309DxDJysLV5r;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOo.OooOoOO  reason: case insensitive filesystem */
public final class C4436OooOoOO implements C4308BsUTWEAMAI {
    private final C4643OooOoo0 packetBuffer = new C4643OooOoo0();
    private final int pcrPid;
    private final C4649Oooo0OO pcrTimestampAdjuster;
    private final int timestampSearchBytes;

    public C4436OooOoOO(int i, C4649Oooo0OO oooo0OO, int i2) {
        this.pcrPid = i;
        this.pcrTimestampAdjuster = oooo0OO;
        this.timestampSearchBytes = i2;
    }

    public final void HISPj7KHQ7() {
        C4643OooOoo0 oooOoo0 = this.packetBuffer;
        byte[] bArr = C4650Oooo0o0.R7N8DF4OVS;
        oooOoo0.getClass();
        oooOoo0.OooOoO0(bArr, bArr.length);
    }

    public final C4309DxDJysLV5r Wja3o2vx62(C4318OooO0oO oooO0oO, long j) {
        long position = oooO0oO.getPosition();
        int min = (int) Math.min((long) this.timestampSearchBytes, oooO0oO.getLength() - position);
        this.packetBuffer.OooOo(min);
        oooO0oO.peekFully(this.packetBuffer.DxDJysLV5r(), 0, min);
        C4643OooOoo0 oooOoo0 = this.packetBuffer;
        int R7N8DF4OVS = oooOoo0.R7N8DF4OVS();
        long j2 = -1;
        long j3 = -1;
        long j4 = C.TIME_UNSET;
        while (oooOoo0.HISPj7KHQ7() >= 188) {
            byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
            int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
            while (BsUTWEAMAI < R7N8DF4OVS && DxDJysLV5r[BsUTWEAMAI] != 71) {
                BsUTWEAMAI++;
            }
            int i = BsUTWEAMAI + 188;
            if (i > R7N8DF4OVS) {
                break;
            }
            long OooOOoo = eyd3OXAZgV.OooOOoo(oooOoo0, BsUTWEAMAI, this.pcrPid);
            if (OooOOoo != C.TIME_UNSET) {
                long Wja3o2vx62 = this.pcrTimestampAdjuster.Wja3o2vx62(OooOOoo);
                if (Wja3o2vx62 > j) {
                    return j4 == C.TIME_UNSET ? new C4309DxDJysLV5r(-1, Wja3o2vx62, position) : new C4309DxDJysLV5r(0, C.TIME_UNSET, position + j3);
                }
                if (100000 + Wja3o2vx62 > j) {
                    return new C4309DxDJysLV5r(0, C.TIME_UNSET, position + ((long) BsUTWEAMAI));
                }
                j4 = Wja3o2vx62;
                j3 = (long) BsUTWEAMAI;
            }
            oooOoo0.OooOoOO(i);
            j2 = (long) i;
        }
        return j4 != C.TIME_UNSET ? new C4309DxDJysLV5r(-2, j4, position + j2) : C4309DxDJysLV5r.HISPj7KHQ7;
    }
}
