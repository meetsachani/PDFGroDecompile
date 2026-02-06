package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.oOO0OoO0.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOO0Oo00.Oooooo0  reason: case insensitive filesystem */
public abstract class C9043Oooooo0 {
    private static final long M59 = 576460752303423487L;
    private static final long[] ROOT_Z = {3161836309350906777L, -7642453882179322845L, -3821226941089661423L, 7312758566309945096L, -556661012383879292L, 8945041530681231562L, -4750851271514160027L, 6847946401097695794L, 541669439031730457L};

    public static void BsUTWEAMAI(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[16];
        for (int i = 0; i < 9; i++) {
            cWbN6pumKk(i << 1, jArr[i], jArr2[i], jArr4, jArr3);
        }
        long j = jArr3[0];
        long j2 = jArr3[1];
        long j3 = jArr3[2] ^ j;
        long j4 = j3 ^ j2;
        jArr3[1] = j4;
        long j5 = j2 ^ jArr3[3];
        long j6 = j3 ^ jArr3[4];
        long j7 = j6 ^ j5;
        jArr3[2] = j7;
        long j8 = j5 ^ jArr3[5];
        long j9 = j6 ^ jArr3[6];
        long j10 = j9 ^ j8;
        jArr3[3] = j10;
        long j11 = j8 ^ jArr3[7];
        long j12 = j9 ^ jArr3[8];
        long j13 = j12 ^ j11;
        jArr3[4] = j13;
        long j14 = j11 ^ jArr3[9];
        long j15 = j12 ^ jArr3[10];
        long j16 = j15 ^ j14;
        jArr3[5] = j16;
        long j17 = j14 ^ jArr3[11];
        long j18 = j15 ^ jArr3[12];
        long j19 = j18 ^ j17;
        jArr3[6] = j19;
        long j20 = j17 ^ jArr3[13];
        long j21 = j18 ^ jArr3[14];
        long j22 = j21 ^ j20;
        jArr3[7] = j22;
        long j23 = j20 ^ jArr3[15];
        long j24 = j21 ^ jArr3[16];
        long j25 = j24 ^ j23;
        jArr3[8] = j25;
        long j26 = (j23 ^ jArr3[17]) ^ j24;
        jArr3[9] = j ^ j26;
        jArr3[10] = j4 ^ j26;
        jArr3[11] = j7 ^ j26;
        jArr3[12] = j10 ^ j26;
        jArr3[13] = j13 ^ j26;
        jArr3[14] = j16 ^ j26;
        jArr3[15] = j19 ^ j26;
        jArr3[16] = j22 ^ j26;
        jArr3[17] = j25 ^ j26;
        cWbN6pumKk(1, jArr[0] ^ jArr[1], jArr2[0] ^ jArr2[1], jArr4, jArr3);
        cWbN6pumKk(2, jArr[0] ^ jArr[2], jArr2[0] ^ jArr2[2], jArr4, jArr3);
        cWbN6pumKk(3, jArr[0] ^ jArr[3], jArr2[0] ^ jArr2[3], jArr4, jArr3);
        cWbN6pumKk(3, jArr[1] ^ jArr[2], jArr2[1] ^ jArr2[2], jArr4, jArr3);
        cWbN6pumKk(4, jArr[0] ^ jArr[4], jArr2[0] ^ jArr2[4], jArr4, jArr3);
        cWbN6pumKk(4, jArr[1] ^ jArr[3], jArr2[1] ^ jArr2[3], jArr4, jArr3);
        cWbN6pumKk(5, jArr[0] ^ jArr[5], jArr2[0] ^ jArr2[5], jArr4, jArr3);
        cWbN6pumKk(5, jArr[1] ^ jArr[4], jArr2[1] ^ jArr2[4], jArr4, jArr3);
        cWbN6pumKk(5, jArr[2] ^ jArr[3], jArr2[2] ^ jArr2[3], jArr4, jArr3);
        cWbN6pumKk(6, jArr[0] ^ jArr[6], jArr2[0] ^ jArr2[6], jArr4, jArr3);
        cWbN6pumKk(6, jArr[1] ^ jArr[5], jArr2[1] ^ jArr2[5], jArr4, jArr3);
        cWbN6pumKk(6, jArr[2] ^ jArr[4], jArr2[2] ^ jArr2[4], jArr4, jArr3);
        cWbN6pumKk(7, jArr[0] ^ jArr[7], jArr2[0] ^ jArr2[7], jArr4, jArr3);
        cWbN6pumKk(7, jArr[1] ^ jArr[6], jArr2[1] ^ jArr2[6], jArr4, jArr3);
        cWbN6pumKk(7, jArr[2] ^ jArr[5], jArr2[2] ^ jArr2[5], jArr4, jArr3);
        cWbN6pumKk(7, jArr[3] ^ jArr[4], jArr2[3] ^ jArr2[4], jArr4, jArr3);
        cWbN6pumKk(8, jArr[0] ^ jArr[8], jArr2[0] ^ jArr2[8], jArr4, jArr3);
        cWbN6pumKk(8, jArr[1] ^ jArr[7], jArr2[1] ^ jArr2[7], jArr4, jArr3);
        cWbN6pumKk(8, jArr[2] ^ jArr[6], jArr2[2] ^ jArr2[6], jArr4, jArr3);
        cWbN6pumKk(8, jArr[3] ^ jArr[5], jArr2[3] ^ jArr2[5], jArr4, jArr3);
        cWbN6pumKk(9, jArr[1] ^ jArr[8], jArr2[1] ^ jArr2[8], jArr4, jArr3);
        cWbN6pumKk(9, jArr[2] ^ jArr[7], jArr2[2] ^ jArr2[7], jArr4, jArr3);
        cWbN6pumKk(9, jArr[3] ^ jArr[6], jArr2[3] ^ jArr2[6], jArr4, jArr3);
        cWbN6pumKk(9, jArr[4] ^ jArr[5], jArr2[4] ^ jArr2[5], jArr4, jArr3);
        cWbN6pumKk(10, jArr[2] ^ jArr[8], jArr2[2] ^ jArr2[8], jArr4, jArr3);
        cWbN6pumKk(10, jArr[3] ^ jArr[7], jArr2[3] ^ jArr2[7], jArr4, jArr3);
        cWbN6pumKk(10, jArr[4] ^ jArr[6], jArr2[4] ^ jArr2[6], jArr4, jArr3);
        cWbN6pumKk(11, jArr[3] ^ jArr[8], jArr2[3] ^ jArr2[8], jArr4, jArr3);
        cWbN6pumKk(11, jArr[4] ^ jArr[7], jArr2[4] ^ jArr2[7], jArr4, jArr3);
        cWbN6pumKk(11, jArr[5] ^ jArr[6], jArr2[5] ^ jArr2[6], jArr4, jArr3);
        cWbN6pumKk(12, jArr[4] ^ jArr[8], jArr2[4] ^ jArr2[8], jArr4, jArr3);
        cWbN6pumKk(12, jArr[5] ^ jArr[7], jArr2[5] ^ jArr2[7], jArr4, jArr3);
        cWbN6pumKk(13, jArr[5] ^ jArr[8], jArr2[5] ^ jArr2[8], jArr4, jArr3);
        cWbN6pumKk(13, jArr[6] ^ jArr[7], jArr2[6] ^ jArr2[7], jArr4, jArr3);
        cWbN6pumKk(14, jArr[6] ^ jArr[8], jArr2[6] ^ jArr2[8], jArr4, jArr3);
        cWbN6pumKk(15, jArr[7] ^ jArr[8], jArr2[7] ^ jArr2[8], jArr4, jArr3);
    }

