package oOOO0O0O.o00OOO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1918OooOo0O;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2172OooO0O0;
import oOOO0O0O.o00O0OoO.C2173OooO0OO;
import oOOO0O0O.o00O0OoO.C2187OooOOo0;

/* renamed from: oOOO0O0O.o00OOO.OooOo0O  reason: case insensitive filesystem */
public final class C2306OooOo0O implements C2173OooO0OO {
    private final C1913OooOOOo packetBuffer = new C1913OooOOOo();
    private final C1918OooOo0O scrTimestampAdjuster;

    public C2306OooOo0O(C1918OooOo0O oooOo0O) {
        this.scrTimestampAdjuster = oooOo0O;
    }

    public final void HISPj7KHQ7() {
        C1913OooOOOo oooOOOo = this.packetBuffer;
        byte[] bArr = C1919OooOo0o.R7N8DF4OVS;
        oooOOOo.getClass();
        oooOOOo.OooOoo0(bArr, bArr.length);
    }

    public final C2172OooO0O0 Wja3o2vx62(C2187OooOOo0 oooOOo0, long j) {
        int DxDJysLV5r;
        C2172OooO0O0 oooO0O0;
        long position = oooOOo0.getPosition();
        int min = (int) Math.min(20000, oooOOo0.getLength() - position);
        this.packetBuffer.OooOoOO(min);
        oooOOo0.peekFully(this.packetBuffer.DxDJysLV5r(), 0, min);
        C1913OooOOOo oooOOOo = this.packetBuffer;
        int i = -1;
        int i2 = -1;
        long j2 = -9223372036854775807L;
        while (oooOOOo.HISPj7KHQ7() >= 4) {
            if (C2307OooOo0o.DxDJysLV5r(oooOOOo.BsUTWEAMAI(), oooOOOo.DxDJysLV5r()) != 442) {
                oooOOOo.OooOooo(1);
            } else {
                oooOOOo.OooOooo(4);
                long cWbN6pumKk = OooOo.cWbN6pumKk(oooOOOo);
                if (cWbN6pumKk != C.TIME_UNSET) {
                    long Wja3o2vx62 = this.scrTimestampAdjuster.Wja3o2vx62(cWbN6pumKk);
                    if (Wja3o2vx62 > j) {
                        if (j2 == C.TIME_UNSET) {
                            return new C2172OooO0O0(-1, Wja3o2vx62, position);
                        }
                        oooO0O0 = new C2172OooO0O0(0, C.TIME_UNSET, position + ((long) i2));
                    } else if (100000 + Wja3o2vx62 > j) {
                        oooO0O0 = new C2172OooO0O0(0, C.TIME_UNSET, position + ((long) oooOOOo.BsUTWEAMAI()));
                    } else {
                        i2 = oooOOOo.BsUTWEAMAI();
                        j2 = Wja3o2vx62;
                    }
                    return oooO0O0;
                }
                int R7N8DF4OVS = oooOOOo.R7N8DF4OVS();
                if (oooOOOo.HISPj7KHQ7() >= 10) {
                    oooOOOo.OooOooo(9);
                    int OooOOo = oooOOOo.OooOOo() & 7;
                    if (oooOOOo.HISPj7KHQ7() >= OooOOo) {
                        oooOOOo.OooOooo(OooOOo);
                        if (oooOOOo.HISPj7KHQ7() >= 4) {
                            if (C2307OooOo0o.DxDJysLV5r(oooOOOo.BsUTWEAMAI(), oooOOOo.DxDJysLV5r()) == 443) {
                                oooOOOo.OooOooo(4);
                                int OooOo = oooOOOo.OooOo();
                                if (oooOOOo.HISPj7KHQ7() < OooOo) {
                                    oooOOOo.OooOooO(R7N8DF4OVS);
                                } else {
                                    oooOOOo.OooOooo(OooOo);
                                }
                            }
                            while (true) {
                                if (oooOOOo.HISPj7KHQ7() < 4 || (DxDJysLV5r = C2307OooOo0o.DxDJysLV5r(oooOOOo.BsUTWEAMAI(), oooOOOo.DxDJysLV5r())) == 442 || DxDJysLV5r == 441 || (DxDJysLV5r >>> 8) != 1) {
                                    break;
                                }
                                oooOOOo.OooOooo(4);
                                if (oooOOOo.HISPj7KHQ7() < 2) {
                                    oooOOOo.OooOooO(R7N8DF4OVS);
                                    break;
                                }
                                oooOOOo.OooOooO(Math.min(oooOOOo.R7N8DF4OVS(), oooOOOo.BsUTWEAMAI() + oooOOOo.OooOo()));
                            }
                        } else {
                            oooOOOo.OooOooO(R7N8DF4OVS);
                        }
                    } else {
                        oooOOOo.OooOooO(R7N8DF4OVS);
                    }
                } else {
                    oooOOOo.OooOooO(R7N8DF4OVS);
                }
                i = oooOOOo.BsUTWEAMAI();
            }
        }
        return j2 != C.TIME_UNSET ? new C2172OooO0O0(-2, j2, position + ((long) i)) : C2172OooO0O0.HISPj7KHQ7;
    }
}
