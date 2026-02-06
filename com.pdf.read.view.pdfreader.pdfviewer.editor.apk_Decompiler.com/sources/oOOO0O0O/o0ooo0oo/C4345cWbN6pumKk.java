package oOOO0O0O.o0OOo0oO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0Oo0Oo.C4632OooOOOo;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOo0oO.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C4345cWbN6pumKk {
    private static final int COUNTRY_CODE = 181;
    private static final int PAYLOAD_TYPE_CC = 4;
    private static final int PROVIDER_CODE_ATSC = 49;
    private static final int PROVIDER_CODE_DIRECTV = 47;
    private static final String TAG = "CeaUtil";

    public static void HISPj7KHQ7(long j, C4643OooOoo0 oooOoo0, C4336OooOoO0[] oooOoO0Arr) {
        int i;
        while (true) {
            boolean z = true;
            if (oooOoo0.HISPj7KHQ7() > 1) {
                int i2 = 0;
                while (true) {
                    if (oooOoo0.HISPj7KHQ7() != 0) {
                        int OooOOOo = oooOoo0.OooOOOo();
                        i2 += OooOOOo;
                        if (OooOOOo != 255) {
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
                    if (oooOoo0.HISPj7KHQ7() != 0) {
                        int OooOOOo2 = oooOoo0.OooOOOo();
                        i3 += OooOOOo2;
                        if (OooOOOo2 != 255) {
                            break;
                        }
                    } else {
                        i3 = -1;
                        break;
                    }
                }
                int BsUTWEAMAI = oooOoo0.BsUTWEAMAI() + i3;
                if (i3 == -1 || i3 > oooOoo0.HISPj7KHQ7()) {
                    C4632OooOOOo.R7N8DF4OVS(TAG, "Skipping remainder of malformed SEI NAL unit.");
                    BsUTWEAMAI = oooOoo0.R7N8DF4OVS();
                } else if (i == 4 && i3 >= 8) {
                    int OooOOOo3 = oooOoo0.OooOOOo();
                    int OooOo0O = oooOoo0.OooOo0O();
                    int OooO00o = OooOo0O == 49 ? oooOoo0.OooO00o() : 0;
                    int OooOOOo4 = oooOoo0.OooOOOo();
                    if (OooOo0O == 47) {
                        oooOoo0.OooOoo0(1);
                    }
                    boolean z2 = OooOOOo3 == COUNTRY_CODE && (OooOo0O == 49 || OooOo0O == 47) && OooOOOo4 == 3;
                    if (OooOo0O == 49) {
                        if (OooO00o != 1195456820) {
                            z = false;
                        }
                        z2 &= z;
                    }
                    if (z2) {
                        Wja3o2vx62(j, oooOoo0, oooOoO0Arr);
                    }
                }
                oooOoo0.OooOoOO(BsUTWEAMAI);
            } else {
                return;
            }
        }
    }

    public static void Wja3o2vx62(long j, C4643OooOoo0 oooOoo0, C4336OooOoO0[] oooOoO0Arr) {
        int OooOOOo = oooOoo0.OooOOOo();
        if ((OooOOOo & 64) != 0) {
            oooOoo0.OooOoo0(1);
            int i = (OooOOOo & 31) * 3;
            int BsUTWEAMAI = oooOoo0.BsUTWEAMAI();
            for (C4336OooOoO0 oooOoO0 : oooOoO0Arr) {
                oooOoo0.OooOoOO(BsUTWEAMAI);
                oooOoO0.DxDJysLV5r(i, oooOoo0);
                if (j != C.TIME_UNSET) {
                    oooOoO0.HISPj7KHQ7(j, 1, i, 0, (C4330OooOo) null);
                }
            }
        }
    }
}
