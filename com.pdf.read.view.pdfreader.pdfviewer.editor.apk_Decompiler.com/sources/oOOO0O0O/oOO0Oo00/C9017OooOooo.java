package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.oOO0OoO0.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOO0Oo00.OooOooo  reason: case insensitive filesystem */
public abstract class C9017OooOooo {
    private static final long M03 = 7;
    private static final long M44 = 17592186044415L;
    private static final long[] ROOT_Z = {2791191049453778211L, 2791191049453778402L, 6};

    public static void BsUTWEAMAI(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        Wja3o2vx62(jArr, jArr2, jArr4);
        R7N8DF4OVS(jArr4, jArr3);
    }

    public static void DxDJysLV5r(long[] jArr, long[] jArr2) {
        HISPj7KHQ7.Wja3o2vx62(2, jArr, jArr2);
        int i = ((int) jArr[2]) & 255;
        int i2 = (i | (i << 4)) & 3855;
        int i3 = (i2 | (i2 << 2)) & 13107;
        jArr2[4] = ((long) ((i3 | (i3 << 1)) & 21845)) & 4294967295L;
    }

    public static void HISPj7KHQ7(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr2[4] ^ jArr[4];
    }

    public static void R7N8DF4OVS(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = j4 ^ (j5 >>> 59);
        long j7 = j ^ ((j6 << 61) ^ (j6 << 63));
        long j8 = (j2 ^ ((j5 << 61) ^ (j5 << 63))) ^ ((((j6 >>> 3) ^ (j6 >>> 1)) ^ j6) ^ (j6 << 5));
        long j9 = (j3 ^ ((((j5 >>> 3) ^ (j5 >>> 1)) ^ j5) ^ (j5 << 5))) ^ (j6 >>> 59);
        long j10 = j9 >>> 3;
        jArr2[0] = (((j7 ^ j10) ^ (j10 << 2)) ^ (j10 << 3)) ^ (j10 << 8);
        jArr2[1] = (j9 >>> 59) ^ j8;
        jArr2[2] = M03 & j9;
    }

    public static void SJowARcXwM(int i, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[5];
        DxDJysLV5r(jArr, jArr3);
        while (true) {
            R7N8DF4OVS(jArr3, jArr2);
            i--;
            if (i > 0) {
                DxDJysLV5r(jArr2, jArr3);
            } else {
                return;
            }
        }
    }

