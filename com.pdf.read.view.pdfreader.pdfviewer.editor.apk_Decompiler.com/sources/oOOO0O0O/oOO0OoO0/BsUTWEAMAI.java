package oOOO0O0O.oOO0OoO0;

import java.math.BigInteger;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

public abstract class BsUTWEAMAI {
    private static final long M = 4294967295L;

    public static void BsUTWEAMAI(int[] iArr, int[] iArr2, int i) {
        iArr2[i] = iArr[0];
        iArr2[i + 1] = iArr[1];
        iArr2[i + 2] = iArr[2];
        iArr2[i + 3] = iArr[3];
        iArr2[i + 4] = iArr[4];
        iArr2[i + 5] = iArr[5];
    }

    public static int DxDJysLV5r(int[] iArr, int[] iArr2) {
        long j = (((long) iArr[6]) & M) + (((long) iArr2[12]) & M);
        int i = (int) j;
        iArr[6] = i;
        iArr2[12] = i;
        long j2 = (((long) iArr[7]) & M) + (((long) iArr2[13]) & M) + (j >>> 32);
        int i2 = (int) j2;
        iArr[7] = i2;
        iArr2[13] = i2;
        long j3 = (((long) iArr[8]) & M) + (((long) iArr2[14]) & M) + (j2 >>> 32);
        int i3 = (int) j3;
        iArr[8] = i3;
        iArr2[14] = i3;
        long j4 = (((long) iArr[9]) & M) + (((long) iArr2[15]) & M) + (j3 >>> 32);
        int i4 = (int) j4;
        iArr[9] = i4;
        iArr2[15] = i4;
        long j5 = (((long) iArr[10]) & M) + (((long) iArr2[16]) & M) + (j4 >>> 32);
        int i5 = (int) j5;
        iArr[10] = i5;
        iArr2[16] = i5;
        long j6 = (((long) iArr[11]) & M) + (M & ((long) iArr2[17])) + (j5 >>> 32);
        int i6 = (int) j6;
        iArr[11] = i6;
        iArr2[17] = i6;
        return (int) (j6 >>> 32);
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
        return (int) (j6 >>> 32);
    }

