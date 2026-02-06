package oOOO0O0O.o0OOoOo;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0oO.C4312OooO00o;
import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4329OooOOoo;
import oOOO0O0O.o0OOo0oO.C4331OooOo0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C4451eyd3OXAZgV implements C4316OooO0o {
    private static final int FRAME_HEADER_SIZE = 7;
    private static final int MAX_SNIFF_BYTES = 8192;
    private static final int READ_BUFFER_SIZE = 16384;
    private final C4408DxDJysLV5r reader = new C4408DxDJysLV5r((String) null);
    private final C4643OooOoo0 sampleData = new C4643OooOoo0(16384);
    private boolean startedPacket;

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        C4312OooO00o oooO00o;
        int i;
        C4643OooOoo0 oooOoo0 = new C4643OooOoo0(10);
        int i2 = 0;
        while (true) {
            oooO00o = (C4312OooO00o) oooO0oO;
            oooO00o.peekFully(oooOoo0.DxDJysLV5r(), 0, 10, false);
            oooOoo0.OooOoOO(0);
            if (oooOoo0.OooOOoo() != 4801587) {
                break;
            }
            oooOoo0.OooOoo0(3);
            int OooOOOO = oooOoo0.OooOOOO();
            i2 += OooOOOO + 10;
            oooO00o.advancePeekPosition(OooOOOO, false);
        }
        oooO00o.resetPeekPosition();
        oooO00o.advancePeekPosition(i2, false);
        int i3 = 0;
        int i4 = i2;
        while (true) {
            int i5 = 7;
            oooO00o.peekFully(oooOoo0.DxDJysLV5r(), 0, 7, false);
            oooOoo0.OooOoOO(0);
            int OooOo0O = oooOoo0.OooOo0O();
            if (OooOo0O == 44096 || OooOo0O == 44097) {
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
                if (DxDJysLV5r.length < 7) {
                    i = -1;
                } else {
                    byte b2 = ((DxDJysLV5r[2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (DxDJysLV5r[3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    if (b2 == 65535) {
                        b2 = ((DxDJysLV5r[4] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((DxDJysLV5r[5] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | (DxDJysLV5r[6] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                    } else {
                        i5 = 4;
                    }
                    if (OooOo0O == 44097) {
                        i5 += 2;
                    }
                    i = b2 + i5;
                }
                if (i == -1) {
                    return false;
                }
                oooO00o.advancePeekPosition(i - 7, false);
            } else {
                oooO00o.resetPeekPosition();
                i4++;
                if (i4 - i2 >= 8192) {
                    return false;
                }
                oooO00o.advancePeekPosition(i4, false);
                i3 = 0;
            }
        }
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.reader.Wja3o2vx62(oooO0oo, new Oooo0(0, 1));
        oooO0oo.endTracks();
        oooO0oo.BsUTWEAMAI(new C4331OooOo0(C.TIME_UNSET));
    }

    public final int eyd3OXAZgV(C4318OooO0oO oooO0oO, C4329OooOOoo oooOOoo) {
        int read = oooO0oO.read(this.sampleData.DxDJysLV5r(), 0, 16384);
        if (read == -1) {
            return -1;
        }
        this.sampleData.OooOoOO(0);
        this.sampleData.OooOoO(read);
        if (!this.startedPacket) {
            this.reader.eyd3OXAZgV(4, 0);
            this.startedPacket = true;
        }
        this.reader.HISPj7KHQ7(this.sampleData);
        return 0;
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.startedPacket = false;
        this.reader.seek();
    }
}
