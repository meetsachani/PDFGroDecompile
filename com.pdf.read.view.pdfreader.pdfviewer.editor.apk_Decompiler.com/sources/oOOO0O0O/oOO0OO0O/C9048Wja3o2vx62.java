package oOOO0O0O.oOO0Oo0O;

import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oOO0OoO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.oOO0Oo0O.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C9048Wja3o2vx62 {
    private static final int M24 = 16777215;
    private static final int M25 = 33554431;
    private static final int M26 = 67108863;
    private static final int[] P32 = {-19, -1, -1, -1, -1, -1, -1, Integer.MAX_VALUE};
    private static final int[] ROOT_NEG_ONE = {34513072, 59165138, 4688974, 3500415, 6194736, 33281959, 54535759, 32551604, 163342, 5703241};

    public static void BsUTWEAMAI(int i, int i2, int[] iArr, int[] iArr2) {
        for (int i3 = 0; i3 < 10; i3++) {
            iArr2[i2 + i3] = iArr[i + i3];
        }
    }

    public static void DxDJysLV5r(int i, int[] iArr) {
        int i2 = 0 - i;
        for (int i3 = 0; i3 < 10; i3++) {
            iArr[i3] = (iArr[i3] ^ i2) - i2;
        }
    }

    public static void HISPj7KHQ7(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i = 0; i < 10; i++) {
            iArr3[i] = iArr[i] + iArr2[i];
        }
    }

    public static void OooO(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i = 0; i < 10; i++) {
            iArr3[i] = iArr[i] - iArr2[i];
        }
    }

    public static void OooO00o(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[8];
        BsUTWEAMAI(0, 0, iArr, iArr3);
        OooO0o0(iArr3);
        cWbN6pumKk(0, 0, iArr3, iArr4);
        cWbN6pumKk(5, 4, iArr3, iArr4);
        Wja3o2vx62.BsUTWEAMAI(P32, iArr4, iArr4);
        R7N8DF4OVS(0, 0, iArr4, iArr2);
        R7N8DF4OVS(4, 5, iArr4, iArr2);
        iArr2[9] = iArr2[9] & M24;
    }

    public static void OooO0O0(int[] iArr, int[] iArr2) {
        int[] iArr3 = new int[10];
        int[] iArr4 = new int[8];
        BsUTWEAMAI(0, 0, iArr, iArr3);
        OooO0o0(iArr3);
        cWbN6pumKk(0, 0, iArr3, iArr4);
        cWbN6pumKk(5, 4, iArr3, iArr4);
        Wja3o2vx62.R7N8DF4OVS(P32, iArr4, iArr4);
        R7N8DF4OVS(0, 0, iArr4, iArr2);
        R7N8DF4OVS(4, 5, iArr4, iArr2);
        iArr2[9] = iArr2[9] & M24;
    }

    public static int OooO0OO(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 10; i2++) {
            i |= iArr[i2];
        }
        return (((i >>> 1) | (i & 1)) - 1) >> 31;
    }

    public static void OooO0Oo(int[] iArr, int[] iArr2, int[] iArr3) {
        int i = iArr[0];
        int i2 = iArr2[0];
        int i3 = iArr[1];
        int i4 = iArr2[1];
        int i5 = iArr[2];
        int i6 = iArr2[2];
        int i7 = iArr[3];
        int i8 = iArr2[3];
        int i9 = iArr[4];
        int i10 = iArr2[4];
        int i11 = iArr[5];
        int i12 = iArr2[5];
        int i13 = iArr[6];
        int i14 = iArr2[6];
        int i15 = iArr[7];
        int i16 = iArr2[7];
        int i17 = i15;
        int i18 = iArr[8];
        int i19 = iArr2[8];
        int i20 = iArr[9];
        int i21 = i11;
        int i22 = i9;
        long j = (long) i;
        int i23 = iArr2[9];
        long j2 = (long) i2;
        long j3 = j * j2;
        int i24 = i2;
        int i25 = i16;
        long j4 = (long) i4;
        int i26 = i4;
        long j5 = (long) i3;
        long j6 = (j5 * j2) + (j * j4);
        int i27 = i10;
        long j7 = (long) i6;
        int i28 = i6;
        int i29 = i12;
        long j8 = (long) i5;
        long j9 = (j8 * j2) + (j5 * j4) + (j * j7);
        long j10 = ((j8 * j4) + (j5 * j7)) << 1;
        long j11 = j4;
        long j12 = (long) i8;
        long j13 = j * j12;
        long j14 = j12;
        long j15 = (long) i7;
        long j16 = j2;
        long eyd3OXAZgV = C3038OoooO.eyd3OXAZgV(j15, j16, j13, j10);
        long j17 = (j8 * j7) << 1;
        int i30 = i8;
        long j18 = j7;
        long j19 = (long) i27;
        int i31 = i7;
        int i32 = i22;
        long j20 = (long) i32;
        long eyd3OXAZgV2 = C3038OoooO.eyd3OXAZgV(j20, j16, (j15 * j11) + (j5 * j14) + (j * j19), j17);
        long j21 = (j15 * j18) + (j8 * j14) + (j5 * j19);
        long j22 = (j15 * j14) + (((j20 * j18) + (j8 * j19)) << 1);
        long j23 = (j20 * j14) + (j15 * j19);
        long j24 = (j20 * j19) << 1;
        int i33 = i21;
        long j25 = (long) i33;
        long j26 = (long) i29;
        long j27 = j25 * j26;
        int i34 = i32;
        int i35 = i14;
        long j28 = (long) i35;
        int i36 = i3;
        int i37 = i31;
        int i38 = i13;
        long j29 = (long) i38;
        long j30 = (j29 * j26) + (j25 * j28);
        long j31 = j24;
        long j32 = (long) i25;
        long j33 = j23;
        long j34 = (long) i17;
        long j35 = (j34 * j26) + (j29 * j28) + (j25 * j32);
        long j36 = ((j34 * j28) + (j29 * j32)) << 1;
        long j37 = ((j20 * j11) + j21) << 1;
        long j38 = (long) i19;
        long j39 = j28;
        long j40 = (long) i18;
        long j41 = j26;
        long eyd3OXAZgV3 = C3038OoooO.eyd3OXAZgV(j40, j41, j25 * j38, j36);
        long j42 = (j34 * j32) << 1;
        long j43 = j32;
        long j44 = (long) i23;
        int i39 = i20;
        long j45 = (long) i39;
        long eyd3OXAZgV4 = C3038OoooO.eyd3OXAZgV(j45, j41, (j40 * j39) + (j29 * j38) + (j25 * j44), j42);
        long j46 = (j45 * j39) + (j40 * j43) + (j34 * j38) + (j29 * j44);
        long j47 = j40 * j38;
        long j48 = j3 - (j46 * 76);
        long j49 = j6 - ((j47 + (((j45 * j43) + (j34 * j44)) << 1)) * 38);
        long j50 = j9 - (((j38 * j45) + (j40 * j44)) * 38);
        long j51 = eyd3OXAZgV - ((j45 * j44) * 76);
        long j52 = j22 - j30;
        int i40 = i36 + i38;
        int i41 = i26 + i35;
        int i42 = i5 + i17;
        int i43 = i37 + i18;
        long j53 = j33 - j35;
        int i44 = i34 + i39;
        int i45 = i27 + i23;
        long j54 = (long) (i + i33);
        long j55 = (long) (i24 + i29);
        long j56 = j54 * j55;
        long j57 = eyd3OXAZgV4;
        long j58 = (long) i41;
        long j59 = (long) i40;
        long j60 = (j59 * j55) + (j54 * j58);
        long j61 = j31 - eyd3OXAZgV3;
        long j62 = (long) (i28 + i25);
        int i46 = i44;
        long j63 = (long) i42;
        long j64 = (j63 * j55) + (j59 * j58) + (j54 * j62);
        long j65 = j58;
        long j66 = (long) (i30 + i19);
        long j67 = j54 * j66;
        int i47 = i46;
        long j68 = (long) i43;
        long j69 = j68;
        long j70 = j55;
        long eyd3OXAZgV5 = C3038OoooO.eyd3OXAZgV(j69, j70, j67, ((j63 * j58) + (j59 * j62)) << 1);
        long j71 = (j63 * j62) << 1;
        long j72 = j62;
        long j73 = (long) i45;
        long j74 = (long) i47;
        long eyd3OXAZgV6 = C3038OoooO.eyd3OXAZgV(j74, j70, (j68 * j65) + (j59 * j66) + (j54 * j73), j71);
        long j75 = j65 * j74;
        long j76 = (j75 + ((j68 * j72) + ((j63 * j66) + (j59 * j73)))) << 1;
        long j77 = ((j74 * j72) + (j63 * j73)) << 1;
        long j78 = (j66 * j74) + (j68 * j73);
        long j79 = (eyd3OXAZgV5 - j51) + j61;
        int i48 = ((int) j79) & M26;
        long j80 = ((eyd3OXAZgV6 - eyd3OXAZgV2) - j57) + (j79 >> 26);
        int i49 = ((int) j80) & M25;
        long j81 = j37 - j27;
        long j82 = ((((j80 >> 25) + j76) - j81) * 38) + j48;
        iArr3[0] = ((int) j82) & M26;
        long j83 = ((((j68 * j66) + j77) - j52) * 38) + j49 + (j82 >> 26);
        iArr3[1] = ((int) j83) & M26;
        long j84 = ((j78 - j53) * 38) + j50 + (j83 >> 26);
        iArr3[2] = ((int) j84) & M25;
        long j85 = ((((j74 * j73) << 1) - j61) * 38) + j51 + (j84 >> 25);
        iArr3[3] = ((int) j85) & M26;
        long eyd3OXAZgV7 = C3038OoooO.eyd3OXAZgV(j57, 38, eyd3OXAZgV2, j85 >> 26);
        iArr3[4] = ((int) eyd3OXAZgV7) & M25;
        long j86 = (j56 - j48) + j81 + (eyd3OXAZgV7 >> 25);
        iArr3[5] = ((int) j86) & M26;
        long j87 = (j60 - j49) + j52 + (j86 >> 26);
        iArr3[6] = ((int) j87) & M26;
        long j88 = (j64 - j50) + j53 + (j87 >> 26);
        iArr3[7] = M25 & ((int) j88);
        long j89 = (j88 >> 25) + ((long) i48);
        iArr3[8] = ((int) j89) & M26;
        iArr3[9] = i49 + ((int) (j89 >> 26));
    }

    public static void OooO0o(int[] iArr) {
        iArr[0] = 1;
        for (int i = 1; i < 10; i++) {
            iArr[i] = 0;
        }
    }

    public static void OooO0o0(int[] iArr) {
        int i = (iArr[9] >>> 23) & 1;
        OooO0oO(i, iArr);
        OooO0oO(-i, iArr);
    }

    public static void OooO0oO(int i, int[] iArr) {
        int i2 = iArr[9];
        int i3 = M24 & i2;
        long j = ((long) (((i2 >> 24) + i) * 19)) + ((long) iArr[0]);
        iArr[0] = ((int) j) & M26;
        long j2 = (j >> 26) + ((long) iArr[1]);
        iArr[1] = ((int) j2) & M26;
        long j3 = (j2 >> 26) + ((long) iArr[2]);
        iArr[2] = ((int) j3) & M25;
        long j4 = (j3 >> 25) + ((long) iArr[3]);
        iArr[3] = ((int) j4) & M26;
        long j5 = (j4 >> 26) + ((long) iArr[4]);
        iArr[4] = ((int) j5) & M25;
        long j6 = (j5 >> 25) + ((long) iArr[5]);
        iArr[5] = ((int) j6) & M26;
        long j7 = (j6 >> 26) + ((long) iArr[6]);
        iArr[6] = ((int) j7) & M26;
        long j8 = (j7 >> 26) + ((long) iArr[7]);
        iArr[7] = M25 & ((int) j8);
        long j9 = (j8 >> 25) + ((long) iArr[8]);
        iArr[8] = M26 & ((int) j9);
        iArr[9] = i3 + ((int) (j9 >> 26));
    }

    public static void OooO0oo(int[] iArr, int[] iArr2) {
        int i = iArr[0];
        int i2 = iArr[1];
        int i3 = iArr[2];
        int i4 = iArr[3];
        int i5 = iArr[4];
        int i6 = iArr[5];
        int i7 = iArr[6];
        int i8 = iArr[7];
        long j = (long) i;
        long j2 = j * j;
        long j3 = (long) (i2 * 2);
        long j4 = j * j3;
        long j5 = (long) (i3 * 2);
        int i9 = iArr[8];
        int i10 = i2;
        int i11 = i8;
        long j6 = (long) i10;
        long j7 = (j6 * j6) + (j * j5);
        int i12 = iArr[9];
        int i13 = i7;
        long j8 = (long) (i4 * 2);
        long j9 = (j * j8) + (j3 * j5);
        int i14 = i10;
        int i15 = i5;
        long j10 = (long) (i5 * 2);
        long j11 = j6 * j8;
        long j12 = j11 + (j * j10) + (((long) i3) * j5);
        long j13 = (j8 * j5) + (j3 * j10);
        long j14 = (long) i4;
        long j15 = (j14 * j14) + (j5 * j10);
        long j16 = ((long) i15) * j10;
        int i16 = i6;
        int i17 = i15;
        long j17 = (long) i16;
        long j18 = j17 * j17;
        int i18 = i16;
        long j19 = (long) (i13 * 2);
        long j20 = j17 * j19;
        long j21 = j16;
        long j22 = (long) (i11 * 2);
        long j23 = j14 * j10;
        long j24 = (long) i13;
        long j25 = (j24 * j24) + (j17 * j22);
        long j26 = (long) (i9 * 2);
        long j27 = (j17 * j26) + (j19 * j22);
        long j28 = j15;
        long j29 = (long) (i12 * 2);
        long j30 = j24 * j26;
        long j31 = j30 + (j17 * j29) + (((long) i11) * j22);
        long j32 = (j26 * j22) + (j19 * j29);
        int i19 = i9;
        long j33 = (long) i19;
        int i20 = i12;
        long j34 = j2 - (j32 * 38);
        long j35 = j4 - (((j33 * j33) + (j22 * j29)) * 38);
        long j36 = j7 - ((j33 * j29) * 38);
        long j37 = j9 - ((((long) i20) * j29) * 38);
        long j38 = j21 - j27;
        int i21 = i14 + i13;
        int i22 = i3 + i11;
        int i23 = i4 + i19;
        int i24 = i17 + i20;
        long j39 = j23 - j25;
        long j40 = j28 - j20;
        long j41 = j13 - j18;
        long j42 = (long) (i + i18);
        long j43 = j42 * j42;
        long j44 = j31;
        long j45 = (long) (i21 * 2);
        long j46 = j42 * j45;
        long j47 = (long) (i22 * 2);
        long j48 = (long) i21;
        long j49 = (j48 * j48) + (j42 * j47);
        long j50 = j38;
        long j51 = (long) (i23 * 2);
        long j52 = j42 * j51;
        int i25 = i23;
        long j53 = (long) (i24 * 2);
        long j54 = j42 * j53;
        long j55 = j48 * j51;
        long j56 = (j51 * j47) + (j45 * j53);
        long j57 = (long) i25;
        long j58 = j57 * j57;
        long j59 = j57 * j53;
        long j60 = ((long) i24) * j53;
        long j61 = ((j52 + (j45 * j47)) - j37) + j50;
        int i26 = ((int) j61) & M26;
        long j62 = (((j55 + (j54 + (((long) i22) * j47))) - j12) - j44) + (j61 >> 26);
        int i27 = ((int) j62) & M25;
        long j63 = ((((j62 >> 25) + j56) - j41) * 38) + j34;
        iArr2[0] = ((int) j63) & M26;
        long j64 = (((j58 + (j47 * j53)) - j40) * 38) + j35 + (j63 >> 26);
        iArr2[1] = ((int) j64) & M26;
        long j65 = ((j59 - j39) * 38) + j36 + (j64 >> 26);
        iArr2[2] = ((int) j65) & M25;
        long j66 = ((j60 - j50) * 38) + j37 + (j65 >> 25);
        iArr2[3] = ((int) j66) & M26;
        long eyd3OXAZgV = C3038OoooO.eyd3OXAZgV(j44, 38, j12, j66 >> 26);
        iArr2[4] = ((int) eyd3OXAZgV) & M25;
        long j67 = (j43 - j34) + j41 + (eyd3OXAZgV >> 25);
        iArr2[5] = ((int) j67) & M26;
        long j68 = (j46 - j35) + j40 + (j67 >> 26);
        iArr2[6] = ((int) j68) & M26;
        long j69 = (j49 - j36) + j39 + (j68 >> 26);
        iArr2[7] = M25 & ((int) j69);
        long j70 = (j69 >> 25) + ((long) i26);
        iArr2[8] = ((int) j70) & M26;
        iArr2[9] = i27 + ((int) (j70 >> 26));
    }

    public static void OyIbF7L6XB(int i, int i2, byte[] bArr) {
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >>> 8);
        bArr[i2 + 2] = (byte) (i >>> 16);
        bArr[i2 + 3] = (byte) (i >>> 24);
    }

    public static void R7N8DF4OVS(int i, int i2, int[] iArr, int[] iArr2) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        int i5 = iArr[i + 2];
        int i6 = iArr[i + 3];
        iArr2[i2] = i3 & M26;
        iArr2[i2 + 1] = ((i3 >>> 26) | (i4 << 6)) & M26;
        iArr2[i2 + 2] = ((i4 >>> 20) | (i5 << 12)) & M25;
        iArr2[i2 + 3] = M26 & ((i6 << 19) | (i5 >>> 13));
        iArr2[i2 + 4] = i6 >>> 7;
    }

    public static void SJowARcXwM(int[] iArr, int i, byte[] bArr, int i2) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        int i5 = iArr[i + 2];
        int i6 = iArr[i + 3];
        int i7 = iArr[i + 4];
        OyIbF7L6XB((i4 << 26) | i3, i2, bArr);
        OyIbF7L6XB((i4 >>> 6) | (i5 << 20), i2 + 4, bArr);
        OyIbF7L6XB((i5 >>> 12) | (i6 << 13), i2 + 8, bArr);
        OyIbF7L6XB((i7 << 7) | (i6 >>> 19), i2 + 12, bArr);
    }

    public static void Wja3o2vx62(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4) {
        for (int i = 0; i < 10; i++) {
            int i2 = iArr[i];
            int i3 = iArr2[i];
            iArr3[i] = i2 + i3;
            iArr4[i] = i2 - i3;
        }
    }

    public static void cWbN6pumKk(int i, int i2, int[] iArr, int[] iArr2) {
        int i3 = iArr[i];
        int i4 = iArr[i + 1];
        int i5 = iArr[i + 2];
        int i6 = iArr[i + 3];
        int i7 = iArr[i + 4];
        iArr2[i2] = (i4 << 26) | i3;
        iArr2[i2 + 1] = (i4 >>> 6) | (i5 << 20);
        iArr2[i2 + 2] = (i5 >>> 12) | (i6 << 13);
        iArr2[i2 + 3] = (i7 << 7) | (i6 >>> 19);
    }

    public static void eyd3OXAZgV(int i, int i2, int[] iArr, int[] iArr2) {
        for (int i3 = 0; i3 < 10; i3++) {
            int i4 = iArr2[i3];
            iArr2[i3] = i4 ^ ((iArr[i2 + i3] ^ i4) & i);
        }
    }
}
