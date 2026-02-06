package oOOO0O0O.o0Oo0Oo;

import java.util.Arrays;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;

public abstract class OooOo {
    private static final int H264_NAL_UNIT_TYPE_SEI = 6;
    private static final int H264_NAL_UNIT_TYPE_SPS = 7;
    private static final int H265_NAL_UNIT_TYPE_PREFIX_SEI = 39;
    public static final byte[] HISPj7KHQ7 = {0, 0, 0, 1};
    private static final String TAG = "NalUnitUtil";
    public static final float[] Wja3o2vx62 = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static int[] scratchEscapePositions = new int[10];
    private static final Object scratchEscapePositionsLock = new Object();

    public static int BsUTWEAMAI(byte[] bArr, int i) {
        int i2;
        synchronized (scratchEscapePositionsLock) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    if (i3 >= i - 2) {
                        i3 = i;
                        break;
                    }
                    try {
                        if (bArr[i3] == 0 && bArr[i3 + 1] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3++;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArr = scratchEscapePositions;
                    if (iArr.length <= i4) {
                        scratchEscapePositions = Arrays.copyOf(iArr, iArr.length * 2);
                    }
                    scratchEscapePositions[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = scratchEscapePositions[i7] - i6;
                System.arraycopy(bArr, i6, bArr, i5, i8);
                int i9 = i5 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i5 = i9 + 2;
                bArr[i10] = 0;
                i6 += i8 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i5, i2 - i5);
        }
        return i2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:59:0x00ee  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0100  */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x014c  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x015f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0Oo0Oo.C4638OooOo0o DxDJysLV5r(int r22, int r23, byte[] r24) {
        /*
            r0 = 1
            int r1 = r22 + 1
            oOOO0O0O.o0Oo0Oo.OooOoo r2 = new oOOO0O0O.o0Oo0Oo.OooOoo
            r3 = r23
            r4 = r24
            r2.<init>(r4, r1, r3)
            r1 = 8
            int r4 = r2.BsUTWEAMAI(r1)
            int r5 = r2.BsUTWEAMAI(r1)
            int r6 = r2.BsUTWEAMAI(r1)
            int r7 = r2.R7N8DF4OVS()
            r3 = 100
            r8 = 3
            if (r4 == r3) goto L_0x004b
            r3 = 110(0x6e, float:1.54E-43)
            if (r4 == r3) goto L_0x004b
            r3 = 122(0x7a, float:1.71E-43)
            if (r4 == r3) goto L_0x004b
            r3 = 244(0xf4, float:3.42E-43)
            if (r4 == r3) goto L_0x004b
            r3 = 44
            if (r4 == r3) goto L_0x004b
            r3 = 83
            if (r4 == r3) goto L_0x004b
            r3 = 86
            if (r4 == r3) goto L_0x004b
            r3 = 118(0x76, float:1.65E-43)
            if (r4 == r3) goto L_0x004b
            r3 = 128(0x80, float:1.794E-43)
            if (r4 == r3) goto L_0x004b
            r3 = 138(0x8a, float:1.93E-43)
            if (r4 != r3) goto L_0x0048
            goto L_0x004b
        L_0x0048:
            r3 = r0
            r11 = 0
            goto L_0x009d
        L_0x004b:
            int r3 = r2.R7N8DF4OVS()
            if (r3 != r8) goto L_0x0056
            boolean r11 = r2.DxDJysLV5r()
            goto L_0x0057
        L_0x0056:
            r11 = 0
        L_0x0057:
            r2.R7N8DF4OVS()
            r2.R7N8DF4OVS()
            r2.OooO00o()
            boolean r12 = r2.DxDJysLV5r()
            if (r12 == 0) goto L_0x009d
            if (r3 == r8) goto L_0x006a
            r12 = r1
            goto L_0x006c
        L_0x006a:
            r12 = 12
        L_0x006c:
            r13 = 0
        L_0x006d:
            if (r13 >= r12) goto L_0x009d
            boolean r14 = r2.DxDJysLV5r()
            if (r14 == 0) goto L_0x009a
            r14 = 6
            if (r13 >= r14) goto L_0x007b
            r14 = 16
            goto L_0x007d
        L_0x007b:
            r14 = 64
        L_0x007d:
            r16 = r1
            r17 = r16
            r15 = 0
        L_0x0082:
            if (r15 >= r14) goto L_0x009a
            if (r16 == 0) goto L_0x0092
            int r16 = r2.cWbN6pumKk()
            int r10 = r16 + r17
            int r10 = r10 + 256
            int r10 = r10 % 256
            r16 = r10
        L_0x0092:
            if (r16 != 0) goto L_0x0095
            goto L_0x0097
        L_0x0095:
            r17 = r16
        L_0x0097:
            int r15 = r15 + 1
            goto L_0x0082
        L_0x009a:
            int r13 = r13 + 1
            goto L_0x006d
        L_0x009d:
            int r10 = r2.R7N8DF4OVS()
            int r13 = r10 + 4
            int r14 = r2.R7N8DF4OVS()
            if (r14 != 0) goto L_0x00b2
            int r10 = r2.R7N8DF4OVS()
            int r10 = r10 + 4
            r0 = r10
        L_0x00b0:
            r1 = 0
            goto L_0x00d4
        L_0x00b2:
            if (r14 != r0) goto L_0x00d2
            boolean r10 = r2.DxDJysLV5r()
            r2.cWbN6pumKk()
            r2.cWbN6pumKk()
            int r12 = r2.R7N8DF4OVS()
            long r8 = (long) r12
            r12 = 0
        L_0x00c4:
            long r0 = (long) r12
            int r0 = (r0 > r8 ? 1 : (r0 == r8 ? 0 : -1))
            if (r0 >= 0) goto L_0x00cf
            r2.R7N8DF4OVS()
            int r12 = r12 + 1
            goto L_0x00c4
        L_0x00cf:
            r1 = r10
            r0 = 0
            goto L_0x00d4
        L_0x00d2:
            r0 = 0
            goto L_0x00b0
        L_0x00d4:
            r2.R7N8DF4OVS()
            r2.OooO00o()
            int r8 = r2.R7N8DF4OVS()
            r9 = 1
            int r8 = r8 + r9
            int r10 = r2.R7N8DF4OVS()
            int r10 = r10 + r9
            boolean r12 = r2.DxDJysLV5r()
            int r9 = 2 - r12
            int r10 = r10 * r9
            if (r12 != 0) goto L_0x00f1
            r2.OooO00o()
        L_0x00f1:
            r2.OooO00o()
            r17 = 16
            int r8 = r8 * 16
            int r10 = r10 * 16
            boolean r17 = r2.DxDJysLV5r()
            if (r17 == 0) goto L_0x0133
            int r17 = r2.R7N8DF4OVS()
            int r18 = r2.R7N8DF4OVS()
            int r19 = r2.R7N8DF4OVS()
            int r20 = r2.R7N8DF4OVS()
            if (r3 != 0) goto L_0x0114
            r15 = 1
            goto L_0x0127
        L_0x0114:
            r21 = 2
            r15 = 3
            if (r3 != r15) goto L_0x011d
            r22 = 1
        L_0x011b:
            r15 = 1
            goto L_0x0120
        L_0x011d:
            r22 = r21
            goto L_0x011b
        L_0x0120:
            if (r3 != r15) goto L_0x0124
            r15 = r21
        L_0x0124:
            int r9 = r9 * r15
            r15 = r22
        L_0x0127:
            int r17 = r17 + r18
            int r17 = r17 * r15
            int r8 = r8 - r17
            int r19 = r19 + r20
            int r19 = r19 * r9
            int r10 = r10 - r19
        L_0x0133:
            r9 = r10
            boolean r3 = r2.DxDJysLV5r()
            r10 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto L_0x0170
            boolean r3 = r2.DxDJysLV5r()
            if (r3 == 0) goto L_0x0170
            r3 = 8
            int r3 = r2.BsUTWEAMAI(r3)
            r15 = 255(0xff, float:3.57E-43)
            if (r3 != r15) goto L_0x015f
            r15 = 16
            int r3 = r2.BsUTWEAMAI(r15)
            int r2 = r2.BsUTWEAMAI(r15)
            if (r3 == 0) goto L_0x0170
            if (r2 == 0) goto L_0x0170
            float r3 = (float) r3
            float r2 = (float) r2
            float r10 = r3 / r2
            goto L_0x0170
        L_0x015f:
            r2 = 17
            if (r3 >= r2) goto L_0x0169
            float[] r2 = Wja3o2vx62
            r2 = r2[r3]
            r10 = r2
            goto L_0x0170
        L_0x0169:
            java.lang.String r2 = "Unexpected aspect_ratio_idc value: "
            java.lang.String r15 = "NalUnitUtil"
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r3, r2, r15)
        L_0x0170:
            oOOO0O0O.o0Oo0Oo.OooOo0o r2 = new oOOO0O0O.o0Oo0Oo.OooOo0o
            r3 = r2
            r15 = r0
            r16 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0Oo.OooOo.DxDJysLV5r(int, int, byte[]):oOOO0O0O.o0Oo0Oo.OooOo0o");
    }

    public static void HISPj7KHQ7(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int Wja3o2vx62(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        boolean z = false;
        C3607eyd3OXAZgV.OooO0Oo(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            HISPj7KHQ7(zArr);
            return i - 3;
        } else if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            HISPj7KHQ7(zArr);
            return i - 2;
        } else if (i3 <= 2 || !zArr[2] || bArr[i] != 0 || bArr[i + 1] != 1) {
            int i4 = i2 - 1;
            int i5 = i + 2;
            while (i5 < i4) {
                byte b2 = bArr[i5];
                if ((b2 & 254) == 0) {
                    int i6 = i5 - 2;
                    if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b2 == 1) {
                        HISPj7KHQ7(zArr);
                        return i6;
                    }
                    i5 -= 2;
                }
                i5 += 3;
            }
            zArr[0] = i3 <= 2 ? !(i3 != 2 ? !zArr[1] || bArr[i4] != 1 : !(zArr[2] && bArr[i2 + -2] == 0 && bArr[i4] == 1)) : bArr[i2 + -3] == 0 && bArr[i2 + -2] == 0 && bArr[i4] == 1;
            zArr[1] = i3 <= 1 ? !(!zArr[2] || bArr[i4] != 0) : bArr[i2 + -2] == 0 && bArr[i4] == 0;
            if (bArr[i4] == 0) {
                z = true;
            }
            zArr[2] = z;
            return i2;
        } else {
            HISPj7KHQ7(zArr);
            return i - 1;
        }
    }

    public static C4636OooOo0 eyd3OXAZgV(int i, int i2, byte[] bArr) {
        int i3;
        int i4;
        int[] iArr;
        int i5;
        int i6;
        boolean z;
        int[] iArr2;
        C4642OooOoo oooOoo = new C4642OooOoo(bArr, i + 2, i2);
        int i7 = 4;
        oooOoo.OooO0O0(4);
        int BsUTWEAMAI = oooOoo.BsUTWEAMAI(3);
        oooOoo.OooO00o();
        int BsUTWEAMAI2 = oooOoo.BsUTWEAMAI(2);
        boolean DxDJysLV5r = oooOoo.DxDJysLV5r();
        int BsUTWEAMAI3 = oooOoo.BsUTWEAMAI(5);
        int i8 = 0;
        for (int i9 = 0; i9 < 32; i9++) {
            if (oooOoo.DxDJysLV5r()) {
                i8 |= 1 << i9;
            }
        }
        int i10 = 6;
        int[] iArr3 = new int[6];
        for (int i11 = 0; i11 < 6; i11++) {
            iArr3[i11] = oooOoo.BsUTWEAMAI(8);
        }
        int BsUTWEAMAI4 = oooOoo.BsUTWEAMAI(8);
        int i12 = 0;
        for (int i13 = 0; i13 < BsUTWEAMAI; i13++) {
            if (oooOoo.DxDJysLV5r()) {
                i12 += 89;
            }
            if (oooOoo.DxDJysLV5r()) {
                i12 += 8;
            }
        }
        oooOoo.OooO0O0(i12);
        if (BsUTWEAMAI > 0) {
            oooOoo.OooO0O0((8 - BsUTWEAMAI) * 2);
        }
        oooOoo.R7N8DF4OVS();
        int R7N8DF4OVS = oooOoo.R7N8DF4OVS();
        if (R7N8DF4OVS == 3) {
            oooOoo.OooO00o();
        }
        int R7N8DF4OVS2 = oooOoo.R7N8DF4OVS();
        int R7N8DF4OVS3 = oooOoo.R7N8DF4OVS();
        if (oooOoo.DxDJysLV5r()) {
            int R7N8DF4OVS4 = oooOoo.R7N8DF4OVS();
            int R7N8DF4OVS5 = oooOoo.R7N8DF4OVS();
            int R7N8DF4OVS6 = oooOoo.R7N8DF4OVS();
            int R7N8DF4OVS7 = oooOoo.R7N8DF4OVS();
            R7N8DF4OVS2 -= (R7N8DF4OVS4 + R7N8DF4OVS5) * ((R7N8DF4OVS == 1 || R7N8DF4OVS == 2) ? 2 : 1);
            R7N8DF4OVS3 -= (R7N8DF4OVS6 + R7N8DF4OVS7) * (R7N8DF4OVS == 1 ? 2 : 1);
        }
        int i14 = R7N8DF4OVS3;
        int i15 = R7N8DF4OVS2;
        oooOoo.R7N8DF4OVS();
        oooOoo.R7N8DF4OVS();
        int R7N8DF4OVS8 = oooOoo.R7N8DF4OVS();
        for (int i16 = oooOoo.DxDJysLV5r() ? 0 : BsUTWEAMAI; i16 <= BsUTWEAMAI; i16++) {
            oooOoo.R7N8DF4OVS();
            oooOoo.R7N8DF4OVS();
            oooOoo.R7N8DF4OVS();
        }
        oooOoo.R7N8DF4OVS();
        oooOoo.R7N8DF4OVS();
        oooOoo.R7N8DF4OVS();
        oooOoo.R7N8DF4OVS();
        oooOoo.R7N8DF4OVS();
        oooOoo.R7N8DF4OVS();
        if (oooOoo.DxDJysLV5r() && oooOoo.DxDJysLV5r()) {
            int i17 = 0;
            while (i17 < i7) {
                int i18 = 0;
                while (i18 < i10) {
                    if (!oooOoo.DxDJysLV5r()) {
                        oooOoo.R7N8DF4OVS();
                    } else {
                        int min = Math.min(64, 1 << ((i17 << 1) + 4));
                        if (i17 > 1) {
                            oooOoo.cWbN6pumKk();
                        }
                        for (int i19 = 0; i19 < min; i19++) {
                            oooOoo.cWbN6pumKk();
                        }
                    }
                    i18 += i17 == 3 ? 3 : 1;
                    i10 = 6;
                }
                i17++;
                i7 = 4;
                i10 = 6;
            }
        }
        oooOoo.OooO0O0(2);
        if (oooOoo.DxDJysLV5r()) {
            oooOoo.OooO0O0(8);
            oooOoo.R7N8DF4OVS();
            oooOoo.R7N8DF4OVS();
            oooOoo.OooO00o();
        }
        int R7N8DF4OVS9 = oooOoo.R7N8DF4OVS();
        int[] iArr4 = new int[0];
        int[] iArr5 = new int[0];
        int i20 = -1;
        int i21 = 0;
        int i22 = -1;
        while (i21 < R7N8DF4OVS9) {
            if (i21 == 0 || !oooOoo.DxDJysLV5r()) {
                i6 = R7N8DF4OVS9;
                i3 = BsUTWEAMAI3;
                i4 = i8;
                iArr = iArr3;
                i5 = BsUTWEAMAI4;
                int R7N8DF4OVS10 = oooOoo.R7N8DF4OVS();
                i22 = oooOoo.R7N8DF4OVS();
                iArr4 = new int[R7N8DF4OVS10];
                for (int i23 = 0; i23 < R7N8DF4OVS10; i23++) {
                    iArr4[i23] = oooOoo.R7N8DF4OVS() + 1;
                    oooOoo.OooO00o();
                }
                z = true;
                int[] iArr6 = new int[i22];
                for (int i24 = 0; i24 < i22; i24++) {
                    iArr6[i24] = oooOoo.R7N8DF4OVS() + 1;
                    oooOoo.OooO00o();
                }
                i20 = R7N8DF4OVS10;
                iArr2 = iArr6;
            } else {
                int i25 = i20 + i22;
                int R7N8DF4OVS11 = (1 - ((oooOoo.DxDJysLV5r() ? 1 : 0) * true)) * (oooOoo.R7N8DF4OVS() + 1);
                i6 = R7N8DF4OVS9;
                int i26 = i25 + 1;
                i5 = BsUTWEAMAI4;
                boolean[] zArr = new boolean[i26];
                iArr = iArr3;
                for (int i27 = 0; i27 <= i25; i27++) {
                    if (!oooOoo.DxDJysLV5r()) {
                        zArr[i27] = oooOoo.DxDJysLV5r();
                    } else {
                        zArr[i27] = true;
                    }
                }
                int[] iArr7 = new int[i26];
                int[] iArr8 = new int[i26];
                int i28 = 0;
                for (int i29 = i22 - 1; i29 >= 0; i29--) {
                    int i30 = iArr5[i29] + R7N8DF4OVS11;
                    if (i30 < 0 && zArr[i20 + i29]) {
                        iArr7[i28] = i30;
                        i28++;
                    }
                }
                if (R7N8DF4OVS11 < 0 && zArr[i25]) {
                    iArr7[i28] = R7N8DF4OVS11;
                    i28++;
                }
                i4 = i8;
                int i31 = i28;
                i3 = BsUTWEAMAI3;
                for (int i32 = 0; i32 < i20; i32++) {
                    int i33 = iArr4[i32] + R7N8DF4OVS11;
                    if (i33 < 0 && zArr[i32]) {
                        iArr7[i31] = i33;
                        i31++;
                    }
                }
                int[] copyOf = Arrays.copyOf(iArr7, i31);
                int i34 = 0;
                for (int i35 = i20 - 1; i35 >= 0; i35--) {
                    int i36 = iArr4[i35] + R7N8DF4OVS11;
                    if (i36 > 0 && zArr[i35]) {
                        iArr8[i34] = i36;
                        i34++;
                    }
                }
                if (R7N8DF4OVS11 > 0 && zArr[i25]) {
                    iArr8[i34] = R7N8DF4OVS11;
                    i34++;
                }
                int i37 = i34;
                for (int i38 = 0; i38 < i22; i38++) {
                    int i39 = iArr5[i38] + R7N8DF4OVS11;
                    if (i39 > 0 && zArr[i20 + i38]) {
                        iArr8[i37] = i39;
                        i37++;
                    }
                }
                iArr2 = Arrays.copyOf(iArr8, i37);
                i22 = i37;
                iArr4 = copyOf;
                i20 = i31;
                z = true;
            }
            i21++;
            boolean z2 = z;
            BsUTWEAMAI4 = i5;
            iArr3 = iArr;
            i8 = i4;
            BsUTWEAMAI3 = i3;
            iArr5 = iArr2;
            R7N8DF4OVS9 = i6;
        }
        int i40 = BsUTWEAMAI3;
        int i41 = i8;
        int[] iArr9 = iArr3;
        int i42 = BsUTWEAMAI4;
        if (oooOoo.DxDJysLV5r()) {
            for (int i43 = 0; i43 < oooOoo.R7N8DF4OVS(); i43++) {
                oooOoo.OooO0O0(R7N8DF4OVS8 + 5);
            }
        }
        oooOoo.OooO0O0(2);
        float f = 1.0f;
        if (oooOoo.DxDJysLV5r()) {
            if (oooOoo.DxDJysLV5r()) {
                int BsUTWEAMAI5 = oooOoo.BsUTWEAMAI(8);
                if (BsUTWEAMAI5 == 255) {
                    int BsUTWEAMAI6 = oooOoo.BsUTWEAMAI(16);
                    int BsUTWEAMAI7 = oooOoo.BsUTWEAMAI(16);
                    if (!(BsUTWEAMAI6 == 0 || BsUTWEAMAI7 == 0)) {
                        f = ((float) BsUTWEAMAI6) / ((float) BsUTWEAMAI7);
                    }
                } else if (BsUTWEAMAI5 < 17) {
                    f = Wja3o2vx62[BsUTWEAMAI5];
                } else {
                    C3038OoooO.OooOO0(BsUTWEAMAI5, "Unexpected aspect_ratio_idc value: ", TAG);
                }
            }
            if (oooOoo.DxDJysLV5r()) {
                oooOoo.OooO00o();
            }
            if (oooOoo.DxDJysLV5r()) {
                oooOoo.OooO0O0(4);
                if (oooOoo.DxDJysLV5r()) {
                    oooOoo.OooO0O0(24);
                }
            }
            if (oooOoo.DxDJysLV5r()) {
                oooOoo.R7N8DF4OVS();
                oooOoo.R7N8DF4OVS();
            }
            oooOoo.OooO00o();
            if (oooOoo.DxDJysLV5r()) {
                i14 *= 2;
            }
        }
        return new C4636OooOo0(BsUTWEAMAI2, DxDJysLV5r, i40, i41, iArr9, i42, i15, i14, f);
    }
}
