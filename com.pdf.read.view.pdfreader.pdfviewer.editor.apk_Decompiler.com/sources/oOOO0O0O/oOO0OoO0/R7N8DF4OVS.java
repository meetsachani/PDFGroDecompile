package oOOO0O0O.oOO0OoO0;

import java.math.BigInteger;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

public abstract class R7N8DF4OVS {
    private static final long M = 4294967295L;

    public static boolean BsUTWEAMAI(int[] iArr, int[] iArr2) {
        for (int i = 6; i >= 0; i--) {
            if (iArr[i] != iArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void DxDJysLV5r(int[] iArr, int[] iArr2, int i) {
        iArr2[i] = iArr[0];
        iArr2[i + 1] = iArr[1];
        iArr2[i + 2] = iArr[2];
        iArr2[i + 3] = iArr[3];
        iArr2[i + 4] = iArr[4];
        iArr2[i + 5] = iArr[5];
        iArr2[i + 6] = iArr[6];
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
        long j6 = (((long) iArr[5]) & M) + (((long) iArr2[5]) & M) + (j5 >>> 32);
        iArr3[5] = (int) j6;
        long j7 = (((long) iArr[6]) & M) + (((long) iArr2[6]) & M) + (j6 >>> 32);
        iArr3[6] = (int) j7;
        return (int) (j7 >>> 32);
    }

    public static boolean OooO00o(int[] iArr) {
        for (int i = 0; i < 7; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void OooO0O0(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & M;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = ((long) iArr2[4]) & M;
        long j6 = j3;
        long j7 = ((long) iArr2[5]) & M;
        long j8 = ((long) iArr2[6]) & M;
        long j9 = ((long) iArr[0]) & M;
        long j10 = j9 * j;
        iArr3[0] = (int) j10;
        long j11 = (j9 * j2) + (j10 >>> 32);
        iArr3[1] = (int) j11;
        long j12 = (j9 * j6) + (j11 >>> 32);
        iArr3[2] = (int) j12;
        long j13 = (j9 * j4) + (j12 >>> 32);
        iArr3[3] = (int) j13;
        long j14 = (j9 * j5) + (j13 >>> 32);
        iArr3[4] = (int) j14;
        long j15 = (j9 * j7) + (j14 >>> 32);
        iArr3[5] = (int) j15;
        long j16 = (j9 * j8) + (j15 >>> 32);
        iArr3[6] = (int) j16;
        iArr3[7] = (int) (j16 >>> 32);
        int i = 1;
        for (int i2 = 7; i < i2; i2 = 7) {
            long j17 = ((long) iArr[i]) & M;
            long j18 = j;
            long j19 = (j17 * j) + (((long) iArr3[i]) & M);
            iArr3[i] = (int) j19;
            int i3 = i + 1;
            int i4 = i3;
            long j20 = (j17 * j2) + (((long) iArr3[i3]) & M) + (j19 >>> 32);
            iArr3[i4] = (int) j20;
            int i5 = i + 2;
            long j21 = j2;
            long j22 = (j17 * j6) + (((long) iArr3[i5]) & M) + (j20 >>> 32);
            iArr3[i5] = (int) j22;
            int i6 = i + 3;
            long j23 = (j17 * j4) + (((long) iArr3[i6]) & M) + (j22 >>> 32);
            iArr3[i6] = (int) j23;
            int i7 = i + 4;
            long j24 = (j17 * j5) + (((long) iArr3[i7]) & M) + (j23 >>> 32);
            iArr3[i7] = (int) j24;
            int i8 = i + 5;
            long j25 = (j17 * j7) + (((long) iArr3[i8]) & M) + (j24 >>> 32);
            iArr3[i8] = (int) j25;
            long j26 = j25 >>> 32;
            int i9 = i + 6;
            long j27 = (j17 * j8) + (((long) iArr3[i9]) & M) + j26;
            iArr3[i9] = (int) j27;
            iArr3[i + 7] = (int) (j27 >>> 32);
            j = j18;
            i = i4;
            j2 = j21;
        }
    }

    public static int OooO0OO(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & M;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = ((long) iArr2[4]) & M;
        long j6 = ((long) iArr2[5]) & M;
        long j7 = j;
        long j8 = ((long) iArr2[6]) & M;
        long j9 = 0;
        int i = 0;
        while (i < 7) {
            long j10 = j8;
            long j11 = ((long) iArr[i]) & M;
            long j12 = j6;
            long j13 = (((long) iArr3[i]) & M) + (j11 * j7);
            iArr3[i] = (int) j13;
            int i2 = i + 1;
            long j14 = j2;
            long j15 = (j11 * j2) + (((long) iArr3[i2]) & M) + (j13 >>> 32);
            iArr3[i2] = (int) j15;
            int i3 = i + 2;
            long j16 = (j11 * j3) + (((long) iArr3[i3]) & M) + (j15 >>> 32);
            iArr3[i3] = (int) j16;
            int i4 = i + 3;
            long j17 = (j11 * j4) + (((long) iArr3[i4]) & M) + (j16 >>> 32);
            iArr3[i4] = (int) j17;
            int i5 = i + 4;
            long j18 = (j11 * j5) + (((long) iArr3[i5]) & M) + (j17 >>> 32);
            iArr3[i5] = (int) j18;
            int i6 = i + 5;
            long j19 = (j11 * j12) + (((long) iArr3[i6]) & M) + (j18 >>> 32);
            iArr3[i6] = (int) j19;
            int i7 = i + 6;
            long j20 = (j11 * j10) + (((long) iArr3[i7]) & M) + (j19 >>> 32);
            iArr3[i7] = (int) j20;
            int i8 = i + 7;
            long j21 = (j20 >>> 32) + (((long) iArr3[i8]) & M) + j9;
            iArr3[i8] = (int) j21;
            j9 = j21 >>> 32;
            i = i2;
            j8 = j10;
            j6 = j12;
            j2 = j14;
            j3 = j3;
        }
        return (int) j9;
    }

    public static void OooO0Oo(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & M;
        int i = 14;
        int i2 = 0;
        int i3 = 6;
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
                long j18 = j10;
                long j19 = (((long) iArr2[5]) & M) + (j15 >>> 32);
                long j20 = j15 & M;
                long j21 = (((long) iArr2[6]) & M) + (j19 >>> 32);
                long j22 = j19 & M;
                long j23 = (j17 * j) + j16;
                int i8 = (int) j23;
                iArr2[3] = (i8 << 1) | (i7 >>> 31);
                long eyd3OXAZgV2 = C3038OoooO.eyd3OXAZgV(j17, j11, j23 >>> 32, j20);
                long eyd3OXAZgV3 = C3038OoooO.eyd3OXAZgV(j17, j18, eyd3OXAZgV2 >>> 32, j22);
                long j24 = eyd3OXAZgV2 & M;
                long j25 = j21 + (eyd3OXAZgV3 >>> 32);
                long j26 = eyd3OXAZgV3 & M;
                long j27 = ((long) iArr[4]) & M;
                long j28 = (((long) iArr2[7]) & M) + (j25 >>> 32);
                long j29 = j25 & M;
                long j30 = (((long) iArr2[8]) & M) + (j28 >>> 32);
                long j31 = j28 & M;
                long j32 = (j27 * j) + j24;
                int i9 = (int) j32;
                iArr2[4] = (i8 >>> 31) | (i9 << 1);
                long eyd3OXAZgV4 = C3038OoooO.eyd3OXAZgV(j27, j11, j32 >>> 32, j26);
                long eyd3OXAZgV5 = C3038OoooO.eyd3OXAZgV(j27, j18, eyd3OXAZgV4 >>> 32, j29);
                long j33 = eyd3OXAZgV4 & M;
                long j34 = j17;
                long eyd3OXAZgV6 = C3038OoooO.eyd3OXAZgV(j27, j34, eyd3OXAZgV5 >>> 32, j31);
                long j35 = eyd3OXAZgV5 & M;
                long j36 = j30 + (eyd3OXAZgV6 >>> 32);
                long j37 = eyd3OXAZgV6 & M;
                long j38 = ((long) iArr[5]) & M;
                long j39 = (((long) iArr2[9]) & M) + (j36 >>> 32);
                long j40 = j36 & M;
                long j41 = (((long) iArr2[10]) & M) + (j39 >>> 32);
                long j42 = j39 & M;
                long j43 = (j38 * j) + j33;
                int i10 = (int) j43;
                iArr2[5] = (i10 << 1) | (i9 >>> 31);
                int i11 = i10 >>> 31;
                long eyd3OXAZgV7 = C3038OoooO.eyd3OXAZgV(j38, j11, j43 >>> 32, j35);
                long eyd3OXAZgV8 = C3038OoooO.eyd3OXAZgV(j38, j18, eyd3OXAZgV7 >>> 32, j37);
                long j44 = eyd3OXAZgV7 & M;
                long eyd3OXAZgV9 = C3038OoooO.eyd3OXAZgV(j38, j34, eyd3OXAZgV8 >>> 32, j40);
                long j45 = eyd3OXAZgV8 & M;
                long j46 = j27;
                long eyd3OXAZgV10 = C3038OoooO.eyd3OXAZgV(j38, j46, eyd3OXAZgV9 >>> 32, j42);
                long j47 = eyd3OXAZgV9 & M;
                long j48 = j41 + (eyd3OXAZgV10 >>> 32);
                long j49 = eyd3OXAZgV10 & M;
                long j50 = ((long) iArr[6]) & M;
                long j51 = (((long) iArr2[11]) & M) + (j48 >>> 32);
                long j52 = j48 & M;
                long j53 = (((long) iArr2[12]) & M) + (j51 >>> 32);
                long j54 = M & j51;
                long j55 = (j50 * j) + j44;
                int i12 = (int) j55;
                iArr2[6] = (i12 << 1) | i11;
                int i13 = i12 >>> 31;
                long eyd3OXAZgV11 = C3038OoooO.eyd3OXAZgV(j50, j11, j55 >>> 32, j45);
                long eyd3OXAZgV12 = C3038OoooO.eyd3OXAZgV(j50, j18, eyd3OXAZgV11 >>> 32, j47);
                long j56 = j50;
                long eyd3OXAZgV13 = C3038OoooO.eyd3OXAZgV(j56, j34, eyd3OXAZgV12 >>> 32, j49);
                long eyd3OXAZgV14 = C3038OoooO.eyd3OXAZgV(j50, j46, eyd3OXAZgV13 >>> 32, j52);
                long eyd3OXAZgV15 = C3038OoooO.eyd3OXAZgV(j56, j38, eyd3OXAZgV14 >>> 32, j54);
                long j57 = j53 + (eyd3OXAZgV15 >>> 32);
                int i14 = (int) eyd3OXAZgV11;
                iArr2[7] = (i14 << 1) | i13;
                int i15 = (int) eyd3OXAZgV12;
                iArr2[8] = (i14 >>> 31) | (i15 << 1);
                int i16 = i15 >>> 31;
                int i17 = (int) eyd3OXAZgV13;
                iArr2[9] = i16 | (i17 << 1);
                int i18 = i17 >>> 31;
                int i19 = (int) eyd3OXAZgV14;
                iArr2[10] = i18 | (i19 << 1);
                int i20 = (int) eyd3OXAZgV15;
                iArr2[11] = (i20 << 1) | (i19 >>> 31);
                int i21 = (int) j57;
                iArr2[12] = (i20 >>> 31) | (i21 << 1);
                iArr2[13] = (i21 >>> 31) | ((iArr2[13] + ((int) (j57 >>> 32))) << 1);
                return;
            }
            i3 = i4;
        }
    }

    public static BigInteger OooO0o(int[] iArr) {
        byte[] bArr = new byte[28];
        for (int i = 0; i < 7; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                C4651Wja3o2vx62.OooOoo0(i2, (6 - i) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static int OooO0o0(int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j6 = ((((long) iArr[5]) & M) - (((long) iArr2[5]) & M)) + (j5 >> 32);
        iArr3[5] = (int) j6;
        long j7 = ((((long) iArr[6]) & M) - (((long) iArr2[6]) & M)) + (j6 >> 32);
        iArr3[6] = (int) j7;
        return (int) (j7 >> 32);
    }

    public static boolean OyIbF7L6XB(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 7; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static int[] R7N8DF4OVS(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 224) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[7];
        for (int i = 0; i < 7; i++) {
            iArr[i] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static boolean SJowARcXwM(int[] iArr, int[] iArr2) {
        for (int i = 6; i >= 0; i--) {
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
        long j6 = (((long) iArr[5]) & M) + (((long) iArr2[5]) & M) + (((long) iArr3[5]) & M) + (j5 >>> 32);
        iArr3[5] = (int) j6;
        long j7 = (((long) iArr[6]) & M) + (((long) iArr2[6]) & M) + (((long) iArr3[6]) & M) + (j6 >>> 32);
        iArr3[6] = (int) j7;
        return (int) (j7 >>> 32);
    }

    public static int cWbN6pumKk(int[] iArr) {
        return iArr[0] & 1;
    }

    public static void eyd3OXAZgV(int[] iArr, int[] iArr2) {
        iArr2[0] = iArr[0];
        iArr2[1] = iArr[1];
        iArr2[2] = iArr[2];
        iArr2[3] = iArr[3];
        iArr2[4] = iArr[4];
        iArr2[5] = iArr[5];
        iArr2[6] = iArr[6];
    }
}
