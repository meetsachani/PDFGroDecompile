package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.oOO0OoO0.HISPj7KHQ7;

public abstract class Oooo0 {
    private static final long M35 = 34359738367L;
    private static final long M55 = 36028797018963967L;
    private static final long[] ROOT_Z = {-5270498306774157648L, 5270498306774195053L, 19634136210L};

    public static void BsUTWEAMAI(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = j4 ^ ((((j6 >>> 35) ^ (j6 >>> 32)) ^ (j6 >>> 29)) ^ (j6 >>> 28));
        long j8 = j2 ^ ((((j5 << 29) ^ (j5 << 32)) ^ (j5 << 35)) ^ (j5 << 36));
        long j9 = (j3 ^ ((((j6 << 29) ^ (j6 << 32)) ^ (j6 << 35)) ^ (j6 << 36))) ^ ((j5 >>> 28) ^ (((j5 >>> 35) ^ (j5 >>> 32)) ^ (j5 >>> 29)));
        long j10 = j ^ ((((j7 << 29) ^ (j7 << 32)) ^ (j7 << 35)) ^ (j7 << 36));
        long j11 = j8 ^ ((j7 >>> 28) ^ (((j7 >>> 35) ^ (j7 >>> 32)) ^ (j7 >>> 29)));
        long j12 = j9 >>> 35;
        jArr2[0] = (((j10 ^ j12) ^ (j12 << 3)) ^ (j12 << 6)) ^ (j12 << 7);
        jArr2[1] = j11;
        jArr2[2] = M35 & j9;
    }

    public static void DxDJysLV5r(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        Wja3o2vx62(jArr, jArr2, jArr4);
        BsUTWEAMAI(jArr4, jArr3);
    }

    public static void HISPj7KHQ7(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr2[5] ^ jArr[5];
    }

    public static void R7N8DF4OVS(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[3];
        long eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(jArr[0]);
        long eyd3OXAZgV2 = HISPj7KHQ7.eyd3OXAZgV(jArr[1]);
        jArr3[0] = (eyd3OXAZgV >>> 32) | (eyd3OXAZgV2 & -4294967296L);
        long eyd3OXAZgV3 = HISPj7KHQ7.eyd3OXAZgV(jArr[2]);
        long j = eyd3OXAZgV3 & 4294967295L;
        jArr3[1] = eyd3OXAZgV3 >>> 32;
        DxDJysLV5r(jArr3, ROOT_Z, jArr2);
        jArr2[0] = jArr2[0] ^ ((eyd3OXAZgV & 4294967295L) | (eyd3OXAZgV2 << 32));
        jArr2[1] = jArr2[1] ^ j;
    }

    public static void Wja3o2vx62(long[] jArr, long[] jArr2, long[] jArr3) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = (j2 >>> 46) ^ (jArr[2] << 18);
        long j4 = ((j2 << 9) ^ (j >>> 55)) & M55;
        long j5 = j & M55;
        long j6 = jArr2[0];
        long j7 = jArr2[1];
        long j8 = (j7 >>> 46) ^ (jArr2[2] << 18);
        long j9 = ((j7 << 9) ^ (j6 >>> 55)) & M55;
        long j10 = j6 & M55;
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
        long j28 = (((j23 ^ j20) ^ (j27 << 4)) ^ (j27 << 1)) ^ (j26 >>> 55);
        long j29 = j26 & M55;
        long j30 = (j24 ^ j18) ^ (j28 >>> 55);
        long j31 = (j29 >>> 1) ^ ((j28 & 1) << 54);
        long j32 = j31 ^ (j31 << 1);
        long j33 = j32 ^ (j32 << 2);
        long j34 = j33 ^ (j33 << 4);
        long j35 = j34 ^ (j34 << 8);
        long j36 = j35 ^ (j35 << 16);
        long j37 = (j36 ^ (j36 << 32)) & M55;
        long j38 = (((j28 & M55) >>> 1) ^ ((j30 & 1) << 54)) ^ (j37 >>> 54);
        long j39 = j38 ^ (j38 << 1);
        long j40 = j39 ^ (j39 << 2);
        long j41 = j40 ^ (j40 << 4);
        long j42 = j41 ^ (j41 << 8);
        long j43 = j42 ^ (j42 << 16);
        long j44 = (j43 ^ (j43 << 32)) & M55;
        long j45 = (j30 >>> 1) ^ (j44 >>> 54);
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
        jArr3[0] = j21 ^ (j52 << 55);
        jArr3[1] = (j52 >>> 9) ^ (j53 << 46);
        jArr3[2] = (j53 >>> 18) ^ (j54 << 37);
        jArr3[3] = (j54 >>> 27) ^ (j55 << 28);
        jArr3[4] = (j55 >>> 36) ^ (j56 << 19);
        jArr3[5] = j56 >>> 45;
    }

    public static void cWbN6pumKk(int i, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[6];
        HISPj7KHQ7.Wja3o2vx62(3, jArr, jArr3);
        while (true) {
            BsUTWEAMAI(jArr3, jArr2);
            i--;
            if (i > 0) {
                HISPj7KHQ7.Wja3o2vx62(3, jArr2, jArr3);
            } else {
                return;
            }
        }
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
        long j8 = jArr[((int) j3) & 3];
        long j9 = 0;
        int i2 = 47;
        do {
            int i3 = (int) (j3 >>> i2);
            long j10 = (jArr[i3 & 7] ^ (jArr[(i3 >>> 3) & 7] << 3)) ^ (jArr[(i3 >>> 6) & 7] << 6);
            j8 ^= j10 << i2;
            j9 ^= j10 >>> (-i2);
            i2 -= 9;
        } while (i2 > 0);
        jArr2[i] = M55 & j8;
        jArr2[i + 1] = (j8 >>> 55) ^ (j9 << 9);
    }
}
