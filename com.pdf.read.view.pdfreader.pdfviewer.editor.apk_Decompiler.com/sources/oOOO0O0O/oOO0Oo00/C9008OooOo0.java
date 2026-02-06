package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;

/* renamed from: oOOO0O0O.oOO0Oo00.OooOo0  reason: case insensitive filesystem */
public abstract class C9008OooOo0 {
    public static final int[] HISPj7KHQ7 = {-1, 0, 0, -1, -2, -1, -1, -1, -1, -1, -1, -1};
    private static final long M = 4294967295L;
    private static final int P11 = -1;
    private static final int[] PExt = {1, -2, 0, 2, 0, -2, 0, 2, 1, 0, 0, 0, -2, 1, 0, -2, -3, -1, -1, -1, -1, -1, -1, -1};
    private static final int PExt23 = -1;
    private static final int[] PExtInv = {-1, 1, -1, -3, -1, 1, -1, -3, -2, -1, -1, -1, 1, -2, -1, 1, 2};

    public static void BsUTWEAMAI(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        long j = ((long) iArr[16]) & M;
        long j2 = ((long) iArr[17]) & M;
        long j3 = ((long) iArr[18]) & M;
        long j4 = ((long) iArr[19]) & M;
        long j5 = ((long) iArr[20]) & M;
        long j6 = ((long) iArr[21]) & M;
        long j7 = j4;
        long j8 = ((long) iArr[22]) & M;
        long j9 = j3;
        long j10 = ((long) iArr[23]) & M;
        long j11 = j;
        long j12 = ((((long) iArr[12]) & M) + j5) - 1;
        long j13 = j5;
        long j14 = (((long) iArr[13]) & M) + j8;
        long j15 = (((long) iArr[14]) & M) + j8 + j10;
        long j16 = (((long) iArr[15]) & M) + j10;
        long j17 = j2 + j6;
        long j18 = j6 - j10;
        long j19 = j12 + j18;
        long j20 = j8 - j10;
        long j21 = (((long) iArr[0]) & M) + j19;
        iArr3[0] = (int) j21;
        long j22 = (((((long) iArr[1]) & M) + j10) - j12) + j14 + (j21 >> 32);
        iArr3[1] = (int) j22;
        long j23 = (((((long) iArr[2]) & M) - j6) - j14) + j15 + (j22 >> 32);
        iArr3[2] = (int) j23;
        long j24 = ((((long) iArr[3]) & M) - j15) + j16 + j19 + (j23 >> 32);
        iArr3[3] = (int) j24;
        long j25 = (((((((long) iArr[4]) & M) + j11) + j6) + j14) - j16) + j19 + (j24 >> 32);
        iArr3[4] = (int) j25;
        long j26 = ((((long) iArr[5]) & M) - j11) + j14 + j15 + j17 + (j25 >> 32);
        iArr3[5] = (int) j26;
        long j27 = (((((long) iArr[6]) & M) + j9) - j2) + j15 + j16 + (j26 >> 32);
        iArr3[6] = (int) j27;
        long j28 = ((((((long) iArr[7]) & M) + j11) + j7) - j9) + j16 + (j27 >> 32);
        iArr3[7] = (int) j28;
        long j29 = (((((((long) iArr[8]) & M) + j11) + j2) + j13) - j7) + (j28 >> 32);
        iArr3[8] = (int) j29;
        long j30 = (((((long) iArr[9]) & M) + j9) - j13) + j17 + (j29 >> 32);
        iArr3[9] = (int) j30;
        long j31 = ((((((long) iArr[10]) & M) + j9) + j7) - j18) + j20 + (j30 >> 32);
        iArr3[10] = (int) j31;
        long j32 = ((((((long) iArr[11]) & M) + j7) + j13) - j20) + (j31 >> 32);
        iArr3[11] = (int) j32;
        R7N8DF4OVS((int) ((j32 >> 32) + 1), iArr3);
    }

    public static void DxDJysLV5r(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        C3595DxDJysLV5r.Oooo0O0(iArr, iArr2, iArr4);
        BsUTWEAMAI(iArr4, iArr3);
    }