    public static void Wja3o2vx62(long[] jArr, long[] jArr2, long[] jArr3) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = ((jArr[2] << 40) ^ (j2 >>> 24)) & M44;
        long j4 = ((j2 << 20) ^ (j >>> 44)) & M44;
        long j5 = j & M44;
        long j6 = jArr2[0];
        long j7 = jArr2[1];
        long j8 = ((j7 >>> 24) ^ (jArr2[2] << 40)) & M44;
        long j9 = ((j7 << 20) ^ (j6 >>> 44)) & M44;
        long j10 = j6 & M44;
        long[] jArr4 = new long[10];
        long[] jArr5 = jArr3;
        long[] jArr6 = jArr4;
        eyd3OXAZgV(0, j5, j10, jArr5, jArr4);
        eyd3OXAZgV(2, j3, j8, jArr5, jArr4);
        long j11 = (j5 ^ j4) ^ j3;
        long j12 = (j10 ^ j9) ^ j8;
        eyd3OXAZgV(4, j11, j12, jArr5, jArr4);
        long j13 = (j4 << 1) ^ (j3 << 2);
        long j14 = (j9 << 1) ^ (j8 << 2);
        eyd3OXAZgV(6, j5 ^ j13, j10 ^ j14, jArr5, jArr4);
        eyd3OXAZgV(8, j11 ^ j13, j12 ^ j14, jArr5, jArr4);
        long j15 = jArr6[6];
        long j16 = jArr6[8] ^ j15;
        long j17 = jArr6[7];
        long j18 = jArr6[9] ^ j17;
        long j19 = (j16 << 1) ^ j15;
        long j20 = (j16 ^ (j18 << 1)) ^ j17;
        long j21 = jArr6[0];
        long j22 = jArr6[1];
        long j23 = (j22 ^ j21) ^ jArr6[4];
        long j24 = j22 ^ jArr6[5];
        long j25 = jArr6[2];
        long j26 = ((j19 ^ j21) ^ (j25 << 4)) ^ (j25 << 1);
        long j27 = jArr6[3];
        long j28 = (((j23 ^ j20) ^ (j27 << 4)) ^ (j27 << 1)) ^ (j26 >>> 44);
        long j29 = j26 & M44;
        long j30 = (j24 ^ j18) ^ (j28 >>> 44);
        long j31 = (j29 >>> 1) ^ ((j28 & 1) << 43);
        long j32 = j31 ^ (j31 << 1);
        long j33 = j32 ^ (j32 << 2);
        long j34 = j33 ^ (j33 << 4);
        long j35 = j34 ^ (j34 << 8);
        long j36 = j35 ^ (j35 << 16);
        long j37 = (j36 ^ (j36 << 32)) & M44;
        long j38 = (((j28 & M44) >>> 1) ^ ((j30 & 1) << 43)) ^ (j37 >>> 43);
        long j39 = j38 ^ (j38 << 1);
        long j40 = j39 ^ (j39 << 2);
        long j41 = j40 ^ (j40 << 4);
        long j42 = j41 ^ (j41 << 8);
        long j43 = j42 ^ (j42 << 16);
        long j44 = (j43 ^ (j43 << 32)) & M44;
        long j45 = (j44 >>> 43) ^ (j30 >>> 1);
        long j46 = j45 ^ (j45 << 1);
        long j47 = j46 ^ (j46 << 2);
        long j48 = j47 ^ (j47 << 4);
        long j49 = j48 ^ (j48 << 8);
        long j50 = j49 ^ (j49 << 16);
        long j51 = j50 ^ (j50 << 32);
        jArr3[0] = j21;
        long j52 = (j23 ^ j37) ^ j25;
        jArr3[1] = j52;
        long j53 = ((j24 ^ j44) ^ j37) ^ j27;
        jArr3[2] = j53;
        long j54 = j51 ^ j44;
        jArr3[3] = j54;
        long j55 = j51 ^ jArr6[2];
        jArr3[4] = j55;
        long j56 = jArr6[3];
        jArr3[5] = j56;
        jArr3[0] = j21 ^ (j52 << 44);
        jArr3[1] = (j52 >>> 20) ^ (j53 << 24);
        jArr3[2] = ((j53 >>> 40) ^ (j54 << 4)) ^ (j55 << 48);
        jArr3[3] = ((j54 >>> 60) ^ (j56 << 28)) ^ (j55 >>> 16);
        jArr3[4] = j56 >>> 36;
        jArr3[5] = 0;
    }

    public static void cWbN6pumKk(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[3];
        long eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(jArr[0]);
        long eyd3OXAZgV2 = HISPj7KHQ7.eyd3OXAZgV(jArr[1]);
        jArr3[0] = (eyd3OXAZgV >>> 32) | (eyd3OXAZgV2 & -4294967296L);
        long eyd3OXAZgV3 = HISPj7KHQ7.eyd3OXAZgV(jArr[2]);
        long j = eyd3OXAZgV3 & 4294967295L;
        jArr3[1] = eyd3OXAZgV3 >>> 32;
        BsUTWEAMAI(jArr3, ROOT_Z, jArr2);
        jArr2[0] = jArr2[0] ^ ((eyd3OXAZgV & 4294967295L) | (eyd3OXAZgV2 << 32));
        jArr2[1] = jArr2[1] ^ j;
    }

    public static void eyd3OXAZgV(int i, long j, long j2, long[] jArr, long[] jArr2) {
        long j3 = j;
        jArr[1] = j2;
        long j4 = j2 << 1;
        jArr[2] = j4;
        long j5 = j4 ^ j2;
        jArr[3] = j5;
        long j6 = j2 << 2;
        jArr[4] = j6;
        jArr[5] = j6 ^ j2;
        long j7 = j5 << 1;
        jArr[6] = j7;
        jArr[7] = j7 ^ j2;
        int i2 = (int) j3;
        long j8 = (((jArr[i2 & 7] ^ (jArr[(i2 >>> 3) & 7] << 3)) ^ (jArr[(i2 >>> 6) & 7] << 6)) ^ (jArr[(i2 >>> 9) & 7] << 9)) ^ (jArr[(i2 >>> 12) & 7] << 12);
        long j9 = 0;
        int i3 = 30;
        do {
            int i4 = (int) (j3 >>> i3);
            long j10 = (((jArr[i4 & 7] ^ (jArr[(i4 >>> 3) & 7] << 3)) ^ (jArr[(i4 >>> 6) & 7] << 6)) ^ (jArr[(i4 >>> 9) & 7] << 9)) ^ (jArr[(i4 >>> 12) & 7] << 12);
            j8 ^= j10 << i3;
            j9 ^= j10 >>> (-i3);
            i3 -= 15;
        } while (i3 > 0);
        jArr2[i] = M44 & j8;
        jArr2[i + 1] = (j8 >>> 44) ^ (j9 << 20);
    }
}
