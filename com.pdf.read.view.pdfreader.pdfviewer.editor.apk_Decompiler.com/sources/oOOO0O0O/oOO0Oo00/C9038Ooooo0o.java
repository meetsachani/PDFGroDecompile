package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.oOO0OoO0.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOO0Oo00.Ooooo0o  reason: case insensitive filesystem */
public abstract class C9038Ooooo0o {
    private static final long M25 = 33554431;
    private static final long M59 = 576460752303423487L;

    public static void BsUTWEAMAI(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[14];
        Wja3o2vx62(jArr, jArr2, jArr4);
        R7N8DF4OVS(jArr4, jArr3);
    }

    public static void DxDJysLV5r(long[] jArr, long[] jArr2) {
        HISPj7KHQ7.Wja3o2vx62(6, jArr, jArr2);
        jArr2[12] = HISPj7KHQ7.HISPj7KHQ7((int) jArr[6]);
    }

    public static void HISPj7KHQ7(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        jArr2[0] = j & M59;
        jArr2[1] = ((j >>> 59) ^ (j2 << 5)) & M59;
        jArr2[2] = ((j2 >>> 54) ^ (j3 << 10)) & M59;
        jArr2[3] = ((j3 >>> 49) ^ (j4 << 15)) & M59;
        jArr2[4] = ((j4 >>> 44) ^ (j5 << 20)) & M59;
        jArr2[5] = ((j5 >>> 39) ^ (j6 << 25)) & M59;
        jArr2[6] = (j6 >>> 34) ^ (j7 << 30);
    }

    public static void R7N8DF4OVS(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = jArr[4];
        long j6 = jArr[5];
        long j7 = jArr[6];
        long j8 = jArr[7];
        long j9 = jArr[12];
        long j10 = j7 ^ ((j9 >>> 25) ^ (j9 << 62));
        long j11 = j8 ^ (j9 >>> 2);
        long j12 = jArr[11];
        long j13 = j5 ^ (j12 << 39);
        long j14 = (j6 ^ (j9 << 39)) ^ ((j12 >>> 25) ^ (j12 << 62));
        long j15 = j10 ^ (j12 >>> 2);
        long j16 = jArr[10];
        long j17 = j4 ^ (j16 << 39);
        long j18 = j13 ^ ((j16 >>> 25) ^ (j16 << 62));
        long j19 = j14 ^ (j16 >>> 2);
        long j20 = jArr[9];
        long j21 = j3 ^ (j20 << 39);
        long j22 = j17 ^ ((j20 >>> 25) ^ (j20 << 62));
        long j23 = j18 ^ (j20 >>> 2);
        long j24 = jArr[8];
        long j25 = j ^ (j11 << 39);
        long j26 = (j21 ^ ((j24 >>> 25) ^ (j24 << 62))) ^ (j11 >>> 2);
        long j27 = j15 >>> 25;
        jArr2[0] = j25 ^ j27;
        long j28 = j27 << 23;
        jArr2[1] = j28 ^ ((j2 ^ (j24 << 39)) ^ ((j11 >>> 25) ^ (j11 << 62)));
        jArr2[2] = j26;
        jArr2[3] = j22 ^ (j24 >>> 2);
        jArr2[4] = j23;
        jArr2[5] = j19;
        jArr2[6] = j15 & M25;
    }

