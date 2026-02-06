package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.oOO0OoO0.R7N8DF4OVS;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;

/* renamed from: oOOO0O0O.oOO0Oo00.OooOO0o  reason: case insensitive filesystem */
public abstract class C9003OooOO0o {
    public static final int[] HISPj7KHQ7 = {1, 0, 0, -1, -1, -1, -1};
    private static final long M = 4294967295L;
    private static final int P6 = -1;
    private static final int[] PExt = {1, 0, 0, -2, -1, -1, 0, 2, 0, 0, -2, -1, -1, -1};
    private static final int PExt13 = -1;
    private static final int[] PExtInv = {-1, -1, -1, 1, 0, 0, -1, -3, -1, -1, 1};

    public static void BsUTWEAMAI(int[] iArr, int[] iArr2, int[] iArr3) {
        if (R7N8DF4OVS.OooO0OO(iArr, iArr2, iArr3) != 0 || (iArr3[13] == -1 && SJowARcXwM.OooO0o0(iArr3, PExt, 14))) {
            int[] iArr4 = PExtInv;
            if (SJowARcXwM.BsUTWEAMAI(iArr4, iArr3, iArr4.length) != 0) {
                SJowARcXwM.OooO0oo(14, iArr4.length, iArr3);
            }
        }
    }

    public static void DxDJysLV5r(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[14];
        R7N8DF4OVS.OooO0O0(iArr, iArr2, iArr4);
        R7N8DF4OVS(iArr4, iArr3);
    }

    public static void HISPj7KHQ7(int[] iArr, int[] iArr2, int[] iArr3) {
        if (R7N8DF4OVS.HISPj7KHQ7(iArr, iArr2, iArr3) != 0 || (iArr3[6] == -1 && R7N8DF4OVS.SJowARcXwM(iArr3, HISPj7KHQ7))) {
            Wja3o2vx62(iArr3);
        }
    }

    public static void OooO00o(int[] iArr, int[] iArr2) {
        if (SJowARcXwM.OooOOO0(7, 0, iArr, iArr2) != 0 || (iArr2[6] == -1 && R7N8DF4OVS.SJowARcXwM(iArr2, HISPj7KHQ7))) {
            Wja3o2vx62(iArr2);
        }
    }

    public static void OyIbF7L6XB(int[] iArr, int[] iArr2, int[] iArr3) {
        if (R7N8DF4OVS.OooO0o0(iArr, iArr2, iArr3) != 0) {
            long j = (((long) iArr3[0]) & M) + 1;
            iArr3[0] = (int) j;
            long j2 = j >> 32;
            if (j2 != 0) {
                long j3 = j2 + (((long) iArr3[1]) & M);
                iArr3[1] = (int) j3;
                long j4 = (j3 >> 32) + (((long) iArr3[2]) & M);
                iArr3[2] = (int) j4;
                j2 = j4 >> 32;
            }
            long j5 = ((M & ((long) iArr3[3])) - 1) + j2;
            iArr3[3] = (int) j5;
            if ((j5 >> 32) != 0) {
                SJowARcXwM.OyIbF7L6XB(7, 4, iArr3);
            }
        }
    }

    public static void R7N8DF4OVS(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j = ((long) iArr[10]) & M;
        long j2 = ((long) iArr[11]) & M;
        long j3 = ((long) iArr[12]) & M;
        long j4 = ((long) iArr[13]) & M;
        long j5 = ((((long) iArr[7]) & M) + j2) - 1;
        long j6 = (((long) iArr[8]) & M) + j3;
        long j7 = j3;
        long j8 = (((long) iArr[9]) & M) + j4;
        long j9 = j4;
        long j10 = (((long) iArr[0]) & M) - j5;
        long j11 = j10 & M;
        long j12 = j2;
        long j13 = ((((long) iArr[1]) & M) - j6) + (j10 >> 32);
        int i = (int) j13;
        iArr3[1] = i;
        long j14 = ((((long) iArr[2]) & M) - j8) + (j13 >> 32);
        int i2 = (int) j14;
        iArr3[2] = i2;
        int i3 = i2;
        long j15 = (((((long) iArr[3]) & M) + j5) - j) + (j14 >> 32);
        long j16 = j15 & M;
        long j17 = (((((long) iArr[4]) & M) + j6) - j12) + (j15 >> 32);
        iArr3[4] = (int) j17;
        long j18 = (((((long) iArr[5]) & M) + j8) - j7) + (j17 >> 32);
        iArr3[5] = (int) j18;
        long j19 = (((((long) iArr[6]) & M) + j) - j9) + (j18 >> 32);
        iArr3[6] = (int) j19;
        long j20 = (j19 >> 32) + 1;
        long j21 = j16 + j20;
        long j22 = j11 - j20;
        iArr3[0] = (int) j22;
        long j23 = j22 >> 32;
        if (j23 != 0) {
            long j24 = j23 + (((long) i) & M);
            iArr3[1] = (int) j24;
            long j25 = (j24 >> 32) + (M & ((long) i3));
            iArr3[2] = (int) j25;
            j21 += j25 >> 32;
        }
        iArr3[3] = (int) j21;
        if (((j21 >> 32) != 0 && SJowARcXwM.OooO0oo(7, 4, iArr3) != 0) || (iArr3[6] == -1 && R7N8DF4OVS.SJowARcXwM(iArr3, HISPj7KHQ7))) {
            Wja3o2vx62(iArr2);
        }
    }

    public static void SJowARcXwM(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[14];
        R7N8DF4OVS.OooO0Oo(iArr, iArr3);
        R7N8DF4OVS(iArr3, iArr2);
    }

    public static void Wja3o2vx62(int[] iArr) {
        long j = (((long) iArr[0]) & M) - 1;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            long j3 = j2 + (((long) iArr[1]) & M);
            iArr[1] = (int) j3;
            long j4 = (j3 >> 32) + (((long) iArr[2]) & M);
            iArr[2] = (int) j4;
            j2 = j4 >> 32;
        }
        long j5 = (M & ((long) iArr[3])) + 1 + j2;
        iArr[3] = (int) j5;
        if ((j5 >> 32) != 0) {
            SJowARcXwM.OooO0oo(7, 4, iArr);
        }
    }

    public static void cWbN6pumKk(int i, int[] iArr) {
        long j;
        if (i != 0) {
            long j2 = ((long) i) & M;
            long j3 = (((long) iArr[0]) & M) - j2;
            iArr[0] = (int) j3;
            long j4 = j3 >> 32;
            if (j4 != 0) {
                long j5 = j4 + (((long) iArr[1]) & M);
                iArr[1] = (int) j5;
                long j6 = (j5 >> 32) + (((long) iArr[2]) & M);
                iArr[2] = (int) j6;
                j4 = j6 >> 32;
            }
            long j7 = (M & ((long) iArr[3])) + j2 + j4;
            iArr[3] = (int) j7;
            j = j7 >> 32;
        } else {
            j = 0;
        }
        if ((j != 0 && SJowARcXwM.OooO0oo(7, 4, iArr) != 0) || (iArr[6] == -1 && R7N8DF4OVS.SJowARcXwM(iArr, HISPj7KHQ7))) {
            Wja3o2vx62(iArr);
        }
    }

    public static int eyd3OXAZgV(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 7; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }
}
