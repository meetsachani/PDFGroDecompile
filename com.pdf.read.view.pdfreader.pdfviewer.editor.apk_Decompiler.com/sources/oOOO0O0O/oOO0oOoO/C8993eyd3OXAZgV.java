package oOOO0O0O.oOO0OOoO;

import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;

/* renamed from: oOOO0O0O.oOO0OOoO.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C8993eyd3OXAZgV {
    public static final int[] HISPj7KHQ7 = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    private static final long M = 4294967295L;
    private static final int P7 = Integer.MAX_VALUE;
    private static final int[] PExt = {361, 0, 0, 0, 0, 0, 0, 0, -19, -1, -1, -1, -1, -1, -1, 1073741823};
    private static final int PInv = 19;

    public static void BsUTWEAMAI(int i, int[] iArr) {
        int i2 = iArr[7];
        iArr[7] = SJowARcXwM.cWbN6pumKk(7, ((i << 1) | (i2 >>> 31)) * 19, iArr) + (i2 & Integer.MAX_VALUE);
        if (cWbN6pumKk.OooO0Oo(iArr, HISPj7KHQ7)) {
            SJowARcXwM(iArr);
        }
    }

    public static void DxDJysLV5r(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr2;
        int i = iArr[7];
        int i2 = i;
        int i3 = 0;
        while (i3 < 8) {
            int i4 = iArr[8 + i3];
            iArr3[i3] = (i2 >>> 31) | (i4 << 1);
            i3++;
            i2 = i4;
        }
        long j = ((long) 19) & M;
        long j2 = ((((long) iArr3[0]) & M) * j) + (((long) iArr[0]) & M);
        iArr3[0] = (int) j2;
        long j3 = ((((long) iArr3[1]) & M) * j) + (((long) iArr[1]) & M) + (j2 >>> 32);
        iArr3[1] = (int) j3;
        long j4 = ((((long) iArr3[2]) & M) * j) + (((long) iArr[2]) & M) + (j3 >>> 32);
        iArr3[2] = (int) j4;
        long j5 = ((((long) iArr3[3]) & M) * j) + (((long) iArr[3]) & M) + (j4 >>> 32);
        iArr3[3] = (int) j5;
        long j6 = ((((long) iArr3[4]) & M) * j) + (((long) iArr[4]) & M) + (j5 >>> 32);
        iArr3[4] = (int) j6;
        long j7 = ((((long) iArr3[5]) & M) * j) + (((long) iArr[5]) & M) + (j6 >>> 32);
        iArr3[5] = (int) j7;
        long j8 = ((((long) iArr3[6]) & M) * j) + (((long) iArr[6]) & M) + (j7 >>> 32);
        iArr3[6] = (int) j8;
        long j9 = (j * (((long) iArr3[7]) & M)) + (M & ((long) iArr[7])) + (j8 >>> 32);
        int i5 = (int) j9;
        iArr3[7] = i5;
        iArr3[7] = (i5 & Integer.MAX_VALUE) + SJowARcXwM.cWbN6pumKk(7, ((((int) (j9 >>> 32)) << 1) + ((i5 >>> 31) - (i >>> 31))) * 19, iArr3);
        if (cWbN6pumKk.OooO0Oo(iArr3, HISPj7KHQ7)) {
            SJowARcXwM(iArr2);
        }
    }

    public static int HISPj7KHQ7(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 8; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }

    public static void OooO00o(int[] iArr, int[] iArr2) {
        SJowARcXwM.OooOOO0(8, 0, iArr, iArr2);
        if (cWbN6pumKk.OooO0Oo(iArr2, HISPj7KHQ7)) {
            SJowARcXwM(iArr2);
        }
    }

    public static void OyIbF7L6XB(int[] iArr, int[] iArr2, int[] iArr3) {
        if (cWbN6pumKk.OooOO0o(iArr, iArr2, iArr3) != 0) {
            long j = (((long) iArr3[0]) & M) - 19;
            iArr3[0] = (int) j;
            long j2 = j >> 32;
            if (j2 != 0) {
                j2 = (long) SJowARcXwM.OyIbF7L6XB(7, 1, iArr3);
            }
            iArr3[7] = (int) ((M & ((long) iArr3[7])) + 2147483648L + j2);
        }
    }

    public static void R7N8DF4OVS(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[16];
        cWbN6pumKk.OooOO0O(iArr, iArr3);
        DxDJysLV5r(iArr3, iArr2);
    }

    public static void SJowARcXwM(int[] iArr) {
        long j = (((long) iArr[0]) & M) + 19;
        iArr[0] = (int) j;
        long j2 = j >> 32;
        if (j2 != 0) {
            j2 = (long) SJowARcXwM.OooO0oo(7, 1, iArr);
        }
        iArr[7] = (int) (((((long) iArr[7]) & M) - 2147483648L) + j2);
    }

    public static void Wja3o2vx62(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = new int[16];
        cWbN6pumKk.OooO(iArr, iArr2, iArr4);
        DxDJysLV5r(iArr4, iArr3);
    }

    public static void cWbN6pumKk(int[] iArr, int[] iArr2, int i) {
        int[] iArr3 = new int[16];
        cWbN6pumKk.OooOO0O(iArr, iArr3);
        while (true) {
            DxDJysLV5r(iArr3, iArr2);
            i--;
            if (i > 0) {
                cWbN6pumKk.OooOO0O(iArr2, iArr3);
            } else {
                return;
            }
        }
    }

    public static void eyd3OXAZgV(int[] iArr, int[] iArr2, int[] iArr3) {
        cWbN6pumKk.OooOO0(iArr, iArr2, iArr3);
        int[] iArr4 = PExt;
        if (SJowARcXwM.OooO0o0(iArr3, iArr4, 16)) {
            long j = (((long) iArr3[0]) & M) - (((long) iArr4[0]) & M);
            iArr3[0] = (int) j;
            long j2 = j >> 32;
            if (j2 != 0) {
                j2 = (long) SJowARcXwM.OyIbF7L6XB(8, 1, iArr3);
            }
            long j3 = (((long) iArr3[8]) & M) + 19 + j2;
            iArr3[8] = (int) j3;
            long j4 = j3 >> 32;
            if (j4 != 0) {
                j4 = (long) SJowARcXwM.OooO0oo(15, 9, iArr3);
            }
            iArr3[15] = (int) (((((long) iArr3[15]) & M) - (((long) (iArr4[15] + 1)) & M)) + j4);
        }
    }
}
