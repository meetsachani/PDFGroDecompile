package oOOO0O0O.o00OOO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2172OooO0O0;
import oOOO0O0O.o00O0OoO.C2173OooO0OO;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;

/* renamed from: oOOO0O0O.o00OOO.OooOooO  reason: case insensitive filesystem */
public final class C2313OooOooO implements C2173OooO0OO {
    private final C1913OooOOOo packetBuffer = new C1913OooOOOo();
    private final int pcrPid;
    private final C1918OooOo0O pcrTimestampAdjuster;
    private final int timestampSearchBytes;

    public C2313OooOooO(int i, C1918OooOo0O oooOo0O, int i2) {
        this.pcrPid = i;
        this.pcrTimestampAdjuster = oooOo0O;
        this.timestampSearchBytes = i2;
    }

    public final void HISPj7KHQ7() {
        C1913OooOOOo oooOOOo = this.packetBuffer;
        byte[] bArr = C1919OooOo0o.R7N8DF4OVS;
        oooOOOo.getClass();
        oooOOOo.OooOoo0(bArr, bArr.length);
    }

    public final C2172OooO0O0 Wja3o2vx62(C2187OooOOo0 oooOOo0, long j) {
        long position = oooOOo0.getPosition();
        int min = (int) Math.min((long) this.timestampSearchBytes, oooOOo0.getLength() - position);
        this.packetBuffer.OooOoOO(min);
        oooOOo0.peekFully(this.packetBuffer.DxDJysLV5r(), 0, min);
        C1913OooOOOo oooOOOo = this.packetBuffer;
        int R7N8DF4OVS = oooOOOo.R7N8DF4OVS();
        long j2 = -1;
        long j3 = -1;
        long j4 = C.TIME_UNSET;
        while (oooOOOo.HISPj7KHQ7() >= 188) {
            byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
            int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
            while (BsUTWEAMAI < R7N8DF4OVS && DxDJysLV5r[BsUTWEAMAI] != 71) {
                BsUTWEAMAI++;
            }
            int i = BsUTWEAMAI + 188;
            if (i > R7N8DF4OVS) {
                break;
            }
            long Oooo0oo = C6887OooO0oo.Oooo0oo(oooOOOo, BsUTWEAMAI, this.pcrPid);
            if (Oooo0oo != C.TIME_UNSET) {
                long Wja3o2vx62 = this.pcrTimestampAdjuster.Wja3o2vx62(Oooo0oo);
                if (Wja3o2vx62 > j) {
                    return j4 == C.TIME_UNSET ? new C2172OooO0O0(-1, Wja3o2vx62, position) : new C2172OooO0O0(0, C.TIME_UNSET, position + j3);
                }
                if (100000 + Wja3o2vx62 > j) {
                    return new C2172OooO0O0(0, C.TIME_UNSET, position + ((long) BsUTWEAMAI));
                }
                j4 = Wja3o2vx62;
                j3 = (long) BsUTWEAMAI;
            }
            oooOOOo.OooOooO(i);
            j2 = (long) i;
        }
        return j4 != C.TIME_UNSET ? new C2172OooO0O0(-2, j4, position + j2) : C2172OooO0O0.HISPj7KHQ7;
    }
}
