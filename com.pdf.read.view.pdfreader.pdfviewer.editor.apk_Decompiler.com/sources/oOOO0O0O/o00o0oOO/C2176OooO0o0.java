package oOOO0O0O.o00O0OoO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.OooO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0OoO.OooO0o0  reason: case insensitive filesystem */
public abstract class C2176OooO0o0 {
    private static final int COUNTRY_CODE = 181;
    private static final int PAYLOAD_TYPE_CC = 4;
    private static final int PROVIDER_CODE_ATSC = 49;
    private static final int PROVIDER_CODE_DIRECTV = 47;
    private static final String TAG = "CeaUtil";

    public static void HISPj7KHQ7(long j, C1913OooOOOo oooOOOo, C2210OoooO00[] ooooO00Arr) {
        int i;
        while (true) {
            boolean z = true;
            if (oooOOOo.HISPj7KHQ7() > 1) {
                int i2 = 0;
                while (true) {
                    if (oooOOOo.HISPj7KHQ7() != 0) {
                        int OooOOo = oooOOOo.OooOOo();
                        i2 += OooOOo;
                        if (OooOOo != 255) {
                            i = i2;
                            break;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                int i3 = 0;
                while (true) {
                    if (oooOOOo.HISPj7KHQ7() != 0) {
                        int OooOOo2 = oooOOOo.OooOOo();
                        i3 += OooOOo2;
                        if (OooOOo2 != 255) {
                            break;
                        }
                    } else {
                        i3 = -1;
                        break;
                    }
                }
                int BsUTWEAMAI = oooOOOo.BsUTWEAMAI() + i3;
                if (i3 == -1 || i3 > oooOOOo.HISPj7KHQ7()) {
                    OooO.R7N8DF4OVS(TAG, "Skipping remainder of malformed SEI NAL unit.");
                    BsUTWEAMAI = oooOOOo.R7N8DF4OVS();
                } else if (i == 4 && i3 >= 8) {
                    int OooOOo3 = oooOOOo.OooOOo();
                    int OooOo = oooOOOo.OooOo();
                    int OooO0OO = OooOo == 49 ? oooOOOo.OooO0OO() : 0;
                    int OooOOo4 = oooOOOo.OooOOo();
                    if (OooOo == 47) {
                        oooOOOo.OooOooo(1);
                    }
                    boolean z2 = OooOOo3 == COUNTRY_CODE && (OooOo == 49 || OooOo == 47) && OooOOo4 == 3;
                    if (OooOo == 49) {
                        if (OooO0OO != 1195456820) {
                            z = false;
                        }
                        z2 &= z;
                    }
                    if (z2) {
                        Wja3o2vx62(j, oooOOOo, ooooO00Arr);
                    }
                }
                oooOOOo.OooOooO(BsUTWEAMAI);
            } else {
                return;
            }
        }
    }

    public static void Wja3o2vx62(long j, C1913OooOOOo oooOOOo, C2210OoooO00[] ooooO00Arr) {
        C1913OooOOOo oooOOOo2 = oooOOOo;
        C2210OoooO00[] ooooO00Arr2 = ooooO00Arr;
        int OooOOo = oooOOOo.OooOOo();
        if ((OooOOo & 64) != 0) {
            oooOOOo2.OooOooo(1);
            int i = (OooOOo & 31) * 3;
            int BsUTWEAMAI = oooOOOo.BsUTWEAMAI();
            for (C2210OoooO00 ooooO00 : ooooO00Arr2) {
                oooOOOo2.OooOooO(BsUTWEAMAI);
                ooooO00.eyd3OXAZgV(oooOOOo2, i, 0);
                C8253OooO0Oo.OooOOO0(j != C.TIME_UNSET);
                ooooO00.HISPj7KHQ7(j, 1, i, 0, (C2199Oooo) null);
            }
        }
    }
}
