package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.oOO0OoO0.BsUTWEAMAI;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;

public abstract class OooO0o {
    public static final int[] HISPj7KHQ7 = {-1, -1, -2, -1, -1, -1};
    private static final long M = 4294967295L;
    private static final int P5 = -1;
    private static final int[] PExt = {1, 0, 2, 0, 1, 0, -2, -1, -3, -1, -1, -1};
    private static final int PExt11 = -1;
    private static final int[] PExtInv = {-1, -1, -3, -1, -2, -1, 1, 0, 2};

    public static void BsUTWEAMAI(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j = ((long) iArr[6]) & M;
        long j2 = ((long) iArr[7]) & M;
        long j3 = ((long) iArr[8]) & M;
        long j4 = ((long) iArr[9]) & M;
        long j5 = (((long) iArr[10]) & M) + j;
        long j6 = (((long) iArr[11]) & M) + j2;
        long j7 = j2;
        long j8 = (((long) iArr[0]) & M) + j5;
        int i = (int) j8;
        long j9 = (((long) iArr[1]) & M) + j6 + (j8 >> 32);
        int i2 = (int) j9;
        iArr3[1] = i2;
        long j10 = j5 + j3;
        long j11 = j6 + j4;
        long j12 = (((long) iArr[2]) & M) + j10 + (j9 >> 32);
        long j13 = j12 & M;
        long j14 = (((long) iArr[3]) & M) + j11 + (j12 >> 32);
        iArr3[3] = (int) j14;
        long j15 = (((long) iArr[4]) & M) + (j10 - j) + (j14 >> 32);
        iArr3[4] = (int) j15;
        long j16 = (((long) iArr[5]) & M) + (j11 - j7) + (j15 >> 32);
        iArr3[5] = (int) j16;
        long j17 = j16 >> 32;
        long j18 = j13 + j17;
        long j19 = j17 + (((long) i) & M);
        iArr3[0] = (int) j19;
        long j20 = j19 >> 32;
        if (j20 != 0) {
            long j21 = j20 + (((long) i2) & M);
            iArr3[1] = (int) j21;
            j18 += j21 >> 32;
        }
        iArr3[2] = (int) j18;
        if (((j18 >> 32) != 0 && SJowARcXwM.OooO0oo(6, 3, iArr3) != 0) || (iArr3[5] == -1 && BsUTWEAMAI.OooO0O0(iArr3, HISPj7KHQ7))) {
            HISPj7KHQ7(iArr2);
        }
    }

    public static void DxDJysLV5r(int[] iArr, int[] iArr2, int[] iArr3) {
        if (BsUTWEAMAI.OooO0oo(iArr, iArr2, iArr3) != 0 || (iArr3[11] == -1 && SJowARcXwM.OooO0o0(iArr3, PExt, 12))) {
            int[] iArr4 = PExtInv;
            if (SJowARcXwM.BsUTWEAMAI(iArr4, iArr3, iArr4.length) != 0) {
                SJowARcXwM.OooO0oo(12, iArr4.length, iArr3);
            }
        }
    }

    public static void HISPj7KHQ7(int[] iArr) {
        long j = (((long) iArr[0]) & M) + 1;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            long j3 = j2 + (((long) iArr[1]) & M);
            iArr[1] = (int) j3;
            j2 = j3 >> 32;
        }
        long j4 = (M & ((long) iArr[2])) + 1 + j2;
        iArr[2] = (int) j4;
        if ((j4 >> 32) != 0) {
            SJowARcXwM.OooO0oo(6, 3, iArr);
        }
    }

    public static void OyIbF7L6XB(int[] iArr, int[] iArr2, int[] iArr3) {
        if (BsUTWEAMAI.OooOO0(iArr, iArr2, iArr3) != 0) {
            long j = (((long) iArr3[0]) & M) - 1;
            iArr3[0] = (int) j;
            long j2 = j >> 32;
            if (j2 != 0) {
                long j3 = j2 + (((long) iArr3[1]) & M);
                iArr3[1] = (int) j3;
                j2 = j3 >> 32;
            }
            long j4 = ((M & ((long) iArr3[2])) - 1) + j2;
            iArr3[2] = (int) j4;
            if ((j4 >> 32) != 0) {
                SJowARcXwM.OyIbF7L6XB(6, 3, iArr3);
            }
        }
    }

    public static void R7N8DF4OVS(int i, int[] iArr) {
        long j;
        if (i != 0) {
            long j2 = ((long) i) & M;
            long j3 = (((long) iArr[0]) & M) + j2;
            iArr[0] = (int) j3;
            long j4 = j3 >> 32;
            if (j4 != 0) {
                long j5 = j4 + (((long) iArr[1]) & M);
                iArr[1] = (int) j5;
                j4 = j5 >> 32;
            }
            long j6 = (M & ((long) iArr[2])) + j2 + j4;
            iArr[2] = (int) j6;
            j = j6 >> 32;
        } else {
            j = 0;
        }
        if ((j != 0 && SJowARcXwM.OooO0oo(6, 3, iArr) != 0) || (iArr[5] == -1 && BsUTWEAMAI.OooO0O0(iArr, HISPj7KHQ7))) {
            HISPj7KHQ7(iArr);
        }
    }

    public static void SJowARcXwM(int[] iArr, int[] iArr2, int i) {
        int[] iArr3 = new int[12];
        BsUTWEAMAI.OooO(iArr, iArr3);
        while (true) {
            BsUTWEAMAI(iArr3, iArr2);
            i--;
            if (i > 0) {
                BsUTWEAMAI.OooO(iArr2, iArr3);
            } else {
                return;
            }
        }
    }

    public static int Wja3o2vx62(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 6; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }

    public static void cWbN6pumKk(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[12];
        BsUTWEAMAI.OooO(iArr, iArr3);
        BsUTWEAMAI(iArr3, iArr2);
    }

    public static void eyd3OXAZgV(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[12];
        BsUTWEAMAI.OooO0oO(iArr, iArr2, iArr4);
        BsUTWEAMAI(iArr4, iArr3);
    }
}
