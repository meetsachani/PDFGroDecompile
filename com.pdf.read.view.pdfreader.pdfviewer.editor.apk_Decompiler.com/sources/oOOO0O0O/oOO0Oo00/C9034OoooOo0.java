package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.oOO0OoO0.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOO0Oo00.OoooOo0  reason: case insensitive filesystem */
public abstract class C9034OoooOo0 {
    private static final long M27 = 134217727;
    private static final long M57 = 144115188075855871L;
    private static final long[] ROOT_Z = {878416384462358536L, 3513665537849438403L, -9076969306111048948L, 585610922974906400L, 34087042};

    public static void BsUTWEAMAI(long[] jArr, long[] jArr2) {
        HISPj7KHQ7.Wja3o2vx62(4, jArr, jArr2);
        jArr2[8] = HISPj7KHQ7.HISPj7KHQ7((int) jArr[4]);
    }

    public static void DxDJysLV5r(int i, long j, long j2, long[] jArr, long[] jArr2) {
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
        long j8 = jArr[((int) j3) & 7];
        long j9 = 0;
        int i2 = 48;
        do {
            int i3 = (int) (j3 >>> i2);
            long j10 = (jArr[i3 & 7] ^ (jArr[(i3 >>> 3) & 7] << 3)) ^ (jArr[(i3 >>> 6) & 7] << 6);
            j8 ^= j10 << i2;
            j9 ^= j10 >>> (-i2);
            i2 -= 9;
        } while (i2 > 0);
        jArr2[i] = M57 & j8;
        jArr2[i + 1] = (((((j3 & 72198606942111744L) & ((j2 << 7) >> 63)) >>> 8) ^ j9) << 7) ^ (j8 >>> 57);
    }

    public static void HISPj7KHQ7(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr[7] ^ jArr2[7];
        jArr3[8] = jArr2[8] ^ jArr[8];
    }

    public static void OooO00o(int i, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[9];
        BsUTWEAMAI(jArr, jArr3);
        while (true) {
            cWbN6pumKk(jArr3, jArr2);
            i--;
            if (i > 0) {
                BsUTWEAMAI(jArr2, jArr3);
            } else {
                return;
            }
        }
    }

    public static void OyIbF7L6XB(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[9];
        BsUTWEAMAI(jArr, jArr3);
        cWbN6pumKk(jArr3, jArr2);
    }

    public static void R7N8DF4OVS(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[10];
        eyd3OXAZgV(jArr, jArr2, jArr4);
        cWbN6pumKk(jArr4, jArr3);
    }

    public static void SJowARcXwM(long[] jArr, long[] jArr2) {
        long[] jArr3 = jArr2;
        long[] jArr4 = new long[5];
        long eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(jArr[0]);
        long eyd3OXAZgV2 = HISPj7KHQ7.eyd3OXAZgV(jArr[1]);
        long j = (eyd3OXAZgV & 4294967295L) | (eyd3OXAZgV2 << 32);
        jArr4[0] = (eyd3OXAZgV >>> 32) | (eyd3OXAZgV2 & -4294967296L);
        long eyd3OXAZgV3 = HISPj7KHQ7.eyd3OXAZgV(jArr[2]);
        long eyd3OXAZgV4 = HISPj7KHQ7.eyd3OXAZgV(jArr[3]);
        jArr4[1] = (eyd3OXAZgV3 >>> 32) | (-4294967296L & eyd3OXAZgV4);
        long eyd3OXAZgV5 = HISPj7KHQ7.eyd3OXAZgV(jArr[4]);
        jArr4[2] = eyd3OXAZgV5 >>> 32;
        R7N8DF4OVS(jArr4, ROOT_Z, jArr3);
        jArr3[0] = jArr3[0] ^ j;
        jArr3[1] = jArr3[1] ^ ((eyd3OXAZgV3 & 4294967295L) | (eyd3OXAZgV4 << 32));
        jArr3[2] = jArr3[2] ^ (4294967295L & eyd3OXAZgV5);
    }

    public static void Wja3o2vx62(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        jArr2[0] = j & M57;
        jArr2[1] = ((j >>> 57) ^ (j2 << 7)) & M57;
        jArr2[2] = ((j2 >>> 50) ^ (j3 << 14)) & M57;
        jArr2[3] = ((j3 >>> 43) ^ (j4 << 21)) & M57;
        jArr2[4] = (j4 >>> 36) ^ (j5 << 28);
    }

    public static void cWbN6pumKk(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = jArr[7];
        long j9 = jArr[8];
        long j10 = j5 ^ ((((j9 >>> 27) ^ (j9 >>> 22)) ^ (j9 >>> 20)) ^ (j9 >>> 15));
        long j11 = j ^ ((((j6 << 37) ^ (j6 << 42)) ^ (j6 << 44)) ^ (j6 << 49));
        long j12 = (j2 ^ ((((j7 << 37) ^ (j7 << 42)) ^ (j7 << 44)) ^ (j7 << 49))) ^ ((((j6 >>> 27) ^ (j6 >>> 22)) ^ (j6 >>> 20)) ^ (j6 >>> 15));
        long j13 = j10 >>> 27;
        jArr2[0] = (((j11 ^ j13) ^ (j13 << 5)) ^ (j13 << 7)) ^ (j13 << 12);
        jArr2[1] = j12;
        jArr2[2] = (j3 ^ ((((j8 << 37) ^ (j8 << 42)) ^ (j8 << 44)) ^ (j8 << 49))) ^ ((((j7 >>> 27) ^ (j7 >>> 22)) ^ (j7 >>> 20)) ^ (j7 >>> 15));
        jArr2[3] = (j4 ^ ((((j9 << 37) ^ (j9 << 42)) ^ (j9 << 44)) ^ (j9 << 49))) ^ ((((j8 >>> 27) ^ (j8 >>> 22)) ^ (j8 >>> 20)) ^ (j8 >>> 15));
        jArr2[4] = M27 & j10;
    }

