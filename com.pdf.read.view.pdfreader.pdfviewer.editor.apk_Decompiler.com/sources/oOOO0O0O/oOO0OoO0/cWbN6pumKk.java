package oOOO0O0O.oOO0OoO0;

import java.math.BigInteger;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;

public abstract class cWbN6pumKk {
    private static final long M = 4294967295L;

    public static void BsUTWEAMAI(int[] iArr, int[] iArr2, int i) {
        iArr2[i] = iArr[0];
        iArr2[i + 1] = iArr[1];
        iArr2[i + 2] = iArr[2];
        iArr2[i + 3] = iArr[3];
        iArr2[i + 4] = iArr[4];
        iArr2[i + 5] = iArr[5];
        iArr2[i + 6] = iArr[6];
        iArr2[i + 7] = iArr[7];
    }

    public static int DxDJysLV5r(int[] iArr, int[] iArr2) {
        long j = (((long) iArr[8]) & M) + (((long) iArr2[16]) & M);
        int i = (int) j;
        iArr[8] = i;
        iArr2[16] = i;
        long j2 = (((long) iArr[9]) & M) + (((long) iArr2[17]) & M) + (j >>> 32);
        int i2 = (int) j2;
        iArr[9] = i2;
        iArr2[17] = i2;
        long j3 = (((long) iArr[10]) & M) + (((long) iArr2[18]) & M) + (j2 >>> 32);
        int i3 = (int) j3;
        iArr[10] = i3;
        iArr2[18] = i3;
        long j4 = (((long) iArr[11]) & M) + (((long) iArr2[19]) & M) + (j3 >>> 32);
        int i4 = (int) j4;
        iArr[11] = i4;
        iArr2[19] = i4;
        long j5 = (((long) iArr[12]) & M) + (((long) iArr2[20]) & M) + (j4 >>> 32);
        int i5 = (int) j5;
        iArr[12] = i5;
        iArr2[20] = i5;
        long j6 = (((long) iArr[13]) & M) + (((long) iArr2[21]) & M) + (j5 >>> 32);
        int i6 = (int) j6;
        iArr[13] = i6;
        iArr2[21] = i6;
        long j7 = (((long) iArr[14]) & M) + (((long) iArr2[22]) & M) + (j6 >>> 32);
        int i7 = (int) j7;
        iArr[14] = i7;
        iArr2[22] = i7;
        long j8 = (((long) iArr[15]) & M) + (M & ((long) iArr2[23])) + (j7 >>> 32);
        int i8 = (int) j8;
        iArr[15] = i8;
        iArr2[23] = i8;
        return (int) (j8 >>> 32);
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
        long j8 = (((long) iArr[7]) & M) + (((long) iArr2[7]) & M) + (j7 >>> 32);
        iArr3[7] = (int) j8;
        return (int) (j8 >>> 32);
    }

