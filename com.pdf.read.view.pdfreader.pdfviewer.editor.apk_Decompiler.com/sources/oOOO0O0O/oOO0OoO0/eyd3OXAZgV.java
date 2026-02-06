package oOOO0O0O.oOO0OoO0;

import oOOO0O0O.o00oO0o.C3038OoooO;

public abstract class eyd3OXAZgV {
    private static final long M = 4294967295L;

    public static boolean BsUTWEAMAI(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 4; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean DxDJysLV5r(int[] iArr, int[] iArr2) {
        for (int i = 3; i >= 0; i--) {
            int i2 = iArr[i] ^ Integer.MIN_VALUE;
            int i3 = Integer.MIN_VALUE ^ iArr2[i];
            if (i2 < i3) {
                return false;
            }
            if (i2 > i3) {
                return true;
            }
        }
        return true;
    }

    public static int HISPj7KHQ7(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & M) + (((long) iArr2[0]) & M) + (((long) iArr3[0]) & M);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & M) + (((long) iArr2[1]) & M) + (((long) iArr3[1]) & M) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & M) + (((long) iArr2[2]) & M) + (((long) iArr3[2]) & M) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j4 = (((long) iArr[3]) & M) + (((long) iArr2[3]) & M) + (((long) iArr3[3]) & M) + (j3 >>> 32);
        iArr3[3] = (int) j4;
        return (int) (j4 >>> 32);
    }

    public static int OyIbF7L6XB(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & M) - (((long) iArr2[0]) & M);
        iArr3[0] = (int) j;
        long j2 = ((((long) iArr[1]) & M) - (((long) iArr2[1]) & M)) + (j >> 32);
        iArr3[1] = (int) j2;
        long j3 = ((((long) iArr[2]) & M) - (((long) iArr2[2]) & M)) + (j2 >> 32);
        iArr3[2] = (int) j3;
        long j4 = ((((long) iArr[3]) & M) - (((long) iArr2[3]) & M)) + (j3 >> 32);
        iArr3[3] = (int) j4;
        return (int) (j4 >> 32);
    }

    public static boolean R7N8DF4OVS(int[] iArr) {
        for (int i = 0; i < 4; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void SJowARcXwM(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & M;
        int i = 8;
        int i2 = 0;
        int i3 = 3;
        while (true) {
            int i4 = i3 - 1;
            long j2 = ((long) iArr[i3]) & M;
            long j3 = j2 * j2;
            iArr2[i - 1] = (i2 << 31) | ((int) (j3 >>> 33));
            i -= 2;
            iArr2[i] = (int) (j3 >>> 1);
            i2 = (int) j3;
            if (i4 <= 0) {
                long j4 = j * j;
                long j5 = (j4 >>> 33) | (((long) (i2 << 31)) & M);
                iArr2[0] = (int) j4;
                long j6 = ((long) iArr[1]) & M;
                long j7 = ((long) iArr2[2]) & M;
                long j8 = j5 + (j6 * j);
                int i5 = (int) j8;
                iArr2[1] = (i5 << 1) | (((int) (j4 >>> 32)) & 1);
                int i6 = i5 >>> 31;
                long j9 = j7 + (j8 >>> 32);
                long j10 = ((long) iArr[2]) & M;
                long j11 = j6;
                long j12 = ((long) iArr2[3]) & M;
                long j13 = ((long) iArr2[4]) & M;
                long j14 = j9 + (j10 * j);
                int i7 = (int) j14;
                iArr2[2] = (i7 << 1) | i6;
                long eyd3OXAZgV = C3038OoooO.eyd3OXAZgV(j10, j11, j14 >>> 32, j12);
                long j15 = j13 + (eyd3OXAZgV >>> 32);
                long j16 = eyd3OXAZgV & M;
                long j17 = ((long) iArr[3]) & M;
                long j18 = (((long) iArr2[5]) & M) + (j15 >>> 32);
                long j19 = j15 & M;
                long j20 = (((long) iArr2[6]) & M) + (j18 >>> 32);
                long j21 = j18 & M;
                long j22 = (j * j17) + j16;
                int i8 = (int) j22;
                iArr2[3] = (i8 << 1) | (i7 >>> 31);
                long eyd3OXAZgV2 = C3038OoooO.eyd3OXAZgV(j17, j11, j22 >>> 32, j19);
                long eyd3OXAZgV3 = C3038OoooO.eyd3OXAZgV(j17, j10, eyd3OXAZgV2 >>> 32, j21);
                long j23 = j20 + (eyd3OXAZgV3 >>> 32);
                long j24 = M & eyd3OXAZgV3;
                int i9 = (int) eyd3OXAZgV2;
                iArr2[4] = (i9 << 1) | (i8 >>> 31);
                int i10 = (int) j24;
                iArr2[5] = (i9 >>> 31) | (i10 << 1);
                int i11 = i10 >>> 31;
                int i12 = (int) j23;
                iArr2[6] = i11 | (i12 << 1);
                iArr2[7] = ((iArr2[7] + ((int) (j23 >>> 32))) << 1) | (i12 >>> 31);
                return;
            }
            i3 = i4;
        }
    }

    public static void Wja3o2vx62(int[] iArr, int[] iArr2, int i) {
        iArr2[i] = iArr[0];
        iArr2[i + 1] = iArr[1];
        iArr2[i + 2] = iArr[2];
        iArr2[i + 3] = iArr[3];
    }

    public static void cWbN6pumKk(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & M;
        int i = 1;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = ((long) iArr[0]) & M;
        long j6 = j5 * j;
        iArr3[0] = (int) j6;
        long j7 = (j5 * j2) + (j6 >>> 32);
        iArr3[1] = (int) j7;
        long j8 = (j5 * j3) + (j7 >>> 32);
        iArr3[2] = (int) j8;
        long j9 = (j5 * j4) + (j8 >>> 32);
        iArr3[3] = (int) j9;
        iArr3[4] = (int) (j9 >>> 32);
        for (int i2 = 4; i < i2; i2 = 4) {
            long j10 = ((long) iArr[i]) & M;
            long j11 = (j10 * j) + (((long) iArr3[i]) & M);
            iArr3[i] = (int) j11;
            int i3 = i + 1;
            int i4 = i;
            long j12 = (j10 * j2) + (((long) iArr3[i3]) & M) + (j11 >>> 32);
            iArr3[i3] = (int) j12;
            int i5 = i4 + 2;
            long j13 = (j10 * j3) + (((long) iArr3[i5]) & M) + (j12 >>> 32);
            iArr3[i5] = (int) j13;
            int i6 = i4 + 3;
            long j14 = (j10 * j4) + (((long) iArr3[i6]) & M) + (j13 >>> 32);
            iArr3[i6] = (int) j14;
            iArr3[i4 + 4] = (int) (j14 >>> 32);
            i = i3;
            j = j;
        }
    }

    public static void eyd3OXAZgV(int i, long[] jArr, long[] jArr2) {
        jArr2[i] = jArr[0];
        jArr2[i + 1] = jArr[1];
    }
}
