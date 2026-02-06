package oOOO0O0O.o00OOO;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2168DxDJysLV5r;
import oOOO0O0O.o00O0OoO.C2178OooO0oo;
import oOOO0O0O.o00O0OoO.C2185OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;
import oOOO0O0O.o00O0OoO.C2201Oooo00o;
import oOOO0O0O.o00O0OoO.C2202Oooo0O0;

public final class HISPj7KHQ7 implements C2185OooOOOo {
    private static final int AC3_SYNC_WORD = 2935;
    private static final int MAX_SNIFF_BYTES = 8192;
    private static final int MAX_SYNC_FRAME_SIZE = 2786;
    private final Wja3o2vx62 reader = new Wja3o2vx62();
    private final C1913OooOOOo sampleData = new C1913OooOOOo((int) MAX_SYNC_FRAME_SIZE);
    private boolean startedPacket;

    public final boolean R7N8DF4OVS(C2187OooOOo0 oooOOo0) {
        C2178OooO0oo oooO0oo;
        int i;
        C1913OooOOOo oooOOOo = new C1913OooOOOo(10);
        int i2 = 0;
        while (true) {
            oooO0oo = (C2178OooO0oo) oooOOo0;
            oooO0oo.peekFully(oooOOOo.DxDJysLV5r(), 0, 10, false);
            oooOOOo.OooOooO(0);
            if (oooOOOo.OooOo0() != 4801587) {
                break;
            }
            oooOOOo.OooOooo(3);
            int OooOOo0 = oooOOOo.OooOOo0();
            i2 += OooOOo0 + 10;
            oooO0oo.advancePeekPosition(OooOOo0, false);
        }
        oooO0oo.resetPeekPosition();
        oooO0oo.advancePeekPosition(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            oooO0oo.peekFully(oooOOOo.DxDJysLV5r(), 0, 6, false);
            oooOOOo.OooOooO(0);
            if (oooOOOo.OooOo() != AC3_SYNC_WORD) {
                oooO0oo.resetPeekPosition();
                i4++;
                if (i4 - i2 >= 8192) {
                    return false;
                }
                oooO0oo.advancePeekPosition(i4, false);
                i3 = 0;
            } else {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
                if (DxDJysLV5r.length < 6) {
                    i = -1;
                } else if (((DxDJysLV5r[5] & 248) >> 3) > 10) {
                    i = ((((DxDJysLV5r[2] & 7) << 8) | (DxDJysLV5r[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) + 1) * 2;
                } else {
                    byte b2 = DxDJysLV5r[4];
                    i = C2168DxDJysLV5r.HISPj7KHQ7((b2 & 192) >> 6, b2 & 63);
                }
                if (i == -1) {
                    return false;
                }
                oooO0oo.advancePeekPosition(i - 6, false);
            }
        }
    }

    public final int Wja3o2vx62(C2187OooOOo0 oooOOo0, C2201Oooo00o oooo00o) {
        int read = oooOOo0.read(this.sampleData.DxDJysLV5r(), 0, MAX_SYNC_FRAME_SIZE);
        if (read == -1) {
            return -1;
        }
        this.sampleData.OooOooO(0);
        this.sampleData.OooOoo(read);
        if (!this.startedPacket) {
            this.reader.eyd3OXAZgV(4, 0);
            this.startedPacket = true;
        }
        this.reader.Wja3o2vx62(this.sampleData);
        return 0;
    }

    public final void eyd3OXAZgV(C2186OooOOo oooOOo) {
        this.reader.BsUTWEAMAI(oooOOo, new C2319Oooo0o(0, 1));
        oooOOo.endTracks();
        oooOOo.SJowARcXwM(new C2202Oooo0O0(C.TIME_UNSET));
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.startedPacket = false;
        this.reader.seek();
    }
}