    public static void OooO(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & M;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = ((long) iArr2[4]) & M;
        long j6 = j3;
        long j7 = ((long) iArr2[5]) & M;
        long j8 = ((long) iArr2[6]) & M;
        long j9 = ((long) iArr2[7]) & M;
        long j10 = ((long) iArr[0]) & M;
        long j11 = j10 * j;
        iArr3[0] = (int) j11;
        long j12 = (j10 * j2) + (j11 >>> 32);
        iArr3[1] = (int) j12;
        long j13 = (j10 * j6) + (j12 >>> 32);
        iArr3[2] = (int) j13;
        long j14 = (j10 * j4) + (j13 >>> 32);
        iArr3[3] = (int) j14;
        long j15 = (j10 * j5) + (j14 >>> 32);
        iArr3[4] = (int) j15;
        long j16 = (j10 * j7) + (j15 >>> 32);
        iArr3[5] = (int) j16;
        long j17 = (j10 * j8) + (j16 >>> 32);
        iArr3[6] = (int) j17;
        long j18 = (j10 * j9) + (j17 >>> 32);
        iArr3[7] = (int) j18;
        iArr3[8] = (int) (j18 >>> 32);
        int i = 1;
        for (int i2 = 8; i < i2; i2 = 8) {
            long j19 = ((long) iArr[i]) & M;
            long j20 = j;
            long j21 = (j19 * j) + (((long) iArr3[i]) & M);
            iArr3[i] = (int) j21;
            int i3 = i + 1;
            int i4 = i3;
            long j22 = (j19 * j2) + (((long) iArr3[i3]) & M) + (j21 >>> 32);
            iArr3[i4] = (int) j22;
            int i5 = i + 2;
            long j23 = j2;
            long j24 = (j19 * j6) + (((long) iArr3[i5]) & M) + (j22 >>> 32);
            iArr3[i5] = (int) j24;
            int i6 = i + 3;
            long j25 = (j19 * j4) + (((long) iArr3[i6]) & M) + (j24 >>> 32);
            iArr3[i6] = (int) j25;
            int i7 = i + 4;
            long j26 = (j19 * j5) + (((long) iArr3[i7]) & M) + (j25 >>> 32);
            iArr3[i7] = (int) j26;
            int i8 = i + 5;
            long j27 = (j19 * j7) + (((long) iArr3[i8]) & M) + (j26 >>> 32);
            iArr3[i8] = (int) j27;
            int i9 = i + 6;
            long j28 = (j19 * j8) + (((long) iArr3[i9]) & M) + (j27 >>> 32);
            iArr3[i9] = (int) j28;
            long j29 = j28 >>> 32;
            int i10 = i + 7;
            long j30 = (j19 * j9) + (((long) iArr3[i10]) & M) + j29;
            iArr3[i10] = (int) j30;
            iArr3[i + 8] = (int) (j30 >>> 32);
            j = j20;
            i = i4;
            j2 = j23;
        }
    }

