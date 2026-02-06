package oOOO0O0O.oOO0OOoo;

import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;

/* renamed from: oOOO0O0O.oOO0OOoo.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8995Wja3o2vx62 {
    public static final int[] HISPj7KHQ7 = {-1, -1, 0, -1, -1, -1, -1, -2};
    private static final long M = 4294967295L;
    private static final int P7s1 = Integer.MAX_VALUE;
    private static final int[] PExt = {1, 0, -2, 1, 1, -2, 0, 2, -2, -3, 3, -2, -1, -1, 0, -2};
    private static final int PExt15s1 = Integer.MAX_VALUE;

    public static void BsUTWEAMAI(int[] iArr, int[] iArr2, int[] iArr3) {
        if (cWbN6pumKk.OooOO0(iArr, iArr2, iArr3) != 0 || ((iArr3[15] >>> 1) >= Integer.MAX_VALUE && SJowARcXwM.OooO0o0(iArr3, PExt, 16))) {
            SJowARcXwM.OooOOoo(PExt, iArr3, 16);
        }
    }

    public static void DxDJysLV5r(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        cWbN6pumKk.OooO(iArr, iArr2, iArr4);
        R7N8DF4OVS(iArr4, iArr3);
    }

    public static void HISPj7KHQ7(int[] iArr, int[] iArr2, int[] iArr3) {
        if (cWbN6pumKk.HISPj7KHQ7(iArr, iArr2, iArr3) != 0 || ((iArr3[7] >>> 1) >= Integer.MAX_VALUE && cWbN6pumKk.OooO0Oo(iArr3, HISPj7KHQ7))) {
            Wja3o2vx62(iArr3);
        }
    }

    public static void OooO00o(int[] iArr, int[] iArr2, int[] iArr3) {
        if (cWbN6pumKk.OooOO0o(iArr, iArr2, iArr3) != 0) {
            long j = (((long) iArr3[0]) & M) - 1;
            iArr3[0] = (int) j;
            long j2 = j >> 32;
            if (j2 != 0) {
                long j3 = j2 + (((long) iArr3[1]) & M);
                iArr3[1] = (int) j3;
                j2 = j3 >> 32;
            }
            long j4 = (((long) iArr3[2]) & M) + 1 + j2;
            iArr3[2] = (int) j4;
            long j5 = ((((long) iArr3[3]) & M) - 1) + (j4 >> 32);
            iArr3[3] = (int) j5;
            long j6 = j5 >> 32;
            if (j6 != 0) {
                long j7 = j6 + (((long) iArr3[4]) & M);
                iArr3[4] = (int) j7;
                long j8 = (j7 >> 32) + (((long) iArr3[5]) & M);
                iArr3[5] = (int) j8;
                long j9 = (j8 >> 32) + (((long) iArr3[6]) & M);
                iArr3[6] = (int) j9;
                j6 = j9 >> 32;
            }
            iArr3[7] = (int) (((M & ((long) iArr3[7])) - 1) + j6);
        }
    }

    public static void OyIbF7L6XB(int[] iArr, int[] iArr2, int i) {
        int[] iArr3 = new int[16];
        cWbN6pumKk.OooOO0O(iArr, iArr3);
        while (true) {
            R7N8DF4OVS(iArr3, iArr2);
            i--;
            if (i > 0) {
                cWbN6pumKk.OooOO0O(iArr2, iArr3);
            } else {
                return;
            }
        }
    }

    public static void R7N8DF4OVS(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j = ((long) iArr[8]) & M;
        long j2 = ((long) iArr[9]) & M;
        long j3 = ((long) iArr[10]) & M;
        long j4 = ((long) iArr[11]) & M;
        long j5 = ((long) iArr[12]) & M;
        long j6 = ((long) iArr[13]) & M;
        long j7 = ((long) iArr[14]) & M;
        long j8 = ((long) iArr[15]) & M;
        long j9 = j3 + j4;
        long j10 = j6 + j7;
        long j11 = j10 + (j8 << 1);
        long j12 = j + j2 + j10;
        long j13 = j9 + j5 + j8 + j12;
        long j14 = j5;
        long j15 = (((long) iArr[0]) & M) + j13 + j6 + j7 + j8;
        iArr3[0] = (int) j15;
        long j16 = j4;
        long j17 = (((((long) iArr[1]) & M) + j13) - j) + j7 + j8 + (j15 >> 32);
        iArr3[1] = (int) j17;
        long j18 = ((((long) iArr[2]) & M) - j12) + (j17 >> 32);
        iArr3[2] = (int) j18;
        long j19 = ((((((long) iArr[3]) & M) + j13) - j2) - j3) + j6 + (j18 >> 32);
        iArr3[3] = (int) j19;
        long j20 = ((((((long) iArr[4]) & M) + j13) - j9) - j) + j7 + (j19 >> 32);
        iArr3[4] = (int) j20;
        long j21 = (((long) iArr[5]) & M) + j11 + j3 + (j20 >> 32);
        iArr3[5] = (int) j21;
        long j22 = (((long) iArr[6]) & M) + j16 + j7 + j8 + (j21 >> 32);
        iArr3[6] = (int) j22;
        long j23 = (M & ((long) iArr[7])) + j13 + j11 + j14 + (j22 >> 32);
        iArr3[7] = (int) j23;
        cWbN6pumKk((int) (j23 >> 32), iArr3);
    }

    public static void SJowARcXwM(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        cWbN6pumKk.OooOO0O(iArr, iArr3);
        R7N8DF4OVS(iArr3, iArr2);
    }

    public static void Wja3o2vx62(int[] iArr) {
        long j = (((long) iArr[0]) & M) + 1;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            long j3 = j2 + (((long) iArr[1]) & M);
            iArr[1] = (int) j3;
            j2 = j3 >> 32;
        }
        long j4 = ((((long) iArr[2]) & M) - 1) + j2;
        iArr[2] = (int) j4;
        long j5 = (((long) iArr[3]) & M) + 1 + (j4 >> 32);
        iArr[3] = (int) j5;
        long j6 = j5 >> 32;
        if (j6 != 0) {
            long j7 = j6 + (((long) iArr[4]) & M);
            iArr[4] = (int) j7;
            long j8 = (j7 >> 32) + (((long) iArr[5]) & M);
            iArr[5] = (int) j8;
            long j9 = (j8 >> 32) + (((long) iArr[6]) & M);
            iArr[6] = (int) j9;
            j6 = j9 >> 32;
        }
        iArr[7] = (int) ((M & ((long) iArr[7])) + 1 + j6);
    }

    public static void cWbN6pumKk(int i, int[] iArr) {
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
            long j6 = ((((long) iArr[2]) & M) - j2) + j4;
            iArr[2] = (int) j6;
            long j7 = (((long) iArr[3]) & M) + j2 + (j6 >> 32);
            iArr[3] = (int) j7;
            long j8 = j7 >> 32;
            if (j8 != 0) {
                long j9 = j8 + (((long) iArr[4]) & M);
                iArr[4] = (int) j9;
                long j10 = (j9 >> 32) + (((long) iArr[5]) & M);
                iArr[5] = (int) j10;
                long j11 = (j10 >> 32) + (((long) iArr[6]) & M);
                iArr[6] = (int) j11;
                j8 = j11 >> 32;
            }
            long j12 = (M & ((long) iArr[7])) + j2 + j8;
            iArr[7] = (int) j12;
            j = j12 >> 32;
        } else {
            j = 0;
        }
        if (j != 0 || ((iArr[7] >>> 1) >= Integer.MAX_VALUE && cWbN6pumKk.OooO0Oo(iArr, HISPj7KHQ7))) {
            Wja3o2vx62(iArr);
        }
    }

    public static int eyd3OXAZgV(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }
}
