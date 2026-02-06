package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0oO.C4308BsUTWEAMAI;
import oOOO0O0O.o0OOo0oO.C4309DxDJysLV5r;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4649Oooo0OO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoOo.OooOOo  reason: case insensitive filesystem */
public final class C4426OooOOo implements C4308BsUTWEAMAI {
    private final C4643OooOoo0 packetBuffer = new C4643OooOoo0();
    private final C4649Oooo0OO scrTimestampAdjuster;

    public C4426OooOOo(C4649Oooo0OO oooo0OO) {
        this.scrTimestampAdjuster = oooo0OO;
    }

    public final void HISPj7KHQ7() {
        C4643OooOoo0 oooOoo0 = this.packetBuffer;
        byte[] bArr = C4650Oooo0o0.R7N8DF4OVS;
        oooOoo0.getClass();
        oooOoo0.OooOoO0(bArr, bArr.length);
    }

    public final C4309DxDJysLV5r Wja3o2vx62(C4318OooO0oO oooO0oO, long j) {
        int DxDJysLV5r;
        C4309DxDJysLV5r dxDJysLV5r;
        long position = oooO0oO.getPosition();
        int min = (int) Math.min(20000, oooO0oO.getLength() - position);
        this.packetBuffer.OooOo(min);
        oooO0oO.peekFully(this.packetBuffer.DxDJysLV5r(), 0, min);
        C4643OooOoo0 oooOoo0 = this.packetBuffer;
        int i = -1;
        int i2 = -1;
        long j2 = -9223372036854775807L;
        while (oooOoo0.HISPj7KHQ7() >= 4) {
            if (C4428OooOOoo.DxDJysLV5r(oooOoo0.BsUTWEAMAI(), oooOoo0.DxDJysLV5r()) != 442) {
                oooOoo0.OooOoo0(1);
            } else {
                oooOoo0.OooOoo0(4);
                long cWbN6pumKk = C4431OooOo00.cWbN6pumKk(oooOoo0);
                if (cWbN6pumKk != C.TIME_UNSET) {
                    long Wja3o2vx62 = this.scrTimestampAdjuster.Wja3o2vx62(cWbN6pumKk);
                    if (Wja3o2vx62 > j) {
                        if (j2 == C.TIME_UNSET) {
                            return new C4309DxDJysLV5r(-1, Wja3o2vx62, position);
                        }
                        dxDJysLV5r = new C4309DxDJysLV5r(0, C.TIME_UNSET, position + ((long) i2));
                    } else if (100000 + Wja3o2vx62 > j) {
                        dxDJysLV5r = new C4309DxDJysLV5r(0, C.TIME_UNSET, position + ((long) oooOoo0.BsUTWEAMAI()));
                    } else {
                        i2 = oooOoo0.BsUTWEAMAI();
                        j2 = Wja3o2vx62;
                    }
                    return dxDJysLV5r;
                }
                int R7N8DF4OVS = oooOoo0.R7N8DF4OVS();
                if (oooOoo0.HISPj7KHQ7() >= 10) {
                    oooOoo0.OooOoo0(9);
                    int OooOOOo = oooOoo0.OooOOOo() & 7;
                    if (oooOoo0.HISPj7KHQ7() >= OooOOOo) {
                        oooOoo0.OooOoo0(OooOOOo);
                        if (oooOoo0.HISPj7KHQ7() >= 4) {
                            if (C4428OooOOoo.DxDJysLV5r(oooOoo0.BsUTWEAMAI(), oooOoo0.DxDJysLV5r()) == 443) {
                                oooOoo0.OooOoo0(4);
                                int OooOo0O = oooOoo0.OooOo0O();
                                if (oooOoo0.HISPj7KHQ7() < OooOo0O) {
                                    oooOoo0.OooOoOO(R7N8DF4OVS);
                                } else {
                                    oooOoo0.OooOoo0(OooOo0O);
                                }
                            }
                            while (true) {
                                if (oooOoo0.HISPj7KHQ7() < 4 || (DxDJysLV5r = C4428OooOOoo.DxDJysLV5r(oooOoo0.BsUTWEAMAI(), oooOoo0.DxDJysLV5r())) == 442 || DxDJysLV5r == 441 || (DxDJysLV5r >>> 8) != 1) {
                                    break;
                                }
                                oooOoo0.OooOoo0(4);
                                if (oooOoo0.HISPj7KHQ7() < 2) {
                                    oooOoo0.OooOoOO(R7N8DF4OVS);
                                    break;
                                }
                                oooOoo0.OooOoOO(Math.min(oooOoo0.R7N8DF4OVS(), oooOoo0.BsUTWEAMAI() + oooOoo0.OooOo0O()));
                            }
                        } else {
                            oooOoo0.OooOoOO(R7N8DF4OVS);
                        }
                    } else {
                        oooOoo0.OooOoOO(R7N8DF4OVS);
                    }
                } else {
                    oooOoo0.OooOoOO(R7N8DF4OVS);
                }
                i = oooOoo0.BsUTWEAMAI();
            }
        }
        return j2 != C.TIME_UNSET ? new C4309DxDJysLV5r(-2, j2, position + ((long) i)) : C4309DxDJysLV5r.HISPj7KHQ7;
    }
}
