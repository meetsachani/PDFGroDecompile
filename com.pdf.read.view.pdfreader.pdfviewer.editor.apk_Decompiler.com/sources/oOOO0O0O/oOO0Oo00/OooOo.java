package oOOO0O0O.oOO0Oo00;

import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oOO0OoO0.SJowARcXwM;
import oOOO0O0O.oOO0OoO0.cWbN6pumKk;

public abstract class OooOo {
    public static final int[] HISPj7KHQ7 = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, P16};
    private static final int P16 = 511;

    public static void BsUTWEAMAI(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        Wja3o2vx62(iArr, iArr2, iArr4);
        R7N8DF4OVS(iArr4, iArr3);
    }

    public static int DxDJysLV5r(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 17; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }

    public static void HISPj7KHQ7(int[] iArr, int[] iArr2, int[] iArr3) {
        int HISPj7KHQ72 = SJowARcXwM.HISPj7KHQ7(16, iArr, iArr2, iArr3) + iArr[16] + iArr2[16];
        if (HISPj7KHQ72 > P16 || (HISPj7KHQ72 == P16 && SJowARcXwM.OooO00o(iArr3, HISPj7KHQ7, 16))) {
            HISPj7KHQ72 = (SJowARcXwM.OooO0o(iArr3) + HISPj7KHQ72) & P16;
        }
        iArr3[16] = HISPj7KHQ72;
    }

    public static void R7N8DF4OVS(int[] iArr, int[] iArr2) {
        int i = iArr[32];
        int i2 = i;
        int i3 = 16;
        while (true) {
            int i4 = i3 - 1;
            if (i4 < 0) {
                break;
            }
            int i5 = iArr[i3 + 15];
            iArr2[i4] = (i2 << -9) | (i5 >>> 9);
            i2 = i5;
            i3 = i4;
        }
        int BsUTWEAMAI = SJowARcXwM.BsUTWEAMAI(iArr, iArr2, 16) + ((i2 << -9) >>> 23) + (i >>> 9);
        if (BsUTWEAMAI > P16 || (BsUTWEAMAI == P16 && SJowARcXwM.OooO00o(iArr2, HISPj7KHQ7, 16))) {
            BsUTWEAMAI = (SJowARcXwM.OooO0o(iArr2) + BsUTWEAMAI) & P16;
        }
        iArr2[16] = BsUTWEAMAI;
    }

    public static void SJowARcXwM(int[] iArr, int[] iArr2, int[] iArr3) {
        int OooOOOo = (SJowARcXwM.OooOOOo(16, iArr, iArr2, iArr3) + iArr[16]) - iArr2[16];
        if (OooOOOo < 0) {
            int i = 0;
            int i2 = 0;
            while (true) {
                if (i2 >= 16) {
                    i = -1;
                    break;
                }
                int i3 = iArr3[i2] - 1;
                iArr3[i2] = i3;
                if (i3 != -1) {
                    break;
                }
                i2++;
            }
            OooOOOo = (OooOOOo + i) & P16;
        }
        iArr3[16] = OooOOOo;
    }

    public static void Wja3o2vx62(int[] iArr, int[] iArr2, int[] iArr3) {
        boolean z;
        int i;
        int[] iArr4 = iArr2;
        int[] iArr5 = iArr3;
        cWbN6pumKk.OooO(iArr, iArr2, iArr3);
        long j = ((long) iArr4[10]) & 4294967295L;
        long j2 = ((long) iArr4[11]) & 4294967295L;
        long j3 = ((long) iArr4[9]) & 4294967295L;
        long j4 = ((long) iArr4[12]) & 4294967295L;
        long j5 = ((long) iArr4[8]) & 4294967295L;
        long j6 = ((long) iArr4[13]) & 4294967295L;
        long j7 = ((long) iArr4[14]) & 4294967295L;
        long j8 = ((long) iArr4[15]) & 4294967295L;
        long j9 = ((long) iArr[8]) & 4294967295L;
        long j10 = j9 * j5;
        iArr5[16] = (int) j10;
        long j11 = (j9 * j3) + (j10 >>> 32);
        iArr5[17] = (int) j11;
        long j12 = (j9 * j) + (j11 >>> 32);
        iArr5[18] = (int) j12;
        long j13 = (j9 * j2) + (j12 >>> 32);
        iArr5[19] = (int) j13;
        long j14 = (j9 * j4) + (j13 >>> 32);
        iArr5[20] = (int) j14;
        long j15 = (j9 * j6) + (j14 >>> 32);
        iArr5[21] = (int) j15;
        long j16 = (j9 * j7) + (j15 >>> 32);
        iArr5[22] = (int) j16;
        long j17 = (j9 * j8) + (j16 >>> 32);
        iArr5[23] = (int) j17;
        iArr5[24] = (int) (j17 >>> 32);
        int i2 = 16;
        int i3 = 1;
        for (int i4 = 8; i3 < i4; i4 = 8) {
            int i5 = i2 + 1;
            long j18 = ((long) iArr[i4 + i3]) & 4294967295L;
            int i6 = i2;
            long j19 = (j18 * j5) + (((long) iArr5[i5]) & 4294967295L);
            iArr5[i5] = (int) j19;
            int i7 = i6 + 2;
            long j20 = j8;
            long j21 = (j18 * j3) + (((long) iArr5[i7]) & 4294967295L) + (j19 >>> 32);
            iArr5[i7] = (int) j21;
            int i8 = i6 + 3;
            long j22 = (j18 * j) + (((long) iArr5[i8]) & 4294967295L) + (j21 >>> 32);
            iArr5[i8] = (int) j22;
            int i9 = i6 + 4;
            long j23 = (j18 * j2) + (((long) iArr5[i9]) & 4294967295L) + (j22 >>> 32);
            iArr5[i9] = (int) j23;
            int i10 = i6 + 5;
            long j24 = (j18 * j4) + (((long) iArr5[i10]) & 4294967295L) + (j23 >>> 32);
            iArr5[i10] = (int) j24;
            int i11 = i6 + 6;
            long j25 = (j18 * j6) + (((long) iArr5[i11]) & 4294967295L) + (j24 >>> 32);
            iArr5[i11] = (int) j25;
            int i12 = i6 + 7;
            long j26 = (j18 * j7) + (((long) iArr5[i12]) & 4294967295L) + (j25 >>> 32);
            iArr5[i12] = (int) j26;
            int i13 = i6 + 8;
            long j27 = (j18 * j20) + (((long) iArr5[i13]) & 4294967295L) + (j26 >>> 32);
            iArr5[i13] = (int) j27;
            iArr5[i6 + 9] = (int) (j27 >>> 32);
            i3++;
            i2 = i5;
            j8 = j20;
        }
        int[] iArr6 = iArr;
        int DxDJysLV5r = cWbN6pumKk.DxDJysLV5r(iArr5, iArr5);
        int i14 = 0;
        int eyd3OXAZgV = cWbN6pumKk.eyd3OXAZgV(24, 16, cWbN6pumKk.eyd3OXAZgV(0, 8, 0, iArr5, iArr5) + DxDJysLV5r, iArr5, iArr5) + DxDJysLV5r;
        int[] iArr7 = new int[8];
        int[] iArr8 = new int[8];
        int[] iArr9 = iArr2;
        if (cWbN6pumKk.SJowARcXwM(iArr6, iArr6, iArr7) != cWbN6pumKk.SJowARcXwM(iArr9, iArr9, iArr8)) {
            i = 16;
            z = true;
        } else {
            z = false;
            i = 16;
        }
        int[] iArr10 = new int[i];
        cWbN6pumKk.OooO(iArr7, iArr8, iArr10);
        SJowARcXwM.R7N8DF4OVS(iArr5, 32, eyd3OXAZgV + (z ? SJowARcXwM.DxDJysLV5r(i, 8, iArr10, iArr5) : SJowARcXwM.OooOOo(i, 8, iArr10, iArr5)), 24);
        int i15 = iArr6[i];
        int i16 = iArr9[i];
        long j28 = ((long) i15) & 4294967295L;
        long j29 = ((long) i16) & 4294967295L;
        long j30 = 0;
        while (true) {
            long j31 = j28;
            int i17 = 16 + i14;
            long j32 = ((((long) iArr6[i14]) & 4294967295L) * j29) + ((((long) iArr9[i14]) & 4294967295L) * j28) + (((long) iArr5[i17]) & 4294967295L) + j30;
            iArr5[i17] = (int) j32;
            j30 = j32 >>> 32;
            i14++;
            if (i14 >= 16) {
                iArr5[32] = (i15 * i16) + ((int) j30);
                return;
            } else {
                iArr6 = iArr;
                j28 = j31;
            }
        }
    }

    public static void cWbN6pumKk(int[] iArr) {
        int i = iArr[16];
        int cWbN6pumKk = SJowARcXwM.cWbN6pumKk(16, i >>> 9, iArr) + (i & P16);
        if (cWbN6pumKk > P16 || (cWbN6pumKk == P16 && SJowARcXwM.OooO00o(iArr, HISPj7KHQ7, 16))) {
            cWbN6pumKk = (SJowARcXwM.OooO0o(iArr) + cWbN6pumKk) & P16;
        }
        iArr[16] = cWbN6pumKk;
    }

    public static void eyd3OXAZgV(int[] iArr, int[] iArr2) {
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        cWbN6pumKk.OooOO0O(iArr, iArr2);
        long j = 4294967295L;
        long j2 = ((long) iArr3[8]) & 4294967295L;
        int i = 7;
        int i2 = 16;
        int i3 = 0;
        while (true) {
            int i4 = i - 1;
            long j3 = ((long) iArr3[i + 8]) & j;
            long j4 = j3 * j3;
            iArr4[i2 + 15] = ((int) (j4 >>> 33)) | (i3 << 31);
            int i5 = i2 - 2;
            iArr4[i2 + 14] = (int) (j4 >>> 1);
            i3 = (int) j4;
            if (i4 <= 0) {
                break;
            }
            i2 = i5;
            i = i4;
            j = 4294967295L;
        }
        long j5 = j2 * j2;
        iArr4[16] = (int) j5;
        long j6 = ((long) iArr3[9]) & 4294967295L;
        long j7 = (j6 * j2) + ((((long) (i3 << 31)) & 4294967295L) | (j5 >>> 33));
        int i6 = (int) j7;
        iArr4[17] = (i6 << 1) | (((int) (j5 >>> 32)) & 1);
        long j8 = (((long) iArr4[18]) & 4294967295L) + (j7 >>> 32);
        long j9 = ((long) iArr3[10]) & 4294967295L;
        long j10 = ((long) iArr4[19]) & 4294967295L;
        long j11 = (j9 * j2) + j8;
        int i7 = (int) j11;
        iArr4[18] = (i7 << 1) | (i6 >>> 31);
        long eyd3OXAZgV = C3038OoooO.eyd3OXAZgV(j9, j6, j11 >>> 32, j10);
        long j12 = (((long) iArr4[20]) & 4294967295L) + (eyd3OXAZgV >>> 32);
        long j13 = j6;
        long j14 = ((long) iArr3[11]) & 4294967295L;
        long j15 = (((long) iArr4[21]) & 4294967295L) + (j12 >>> 32);
        long j16 = j12 & 4294967295L;
        long j17 = (((long) iArr4[22]) & 4294967295L) + (j15 >>> 32);
        long j18 = j9;
        long j19 = (j14 * j2) + (eyd3OXAZgV & 4294967295L);
        int i8 = (int) j19;
        iArr4[19] = (i8 << 1) | (i7 >>> 31);
        int i9 = i8 >>> 31;
        long j20 = j14;
        long eyd3OXAZgV2 = C3038OoooO.eyd3OXAZgV(j20, j13, j19 >>> 32, j16);
        long eyd3OXAZgV3 = C3038OoooO.eyd3OXAZgV(j20, j18, eyd3OXAZgV2 >>> 32, j15 & 4294967295L);
        long j21 = j17 + (eyd3OXAZgV3 >>> 32);
        long j22 = eyd3OXAZgV3 & 4294967295L;
        long j23 = ((long) iArr3[12]) & 4294967295L;
        long j24 = j14;
        long j25 = (((long) iArr4[23]) & 4294967295L) + (j21 >>> 32);
        long j26 = j21 & 4294967295L;
        long j27 = (((long) iArr4[24]) & 4294967295L) + (j25 >>> 32);
        long j28 = (j23 * j2) + (eyd3OXAZgV2 & 4294967295L);
        int i10 = (int) j28;
        iArr4[20] = (i10 << 1) | i9;
        long j29 = j23;
        long eyd3OXAZgV4 = C3038OoooO.eyd3OXAZgV(j29, j13, j28 >>> 32, j22);
        long eyd3OXAZgV5 = C3038OoooO.eyd3OXAZgV(j29, j18, eyd3OXAZgV4 >>> 32, j26);
        long eyd3OXAZgV6 = C3038OoooO.eyd3OXAZgV(j29, j24, eyd3OXAZgV5 >>> 32, j25 & 4294967295L);
        long j30 = eyd3OXAZgV5 & 4294967295L;
        long j31 = j27 + (eyd3OXAZgV6 >>> 32);
        long j32 = ((long) iArr3[13]) & 4294967295L;
        long j33 = j2;
        long j34 = (((long) iArr4[25]) & 4294967295L) + (j31 >>> 32);
        long j35 = j31 & 4294967295L;
        long j36 = j23;
        long j37 = (((long) iArr4[26]) & 4294967295L) + (j34 >>> 32);
        long j38 = j34 & 4294967295L;
        long j39 = (j32 * j33) + (eyd3OXAZgV4 & 4294967295L);
        int i11 = (int) j39;
        iArr4[21] = (i11 << 1) | (i10 >>> 31);
        long j40 = j32;
        long eyd3OXAZgV7 = C3038OoooO.eyd3OXAZgV(j40, j13, j39 >>> 32, j30);
        long eyd3OXAZgV8 = C3038OoooO.eyd3OXAZgV(j40, j18, eyd3OXAZgV7 >>> 32, eyd3OXAZgV6 & 4294967295L);
        long eyd3OXAZgV9 = C3038OoooO.eyd3OXAZgV(j40, j24, eyd3OXAZgV8 >>> 32, j35);
        long j41 = eyd3OXAZgV8 & 4294967295L;
        long j42 = j36;
        long eyd3OXAZgV10 = C3038OoooO.eyd3OXAZgV(j32, j42, eyd3OXAZgV9 >>> 32, j38);
        long j43 = j37 + (eyd3OXAZgV10 >>> 32);
        long j44 = ((long) iArr3[14]) & 4294967295L;
        long j45 = (((long) iArr4[27]) & 4294967295L) + (j43 >>> 32);
        long j46 = (j44 * j33) + (eyd3OXAZgV7 & 4294967295L);
        int i12 = (int) j46;
        iArr4[22] = (i11 >>> 31) | (i12 << 1);
        long j47 = j44;
        long eyd3OXAZgV11 = C3038OoooO.eyd3OXAZgV(j47, j13, j46 >>> 32, j41);
        long eyd3OXAZgV12 = C3038OoooO.eyd3OXAZgV(j47, j18, eyd3OXAZgV11 >>> 32, eyd3OXAZgV9 & 4294967295L);
        long eyd3OXAZgV13 = C3038OoooO.eyd3OXAZgV(j47, j24, eyd3OXAZgV12 >>> 32, eyd3OXAZgV10 & 4294967295L);
        long j48 = eyd3OXAZgV12 & 4294967295L;
        long j49 = j44;
        long eyd3OXAZgV14 = C3038OoooO.eyd3OXAZgV(j49, j42, eyd3OXAZgV13 >>> 32, j43 & 4294967295L);
        long eyd3OXAZgV15 = C3038OoooO.eyd3OXAZgV(j49, j32, eyd3OXAZgV14 >>> 32, j45 & 4294967295L);
        long j50 = eyd3OXAZgV14 & 4294967295L;
        long j51 = (((long) iArr4[28]) & 4294967295L) + (j45 >>> 32) + (eyd3OXAZgV15 >>> 32);
        long j52 = eyd3OXAZgV15 & 4294967295L;
        long j53 = ((long) iArr3[15]) & 4294967295L;
        long j54 = (((long) iArr4[29]) & 4294967295L) + (j51 >>> 32);
        long j55 = (((long) iArr4[30]) & 4294967295L) + (j54 >>> 32);
        long j56 = j54 & 4294967295L;
        long j57 = (j53 * j33) + (eyd3OXAZgV11 & 4294967295L);
        int i13 = (int) j57;
        iArr4[23] = (i12 >>> 31) | (i13 << 1);
        long j58 = j53;
        long eyd3OXAZgV16 = C3038OoooO.eyd3OXAZgV(j58, j13, j57 >>> 32, j48);
        long eyd3OXAZgV17 = C3038OoooO.eyd3OXAZgV(j58, j18, eyd3OXAZgV16 >>> 32, eyd3OXAZgV13 & 4294967295L);
        long eyd3OXAZgV18 = C3038OoooO.eyd3OXAZgV(j58, j24, eyd3OXAZgV17 >>> 32, j50);
        long j59 = j53;
        long eyd3OXAZgV19 = C3038OoooO.eyd3OXAZgV(j59, j36, eyd3OXAZgV18 >>> 32, j52);
        long eyd3OXAZgV20 = C3038OoooO.eyd3OXAZgV(j59, j32, eyd3OXAZgV19 >>> 32, j51 & 4294967295L);
        long eyd3OXAZgV21 = C3038OoooO.eyd3OXAZgV(j53, j44, eyd3OXAZgV20 >>> 32, j56);
        long j60 = j55 + (eyd3OXAZgV21 >>> 32);
        int i14 = (int) eyd3OXAZgV16;
        iArr4[24] = (i13 >>> 31) | (i14 << 1);
        int i15 = (int) eyd3OXAZgV17;
        iArr4[25] = (i15 << 1) | (i14 >>> 31);
        int i16 = (int) eyd3OXAZgV18;
        iArr4[26] = (i15 >>> 31) | (i16 << 1);
        int i17 = i16 >>> 31;
        int i18 = (int) eyd3OXAZgV19;
        iArr4[27] = i17 | (i18 << 1);
        int i19 = i18 >>> 31;
        int i20 = (int) eyd3OXAZgV20;
        iArr4[28] = i19 | (i20 << 1);
        int i21 = i20 >>> 31;
        int i22 = (int) eyd3OXAZgV21;
        iArr4[29] = i21 | (i22 << 1);
        int i23 = i22 >>> 31;
        int i24 = (int) j60;
        iArr4[30] = i23 | (i24 << 1);
        iArr4[31] = (i24 >>> 31) | ((iArr4[31] + ((int) (j60 >>> 32))) << 1);
        int DxDJysLV5r = cWbN6pumKk.DxDJysLV5r(iArr4, iArr4);
        int eyd3OXAZgV22 = DxDJysLV5r + cWbN6pumKk.eyd3OXAZgV(24, 16, cWbN6pumKk.eyd3OXAZgV(0, 8, 0, iArr4, iArr4) + DxDJysLV5r, iArr4, iArr4);
        int[] iArr5 = new int[8];
        cWbN6pumKk.SJowARcXwM(iArr3, iArr3, iArr5);
        int[] iArr6 = new int[16];
        cWbN6pumKk.OooOO0O(iArr5, iArr6);
        SJowARcXwM.R7N8DF4OVS(iArr4, 32, SJowARcXwM.OooOOo(16, 8, iArr6, iArr4) + eyd3OXAZgV22, 24);
        int i25 = iArr3[16];
        long j61 = ((long) (i25 << 1)) & 4294967295L;
        long j62 = 0;
        int i26 = 0;
        while (true) {
            int i27 = 16 + i26;
            long j63 = ((((long) iArr3[i26]) & 4294967295L) * j61) + (((long) iArr4[i27]) & 4294967295L) + j62;
            iArr4[i27] = (int) j63;
            long j64 = j63 >>> 32;
            i26++;
            if (i26 >= 16) {
                iArr4[32] = (i25 * i25) + ((int) j64);
                return;
            }
            j62 = j64;
        }
    }
}