    public static void Wja3o2vx62(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[7];
        long[] jArr5 = new long[7];
        HISPj7KHQ7(jArr, jArr4);
        HISPj7KHQ7(jArr2, jArr5);
        long[] jArr6 = new long[8];
        for (int i = 0; i < 7; i++) {
            eyd3OXAZgV(i << 1, jArr4[i], jArr5[i], jArr6, jArr3);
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
        long j20 = (j17 ^ jArr3[13]) ^ j18;
        jArr3[7] = j ^ j20;
        jArr3[8] = j4 ^ j20;
        jArr3[9] = j7 ^ j20;
        jArr3[10] = j10 ^ j20;
        jArr3[11] = j13 ^ j20;
        jArr3[12] = j16 ^ j20;
        jArr3[13] = j19 ^ j20;
        eyd3OXAZgV(1, jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr6, jArr3);
        eyd3OXAZgV(2, jArr4[0] ^ jArr4[2], jArr5[0] ^ jArr5[2], jArr6, jArr3);
        eyd3OXAZgV(3, jArr4[0] ^ jArr4[3], jArr5[0] ^ jArr5[3], jArr6, jArr3);
        eyd3OXAZgV(3, jArr4[1] ^ jArr4[2], jArr5[1] ^ jArr5[2], jArr6, jArr3);
        eyd3OXAZgV(4, jArr4[0] ^ jArr4[4], jArr5[0] ^ jArr5[4], jArr6, jArr3);
        eyd3OXAZgV(4, jArr4[1] ^ jArr4[3], jArr5[1] ^ jArr5[3], jArr6, jArr3);
        eyd3OXAZgV(5, jArr4[0] ^ jArr4[5], jArr5[0] ^ jArr5[5], jArr6, jArr3);
        eyd3OXAZgV(5, jArr4[1] ^ jArr4[4], jArr5[1] ^ jArr5[4], jArr6, jArr3);
        eyd3OXAZgV(5, jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr6, jArr3);
        eyd3OXAZgV(6, jArr4[0] ^ jArr4[6], jArr5[0] ^ jArr5[6], jArr6, jArr3);
        eyd3OXAZgV(6, jArr4[1] ^ jArr4[5], jArr5[1] ^ jArr5[5], jArr6, jArr3);
        eyd3OXAZgV(6, jArr4[2] ^ jArr4[4], jArr5[2] ^ jArr5[4], jArr6, jArr3);
        eyd3OXAZgV(7, jArr4[1] ^ jArr4[6], jArr5[1] ^ jArr5[6], jArr6, jArr3);
        eyd3OXAZgV(7, jArr4[2] ^ jArr4[5], jArr5[2] ^ jArr5[5], jArr6, jArr3);
        eyd3OXAZgV(7, jArr4[3] ^ jArr4[4], jArr5[3] ^ jArr5[4], jArr6, jArr3);
        eyd3OXAZgV(8, jArr4[2] ^ jArr4[6], jArr5[2] ^ jArr5[6], jArr6, jArr3);
        eyd3OXAZgV(8, jArr4[3] ^ jArr4[5], jArr5[3] ^ jArr5[5], jArr6, jArr3);
        eyd3OXAZgV(9, jArr4[3] ^ jArr4[6], jArr5[3] ^ jArr5[6], jArr6, jArr3);
        eyd3OXAZgV(9, jArr4[4] ^ jArr4[5], jArr5[4] ^ jArr5[5], jArr6, jArr3);
        eyd3OXAZgV(10, jArr4[4] ^ jArr4[6], jArr5[4] ^ jArr5[6], jArr6, jArr3);
        eyd3OXAZgV(11, jArr4[5] ^ jArr4[6], jArr5[5] ^ jArr5[6], jArr6, jArr3);
        long j21 = jArr3[0];
        long j22 = jArr3[1];
        long j23 = jArr3[2];
        long j24 = jArr3[3];
        long j25 = jArr3[4];
        long j26 = jArr3[5];
        long j27 = jArr3[6];
        long j28 = jArr3[7];
        long j29 = jArr3[8];
        long j30 = jArr3[9];
        long j31 = jArr3[10];
        long j32 = jArr3[11];
        long j33 = jArr3[12];
        long j34 = jArr3[13];
        jArr3[0] = j21 ^ (j22 << 59);
        jArr3[1] = (j22 >>> 5) ^ (j23 << 54);
        jArr3[2] = (j23 >>> 10) ^ (j24 << 49);
        jArr3[3] = (j24 >>> 15) ^ (j25 << 44);
        jArr3[4] = (j25 >>> 20) ^ (j26 << 39);
        jArr3[5] = (j26 >>> 25) ^ (j27 << 34);
        jArr3[6] = (j27 >>> 30) ^ (j28 << 29);
        jArr3[7] = (j28 >>> 35) ^ (j29 << 24);
        jArr3[8] = (j29 >>> 40) ^ (j30 << 19);
        jArr3[9] = (j30 >>> 45) ^ (j31 << 14);
        jArr3[10] = (j31 >>> 50) ^ (j32 << 9);
        jArr3[11] = ((j32 >>> 55) ^ (j33 << 4)) ^ (j34 << 63);
        jArr3[12] = j34 >>> 1;
    }

    public static void cWbN6pumKk(int i, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[13];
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
        long j8 = (jArr[(i2 >>> 3) & 7] << 3) ^ jArr[i2 & 7];
        long j9 = 0;
        int i3 = 54;
        do {
            int i4 = (int) (j3 >>> i3);
            long j10 = jArr[i4 & 7] ^ (jArr[(i4 >>> 3) & 7] << 3);
            j8 ^= j10 << i3;
            j9 ^= j10 >>> (-i3);
            i3 -= 6;
        } while (i3 > 0);
        jArr2[i] = jArr2[i] ^ (M59 & j8);
        int i5 = i + 1;
        jArr2[i5] = jArr2[i5] ^ ((j8 >>> 59) ^ (j9 << 5));
    }
}