    public static void eyd3OXAZgV(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[5];
        long[] jArr5 = new long[5];
        Wja3o2vx62(jArr, jArr4);
        Wja3o2vx62(jArr2, jArr5);
        long[] jArr6 = new long[26];
        long[] jArr7 = jArr3;
        long[] jArr8 = jArr6;
        DxDJysLV5r(0, jArr4[0], jArr5[0], jArr7, jArr8);
        DxDJysLV5r(2, jArr4[1], jArr5[1], jArr7, jArr8);
        DxDJysLV5r(4, jArr4[2], jArr5[2], jArr7, jArr8);
        DxDJysLV5r(6, jArr4[3], jArr5[3], jArr7, jArr8);
        DxDJysLV5r(8, jArr4[4], jArr5[4], jArr7, jArr8);
        long j = jArr4[0];
        long j2 = j ^ jArr4[1];
        long j3 = jArr5[0];
        long j4 = j3 ^ jArr5[1];
        long j5 = jArr4[2];
        long j6 = j ^ j5;
        long j7 = jArr5[2];
        long j8 = j3 ^ j7;
        long j9 = jArr4[4];
        long j10 = j5 ^ j9;
        long j11 = jArr5[4];
        long j12 = j7 ^ j11;
        long j13 = jArr4[3];
        long j14 = j13 ^ j9;
        long j15 = jArr5[3];
        long j16 = j15 ^ j11;
        long[] jArr9 = jArr3;
        DxDJysLV5r(18, j6 ^ j13, j8 ^ j15, jArr9, jArr8);
        DxDJysLV5r(20, j10 ^ jArr4[1], j12 ^ jArr5[1], jArr9, jArr8);
        long j17 = j2 ^ j14;
        long j18 = j4 ^ j16;
        long j19 = j17 ^ jArr4[2];
        long j20 = j18 ^ jArr5[2];
        long[] jArr10 = jArr3;
        long[] jArr11 = jArr6;
        DxDJysLV5r(22, j17, j18, jArr10, jArr11);
        DxDJysLV5r(24, j19, j20, jArr10, jArr11);
        DxDJysLV5r(10, j2, j4, jArr10, jArr11);
        DxDJysLV5r(12, j6, j8, jArr10, jArr11);
        DxDJysLV5r(14, j10, j12, jArr10, jArr11);
        DxDJysLV5r(16, j14, j16, jArr10, jArr11);
        long j21 = jArr6[0];
        jArr3[0] = j21;
        long j22 = jArr6[9];
        jArr3[9] = j22;
        long j23 = jArr6[0];
        long j24 = jArr6[1] ^ j23;
        long j25 = j24 ^ jArr6[2];
        long j26 = j25 ^ jArr6[10];
        jArr3[1] = j26;
        long j27 = jArr6[3] ^ jArr6[4];
        long j28 = j25 ^ (j27 ^ (jArr6[11] ^ jArr6[12]));
        jArr3[2] = j28;
        long j29 = j24 ^ j27;
        long j30 = jArr6[5] ^ jArr6[6];
        long j31 = jArr6[8];
        long j32 = (j29 ^ j30) ^ j31;
        long j33 = jArr6[13] ^ jArr6[14];
        long j34 = jArr6[18];
        long j35 = jArr6[22];
        long j36 = jArr6[24];
        long j37 = (j32 ^ j33) ^ ((j34 ^ j35) ^ j36);
        jArr3[3] = j37;
        long j38 = jArr6[7] ^ j31;
        long j39 = jArr6[9];
        long j40 = j38 ^ j39;
        long j41 = j40 ^ jArr6[17];
        jArr3[8] = j41;
        long j42 = (j40 ^ j30) ^ (jArr6[15] ^ jArr6[16]);
        jArr3[7] = j42;
        long j43 = jArr6[19] ^ jArr6[20];
        long j44 = jArr6[25];
        long j45 = jArr6[23];
        long j46 = j43 ^ (j44 ^ j36);
        long j47 = (j46 ^ (j34 ^ j45)) ^ (j42 ^ j26);
        jArr3[4] = j47;
        long j48 = jArr6[21];
        long j49 = (j46 ^ (j28 ^ j41)) ^ (j48 ^ j35);
        jArr3[5] = j49;
        long j50 = (((((j23 ^ j32) ^ j39) ^ j33) ^ j48) ^ j45) ^ j44;
        jArr3[6] = j50;
        jArr3[0] = j21 ^ (j26 << 57);
        jArr3[1] = (j26 >>> 7) ^ (j28 << 50);
        jArr3[2] = (j28 >>> 14) ^ (j37 << 43);
        jArr3[3] = (j37 >>> 21) ^ (j47 << 36);
        jArr3[4] = (j47 >>> 28) ^ (j49 << 29);
        jArr3[5] = (j49 >>> 35) ^ (j50 << 22);
        jArr3[6] = (j50 >>> 42) ^ (j42 << 15);
        jArr3[7] = (j42 >>> 49) ^ (j41 << 8);
        jArr3[8] = (j41 >>> 56) ^ (j22 << 1);
        jArr3[9] = j22 >>> 63;
    }
}
