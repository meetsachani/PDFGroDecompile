package oOOO0O0O.o00OOO;

import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o0OoooO.C5464DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00OOO.OooOOo  reason: case insensitive filesystem */
public abstract class C2302OooOOo {
    private static final int MHAS_SYNC_WORD = 12583333;

    public static int HISPj7KHQ7(OooOOOO oooOOOO, int i, int i2, int i3) {
        C8253OooO0Oo.OooO0oo(Math.max(Math.max(i, i2), i3) <= 31);
        int i4 = (1 << i) - 1;
        int i5 = (1 << i2) - 1;
        C5464DxDJysLV5r.HISPj7KHQ7(C5464DxDJysLV5r.HISPj7KHQ7(i4, i5), 1 << i3);
        if (oooOOOO.Wja3o2vx62() < i) {
            return -1;
        }
        int SJowARcXwM = oooOOOO.SJowARcXwM(i);
        if (SJowARcXwM != i4) {
            return SJowARcXwM;
        }
        if (oooOOOO.Wja3o2vx62() < i2) {
            return -1;
        }
        int SJowARcXwM2 = oooOOOO.SJowARcXwM(i2);
        int i6 = SJowARcXwM + SJowARcXwM2;
        if (SJowARcXwM2 != i5) {
            return i6;
        }
        if (oooOOOO.Wja3o2vx62() < i3) {
            return -1;
        }
        return i6 + oooOOOO.SJowARcXwM(i3);
    }

    public static void Wja3o2vx62(OooOOOO oooOOOO) {
        oooOOOO.OooO0oO(3);
        oooOOOO.OooO0oO(8);
        boolean cWbN6pumKk = oooOOOO.cWbN6pumKk();
        boolean cWbN6pumKk2 = oooOOOO.cWbN6pumKk();
        if (cWbN6pumKk) {
            oooOOOO.OooO0oO(5);
        }
        if (cWbN6pumKk2) {
            oooOOOO.OooO0oO(6);
        }
    }

    public static void eyd3OXAZgV(OooOOOO oooOOOO) {
        int i;
        int SJowARcXwM = oooOOOO.SJowARcXwM(2);
        int i2 = 6;
        if (SJowARcXwM == 0) {
            oooOOOO.OooO0oO(6);
            return;
        }
        int i3 = 5;
        int HISPj7KHQ7 = HISPj7KHQ7(oooOOOO, 5, 8, 16) + 1;
        if (SJowARcXwM == 1) {
            oooOOOO.OooO0oO(HISPj7KHQ7 * 7);
        } else if (SJowARcXwM == 2) {
            boolean cWbN6pumKk = oooOOOO.cWbN6pumKk();
            int i4 = cWbN6pumKk ? 1 : 5;
            if (cWbN6pumKk) {
                i3 = 7;
            }
            if (cWbN6pumKk) {
                i2 = 8;
            }
            int i5 = 0;
            while (i5 < HISPj7KHQ7) {
                if (oooOOOO.cWbN6pumKk()) {
                    oooOOOO.OooO0oO(7);
                    i = 0;
                } else {
                    if (oooOOOO.SJowARcXwM(2) == 3 && oooOOOO.SJowARcXwM(i3) * i4 != 0) {
                        oooOOOO.OooO0o();
                    }
                    i = oooOOOO.SJowARcXwM(i2) * i4;
                    if (!(i == 0 || i == 180)) {
                        oooOOOO.OooO0o();
                    }
                    oooOOOO.OooO0o();
                }
                if (!(i == 0 || i == 180 || !oooOOOO.cWbN6pumKk())) {
                    i5++;
                }
                i5++;
            }
        }
    }
}
