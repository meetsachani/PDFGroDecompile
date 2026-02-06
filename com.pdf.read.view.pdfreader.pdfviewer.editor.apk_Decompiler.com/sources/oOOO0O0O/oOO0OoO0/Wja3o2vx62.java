package oOOO0O0O.oOO0OoO0;

import oOOO0O0O.o00oO0o.C3038OoooO;

public abstract class Wja3o2vx62 {
    private static final int M30 = 1073741823;
    private static final long M32L = 4294967295L;

    public static int BsUTWEAMAI(int[] iArr, int[] iArr2, int[] iArr3) {
        int[] iArr4 = iArr;
        int length = iArr4.length;
        int numberOfLeadingZeros = (length << 5) - Integer.numberOfLeadingZeros(iArr4[length - 1]);
        int i = 30;
        int i2 = (numberOfLeadingZeros + 29) / 30;
        int[] iArr5 = new int[i2];
        int[] iArr6 = new int[i2];
        int[] iArr7 = new int[i2];
        int[] iArr8 = new int[i2];
        int[] iArr9 = new int[i2];
        int i3 = 0;
        iArr6[0] = 1;
        DxDJysLV5r(iArr2, iArr8, numberOfLeadingZeros);
        DxDJysLV5r(iArr4, iArr9, numberOfLeadingZeros);
        System.arraycopy(iArr9, 0, iArr7, 0, i2);
        int i4 = iArr9[0];
        int i5 = (2 - (i4 * i4)) * i4;
        int i6 = (2 - (i4 * i5)) * i5;
        int i7 = (2 - (i4 * i6)) * i6;
        int i8 = (2 - (i4 * i7)) * i7;
        int i9 = ((numberOfLeadingZeros * 49) + (numberOfLeadingZeros < 46 ? 80 : 47)) / 17;
        int i10 = 0;
        int i11 = 0;
        while (i11 < i9) {
            int i12 = iArr7[i3];
            int i13 = iArr8[i3];
            int i14 = i11;
            int i15 = i9;
            int i16 = i3;
            int i17 = i16;
            int i18 = i17;
            int i19 = 1073741824;
            int i20 = i10;
            int i21 = 1073741824;
            while (i16 < i) {
                int i22 = i20 >> 31;
                int i23 = numberOfLeadingZeros;
                int i24 = -(i13 & 1);
                int i25 = i13 - ((i12 ^ i22) & i24);
                int i26 = i18 - ((i21 ^ i22) & i24);
                int i27 = i19 - ((i17 ^ i22) & i24);
                int i28 = i24 & (~i22);
                i20 = (i20 ^ i28) - (i28 - 1);
                i12 += i25 & i28;
                i21 += i26 & i28;
                i17 += i28 & i27;
                i13 = i25 >> 1;
                i18 = i26 >> 1;
                i19 = i27 >> 1;
                i16++;
                numberOfLeadingZeros = i23;
                i = 30;
            }
            int i29 = numberOfLeadingZeros;
            int[] iArr10 = {i21, i17, i18, i19};
            SJowARcXwM(i2, iArr5, iArr6, iArr10, i8, iArr9);
            OyIbF7L6XB(i2, iArr7, iArr8, iArr10);
            i11 = i14 + 30;
            i9 = i15;
            i10 = i20;
            i3 = 0;
            numberOfLeadingZeros = i29;
            i = 30;
        }
        int i30 = numberOfLeadingZeros;
        int i31 = i3;
        int i32 = i2 - 1;
        int i33 = iArr7[i32] >> 31;
        int i34 = i31;
        int i35 = i34;
        while (i35 < i32) {
            int i36 = ((iArr7[i35] ^ i33) - i33) + i34;
            iArr7[i35] = i36 & M30;
            i35++;
            i34 = i36 >> 30;
        }
        iArr7[i32] = ((iArr7[i32] ^ i33) - i33) + i34;
        int i37 = iArr5[i32] >> 31;
        int i38 = i31;
        int i39 = i38;
        while (i39 < i32) {
            int i40 = (((iArr5[i39] + (iArr9[i39] & i37)) ^ i33) - i33) + i38;
            iArr5[i39] = i40 & M30;
            i39++;
            i38 = i40 >> 30;
        }
        int i41 = (((iArr5[i32] + (i37 & iArr9[i32])) ^ i33) - i33) + i38;
        iArr5[i32] = i41;
        int i42 = i41 >> 31;
        int i43 = i31;
        for (int i44 = i43; i44 < i32; i44++) {
            int i45 = iArr5[i44] + (iArr9[i44] & i42) + i43;
            iArr5[i44] = i45 & M30;
            i43 = i45 >> 30;
        }
        iArr5[i32] = iArr5[i32] + (i42 & iArr9[i32]) + i43;
        eyd3OXAZgV(iArr5, iArr3, i30);
        int i46 = iArr7[i31] ^ 1;
        for (int i47 = 1; i47 < i2; i47++) {
            i46 |= iArr7[i47];
        }
        int i48 = ((i46 & 1) | (i46 >>> 1)) - 1;
        for (int i49 = i31; i49 < i2; i49++) {
            i31 |= iArr8[i49];
        }
        return (i48 & (((i31 >>> 1) | (i31 & 1)) - 1)) >> 31;
    }

