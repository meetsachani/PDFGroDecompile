package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;
import oOOO0O0O.oOO0OoO0.eyd3OXAZgV;

public abstract class Wja3o2vx62 {
    public static final int[] HISPj7KHQ7 = {-1, -1, -1, -3};
    private static final long M = 4294967295L;
    private static final int P3s1 = 2147483646;
    private static final int[] PExt = {1, 0, 0, 4, -2, -1, 3, -4};
    private static final int PExt7s1 = 2147483646;
    private static final int[] PExtInv = {-1, -1, -1, -5, 1, 0, -4, 3};

    public static void BsUTWEAMAI(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = iArr3;
        int i = 0;
        long j = ((long) iArr2[0]) & M;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = 0;
        while (i < 4) {
            long j6 = j2;
            long j7 = ((long) iArr[i]) & M;
            long j8 = j;
            long j9 = (j7 * j) + (((long) iArr4[i]) & M);
            iArr4[i] = (int) j9;
            int i2 = i + 1;
            long j10 = j5;
            long j11 = (j7 * j6) + (((long) iArr4[i2]) & M) + (j9 >>> 32);
            iArr4[i2] = (int) j11;
            int i3 = i + 2;
            long j12 = (j7 * j3) + (((long) iArr4[i3]) & M) + (j11 >>> 32);
            iArr4[i3] = (int) j12;
            int i4 = i + 3;
            long j13 = (j7 * j4) + (((long) iArr4[i4]) & M) + (j12 >>> 32);
            iArr4[i4] = (int) j13;
            int i5 = i + 4;
            long j14 = (j13 >>> 32) + (((long) iArr4[i5]) & M) + j10;
            iArr4[i5] = (int) j14;
            j5 = j14 >>> 32;
            i = i2;
            j2 = j6;
            j = j8;
            j3 = j3;
        }
        if (((int) j5) != 0 || ((iArr4[7] >>> 1) >= 2147483646 && cWbN6pumKk.OooO0Oo(iArr4, PExt))) {
            int[] iArr5 = PExtInv;
            SJowARcXwM.BsUTWEAMAI(iArr5, iArr4, iArr5.length);
        }
    }

    public static void DxDJysLV5r(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[8];
        eyd3OXAZgV.cWbN6pumKk(iArr, iArr2, iArr4);
        R7N8DF4OVS(iArr4, iArr3);
    }

    public static void HISPj7KHQ7(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & M) + (((long) iArr2[0]) & M);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & M) + (((long) iArr2[1]) & M) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & M) + (((long) iArr2[2]) & M) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j4 = (((long) iArr[3]) & M) + (((long) iArr2[3]) & M) + (j3 >>> 32);
        int i = (int) j4;
        iArr3[3] = i;
        if (((int) (j4 >>> 32)) != 0 || ((i >>> 1) >= 2147483646 && eyd3OXAZgV.DxDJysLV5r(iArr3, HISPj7KHQ7))) {
            Wja3o2vx62(iArr3);
        }
    }

    public static void OooO00o(int[] iArr, int[] iArr2, int[] iArr3) {
        if (eyd3OXAZgV.OyIbF7L6XB(iArr, iArr2, iArr3) != 0) {
            long j = (((long) iArr3[0]) & M) - 1;
            iArr3[0] = (int) j;
            long j2 = j >> 32;
            if (j2 != 0) {
                long j3 = j2 + (((long) iArr3[1]) & M);
                iArr3[1] = (int) j3;
                long j4 = (j3 >> 32) + (((long) iArr3[2]) & M);
                iArr3[2] = (int) j4;
                j2 = j4 >> 32;
            }
            iArr3[3] = (int) (((M & ((long) iArr3[3])) - 2) + j2);
        }
    }

    public static void OyIbF7L6XB(int[] iArr, int[] iArr2, int i) {
        int[] iArr3 = new int[8];
        eyd3OXAZgV.SJowARcXwM(iArr, iArr3);
        while (true) {
            R7N8DF4OVS(iArr3, iArr2);
            i--;
            if (i > 0) {
                eyd3OXAZgV.SJowARcXwM(iArr2, iArr3);
            } else {
                return;
            }
        }
    }

    public static void R7N8DF4OVS(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j = ((long) iArr[0]) & M;
        long j2 = ((long) iArr[1]) & M;
        long j3 = ((long) iArr[2]) & M;
        long j4 = ((long) iArr[3]) & M;
        long j5 = ((long) iArr[4]) & M;
        long j6 = ((long) iArr[5]) & M;
        long j7 = ((long) iArr[6]) & M;
        long j8 = ((long) iArr[7]) & M;
        long j9 = j4 + j8;
        long j10 = j7 + (j8 << 1);
        long j11 = j3 + j10;
        long j12 = j6 + (j10 << 1);
        long j13 = j2 + j12;
        long j14 = j5 + (j12 << 1);
        long j15 = j + j14;
        iArr3[0] = (int) j15;
        long j16 = j13 + (j15 >>> 32);
        iArr3[1] = (int) j16;
        long j17 = j11 + (j16 >>> 32);
        iArr3[2] = (int) j17;
        long j18 = j9 + (j14 << 1) + (j17 >>> 32);
        iArr3[3] = (int) j18;
        cWbN6pumKk((int) (j18 >>> 32), iArr3);
    }

    public static void SJowARcXwM(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[8];
        eyd3OXAZgV.SJowARcXwM(iArr, iArr3);
        R7N8DF4OVS(iArr3, iArr2);
    }

    public static void Wja3o2vx62(int[] iArr) {
        long j = (((long) iArr[0]) & M) + 1;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            long j3 = j2 + (((long) iArr[1]) & M);
            iArr[1] = (int) j3;
            long j4 = (j3 >> 32) + (((long) iArr[2]) & M);
            iArr[2] = (int) j4;
            j2 = j4 >> 32;
        }
        iArr[3] = (int) ((M & ((long) iArr[3])) + 2 + j2);
    }

    public static void cWbN6pumKk(int i, int[] iArr) {
        while (i != 0) {
            long j = ((long) i) & M;
            long j2 = (((long) iArr[0]) & M) + j;
            iArr[0] = (int) j2;
            long j3 = j2 >> 32;
            if (j3 != 0) {
                long j4 = j3 + (((long) iArr[1]) & M);
                iArr[1] = (int) j4;
                long j5 = (j4 >> 32) + (((long) iArr[2]) & M);
                iArr[2] = (int) j5;
                j3 = j5 >> 32;
            }
            long j6 = (M & ((long) iArr[3])) + (j << 1) + j3;
            iArr[3] = (int) j6;
            i = (int) (j6 >> 32);
        }
        if ((iArr[3] >>> 1) >= 2147483646 && eyd3OXAZgV.DxDJysLV5r(iArr, HISPj7KHQ7)) {
            Wja3o2vx62(iArr);
        }
    }

    public static int eyd3OXAZgV(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }
}
