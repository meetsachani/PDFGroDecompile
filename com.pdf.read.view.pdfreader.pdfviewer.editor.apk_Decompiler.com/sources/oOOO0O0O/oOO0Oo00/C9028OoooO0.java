package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.oOO0OoO0.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOO0Oo00.OoooO0  reason: case insensitive filesystem */
public abstract class C9028OoooO0 {
    private static final long M41 = 2199023255551L;
    private static final long M59 = 576460752303423487L;

    public static void BsUTWEAMAI(long[] jArr, long[] jArr2) {
        HISPj7KHQ7.Wja3o2vx62(4, jArr, jArr2);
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

    public static void HISPj7KHQ7(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr[3] ^ jArr2[3];
        jArr3[4] = jArr[4] ^ jArr2[4];
        jArr3[5] = jArr[5] ^ jArr2[5];
        jArr3[6] = jArr[6] ^ jArr2[6];
        jArr3[7] = jArr2[7] ^ jArr[7];
    }

    public static void OyIbF7L6XB(int i, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        HISPj7KHQ7.Wja3o2vx62(4, jArr, jArr3);
        while (true) {
            cWbN6pumKk(jArr3, jArr2);
            i--;
            if (i > 0) {
                HISPj7KHQ7.Wja3o2vx62(4, jArr2, jArr3);
            } else {
                return;
            }
        }
    }

    public static void R7N8DF4OVS(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        eyd3OXAZgV(jArr, jArr2, jArr4);
        cWbN6pumKk(jArr4, jArr3);
    }

    public static void SJowARcXwM(long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[8];
        HISPj7KHQ7.Wja3o2vx62(4, jArr, jArr3);
        cWbN6pumKk(jArr3, jArr2);
    }

    public static void Wja3o2vx62(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        jArr2[0] = j & M59;
        jArr2[1] = ((j >>> 59) ^ (j2 << 5)) & M59;
        jArr2[2] = ((j2 >>> 54) ^ (j3 << 10)) & M59;
        jArr2[3] = (j3 >>> 49) ^ (j4 << 15);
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
        long j9 = j6 ^ (j8 >>> 31);
        long j10 = (j5 ^ ((j8 >>> 41) ^ (j8 << 33))) ^ (j7 >>> 31);
        long j11 = ((j4 ^ (j8 << 23)) ^ ((j7 >>> 41) ^ (j7 << 33))) ^ (j9 >>> 31);
        long j12 = j ^ (j10 << 23);
        long j13 = ((j3 ^ (j7 << 23)) ^ ((j9 >>> 41) ^ (j9 << 33))) ^ (j10 >>> 31);
        long j14 = j11 >>> 41;
        jArr2[0] = j12 ^ j14;
        long j15 = j14 << 10;
        jArr2[1] = j15 ^ ((j2 ^ (j9 << 23)) ^ ((j10 >>> 41) ^ (j10 << 33)));
        jArr2[2] = j13;
        jArr2[3] = M41 & j11;
    }

    public static void eyd3OXAZgV(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[4];
        long[] jArr5 = new long[4];
        Wja3o2vx62(jArr, jArr4);
        Wja3o2vx62(jArr2, jArr5);
        long[] jArr6 = new long[8];
        long[] jArr7 = jArr6;
        long[] jArr8 = jArr3;
        DxDJysLV5r(0, jArr4[0], jArr5[0], jArr7, jArr8);
        DxDJysLV5r(1, jArr4[1], jArr5[1], jArr7, jArr8);
        DxDJysLV5r(2, jArr4[2], jArr5[2], jArr7, jArr8);
        DxDJysLV5r(3, jArr4[3], jArr5[3], jArr7, jArr8);
        for (int i = 5; i > 0; i--) {
            jArr3[i] = jArr3[i] ^ jArr3[i - 1];
        }
        DxDJysLV5r(1, jArr4[0] ^ jArr4[1], jArr5[0] ^ jArr5[1], jArr6, jArr3);
        DxDJysLV5r(3, jArr4[2] ^ jArr4[3], jArr5[2] ^ jArr5[3], jArr6, jArr3);
        for (int i2 = 7; i2 > 1; i2--) {
            jArr3[i2] = jArr3[i2] ^ jArr3[i2 - 2];
        }
        long j = jArr4[0] ^ jArr4[2];
        long j2 = jArr4[1] ^ jArr4[3];
        long j3 = jArr5[0] ^ jArr5[2];
        long j4 = jArr5[1] ^ jArr5[3];
        DxDJysLV5r(3, j ^ j2, j3 ^ j4, jArr6, jArr3);
        long[] jArr9 = new long[3];
        long[] jArr10 = jArr6;
        long[] jArr11 = jArr9;
        DxDJysLV5r(0, j, j3, jArr6, jArr11);
        DxDJysLV5r(1, j2, j4, jArr6, jArr11);
        long j5 = jArr9[0];
        long j6 = jArr9[1];
        long j7 = jArr9[2];
        long j8 = jArr3[2] ^ j5;
        jArr3[2] = j8;
        long j9 = (j5 ^ j6) ^ jArr3[3];
        jArr3[3] = j9;
        long j10 = (j6 ^ j7) ^ jArr3[4];
        jArr3[4] = j10;
        long j11 = j7 ^ jArr3[5];
        jArr3[5] = j11;
        long j12 = jArr3[0];
        long j13 = jArr3[1];
        long j14 = jArr3[6];
        long j15 = jArr3[7];
        jArr3[0] = j12 ^ (j13 << 59);
        jArr3[1] = (j13 >>> 5) ^ (j8 << 54);
        jArr3[2] = (j8 >>> 10) ^ (j9 << 49);
        jArr3[3] = (j9 >>> 15) ^ (j10 << 44);
        jArr3[4] = (j10 >>> 20) ^ (j11 << 39);
        jArr3[5] = (j11 >>> 25) ^ (j14 << 34);
        jArr3[6] = (j14 >>> 30) ^ (j15 << 29);
        jArr3[7] = j15 >>> 35;
    }
}