    public static void DxDJysLV5r(int[] iArr, int[] iArr2, int i) {
        int i2 = 0;
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        while (i > 0) {
            if (i2 < Math.min(30, i)) {
                j |= (((long) iArr[i3]) & M32L) << i2;
                i2 += 32;
                i3++;
            }
            iArr2[i4] = ((int) j) & M30;
            j >>>= 30;
            i2 -= 30;
            i -= 30;
            i4++;
        }
    }

    public static int HISPj7KHQ7(int[] iArr, int[] iArr2, int i) {
        int i2 = i - 1;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = iArr[i4] + iArr2[i4] + i3;
            iArr[i4] = M30 & i5;
            i3 = i5 >> 30;
        }
        int i6 = iArr[i2] + iArr2[i2] + i3;
        iArr[i2] = i6;
        return i6 >> 30;
    }

    public static void OyIbF7L6XB(int i, int[] iArr, int[] iArr2, int[] iArr3) {
        int i2 = i;
        int i3 = iArr3[0];
        boolean z = true;
        int i4 = iArr3[1];
        int i5 = iArr3[2];
        int i6 = iArr3[3];
        long j = (long) i3;
        long j2 = (long) iArr[0];
        long j3 = (long) i4;
        long j4 = (long) iArr2[0];
        long j5 = (long) i5;
        long j6 = (long) i6;
        long j7 = ((j3 * j4) + (j * j2)) >> 30;
        long j8 = ((j4 * j6) + (j2 * j5)) >> 30;
        int i7 = 1;
        while (i7 < i2) {
            long j9 = (long) iArr[i7];
            long j10 = (long) iArr2[i7];
            long eyd3OXAZgV = C3038OoooO.eyd3OXAZgV(j3, j10, j * j9, j7);
            long eyd3OXAZgV2 = C3038OoooO.eyd3OXAZgV(j6, j10, j5 * j9, j8);
            int i8 = i7 - 1;
            iArr[i8] = ((int) eyd3OXAZgV) & M30;
            iArr2[i8] = M30 & ((int) eyd3OXAZgV2);
            j8 = eyd3OXAZgV2 >> 30;
            i7++;
            i2 = i;
            j7 = eyd3OXAZgV >> 30;
            j3 = j3;
            z = true;
        }
        boolean z2 = z;
        int i9 = i - 1;
        iArr[i9] = (int) j7;
        iArr2[i9] = (int) j8;
    }

    public static void R7N8DF4OVS(int[] iArr, int[] iArr2, int[] iArr3) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        boolean z;
        int i7;
        int i8;
        int i9;
        int i10;
        int[] iArr4 = iArr;
        int length = iArr4.length;
        int i11 = 1;
        int numberOfLeadingZeros = (length << 5) - Integer.numberOfLeadingZeros(iArr4[length - 1]);
        int i12 = 30;
        int i13 = (numberOfLeadingZeros + 29) / 30;
        int[] iArr5 = new int[i13];
        int[] iArr6 = new int[i13];
        int[] iArr7 = new int[i13];
        int[] iArr8 = new int[i13];
        int[] iArr9 = new int[i13];
        int i14 = 0;
        iArr6[0] = 1;
        DxDJysLV5r(iArr2, iArr8, numberOfLeadingZeros);
        DxDJysLV5r(iArr4, iArr9, numberOfLeadingZeros);
        System.arraycopy(iArr9, 0, iArr7, 0, i13);
        int i15 = i13 - 1;
        int numberOfLeadingZeros2 = -1 - (Integer.numberOfLeadingZeros(iArr8[i15] | 1) - (((i13 * 30) + 2) - numberOfLeadingZeros));
        int i16 = iArr9[0];
        int i17 = (2 - (i16 * i16)) * i16;
        int i18 = (2 - (i16 * i17)) * i17;
        int i19 = (2 - (i16 * i18)) * i18;
        int i20 = (2 - (i16 * i19)) * i19;
        int i21 = ((numberOfLeadingZeros * 49) + (numberOfLeadingZeros < 46 ? 80 : 47)) / 17;
        int i22 = i13;
        int i23 = 0;
        while (!SJowARcXwM.OooOO0O(i22, iArr8)) {
            if (i23 < i21) {
                int i24 = i23 + 30;
                int i25 = iArr7[i14];
                int i26 = iArr8[i14];
                int i27 = i11;
                int i28 = i12;
                int i29 = i14;
                int i30 = i29;
                int i31 = i27;
                while (true) {
                    int numberOfTrailingZeros = Integer.numberOfTrailingZeros(i26 | (-1 << i28));
                    int i32 = i26 >> numberOfTrailingZeros;
                    i2 = i27 << numberOfTrailingZeros;
                    i3 = i22;
                    i4 = i30 << numberOfTrailingZeros;
                    i5 = i - numberOfTrailingZeros;
                    int i33 = i28 - numberOfTrailingZeros;
                    if (i33 <= 0) {
                        break;
                    }
                    int i34 = i21;
                    int i35 = i5;
                    int i36 = i29;
                    int i37 = i3;
                    if (i35 < 0) {
                        int i38 = -i35;
                        int i39 = -i25;
                        int i40 = -i4;
                        i7 = -i2;
                        int i41 = i38 + 1;
                        if (i41 > i33) {
                            i41 = i33;
                        }
                        i10 = (((i32 * i32) - 2) * i32 * i39) & (-1 >>> (32 - i41)) & 63;
                        i6 = i33;
                        i = i38;
                        i8 = i31;
                        z = true;
                        i31 = i40;
                        i9 = i36;
                        int i42 = i32;
                        i32 = i39;
                        i25 = i42;
                    } else {
                        int i43 = i2;
                        int i44 = i35 + 1;
                        if (i44 > i33) {
                            i44 = i33;
                        }
                        z = true;
                        i6 = i33;
                        i10 = (-1 >>> (32 - i44)) & 15 & ((-(i25 + (((i25 + 1) & 4) << 1))) * i32);
                        i7 = i36;
                        i = i35;
                        i8 = i4;
                        i9 = i43;
                    }
                    i26 = (i25 * i10) + i32;
                    i31 += i10 * i8;
                    i27 = i9;
                    boolean z2 = z;
                    i22 = i37;
                    i29 = (i9 * i10) + i7;
                    i30 = i8;
                    i21 = i34;
                    i28 = i6;
                }
                int[] iArr10 = {i2, i4, i29, i31};
                int i45 = i21;
                int i46 = i5;
                int i47 = i3;
                SJowARcXwM(i13, iArr5, iArr6, iArr10, i20, iArr9);
                OyIbF7L6XB(i47, iArr7, iArr8, iArr10);
                int i48 = i47 - 1;
                int i49 = iArr7[i48];
                int i50 = iArr8[i48];
                int i51 = i47 - 2;
                if (((i51 >> 31) | ((i49 >> 31) ^ i49) | ((i50 >> 31) ^ i50)) == 0) {
                    iArr7[i51] = (i49 << 30) | iArr7[i51];
                    iArr8[i51] = iArr8[i51] | (i50 << 30);
                    i22 = i47 - 1;
                } else {
                    i22 = i47;
                }
                numberOfLeadingZeros2 = i46;
                i23 = i24;
                i21 = i45;
                i14 = 0;
                i11 = 1;
                i12 = 30;
            } else {
                return;
            }
        }
        int i52 = i22;
        int i53 = iArr7[i52 - 1] >> 31;
        int i54 = iArr5[i15] >> 31;
        if (i54 < 0) {
            i54 = HISPj7KHQ7(iArr5, iArr9, i13);
        }
        if (i53 < 0) {
            i54 = cWbN6pumKk(i13, iArr5);
            cWbN6pumKk(i52, iArr7);
        }
        if (SJowARcXwM.OooOO0(i52, iArr7)) {
            if (i54 < 0) {
                HISPj7KHQ7(iArr5, iArr9, i13);
            }
            eyd3OXAZgV(iArr5, iArr3, numberOfLeadingZeros);
        }
    }

    public static void SJowARcXwM(int i, int[] iArr, int[] iArr2, int[] iArr3, int i2, int[] iArr4) {
        int i3 = i;
        int i4 = iArr3[0];
        int i5 = iArr3[1];
        int i6 = iArr3[2];
        int i7 = iArr3[3];
        int i8 = i3 - 1;
        int i9 = iArr[i8] >> 31;
        int i10 = iArr2[i8] >> 31;
        int i11 = (i4 & i9) + (i5 & i10);
        int i12 = (i9 & i6) + (i10 & i7);
        int i13 = iArr4[0];
        long j = (long) i4;
        long j2 = (long) iArr[0];
        long j3 = (long) i5;
        long j4 = (long) iArr2[0];
        long j5 = j3;
        long j6 = (j3 * j4) + (j * j2);
        long j7 = j;
        long j8 = (long) i6;
        long j9 = (long) i7;
        long j10 = (j4 * j9) + (j2 * j8);
        long j11 = (long) i13;
        long j12 = (long) (i11 - (((((int) j6) * i2) + i11) & M30));
        long j13 = (j11 * j12) + j6;
        long j14 = (long) (i12 - (((((int) j10) * i2) + i12) & M30));
        long j15 = ((j11 * j14) + j10) >> 30;
        long j16 = j13 >> 30;
        int i14 = 1;
        while (i14 < i3) {
            int i15 = iArr4[i14];
            int i16 = iArr[i14];
            int i17 = iArr2[i14];
            long j17 = j14;
            int i18 = i14;
            long j18 = (long) i16;
            long j19 = (long) i17;
            long j20 = (long) i15;
            long eyd3OXAZgV = C3038OoooO.eyd3OXAZgV(j20, j12, (j5 * j19) + (j7 * j18), j16);
            long eyd3OXAZgV2 = C3038OoooO.eyd3OXAZgV(j20, j17, (j19 * j9) + (j18 * j8), j15);
            int i19 = i18 - 1;
            iArr[i19] = ((int) eyd3OXAZgV) & M30;
            j16 = eyd3OXAZgV >> 30;
            iArr2[i19] = ((int) eyd3OXAZgV2) & M30;
            i14 = i18 + 1;
            j15 = eyd3OXAZgV2 >> 30;
            i8 = i8;
            j14 = j17;
            i3 = i;
        }
        int i20 = i8;
        iArr[i20] = (int) j16;
        iArr2[i20] = (int) j15;
    }

    public static void Wja3o2vx62(int[] iArr, int[] iArr2, int[] iArr3) {
        if (BsUTWEAMAI(iArr, iArr2, iArr3) == 0) {
            throw new ArithmeticException("Inverse does not exist.");
        }
    }

    public static int cWbN6pumKk(int i, int[] iArr) {
        int i2 = i - 1;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = i3 - iArr[i4];
            iArr[i4] = M30 & i5;
            i3 = i5 >> 30;
        }
        int i6 = i3 - iArr[i2];
        iArr[i2] = i6;
        return i6 >> 30;
    }

    public static void eyd3OXAZgV(int[] iArr, int[] iArr2, int i) {
        int i2 = 0;
        long j = 0;
        int i3 = 0;
        int i4 = 0;
        while (i > 0) {
            while (i4 < Math.min(32, i)) {
                j |= ((long) iArr[i2]) << i4;
                i4 += 30;
                i2++;
            }
            iArr2[i3] = (int) j;
            j >>>= 32;
            i4 -= 32;
            i -= 32;
            i3++;
        }
    }
}