    public static void DxDJysLV5r(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 18; i++) {
            jArr3[i] = jArr[i] ^ jArr2[i];
        }
    }

    public static void HISPj7KHQ7(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 9; i++) {
            jArr3[i] = jArr[i] ^ jArr2[i];
        }
    }

    public static void OooO00o(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[18];
        BsUTWEAMAI(jArr, jArr2, jArr4);
        DxDJysLV5r(jArr3, jArr4, jArr3);
    }

    public static void OooO0O0(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[18];
        R7N8DF4OVS(jArr, jArr2, jArr4);
        OooO0Oo(jArr4, jArr3);
    }

    public static long[] OooO0OO(long[] jArr) {
        long j;
        long[] jArr2 = new long[288];
        int i = 0;
        System.arraycopy(jArr, 0, jArr2, 9, 9);
        int i2 = 7;
        int i3 = 0;
        while (true) {
            j = 0;
            if (i2 <= 0) {
                break;
            }
            int i4 = i3 + 18;
            int i5 = i4 >>> 1;
            int i6 = 0;
            while (i6 < 9) {
                long j2 = jArr2[i5 + i6];
                jArr2[i4 + i6] = (j >>> 63) | (j2 << 1);
                i6++;
                j = j2;
            }
            int i7 = i3 + 26;
            long j3 = jArr2[i7];
            long j4 = j3 >>> 59;
            jArr2[i4] = ((j4 << 10) ^ (((j4 << 2) ^ j4) ^ (j4 << 5))) ^ jArr2[i4];
            jArr2[i7] = j3 & M59;
            int i8 = i3 + 27;
            for (int i9 = 0; i9 < 9; i9++) {
                jArr2[i8 + i9] = jArr2[9 + i9] ^ jArr2[i4 + i9];
            }
            i2--;
            i3 = i4;
        }
        while (i < 144) {
            long j5 = jArr2[i];
            jArr2[144 + i] = (j >>> -4) | (j5 << 4);
            i++;
            j = j5;
        }
        return jArr2;
    }

    public static void OooO0Oo(long[] jArr, long[] jArr2) {
        long j = jArr[9];
        long j2 = jArr[17];
        long j3 = (((j ^ (j2 >>> 59)) ^ (j2 >>> 57)) ^ (j2 >>> 54)) ^ (j2 >>> 49);
        long j4 = (j2 << 15) ^ (((jArr[8] ^ (j2 << 5)) ^ (j2 << 7)) ^ (j2 << 10));
        for (int i = 16; i >= 10; i--) {
            long j5 = jArr[i];
            jArr2[i - 8] = (((j4 ^ (j5 >>> 59)) ^ (j5 >>> 57)) ^ (j5 >>> 54)) ^ (j5 >>> 49);
            j4 = (((jArr[i - 9] ^ (j5 << 5)) ^ (j5 << 7)) ^ (j5 << 10)) ^ (j5 << 15);
        }
        jArr2[1] = (((j4 ^ (j3 >>> 59)) ^ (j3 >>> 57)) ^ (j3 >>> 54)) ^ (j3 >>> 49);
        long j6 = (j3 << 15) ^ (((jArr[0] ^ (j3 << 5)) ^ (j3 << 7)) ^ (j3 << 10));
        long j7 = jArr2[8];
        long j8 = j7 >>> 59;
        jArr2[0] = (((j6 ^ j8) ^ (j8 << 2)) ^ (j8 << 5)) ^ (j8 << 10);
        jArr2[8] = M59 & j7;
    }

    public static void OooO0o(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[18];
        SJowARcXwM(jArr, jArr3);
        OooO0Oo(jArr3, jArr2);
    }

    public static void OooO0o0(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[9];
        long[] jArr4 = new long[9];
        int i = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            int i3 = i + 1;
            long eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(jArr[i]);
            i += 2;
            long eyd3OXAZgV2 = HISPj7KHQ7.eyd3OXAZgV(jArr[i3]);
            jArr3[i2] = (4294967295L & eyd3OXAZgV) | (eyd3OXAZgV2 << 32);
            jArr4[i2] = (eyd3OXAZgV >>> 32) | (-4294967296L & eyd3OXAZgV2);
        }
        long eyd3OXAZgV3 = HISPj7KHQ7.eyd3OXAZgV(jArr[i]);
        jArr3[4] = 4294967295L & eyd3OXAZgV3;
        jArr4[4] = eyd3OXAZgV3 >>> 32;
        OyIbF7L6XB(jArr4, ROOT_Z, jArr2);
        HISPj7KHQ7(jArr2, jArr3, jArr2);
    }

    public static void OooO0oO(int i, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[18];
        SJowARcXwM(jArr, jArr3);
        while (true) {
            OooO0Oo(jArr3, jArr2);
            i--;
            if (i > 0) {
                SJowARcXwM(jArr2, jArr3);
            } else {
                return;
            }
        }
    }

    public static void OyIbF7L6XB(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[18];
        BsUTWEAMAI(jArr, jArr2, jArr4);
        OooO0Oo(jArr4, jArr3);
    }

    public static void R7N8DF4OVS(long[] jArr, long[] jArr2, long[] jArr3) {
        int i = 56;
        while (true) {
            long j = 0;
            int i2 = 0;
            if (i < 0) {
                break;
            }
            for (int i3 = 1; i3 < 9; i3 += 2) {
                int i4 = (int) (jArr[i3] >>> i);
                Wja3o2vx62(jArr2, (i4 & 15) * 9, jArr2, (((i4 >>> 4) & 15) + 16) * 9, jArr3, i3 - 1);
            }
            while (i2 < 16) {
                long j2 = jArr3[i2];
                jArr3[i2] = (j2 << 8) | (j >>> -8);
                i2++;
                j = j2;
            }
            i -= 8;
        }
        for (int i5 = 56; i5 >= 0; i5 -= 8) {
            for (int i6 = 0; i6 < 9; i6 += 2) {
                int i7 = (int) (jArr[i6] >>> i5);
                int i8 = (((i7 >>> 4) & 15) + 16) * 9;
                Wja3o2vx62(jArr2, (i7 & 15) * 9, jArr2, i8, jArr3, i6);
            }
            if (i5 > 0) {
                long j3 = 0;
                int i9 = 0;
                while (i9 < 18) {
                    long j4 = jArr3[i9];
                    jArr3[i9] = (j3 >>> -8) | (j4 << 8);
                    i9++;
                    j3 = j4;
                }
            }
        }
    }

    public static void SJowARcXwM(long[] jArr, long[] jArr2) {
        HISPj7KHQ7.Wja3o2vx62(9, jArr, jArr2);
    }

    public static void Wja3o2vx62(long[] jArr, int i, long[] jArr2, int i2, long[] jArr3, int i3) {
        for (int i4 = 0; i4 < 9; i4++) {
            int i5 = i3 + i4;
            jArr3[i5] = jArr3[i5] ^ (jArr[i + i4] ^ jArr2[i2 + i4]);
        }
    }

    public static void cWbN6pumKk(int i, long j, long j2, long[] jArr, long[] jArr2) {
        long j3 = j;
        jArr[1] = j2;
        for (int i2 = 2; i2 < 16; i2 += 2) {
            long j4 = jArr[i2 >>> 1] << 1;
            jArr[i2] = j4;
            jArr[i2 + 1] = j4 ^ j2;
        }
        int i3 = (int) j3;
        long j5 = jArr[i3 & 15] ^ (jArr[(i3 >>> 4) & 15] << 4);
        long j6 = 0;
        int i4 = 56;
        do {
            int i5 = (int) (j3 >>> i4);
            long j7 = jArr[i5 & 15] ^ (jArr[(i5 >>> 4) & 15] << 4);
            j5 ^= j7 << i4;
            j6 ^= j7 >>> (-i4);
            i4 -= 8;
        } while (i4 > 0);
        for (int i6 = 0; i6 < 7; i6++) {
            j3 = (j3 & -72340172838076674L) >>> 1;
            j6 ^= ((j2 << i6) >> 63) & j3;
        }
        jArr2[i] = jArr2[i] ^ j5;
        int i7 = i + 1;
        jArr2[i7] = jArr2[i7] ^ j6;
    }

    public static void eyd3OXAZgV(long[] jArr, long[] jArr2, long[] jArr3) {
        for (int i = 0; i < 9; i++) {
            jArr3[i] = jArr3[i] ^ (jArr[i] ^ jArr2[i]);
        }
    }
}