    public static void OooO(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & M;
        int i = 12;
        int i2 = 0;
        int i3 = 5;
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
                long j17 = j;
                long j18 = ((long) iArr[3]) & M;
                long j19 = (((long) iArr2[5]) & M) + (j15 >>> 32);
                long j20 = j15 & M;
                long j21 = (((long) iArr2[6]) & M) + (j19 >>> 32);
                long j22 = j19 & M;
                long j23 = (j18 * j17) + j16;
                int i8 = (int) j23;
                iArr2[3] = (i8 << 1) | (i7 >>> 31);
                long eyd3OXAZgV2 = C3038OoooO.eyd3OXAZgV(j18, j11, j23 >>> 32, j20);
                long eyd3OXAZgV3 = C3038OoooO.eyd3OXAZgV(j18, j10, eyd3OXAZgV2 >>> 32, j22);
                long j24 = eyd3OXAZgV2 & M;
                long j25 = j21 + (eyd3OXAZgV3 >>> 32);
                long j26 = eyd3OXAZgV3 & M;
                long j27 = ((long) iArr[4]) & M;
                long j28 = (((long) iArr2[7]) & M) + (j25 >>> 32);
                long j29 = j25 & M;
                long j30 = (((long) iArr2[8]) & M) + (j28 >>> 32);
                long j31 = j28 & M;
                long j32 = (j27 * j17) + j24;
                int i9 = (int) j32;
                iArr2[4] = (i9 << 1) | (i8 >>> 31);
                int i10 = i9 >>> 31;
                long eyd3OXAZgV4 = C3038OoooO.eyd3OXAZgV(j27, j11, j32 >>> 32, j26);
                long eyd3OXAZgV5 = C3038OoooO.eyd3OXAZgV(j27, j10, eyd3OXAZgV4 >>> 32, j29);
                long j33 = eyd3OXAZgV4 & M;
                long j34 = j18;
                long eyd3OXAZgV6 = C3038OoooO.eyd3OXAZgV(j27, j34, eyd3OXAZgV5 >>> 32, j31);
                long j35 = eyd3OXAZgV5 & M;
                long j36 = j30 + (eyd3OXAZgV6 >>> 32);
                long j37 = eyd3OXAZgV6 & M;
                long j38 = ((long) iArr[5]) & M;
                long j39 = (((long) iArr2[9]) & M) + (j36 >>> 32);
                long j40 = j36 & M;
                long j41 = (((long) iArr2[10]) & M) + (j39 >>> 32);
                long j42 = M & j39;
                long j43 = (j38 * j17) + j33;
                int i11 = (int) j43;
                iArr2[5] = (i11 << 1) | i10;
                long eyd3OXAZgV7 = C3038OoooO.eyd3OXAZgV(j38, j11, j43 >>> 32, j35);
                long eyd3OXAZgV8 = C3038OoooO.eyd3OXAZgV(j38, j10, eyd3OXAZgV7 >>> 32, j37);
                long j44 = j38;
                long eyd3OXAZgV9 = C3038OoooO.eyd3OXAZgV(j44, j34, eyd3OXAZgV8 >>> 32, j40);
                long eyd3OXAZgV10 = C3038OoooO.eyd3OXAZgV(j44, j27, eyd3OXAZgV9 >>> 32, j42);
                long j45 = j41 + (eyd3OXAZgV10 >>> 32);
                int i12 = (int) eyd3OXAZgV7;
                iArr2[6] = (i12 << 1) | (i11 >>> 31);
                int i13 = (int) eyd3OXAZgV8;
                iArr2[7] = (i12 >>> 31) | (i13 << 1);
                int i14 = (int) eyd3OXAZgV9;
                iArr2[8] = (i14 << 1) | (i13 >>> 31);
                int i15 = (int) eyd3OXAZgV10;
                iArr2[9] = (i14 >>> 31) | (i15 << 1);
                int i16 = i15 >>> 31;
                int i17 = (int) j45;
                iArr2[10] = i16 | (i17 << 1);
                iArr2[11] = (i17 >>> 31) | ((iArr2[11] + ((int) (j45 >>> 32))) << 1);
                return;
            }
            i3 = i4;
        }
    }

    public static int OooO00o(int[] iArr) {
        return iArr[0] & 1;
    }

    public static boolean OooO0O0(int[] iArr, int[] iArr2) {
        for (int i = 5; i >= 0; i--) {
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

    public static boolean OooO0OO(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 6; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean OooO0Oo(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 3; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean OooO0o(long[] jArr) {
        for (int i = 0; i < 3; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean OooO0o0(int[] iArr) {
        for (int i = 0; i < 6; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void OooO0oO(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & M;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = ((long) iArr2[4]) & M;
        long j6 = j3;
        long j7 = ((long) iArr2[5]) & M;
        long j8 = ((long) iArr[0]) & M;
        long j9 = j8 * j;
        iArr3[0] = (int) j9;
        long j10 = (j8 * j2) + (j9 >>> 32);
        iArr3[1] = (int) j10;
        long j11 = (j8 * j6) + (j10 >>> 32);
        iArr3[2] = (int) j11;
        long j12 = (j8 * j4) + (j11 >>> 32);
        iArr3[3] = (int) j12;
        long j13 = (j8 * j5) + (j12 >>> 32);
        iArr3[4] = (int) j13;
        long j14 = (j8 * j7) + (j13 >>> 32);
        iArr3[5] = (int) j14;
        iArr3[6] = (int) (j14 >>> 32);
        int i = 1;
        for (int i2 = 6; i < i2; i2 = 6) {
            long j15 = ((long) iArr[i]) & M;
            long j16 = j;
            long j17 = (j15 * j) + (((long) iArr3[i]) & M);
            iArr3[i] = (int) j17;
            int i3 = i + 1;
            int i4 = i3;
            long j18 = (j15 * j2) + (((long) iArr3[i3]) & M) + (j17 >>> 32);
            iArr3[i4] = (int) j18;
            int i5 = i + 2;
            long j19 = j2;
            long j20 = (j15 * j6) + (((long) iArr3[i5]) & M) + (j18 >>> 32);
            iArr3[i5] = (int) j20;
            int i6 = i + 3;
            long j21 = (j15 * j4) + (((long) iArr3[i6]) & M) + (j20 >>> 32);
            iArr3[i6] = (int) j21;
            int i7 = i + 4;
            long j22 = (j15 * j5) + (((long) iArr3[i7]) & M) + (j21 >>> 32);
            iArr3[i7] = (int) j22;
            long j23 = j22 >>> 32;
            int i8 = i + 5;
            long j24 = (j15 * j7) + (((long) iArr3[i8]) & M) + j23;
            iArr3[i8] = (int) j24;
            iArr3[i + 6] = (int) (j24 >>> 32);
            j = j16;
            i = i4;
            j2 = j19;
        }
    }

    public static int OooO0oo(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = 0;
        long j = ((long) iArr2[0]) & M;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = ((long) iArr2[4]) & M;
        long j6 = ((long) iArr2[5]) & M;
        long j7 = 0;
        while (i < 6) {
            long j8 = j6;
            long j9 = ((long) iArr[i]) & M;
            long j10 = j;
            long j11 = (((long) iArr3[i]) & M) + (j9 * j);
            iArr3[i] = (int) j11;
            int i2 = i + 1;
            long j12 = j2;
            long j13 = (j9 * j2) + (((long) iArr3[i2]) & M) + (j11 >>> 32);
            iArr3[i2] = (int) j13;
            int i3 = i + 2;
            long j14 = (j9 * j3) + (((long) iArr3[i3]) & M) + (j13 >>> 32);
            iArr3[i3] = (int) j14;
            int i4 = i + 3;
            long j15 = (j9 * j4) + (((long) iArr3[i4]) & M) + (j14 >>> 32);
            iArr3[i4] = (int) j15;
            int i5 = i + 4;
            long j16 = (j9 * j5) + (((long) iArr3[i5]) & M) + (j15 >>> 32);
            iArr3[i5] = (int) j16;
            int i6 = i + 5;
            long j17 = (j9 * j8) + (((long) iArr3[i6]) & M) + (j16 >>> 32);
            iArr3[i6] = (int) j17;
            int i7 = i + 6;
            long j18 = (j17 >>> 32) + (((long) iArr3[i7]) & M) + j7;
            iArr3[i7] = (int) j18;
            j7 = j18 >>> 32;
            i = i2;
            j6 = j8;
            j = j10;
            j2 = j12;
        }
        return (int) j7;
    }

    public static int OooOO0(int[] iArr, int[] iArr2, int[] iArr3) {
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
        return (int) (j6 >> 32);
    }

    public static void OooOO0O(int i, int i2, int[] iArr, int[] iArr2, int[] iArr3) {
        long j = (((long) iArr[i]) & M) - (((long) iArr2[i2]) & M);
        iArr3[0] = (int) j;
        long j2 = ((((long) iArr[i + 1]) & M) - (((long) iArr2[i2 + 1]) & M)) + (j >> 32);
        iArr3[1] = (int) j2;
        long j3 = ((((long) iArr[i + 2]) & M) - (((long) iArr2[i2 + 2]) & M)) + (j2 >> 32);
        iArr3[2] = (int) j3;
        long j4 = ((((long) iArr[i + 3]) & M) - (((long) iArr2[i2 + 3]) & M)) + (j3 >> 32);
        iArr3[3] = (int) j4;
        long j5 = ((((long) iArr[i + 4]) & M) - (((long) iArr2[i2 + 4]) & M)) + (j4 >> 32);
        iArr3[4] = (int) j5;
        iArr3[5] = (int) (((((long) iArr[i + 5]) & M) - (((long) iArr2[i2 + 5]) & M)) + (j5 >> 32));
    }

    public static void OooOO0o(int[] iArr, int[] iArr2) {
        long j = (((long) iArr2[0]) & M) - (((long) iArr[0]) & M);
        iArr2[0] = (int) j;
        long j2 = ((((long) iArr2[1]) & M) - (((long) iArr[1]) & M)) + (j >> 32);
        iArr2[1] = (int) j2;
        long j3 = ((((long) iArr2[2]) & M) - (((long) iArr[2]) & M)) + (j2 >> 32);
        iArr2[2] = (int) j3;
        long j4 = ((((long) iArr2[3]) & M) - (((long) iArr[3]) & M)) + (j3 >> 32);
        iArr2[3] = (int) j4;
        long j5 = ((((long) iArr2[4]) & M) - (((long) iArr[4]) & M)) + (j4 >> 32);
        iArr2[4] = (int) j5;
        iArr2[5] = (int) (((((long) iArr2[5]) & M) - (M & ((long) iArr[5]))) + (j5 >> 32));
    }

    public static BigInteger OooOOO(long[] jArr) {
        byte[] bArr = new byte[24];
        for (int i = 0; i < 3; i++) {
            long j = jArr[i];
            if (j != 0) {
                C4651Wja3o2vx62.Oooo0o0(j, bArr, (2 - i) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger OooOOO0(int[] iArr) {
        byte[] bArr = new byte[24];
        for (int i = 0; i < 6; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                C4651Wja3o2vx62.OooOoo0(i2, (5 - i) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static int[] OyIbF7L6XB(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 192) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[6];
        for (int i = 0; i < 6; i++) {
            iArr[i] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static void R7N8DF4OVS(int i, long[] jArr, long[] jArr2) {
        jArr2[i] = jArr[0];
        jArr2[i + 1] = jArr[1];
        jArr2[i + 2] = jArr[2];
    }

    public static boolean SJowARcXwM(int[] iArr, int[] iArr2) {
        for (int i = 5; i >= 0; i--) {
            if (iArr[i] != iArr2[i]) {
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
        long j6 = (((long) iArr[5]) & M) + (((long) iArr2[5]) & M) + (((long) iArr3[5]) & M) + (j5 >>> 32);
        iArr3[5] = (int) j6;
        return (int) (j6 >>> 32);
    }

    public static boolean cWbN6pumKk(int[] iArr, int[] iArr2, int[] iArr3) {
        boolean z;
        int i = 5;
        while (true) {
            z = true;
            if (i < 0) {
                break;
            }
            int i2 = iArr[6 + i] ^ Integer.MIN_VALUE;
            int i3 = Integer.MIN_VALUE ^ iArr2[i];
            if (i2 < i3) {
                z = false;
                break;
            } else if (i2 > i3) {
                break;
            } else {
                i--;
            }
        }
        if (z) {
            OooOO0O(6, 0, iArr, iArr2, iArr3);
        } else {
            OooOO0O(0, 6, iArr2, iArr, iArr3);
        }
        return z;
    }

    public static int eyd3OXAZgV(int i, int i2, int i3, int[] iArr, int[] iArr2) {
        long j = (((long) iArr[i]) & M) + (((long) iArr2[i2]) & M) + (((long) i3) & M);
        iArr2[i2] = (int) j;
        int i4 = i2 + 1;
        long j2 = (((long) iArr[i + 1]) & M) + (((long) iArr2[i4]) & M) + (j >>> 32);
        iArr2[i4] = (int) j2;
        int i5 = i2 + 2;
        long j3 = (((long) iArr[i + 2]) & M) + (((long) iArr2[i5]) & M) + (j2 >>> 32);
        iArr2[i5] = (int) j3;
        int i6 = i2 + 3;
        long j4 = (((long) iArr[i + 3]) & M) + (((long) iArr2[i6]) & M) + (j3 >>> 32);
        iArr2[i6] = (int) j4;
        int i7 = i2 + 4;
        long j5 = (((long) iArr[i + 4]) & M) + (((long) iArr2[i7]) & M) + (j4 >>> 32);
        iArr2[i7] = (int) j5;
        int i8 = i2 + 5;
        long j6 = (((long) iArr[i + 5]) & M) + (M & ((long) iArr2[i8])) + (j5 >>> 32);
        iArr2[i8] = (int) j6;
        return (int) (j6 >>> 32);
    }
}
