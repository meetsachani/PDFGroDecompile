package oOOO0O0O.o00Oo0;

import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

public final class OooO0O0 implements C2356OooO0Oo {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ OooO0O0(int i) {
        this.HISPj7KHQ7 = i;
    }

    public static int Wja3o2vx62(OooOO0O oooOO0O, int i, int i2, int i3, boolean z, boolean z2) {
        long OooOOo0 = oooOO0O.OooOOo0(i);
        int i4 = OooOOO0.HISPj7KHQ7;
        int i5 = (int) (OooOOo0 >> 32);
        if (oooOO0O.OooO0o0(i5) != i2) {
            i5 = oooOO0O.OooO(i2);
        }
        int i6 = (int) (OooOOo0 & 4294967295L);
        if (oooOO0O.OooO0o0(i6) != i2) {
            i6 = OooOO0O.OooO0Oo(oooOO0O, i2);
        }
        if (i5 == i3) {
            return i6;
        }
        if (i6 == i3) {
            return i5;
        }
        int i7 = (i5 + i6) / 2;
        if (z ^ z2) {
            if (i <= i7) {
                return i5;
            }
        } else if (i < i7) {
            return i5;
        }
        return i6;
    }

    public static int eyd3OXAZgV(OooOO0O oooOO0O, int i, int i2, int i3, int i4, boolean z, boolean z2) {
        if (i == i2) {
            return i3;
        }
        int OooO0o0 = oooOO0O.OooO0o0(i);
        if (OooO0o0 != oooOO0O.OooO0o0(i3)) {
            return Wja3o2vx62(oooOO0O, i, OooO0o0, i4, z, z2);
        }
        if (i2 != -1 && (i == i2 || (!(z ^ z2) ? i <= i2 : i >= i2))) {
            return i;
        }
        long OooOOo0 = oooOO0O.OooOOo0(i3);
        int i5 = OooOOO0.HISPj7KHQ7;
        return (i3 == ((int) (OooOOo0 >> 32)) || i3 == ((int) (OooOOo0 & 4294967295L))) ? Wja3o2vx62(oooOO0O, i, OooO0o0, i4, z, z2) : i;
    }

    public final long HISPj7KHQ7(OooOO0O oooOO0O, long j, int i, boolean z, OooOOO0 oooOOO0) {
        int i2;
        int i3;
        boolean z2 = z;
        switch (this.HISPj7KHQ7) {
            case 0:
                if (!OooOOO0.eyd3OXAZgV(j)) {
                    return j;
                }
                return HISPj7KHQ7.OooOO0((int) (j >> 32), OooOO0.o00000(oooOO0O.OyIbF7L6XB().OooO00o()), z2, oooOOO0 != null ? OooOOO0.R7N8DF4OVS(oooOOO0.SJowARcXwM()) : false);
            case 1:
                if (oooOOO0 == null) {
                    return OooO0OO.R7N8DF4OVS().HISPj7KHQ7(oooOO0O, j, i, z, oooOOO0);
                }
                if (OooOOO0.eyd3OXAZgV(j)) {
                    return HISPj7KHQ7.OooOO0((int) (j >> 32), OooOO0.o00000(oooOO0O.OyIbF7L6XB().OooO00o()), z2, OooOOO0.R7N8DF4OVS(oooOOO0.SJowARcXwM()));
                }
                if (z2) {
                    i3 = (int) (j & 4294967295L);
                    i2 = eyd3OXAZgV(oooOO0O, (int) (j >> 32), i, (int) (oooOOO0.SJowARcXwM() >> 32), i3, true, OooOOO0.R7N8DF4OVS(j));
                } else {
                    i2 = (int) (j >> 32);
                    i3 = eyd3OXAZgV(oooOO0O, (int) (j & 4294967295L), i, (int) (4294967295L & oooOOO0.SJowARcXwM()), i2, false, OooOOO0.R7N8DF4OVS(j));
                }
                return C8368OooOo0o.OooO0o0(i2, i3);
            default:
                return j;
        }
    }
}
