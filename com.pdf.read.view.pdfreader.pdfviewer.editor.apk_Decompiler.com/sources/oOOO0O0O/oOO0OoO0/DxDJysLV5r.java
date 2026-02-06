package oOOO0O0O.oOO0OoO0;

import java.math.BigInteger;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

public abstract class DxDJysLV5r {
    private static final long M = 4294967295L;

    public static int[] BsUTWEAMAI(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 160) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[5];
        for (int i = 0; i < 5; i++) {
            iArr[i] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static boolean DxDJysLV5r(int[] iArr, int[] iArr2) {
        for (int i = 4; i >= 0; i--) {
            if (iArr[i] != iArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static int HISPj7KHQ7(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & M) + (((long) iArr2[0]) & M);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & M) + (((long) iArr2[1]) & M) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & M) + (((long) iArr2[2]) & M) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j4 = (((long) iArr[3]) & M) + (((long) iArr2[3]) & M) + (j3 >>> 32);
        iArr3[3] = (int) j4;
        long j5 = (((long) iArr[4]) & M) + (((long) iArr2[4]) & M) + (j4 >>> 32);
        iArr3[4] = (int) j5;
        return (int) (j5 >>> 32);
    }

    public static void OooO00o(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & M;
        int i = 1;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = ((long) iArr2[4]) & M;
        long j6 = j3;
        long j7 = ((long) iArr[0]) & M;
        long j8 = j7 * j;
        iArr3[0] = (int) j8;
        long j9 = (j7 * j2) + (j8 >>> 32);
        iArr3[1] = (int) j9;
        long j10 = (j7 * j6) + (j9 >>> 32);
        iArr3[2] = (int) j10;
        long j11 = (j7 * j4) + (j10 >>> 32);
        iArr3[3] = (int) j11;
        long j12 = (j7 * j5) + (j11 >>> 32);
        iArr3[4] = (int) j12;
        iArr3[5] = (int) (j12 >>> 32);
        for (int i2 = 5; i < i2; i2 = 5) {
            long j13 = ((long) iArr[i]) & M;
            long j14 = j;
            long j15 = (j13 * j) + (((long) iArr3[i]) & M);
            iArr3[i] = (int) j15;
            int i3 = i + 1;
            int i4 = i3;
            long j16 = (j13 * j2) + (((long) iArr3[i3]) & M) + (j15 >>> 32);
            iArr3[i4] = (int) j16;
            int i5 = i + 2;
            long j17 = j2;
            long j18 = (j13 * j6) + (((long) iArr3[i5]) & M) + (j16 >>> 32);
            iArr3[i5] = (int) j18;
            long j19 = j18 >>> 32;
            int i6 = i + 3;
            long j20 = (j13 * j4) + (((long) iArr3[i6]) & M) + j19;
            iArr3[i6] = (int) j20;
            long j21 = j20 >>> 32;
            int i7 = i + 4;
            long j22 = (j13 * j5) + (((long) iArr3[i7]) & M) + j21;
            iArr3[i7] = (int) j22;
            iArr3[i + 5] = (int) (j22 >>> 32);
            j = j14;
            i = i4;
            j2 = j17;
        }
    }

    public static int OooO0O0(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = 0;
        long j = ((long) iArr2[0]) & M;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = ((long) iArr2[4]) & M;
        long j6 = 0;
        while (i < 5) {
            long j7 = j6;
            long j8 = ((long) iArr[i]) & M;
            long j9 = j;
            long j10 = (j8 * j) + (((long) iArr3[i]) & M);
            iArr3[i] = (int) j10;
            int i2 = i + 1;
            long j11 = j2;
            long j12 = (j8 * j2) + (((long) iArr3[i2]) & M) + (j10 >>> 32);
            iArr3[i2] = (int) j12;
            int i3 = i + 2;
            long j13 = (j8 * j3) + (((long) iArr3[i3]) & M) + (j12 >>> 32);
            iArr3[i3] = (int) j13;
            int i4 = i + 3;
            long j14 = (j8 * j4) + (((long) iArr3[i4]) & M) + (j13 >>> 32);
            iArr3[i4] = (int) j14;
            int i5 = i + 4;
            long j15 = (j8 * j5) + (((long) iArr3[i5]) & M) + (j14 >>> 32);
            iArr3[i5] = (int) j15;
            int i6 = i + 5;
            long j16 = (j15 >>> 32) + (((long) iArr3[i6]) & M) + j7;
            iArr3[i6] = (int) j16;
            j6 = j16 >>> 32;
            j = j9;
            i = i2;
            j2 = j11;
        }
        return (int) j6;
    }

    public static void OooO0OO(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & M;
        int i = 10;
        int i2 = 0;
        int i3 = 4;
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
                long j9 = j7 + (j8 >>> 32);
                long j10 = ((long) iArr[2]) & M;
                long j11 = j6;
                long j12 = ((long) iArr2[3]) & M;
                long j13 = ((long) iArr2[4]) & M;
                long j14 = j9 + (j10 * j);
                int i6 = (int) j14;
                iArr2[2] = (i5 >>> 31) | (i6 << 1);
                int i7 = i6 >>> 31;
                long eyd3OXAZgV = C3038OoooO.eyd3OXAZgV(j10, j11, j14 >>> 32, j12);
                long j15 = j13 + (eyd3OXAZgV >>> 32);
                long j16 = eyd3OXAZgV & M;
                long j17 = ((long) iArr[3]) & M;
                long j18 = (((long) iArr2[5]) & M) + (j15 >>> 32);
                long j19 = j15 & M;
                long j20 = (((long) iArr2[6]) & M) + (j18 >>> 32);
                long j21 = j18 & M;
                long j22 = (j17 * j) + j16;
                int i8 = (int) j22;
                iArr2[3] = i7 | (i8 << 1);
                int i9 = i8 >>> 31;
                long eyd3OXAZgV2 = C3038OoooO.eyd3OXAZgV(j17, j11, j22 >>> 32, j19);
                long eyd3OXAZgV3 = C3038OoooO.eyd3OXAZgV(j17, j10, eyd3OXAZgV2 >>> 32, j21);
                long j23 = eyd3OXAZgV2 & M;
                long j24 = j20 + (eyd3OXAZgV3 >>> 32);
                long j25 = eyd3OXAZgV3 & M;
                long j26 = ((long) iArr[4]) & M;
                long j27 = (((long) iArr2[7]) & M) + (j24 >>> 32);
                long j28 = j24 & M;
                long j29 = (((long) iArr2[8]) & M) + (j27 >>> 32);
                long j30 = j27 & M;
                long j31 = (j * j26) + j23;
                int i10 = (int) j31;
                iArr2[4] = (i10 << 1) | i9;
                long eyd3OXAZgV4 = C3038OoooO.eyd3OXAZgV(j26, j11, j31 >>> 32, j25);
                long eyd3OXAZgV5 = C3038OoooO.eyd3OXAZgV(j26, j10, eyd3OXAZgV4 >>> 32, j28);
                long eyd3OXAZgV6 = C3038OoooO.eyd3OXAZgV(j26, j17, eyd3OXAZgV5 >>> 32, j30);
                long j32 = j29 + (eyd3OXAZgV6 >>> 32);
                int i11 = (int) eyd3OXAZgV4;
                iArr2[5] = (i11 << 1) | (i10 >>> 31);
                int i12 = (int) eyd3OXAZgV5;
                iArr2[6] = (i11 >>> 31) | (i12 << 1);
                int i13 = i12 >>> 31;
                int i14 = (int) eyd3OXAZgV6;
                iArr2[7] = i13 | (i14 << 1);
                int i15 = i14 >>> 31;
                int i16 = (int) j32;
                iArr2[8] = i15 | (i16 << 1);
                iArr2[9] = ((iArr2[9] + ((int) (j32 >>> 32))) << 1) | (i16 >>> 31);
                return;
            }
            i3 = i4;
        }
    }

    public static int OooO0Oo(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & M) - (((long) iArr2[0]) & M);
        iArr3[0] = (int) j;
        long j2 = ((((long) iArr[1]) & M) - (((long) iArr2[1]) & M)) + (j >> 32);
        iArr3[1] = (int) j2;
        long j3 = ((((long) iArr[2]) & M) - (((long) iArr2[2]) & M)) + (j2 >> 32);
        iArr3[2] = (int) j3;
        long j4 = ((((long) iArr[3]) & M) - (((long) iArr2[3]) & M)) + (j3 >> 32);
        iArr3[3] = (int) j4;
        long j5 = ((((long) iArr[4]) & M) - (((long) iArr2[4]) & M)) + (j4 >> 32);
        iArr3[4] = (int) j5;
        return (int) (j5 >> 32);
    }

    public static BigInteger OooO0o(int[] iArr) {
        byte[] bArr = new byte[20];
        for (int i = 0; i < 5; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                C4651Wja3o2vx62.OooOoo0(i2, (4 - i) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void OooO0o0(int[] iArr, int[] iArr2) {
        long j = (((long) iArr2[0]) & M) - (((long) iArr[0]) & M);
        iArr2[0] = (int) j;
        long j2 = ((((long) iArr2[1]) & M) - (((long) iArr[1]) & M)) + (j >> 32);
        iArr2[1] = (int) j2;
        long j3 = ((((long) iArr2[2]) & M) - (((long) iArr[2]) & M)) + (j2 >> 32);
        iArr2[2] = (int) j3;
        long j4 = ((((long) iArr2[3]) & M) - (((long) iArr[3]) & M)) + (j3 >> 32);
        iArr2[3] = (int) j4;
        iArr2[4] = (int) (((((long) iArr2[4]) & M) - (M & ((long) iArr[4]))) + (j4 >> 32));
    }

    public static boolean OyIbF7L6XB(int[] iArr) {
        for (int i = 0; i < 5; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static int R7N8DF4OVS(int[] iArr) {
        return iArr[0] & 1;
    }

    public static boolean SJowARcXwM(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 5; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static int Wja3o2vx62(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[0]) & M) + (((long) iArr2[0]) & M) + (((long) iArr3[0]) & M);
        iArr3[0] = (int) j;
        long j2 = (((long) iArr[1]) & M) + (((long) iArr2[1]) & M) + (((long) iArr3[1]) & M) + (j >>> 32);
        iArr3[1] = (int) j2;
        long j3 = (((long) iArr[2]) & M) + (((long) iArr2[2]) & M) + (((long) iArr3[2]) & M) + (j2 >>> 32);
        iArr3[2] = (int) j3;
        long j4 = (((long) iArr[3]) & M) + (((long) iArr2[3]) & M) + (((long) iArr3[3]) & M) + (j3 >>> 32);
        iArr3[3] = (int) j4;
        long j5 = (((long) iArr[4]) & M) + (((long) iArr2[4]) & M) + (((long) iArr3[4]) & M) + (j4 >>> 32);
        iArr3[4] = (int) j5;
        return (int) (j5 >>> 32);
    }

    public static boolean cWbN6pumKk(int[] iArr, int[] iArr2) {
        for (int i = 4; i >= 0; i--) {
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

    public static void eyd3OXAZgV(int[] iArr, int[] iArr2, int i) {
        iArr2[i] = iArr[0];
        iArr2[i + 1] = iArr[1];
        iArr2[i + 2] = iArr[2];
        iArr2[i + 3] = iArr[3];
        iArr2[i + 4] = iArr[4];
    }
}