    public static boolean OooO00o(long[] jArr, long[] jArr2) {
        for (int i = 3; i >= 0; i--) {
            if (jArr[i] != jArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static int[] OooO0O0(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new IllegalArgumentException();
        }
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
        }
        return iArr;
    }

    public static int OooO0OO(int[] iArr) {
        return iArr[0] & 1;
    }

    public static boolean OooO0Oo(int[] iArr, int[] iArr2) {
        for (int i = 7; i >= 0; i--) {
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

    public static boolean OooO0o(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 4; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean OooO0o0(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i = 1; i < 8; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean OooO0oO(int[] iArr) {
        for (int i = 0; i < 8; i++) {
            if (iArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean OooO0oo(long[] jArr) {
        for (int i = 0; i < 4; i++) {
            if (jArr[i] != 0) {
                return false;
            }
        }
        return true;
    }

    public static int OooOO0(int[] iArr, int[] iArr2, int[] iArr3) {
        long j = ((long) iArr2[0]) & M;
        long j2 = ((long) iArr2[1]) & M;
        long j3 = ((long) iArr2[2]) & M;
        long j4 = ((long) iArr2[3]) & M;
        long j5 = ((long) iArr2[4]) & M;
        long j6 = ((long) iArr2[5]) & M;
        long j7 = j;
        long j8 = ((long) iArr2[6]) & M;
        long j9 = ((long) iArr2[7]) & M;
        long j10 = 0;
        int i = 0;
        while (i < 8) {
            long j11 = j9;
            long j12 = ((long) iArr[i]) & M;
            long j13 = j6;
            long j14 = (((long) iArr3[i]) & M) + (j12 * j7);
            iArr3[i] = (int) j14;
            int i2 = i + 1;
            long j15 = j2;
            long j16 = (j12 * j2) + (((long) iArr3[i2]) & M) + (j14 >>> 32);
            iArr3[i2] = (int) j16;
            int i3 = i + 2;
            long j17 = (j12 * j3) + (((long) iArr3[i3]) & M) + (j16 >>> 32);
            iArr3[i3] = (int) j17;
            int i4 = i + 3;
            long j18 = (j12 * j4) + (((long) iArr3[i4]) & M) + (j17 >>> 32);
            iArr3[i4] = (int) j18;
            int i5 = i + 4;
            long j19 = (j12 * j5) + (((long) iArr3[i5]) & M) + (j18 >>> 32);
            iArr3[i5] = (int) j19;
            int i6 = i + 5;
            long j20 = (j12 * j13) + (((long) iArr3[i6]) & M) + (j19 >>> 32);
            iArr3[i6] = (int) j20;
            int i7 = i + 6;
            long j21 = (j12 * j8) + (((long) iArr3[i7]) & M) + (j20 >>> 32);
            iArr3[i7] = (int) j21;
            int i8 = i + 7;
            long j22 = (j12 * j11) + (((long) iArr3[i8]) & M) + (j21 >>> 32);
            iArr3[i8] = (int) j22;
            int i9 = i + 8;
            long j23 = (j22 >>> 32) + (((long) iArr3[i9]) & M) + j10;
            iArr3[i9] = (int) j23;
            j10 = j23 >>> 32;
            i = i2;
            j9 = j11;
            j6 = j13;
            j2 = j15;
            j3 = j3;
        }
        return (int) j10;
    }

    public static void OooOO0O(int[] iArr, int[] iArr2) {
        long j = ((long) iArr[0]) & M;
        int i = 16;
        int i2 = 0;
        int i3 = 7;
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
                long j28 = j17;
                long j29 = (((long) iArr2[7]) & M) + (j25 >>> 32);
                long j30 = j25 & M;
                long j31 = (((long) iArr2[8]) & M) + (j29 >>> 32);
                long j32 = j29 & M;
                long j33 = (j27 * j) + j24;
                int i9 = (int) j33;
                iArr2[4] = (i8 >>> 31) | (i9 << 1);
                int i10 = i9 >>> 31;
                long eyd3OXAZgV4 = C3038OoooO.eyd3OXAZgV(j27, j11, j33 >>> 32, j26);
                long eyd3OXAZgV5 = C3038OoooO.eyd3OXAZgV(j27, j18, eyd3OXAZgV4 >>> 32, j30);
                long j34 = eyd3OXAZgV4 & M;
                long j35 = j28;
                long eyd3OXAZgV6 = C3038OoooO.eyd3OXAZgV(j27, j35, eyd3OXAZgV5 >>> 32, j32);
                long j36 = eyd3OXAZgV5 & M;
                long j37 = j31 + (eyd3OXAZgV6 >>> 32);
                long j38 = eyd3OXAZgV6 & M;
                long j39 = ((long) iArr[5]) & M;
                long j40 = (((long) iArr2[9]) & M) + (j37 >>> 32);
                long j41 = j37 & M;
                long j42 = (((long) iArr2[10]) & M) + (j40 >>> 32);
                long j43 = j40 & M;
                long j44 = (j39 * j) + j34;
                int i11 = (int) j44;
                iArr2[5] = (i11 << 1) | i10;
                long eyd3OXAZgV7 = C3038OoooO.eyd3OXAZgV(j39, j11, j44 >>> 32, j36);
                long eyd3OXAZgV8 = C3038OoooO.eyd3OXAZgV(j39, j18, eyd3OXAZgV7 >>> 32, j38);
                long j45 = eyd3OXAZgV7 & M;
                long eyd3OXAZgV9 = C3038OoooO.eyd3OXAZgV(j39, j35, eyd3OXAZgV8 >>> 32, j41);
                long j46 = eyd3OXAZgV8 & M;
                long j47 = j27;
                long eyd3OXAZgV10 = C3038OoooO.eyd3OXAZgV(j39, j47, eyd3OXAZgV9 >>> 32, j43);
                long j48 = eyd3OXAZgV9 & M;
                long j49 = j42 + (eyd3OXAZgV10 >>> 32);
                long j50 = eyd3OXAZgV10 & M;
                long j51 = ((long) iArr[6]) & M;
                long j52 = (((long) iArr2[11]) & M) + (j49 >>> 32);
                long j53 = j49 & M;
                long j54 = (((long) iArr2[12]) & M) + (j52 >>> 32);
                long j55 = j52 & M;
                long j56 = (j51 * j) + j45;
                int i12 = (int) j56;
                iArr2[6] = (i11 >>> 31) | (i12 << 1);
                int i13 = i12 >>> 31;
                long eyd3OXAZgV11 = C3038OoooO.eyd3OXAZgV(j51, j11, j56 >>> 32, j46);
                long eyd3OXAZgV12 = C3038OoooO.eyd3OXAZgV(j51, j18, eyd3OXAZgV11 >>> 32, j48);
                long j57 = eyd3OXAZgV11 & M;
                long j58 = j51;
                long eyd3OXAZgV13 = C3038OoooO.eyd3OXAZgV(j58, j35, eyd3OXAZgV12 >>> 32, j50);
                long j59 = eyd3OXAZgV12 & M;
                long eyd3OXAZgV14 = C3038OoooO.eyd3OXAZgV(j51, j47, eyd3OXAZgV13 >>> 32, j53);
                long j60 = eyd3OXAZgV13 & M;
                long eyd3OXAZgV15 = C3038OoooO.eyd3OXAZgV(j58, j39, eyd3OXAZgV14 >>> 32, j55);
                long j61 = eyd3OXAZgV14 & M;
                long j62 = j54 + (eyd3OXAZgV15 >>> 32);
                long j63 = eyd3OXAZgV15 & M;
                long j64 = ((long) iArr[7]) & M;
                long j65 = (((long) iArr2[13]) & M) + (j62 >>> 32);
                long j66 = j62 & M;
                long j67 = (((long) iArr2[14]) & M) + (j65 >>> 32);
                long j68 = M & j65;
                long j69 = (j * j64) + j57;
                int i14 = (int) j69;
                iArr2[7] = i13 | (i14 << 1);
                int i15 = i14 >>> 31;
                long eyd3OXAZgV16 = C3038OoooO.eyd3OXAZgV(j64, j11, j69 >>> 32, j59);
                long eyd3OXAZgV17 = C3038OoooO.eyd3OXAZgV(j64, j18, eyd3OXAZgV16 >>> 32, j60);
                long j70 = j64;
                long eyd3OXAZgV18 = C3038OoooO.eyd3OXAZgV(j70, j28, eyd3OXAZgV17 >>> 32, j61);
                long j71 = j64;
                long eyd3OXAZgV19 = C3038OoooO.eyd3OXAZgV(j71, j47, eyd3OXAZgV18 >>> 32, j63);
                long eyd3OXAZgV20 = C3038OoooO.eyd3OXAZgV(j70, j39, eyd3OXAZgV19 >>> 32, j66);
                long eyd3OXAZgV21 = C3038OoooO.eyd3OXAZgV(j71, j51, eyd3OXAZgV20 >>> 32, j68);
                long j72 = j67 + (eyd3OXAZgV21 >>> 32);
                int i16 = (int) eyd3OXAZgV16;
                iArr2[8] = (i16 << 1) | i15;
                int i17 = (int) eyd3OXAZgV17;
                iArr2[9] = (i16 >>> 31) | (i17 << 1);
                int i18 = i17 >>> 31;
                int i19 = (int) eyd3OXAZgV18;
                iArr2[10] = i18 | (i19 << 1);
                int i20 = i19 >>> 31;
                int i21 = (int) eyd3OXAZgV19;
                iArr2[11] = i20 | (i21 << 1);
                int i22 = i21 >>> 31;
                int i23 = (int) eyd3OXAZgV20;
                iArr2[12] = i22 | (i23 << 1);
                int i24 = i23 >>> 31;
                int i25 = (int) eyd3OXAZgV21;
                iArr2[13] = i24 | (i25 << 1);
                int i26 = i25 >>> 31;
                int i27 = (int) j72;
                iArr2[14] = i26 | (i27 << 1);
                iArr2[15] = ((iArr2[15] + ((int) (j72 >>> 32))) << 1) | (i27 >>> 31);
                return;
            }
            i3 = i4;
        }
    }

    public static int OooOO0o(int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j8 = ((((long) iArr[7]) & M) - (((long) iArr2[7]) & M)) + (j7 >> 32);
        iArr3[7] = (int) j8;
        return (int) (j8 >> 32);
    }

    public static void OooOOO(int[] iArr, int[] iArr2) {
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
        long j6 = ((((long) iArr2[5]) & M) - (((long) iArr[5]) & M)) + (j5 >> 32);
        iArr2[5] = (int) j6;
        long j7 = ((((long) iArr2[6]) & M) - (((long) iArr[6]) & M)) + (j6 >> 32);
        iArr2[6] = (int) j7;
        iArr2[7] = (int) (((((long) iArr2[7]) & M) - (M & ((long) iArr[7]))) + (j7 >> 32));
    }

    public static void OooOOO0(int i, int i2, int[] iArr, int[] iArr2, int[] iArr3) {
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
        long j6 = ((((long) iArr[i + 5]) & M) - (((long) iArr2[i2 + 5]) & M)) + (j5 >> 32);
        iArr3[5] = (int) j6;
        long j7 = ((((long) iArr[i + 6]) & M) - (((long) iArr2[i2 + 6]) & M)) + (j6 >> 32);
        iArr3[6] = (int) j7;
        iArr3[7] = (int) (((((long) iArr[i + 7]) & M) - (((long) iArr2[i2 + 7]) & M)) + (j7 >> 32));
    }

    public static BigInteger OooOOOO(int[] iArr) {
        byte[] bArr = new byte[32];
        for (int i = 0; i < 8; i++) {
            int i2 = iArr[i];
            if (i2 != 0) {
                C4651Wja3o2vx62.OooOoo0(i2, (7 - i) << 2, bArr);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger OooOOOo(long[] jArr) {
        byte[] bArr = new byte[32];
        for (int i = 0; i < 4; i++) {
            long j = jArr[i];
            if (j != 0) {
                C4651Wja3o2vx62.Oooo0o0(j, bArr, (3 - i) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static boolean OyIbF7L6XB(int[] iArr, int[] iArr2) {
        for (int i = 7; i >= 0; i--) {
            if (iArr[i] != iArr2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void R7N8DF4OVS(int i, long[] jArr, long[] jArr2) {
        jArr2[i] = jArr[0];
        jArr2[i + 1] = jArr[1];
        jArr2[i + 2] = jArr[2];
        jArr2[i + 3] = jArr[3];
    }

    public static boolean SJowARcXwM(int[] iArr, int[] iArr2, int[] iArr3) {
        boolean z;
        int i = 7;
        while (true) {
            z = true;
            if (i < 0) {
                break;
            }
            int i2 = iArr[8 + i] ^ Integer.MIN_VALUE;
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
            OooOOO0(8, 0, iArr, iArr2, iArr3);
        } else {
            OooOOO0(0, 8, iArr2, iArr, iArr3);
        }
        return z;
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
        long j8 = (((long) iArr[7]) & M) + (((long) iArr2[7]) & M) + (((long) iArr3[7]) & M) + (j7 >>> 32);
        iArr3[7] = (int) j8;
        return (int) (j8 >>> 32);
    }

    public static void cWbN6pumKk(long[] jArr, long[] jArr2) {
        jArr2[0] = jArr[0];
        jArr2[1] = jArr[1];
        jArr2[2] = jArr[2];
        jArr2[3] = jArr[3];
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
        long j6 = (((long) iArr[i + 5]) & M) + (((long) iArr2[i8]) & M) + (j5 >>> 32);
        iArr2[i8] = (int) j6;
        int i9 = i2 + 6;
        long j7 = (((long) iArr[i + 6]) & M) + (((long) iArr2[i9]) & M) + (j6 >>> 32);
        iArr2[i9] = (int) j7;
        int i10 = i2 + 7;
        long j8 = (((long) iArr[i + 7]) & M) + (M & ((long) iArr2[i10])) + (j7 >>> 32);
        iArr2[i10] = (int) j8;
        return (int) (j8 >>> 32);
    }
}