    public static void HISPj7KHQ7(int[] iArr, int[] iArr2, int[] iArr3) {
        if (SJowARcXwM.HISPj7KHQ7(24, iArr, iArr2, iArr3) != 0 || (iArr3[23] == -1 && SJowARcXwM.OooO0o0(iArr3, PExt, 24))) {
            int[] iArr4 = PExtInv;
            if (SJowARcXwM.BsUTWEAMAI(iArr4, iArr3, iArr4.length) != 0) {
                SJowARcXwM.OooO0oo(24, iArr4.length, iArr3);
            }
        }
    }

    public static void R7N8DF4OVS(int i, int[] iArr) {
        long j;
        if (i != 0) {
            long j2 = ((long) i) & M;
            long j3 = (((long) iArr[0]) & M) + j2;
            iArr[0] = (int) j3;
            long j4 = ((((long) iArr[1]) & M) - j2) + (j3 >> 32);
            iArr[1] = (int) j4;
            long j5 = j4 >> 32;
            if (j5 != 0) {
                long j6 = j5 + (((long) iArr[2]) & M);
                iArr[2] = (int) j6;
                j5 = j6 >> 32;
            }
            long j7 = (((long) iArr[3]) & M) + j2 + j5;
            iArr[3] = (int) j7;
            long j8 = (M & ((long) iArr[4])) + j2 + (j7 >> 32);
            iArr[4] = (int) j8;
            j = j8 >> 32;
        } else {
            j = 0;
        }
        if ((j != 0 && SJowARcXwM.OooO0oo(12, 5, iArr) != 0) || (iArr[11] == -1 && SJowARcXwM.OooO0o0(iArr, HISPj7KHQ7, 12))) {
            Wja3o2vx62(iArr);
        }
    }

    public static void SJowARcXwM(int[] iArr, int[] iArr2, int[] iArr3) {
        if (SJowARcXwM.OooOOOo(12, iArr, iArr2, iArr3) != 0) {
            long j = (((long) iArr3[0]) & M) - 1;
            iArr3[0] = (int) j;
            long j2 = (((long) iArr3[1]) & M) + 1 + (j >> 32);
            iArr3[1] = (int) j2;
            long j3 = j2 >> 32;
            if (j3 != 0) {
                long j4 = j3 + (((long) iArr3[2]) & M);
                iArr3[2] = (int) j4;
                j3 = j4 >> 32;
            }
            long j5 = ((((long) iArr3[3]) & M) - 1) + j3;
            iArr3[3] = (int) j5;
            long j6 = ((M & ((long) iArr3[4])) - 1) + (j5 >> 32);
            iArr3[4] = (int) j6;
            if ((j6 >> 32) != 0) {
                SJowARcXwM.OyIbF7L6XB(12, 5, iArr3);
            }
        }
    }

    public static void Wja3o2vx62(int[] iArr) {
        long j = (((long) iArr[0]) & M) + 1;
        iArr[0] = (int) j;
        long j2 = ((((long) iArr[1]) & M) - 1) + (j >> 32);
        iArr[1] = (int) j2;
        long j3 = j2 >> 32;
        if (j3 != 0) {
            long j4 = j3 + (((long) iArr[2]) & M);
            iArr[2] = (int) j4;
            j3 = j4 >> 32;
        }
        long j5 = (((long) iArr[3]) & M) + 1 + j3;
        iArr[3] = (int) j5;
        long j6 = (M & ((long) iArr[4])) + 1 + (j5 >> 32);
        iArr[4] = (int) j6;
        if ((j6 >> 32) != 0) {
            SJowARcXwM.OooO0oo(12, 5, iArr);
        }
    }

    public static void cWbN6pumKk(int i, int[] iArr, int[] iArr2, int[] iArr3) {
        C3595DxDJysLV5r.OoooO0O(iArr, iArr3);
        while (true) {
            BsUTWEAMAI(iArr3, iArr2);
            i--;
            if (i > 0) {
                C3595DxDJysLV5r.OoooO0O(iArr2, iArr3);
            } else {
                return;
            }
        }
    }

    public static int eyd3OXAZgV(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 12; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }
}
