package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.oOO0OoO0.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOO0Oo00.OooOoO  reason: case insensitive filesystem */
public abstract class C9011OooOoO {
    private static final long M49 = 562949953421311L;
    private static final long M57 = 144115188075855871L;

    public static void BsUTWEAMAI(long[] jArr, long[] jArr2, long[] jArr3) {
        long[] jArr4 = new long[8];
        Wja3o2vx62(jArr, jArr2, jArr4);
        R7N8DF4OVS(jArr4, jArr3);
    }

    public static void DxDJysLV5r(long[] jArr, long[] jArr2) {
        HISPj7KHQ7.Wja3o2vx62(2, jArr, jArr2);
    }

    public static void HISPj7KHQ7(long[] jArr, long[] jArr2, long[] jArr3) {
        jArr3[0] = jArr[0] ^ jArr2[0];
        jArr3[1] = jArr[1] ^ jArr2[1];
        jArr3[2] = jArr[2] ^ jArr2[2];
        jArr3[3] = jArr2[3] ^ jArr[3];
    }

    public static void R7N8DF4OVS(long[] jArr, long[] jArr2) {
        long j = jArr[0];
        long j2 = jArr[1];
        long j3 = jArr[2];
        long j4 = jArr[3];
        long j5 = j3 ^ ((j4 >>> 40) ^ (j4 >>> 49));
        long j6 = j ^ ((j5 << 15) ^ (j5 << 24));
        long j7 = (j2 ^ ((j4 << 15) ^ (j4 << 24))) ^ ((j5 >>> 40) ^ (j5 >>> 49));
        long j8 = j7 >>> 49;
        jArr2[0] = (j6 ^ j8) ^ (j8 << 9);
        jArr2[1] = M49 & j7;
    }

    public static void Wja3o2vx62(long[] jArr, long[] jArr2, long[] jArr3) {
        long j = jArr[0];
        long j2 = ((jArr[1] << 7) ^ (j >>> 57)) & M57;
        long j3 = j & M57;
        long j4 = jArr2[0];
        long j5 = ((jArr2[1] << 7) ^ (j4 >>> 57)) & M57;
        long j6 = j4 & M57;
        long[] jArr4 = new long[6];
        long[] jArr5 = jArr3;
        long[] jArr6 = jArr4;
        eyd3OXAZgV(0, j3, j6, jArr5, jArr4);
        eyd3OXAZgV(2, j2, j5, jArr5, jArr4);
        eyd3OXAZgV(4, j3 ^ j2, j6 ^ j5, jArr5, jArr4);
        long j7 = jArr6[1] ^ jArr6[2];
        long j8 = jArr6[0];
        long j9 = jArr6[3];
        long j10 = (jArr6[4] ^ j8) ^ j7;
        long j11 = j7 ^ (jArr6[5] ^ j9);
        jArr3[0] = j8 ^ (j10 << 57);
        jArr3[1] = (j10 >>> 7) ^ (j11 << 50);
        jArr3[2] = (j11 >>> 14) ^ (j9 << 43);
        jArr3[3] = j9 >>> 21;
    }

    public static void cWbN6pumKk(int i, long[] jArr, long[] jArr2) {
        long[] jArr3 = new long[4];
        HISPj7KHQ7.Wja3o2vx62(2, jArr, jArr3);
        while (true) {
            R7N8DF4OVS(jArr3, jArr2);
            i--;
            if (i > 0) {
                HISPj7KHQ7.Wja3o2vx62(2, jArr2, jArr3);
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
}
