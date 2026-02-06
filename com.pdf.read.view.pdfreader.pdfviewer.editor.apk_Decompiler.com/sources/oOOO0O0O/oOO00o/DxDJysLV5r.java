package oOOO0O0O.oOO00O;

import java.util.Arrays;
import oOOO0O0O.o00O000.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public abstract class DxDJysLV5r {
    private static final int H264_NAL_UNIT_TYPE_SEI = 6;
    private static final int H264_NAL_UNIT_TYPE_SPS = 7;
    private static final int H265_NAL_UNIT_TYPE_PREFIX_SEI = 39;
    public static final byte[] HISPj7KHQ7 = {0, 0, 0, 1};
    private static final String TAG = "NalUnitUtil";
    public static final float[] Wja3o2vx62 = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static int[] scratchEscapePositions = new int[10];
    private static final Object scratchEscapePositionsLock = new Object();

    public static void BsUTWEAMAI(BsUTWEAMAI bsUTWEAMAI) {
        int R7N8DF4OVS = bsUTWEAMAI.R7N8DF4OVS() + 1;
        bsUTWEAMAI.OooO0O0(8);
        for (int i = 0; i < R7N8DF4OVS; i++) {
            bsUTWEAMAI.R7N8DF4OVS();
            bsUTWEAMAI.R7N8DF4OVS();
            bsUTWEAMAI.OooO00o();
        }
        bsUTWEAMAI.OooO0O0(20);
    }

    /* JADX WARNING: Removed duplicated region for block: B:116:0x01fa  */
    /* JADX WARNING: Removed duplicated region for block: B:119:0x0208  */
    /* JADX WARNING: Removed duplicated region for block: B:122:0x0213  */
    /* JADX WARNING: Removed duplicated region for block: B:125:0x021c  */
    /* JADX WARNING: Removed duplicated region for block: B:131:0x022f  */
    /* JADX WARNING: Removed duplicated region for block: B:132:0x0250  */
    /* JADX WARNING: Removed duplicated region for block: B:133:0x025b  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0114  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0124  */
    /* JADX WARNING: Removed duplicated region for block: B:70:0x015b  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x0177  */
    /* JADX WARNING: Removed duplicated region for block: B:85:0x0179  */
    /* JADX WARNING: Removed duplicated region for block: B:88:0x0183  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.oOO00O.eyd3OXAZgV DxDJysLV5r(int r30, int r31, byte[] r32) {
        /*
            r0 = 1
            int r1 = r30 + 1
            oOOO0O0O.oOO00O.BsUTWEAMAI r2 = new oOOO0O0O.oOO00O.BsUTWEAMAI
            r3 = r31
            r4 = r32
            r2.<init>(r4, r1, r3)
            r1 = 8
            int r4 = r2.BsUTWEAMAI(r1)
            int r5 = r2.BsUTWEAMAI(r1)
            int r6 = r2.BsUTWEAMAI(r1)
            int r7 = r2.R7N8DF4OVS()
            r3 = 16
            r8 = 86
            r9 = 44
            r10 = 244(0xf4, float:3.42E-43)
            r11 = 122(0x7a, float:1.71E-43)
            r12 = 110(0x6e, float:1.54E-43)
            r13 = 100
            r14 = 3
            if (r4 == r13) goto L_0x0050
            if (r4 == r12) goto L_0x0050
            if (r4 == r11) goto L_0x0050
            if (r4 == r10) goto L_0x0050
            if (r4 == r9) goto L_0x0050
            r15 = 83
            if (r4 == r15) goto L_0x0050
            if (r4 == r8) goto L_0x0050
            r15 = 118(0x76, float:1.65E-43)
            if (r4 == r15) goto L_0x0050
            r15 = 128(0x80, float:1.794E-43)
            if (r4 == r15) goto L_0x0050
            r15 = 138(0x8a, float:1.93E-43)
            if (r4 != r15) goto L_0x004a
            goto L_0x0050
        L_0x004a:
            r15 = r0
            r11 = 0
            r12 = 0
            r13 = 0
            goto L_0x00b3
        L_0x0050:
            int r15 = r2.R7N8DF4OVS()
            if (r15 != r14) goto L_0x005b
            boolean r16 = r2.DxDJysLV5r()
            goto L_0x005d
        L_0x005b:
            r16 = 0
        L_0x005d:
            int r17 = r2.R7N8DF4OVS()
            int r18 = r2.R7N8DF4OVS()
            r2.OooO00o()
            boolean r19 = r2.DxDJysLV5r()
            if (r19 == 0) goto L_0x00ad
            if (r15 == r14) goto L_0x0071
            goto L_0x0075
        L_0x0071:
            r19 = 12
            r1 = r19
        L_0x0075:
            r10 = 0
        L_0x0076:
            if (r10 >= r1) goto L_0x00ad
            boolean r19 = r2.DxDJysLV5r()
            if (r19 == 0) goto L_0x00a4
            r11 = 6
            if (r10 >= r11) goto L_0x0083
            r11 = r3
            goto L_0x0085
        L_0x0083:
            r11 = 64
        L_0x0085:
            r12 = 0
            r20 = 8
            r21 = 8
        L_0x008a:
            if (r12 >= r11) goto L_0x00a4
            if (r20 == 0) goto L_0x009a
            int r20 = r2.cWbN6pumKk()
            int r13 = r20 + r21
            int r13 = r13 + 256
            int r13 = r13 % 256
            r20 = r13
        L_0x009a:
            if (r20 != 0) goto L_0x009d
            goto L_0x009f
        L_0x009d:
            r21 = r20
        L_0x009f:
            int r12 = r12 + 1
            r13 = 100
            goto L_0x008a
        L_0x00a4:
            int r10 = r10 + 1
            r11 = 122(0x7a, float:1.71E-43)
            r12 = 110(0x6e, float:1.54E-43)
            r13 = 100
            goto L_0x0076
        L_0x00ad:
            r13 = r16
            r11 = r17
            r12 = r18
        L_0x00b3:
            int r1 = r2.R7N8DF4OVS()
            int r1 = r1 + 4
            int r10 = r2.R7N8DF4OVS()
            if (r10 != 0) goto L_0x00ce
            int r16 = r2.R7N8DF4OVS()
            int r16 = r16 + 4
            r20 = r10
            r23 = r15
            r24 = r16
        L_0x00cb:
            r25 = 0
            goto L_0x00fb
        L_0x00ce:
            if (r10 != r0) goto L_0x00f4
            boolean r16 = r2.DxDJysLV5r()
            r2.cWbN6pumKk()
            r2.cWbN6pumKk()
            int r8 = r2.R7N8DF4OVS()
            r20 = r10
            long r9 = (long) r8
            r23 = r15
            r8 = 0
        L_0x00e4:
            long r14 = (long) r8
            int r14 = (r14 > r9 ? 1 : (r14 == r9 ? 0 : -1))
            if (r14 >= 0) goto L_0x00ef
            r2.R7N8DF4OVS()
            int r8 = r8 + 1
            goto L_0x00e4
        L_0x00ef:
            r25 = r16
            r24 = 0
            goto L_0x00fb
        L_0x00f4:
            r20 = r10
            r23 = r15
            r24 = 0
            goto L_0x00cb
        L_0x00fb:
            r2.R7N8DF4OVS()
            r2.OooO00o()
            int r8 = r2.R7N8DF4OVS()
            int r8 = r8 + r0
            int r9 = r2.R7N8DF4OVS()
            int r9 = r9 + r0
            boolean r14 = r2.DxDJysLV5r()
            int r10 = 2 - r14
            int r9 = r9 * r10
            if (r14 != 0) goto L_0x0117
            r2.OooO00o()
        L_0x0117:
            r2.OooO00o()
            int r8 = r8 * r3
            int r9 = r9 * r3
            boolean r15 = r2.DxDJysLV5r()
            r16 = 2
            if (r15 == 0) goto L_0x015b
            int r15 = r2.R7N8DF4OVS()
            int r26 = r2.R7N8DF4OVS()
            int r27 = r2.R7N8DF4OVS()
            int r28 = r2.R7N8DF4OVS()
            if (r23 != 0) goto L_0x013a
            r3 = r0
            r29 = r3
            goto L_0x014d
        L_0x013a:
            r0 = r23
            r3 = 3
            if (r0 != r3) goto L_0x0143
            r3 = 1
            r29 = 1
            goto L_0x0146
        L_0x0143:
            r29 = r16
            r3 = 1
        L_0x0146:
            if (r0 != r3) goto L_0x014b
            r0 = r16
            goto L_0x014c
        L_0x014b:
            r0 = r3
        L_0x014c:
            int r10 = r10 * r0
        L_0x014d:
            int r15 = r15 + r26
            int r15 = r15 * r29
            int r8 = r8 - r15
            int r27 = r27 + r28
            int r27 = r27 * r10
            int r9 = r9 - r27
        L_0x0158:
            r0 = 44
            goto L_0x015d
        L_0x015b:
            r3 = r0
            goto L_0x0158
        L_0x015d:
            if (r4 == r0) goto L_0x0173
            r0 = 86
            if (r4 == r0) goto L_0x0173
            r0 = 100
            if (r4 == r0) goto L_0x0173
            r0 = 110(0x6e, float:1.54E-43)
            if (r4 == r0) goto L_0x0173
            r0 = 122(0x7a, float:1.71E-43)
            if (r4 == r0) goto L_0x0173
            r0 = 244(0xf4, float:3.42E-43)
            if (r4 != r0) goto L_0x0179
        L_0x0173:
            r0 = r5 & 16
            if (r0 == 0) goto L_0x0179
            r15 = 0
            goto L_0x017b
        L_0x0179:
            r15 = 16
        L_0x017b:
            boolean r0 = r2.DxDJysLV5r()
            r17 = 1065353216(0x3f800000, float:1.0)
            if (r0 == 0) goto L_0x025b
            boolean r0 = r2.DxDJysLV5r()
            if (r0 == 0) goto L_0x01b6
            r0 = 8
            int r3 = r2.BsUTWEAMAI(r0)
            r0 = 255(0xff, float:3.57E-43)
            if (r3 != r0) goto L_0x01a6
            r0 = 16
            int r3 = r2.BsUTWEAMAI(r0)
            int r0 = r2.BsUTWEAMAI(r0)
            if (r3 == 0) goto L_0x01b6
            if (r0 == 0) goto L_0x01b6
            float r3 = (float) r3
            float r0 = (float) r0
            float r17 = r3 / r0
            goto L_0x01b6
        L_0x01a6:
            r0 = 17
            if (r3 >= r0) goto L_0x01af
            float[] r0 = Wja3o2vx62
            r17 = r0[r3]
            goto L_0x01b6
        L_0x01af:
            java.lang.String r0 = "Unexpected aspect_ratio_idc value: "
            java.lang.String r10 = "NalUnitUtil"
            oOOO0O0O.oOO000oo.C8900eyd3OXAZgV.OooO00o(r3, r0, r10)
        L_0x01b6:
            boolean r0 = r2.DxDJysLV5r()
            if (r0 == 0) goto L_0x01bf
            r2.OooO00o()
        L_0x01bf:
            boolean r0 = r2.DxDJysLV5r()
            if (r0 == 0) goto L_0x01f2
            r0 = 3
            r2.OooO0O0(r0)
            boolean r0 = r2.DxDJysLV5r()
            if (r0 == 0) goto L_0x01d1
            r0 = 1
            goto L_0x01d3
        L_0x01d1:
            r0 = r16
        L_0x01d3:
            boolean r3 = r2.DxDJysLV5r()
            if (r3 == 0) goto L_0x01ef
            r3 = 8
            int r10 = r2.BsUTWEAMAI(r3)
            int r16 = r2.BsUTWEAMAI(r3)
            r2.OooO0O0(r3)
            int r10 = oOOO0O0O.o00O000.OooO0OO.cWbN6pumKk(r10)
            int r3 = oOOO0O0O.o00O000.OooO0OO.SJowARcXwM(r16)
            goto L_0x01f4
        L_0x01ef:
            r3 = -1
            r10 = -1
            goto L_0x01f4
        L_0x01f2:
            r0 = -1
            goto L_0x01ef
        L_0x01f4:
            boolean r16 = r2.DxDJysLV5r()
            if (r16 == 0) goto L_0x0200
            r2.R7N8DF4OVS()
            r2.R7N8DF4OVS()
        L_0x0200:
            boolean r16 = r2.DxDJysLV5r()
            r30 = r0
            if (r16 == 0) goto L_0x020d
            r0 = 65
            r2.OooO0O0(r0)
        L_0x020d:
            boolean r0 = r2.DxDJysLV5r()
            if (r0 == 0) goto L_0x0216
            BsUTWEAMAI(r2)
        L_0x0216:
            boolean r16 = r2.DxDJysLV5r()
            if (r16 == 0) goto L_0x021f
            BsUTWEAMAI(r2)
        L_0x021f:
            if (r0 != 0) goto L_0x0223
            if (r16 == 0) goto L_0x0226
        L_0x0223:
            r2.OooO00o()
        L_0x0226:
            r2.OooO00o()
            boolean r0 = r2.DxDJysLV5r()
            if (r0 == 0) goto L_0x0250
            r2.OooO00o()
            r2.R7N8DF4OVS()
            r2.R7N8DF4OVS()
            r2.R7N8DF4OVS()
            r2.R7N8DF4OVS()
            int r0 = r2.R7N8DF4OVS()
            r2.R7N8DF4OVS()
            r22 = r0
            r21 = r3
            r19 = r10
            r10 = r17
            r0 = r30
            goto L_0x0264
        L_0x0250:
            r0 = r30
            r21 = r3
            r19 = r10
            r22 = r15
            r10 = r17
            goto L_0x0264
        L_0x025b:
            r22 = r15
            r10 = r17
            r0 = -1
            r19 = -1
            r21 = -1
        L_0x0264:
            oOOO0O0O.oOO00O.eyd3OXAZgV r2 = new oOOO0O0O.oOO00O.eyd3OXAZgV
            r3 = r2
            r16 = r20
            r15 = r1
            r17 = r24
            r18 = r25
            r20 = r0
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO00O.DxDJysLV5r.DxDJysLV5r(int, int, byte[]):oOOO0O0O.oOO00O.eyd3OXAZgV");
    }

    public static void HISPj7KHQ7(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static int R7N8DF4OVS(byte[] bArr, int i) {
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

    public static int Wja3o2vx62(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        boolean z = false;
        C8253OooO0Oo.OooOOO0(i3 >= 0);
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

    public static HISPj7KHQ7 eyd3OXAZgV(int i, int i2, byte[] bArr) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int[] iArr;
        int i8;
        int i9;
        int i10;
        int i11;
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(bArr, i + 2, i2);
        int i12 = 4;
        bsUTWEAMAI.OooO0O0(4);
        int BsUTWEAMAI = bsUTWEAMAI.BsUTWEAMAI(3);
        bsUTWEAMAI.OooO00o();
        int BsUTWEAMAI2 = bsUTWEAMAI.BsUTWEAMAI(2);
        boolean DxDJysLV5r = bsUTWEAMAI.DxDJysLV5r();
        int BsUTWEAMAI3 = bsUTWEAMAI.BsUTWEAMAI(5);
        int i13 = 0;
        for (int i14 = 0; i14 < 32; i14++) {
            if (bsUTWEAMAI.DxDJysLV5r()) {
                i13 |= 1 << i14;
            }
        }
        int[] iArr2 = new int[6];
        for (int i15 = 0; i15 < 6; i15++) {
            iArr2[i15] = bsUTWEAMAI.BsUTWEAMAI(8);
        }
        int BsUTWEAMAI4 = bsUTWEAMAI.BsUTWEAMAI(8);
        int i16 = 0;
        for (int i17 = 0; i17 < BsUTWEAMAI; i17++) {
            if (bsUTWEAMAI.DxDJysLV5r()) {
                i16 += 89;
            }
            if (bsUTWEAMAI.DxDJysLV5r()) {
                i16 += 8;
            }
        }
        bsUTWEAMAI.OooO0O0(i16);
        if (BsUTWEAMAI > 0) {
            bsUTWEAMAI.OooO0O0((8 - BsUTWEAMAI) * 2);
        }
        bsUTWEAMAI.R7N8DF4OVS();
        int R7N8DF4OVS = bsUTWEAMAI.R7N8DF4OVS();
        if (R7N8DF4OVS == 3) {
            bsUTWEAMAI.OooO00o();
        }
        int R7N8DF4OVS2 = bsUTWEAMAI.R7N8DF4OVS();
        int R7N8DF4OVS3 = bsUTWEAMAI.R7N8DF4OVS();
        if (bsUTWEAMAI.DxDJysLV5r()) {
            int R7N8DF4OVS4 = bsUTWEAMAI.R7N8DF4OVS();
            int R7N8DF4OVS5 = bsUTWEAMAI.R7N8DF4OVS();
            int R7N8DF4OVS6 = bsUTWEAMAI.R7N8DF4OVS();
            int R7N8DF4OVS7 = bsUTWEAMAI.R7N8DF4OVS();
            R7N8DF4OVS2 -= (R7N8DF4OVS4 + R7N8DF4OVS5) * ((R7N8DF4OVS == 1 || R7N8DF4OVS == 2) ? 2 : 1);
            R7N8DF4OVS3 -= (R7N8DF4OVS6 + R7N8DF4OVS7) * (R7N8DF4OVS == 1 ? 2 : 1);
        }
        int i18 = R7N8DF4OVS3;
        int i19 = R7N8DF4OVS2;
        int R7N8DF4OVS8 = bsUTWEAMAI.R7N8DF4OVS();
        int R7N8DF4OVS9 = bsUTWEAMAI.R7N8DF4OVS();
        int R7N8DF4OVS10 = bsUTWEAMAI.R7N8DF4OVS();
        int i20 = -1;
        int i21 = -1;
        for (int i22 = bsUTWEAMAI.DxDJysLV5r() ? 0 : BsUTWEAMAI; i22 <= BsUTWEAMAI; i22++) {
            bsUTWEAMAI.R7N8DF4OVS();
            i21 = Math.max(bsUTWEAMAI.R7N8DF4OVS(), i21);
            bsUTWEAMAI.R7N8DF4OVS();
        }
        bsUTWEAMAI.R7N8DF4OVS();
        bsUTWEAMAI.R7N8DF4OVS();
        bsUTWEAMAI.R7N8DF4OVS();
        bsUTWEAMAI.R7N8DF4OVS();
        bsUTWEAMAI.R7N8DF4OVS();
        bsUTWEAMAI.R7N8DF4OVS();
        if (bsUTWEAMAI.DxDJysLV5r() && bsUTWEAMAI.DxDJysLV5r()) {
            int i23 = 0;
            while (i23 < i12) {
                int i24 = 0;
                while (i24 < 6) {
                    if (!bsUTWEAMAI.DxDJysLV5r()) {
                        bsUTWEAMAI.R7N8DF4OVS();
                    } else {
                        int min = Math.min(64, 1 << ((i23 << 1) + i12));
                        if (i23 > 1) {
                            bsUTWEAMAI.cWbN6pumKk();
                        }
                        for (int i25 = 0; i25 < min; i25++) {
                            bsUTWEAMAI.cWbN6pumKk();
                        }
                    }
                    i24 += i23 == 3 ? 3 : 1;
                    i12 = 4;
                }
                i23++;
                i12 = 4;
            }
        }
        bsUTWEAMAI.OooO0O0(2);
        if (bsUTWEAMAI.DxDJysLV5r()) {
            bsUTWEAMAI.OooO0O0(8);
            bsUTWEAMAI.R7N8DF4OVS();
            bsUTWEAMAI.R7N8DF4OVS();
            bsUTWEAMAI.OooO00o();
        }
        int R7N8DF4OVS11 = bsUTWEAMAI.R7N8DF4OVS();
        int[] iArr3 = new int[0];
        int[] iArr4 = new int[0];
        int i26 = 0;
        int i27 = -1;
        int i28 = -1;
        while (i26 < R7N8DF4OVS11) {
            if (i26 == 0 || !bsUTWEAMAI.DxDJysLV5r()) {
                i10 = R7N8DF4OVS11;
                i6 = BsUTWEAMAI3;
                i7 = i13;
                iArr = iArr2;
                i8 = BsUTWEAMAI4;
                i9 = i21;
                int R7N8DF4OVS12 = bsUTWEAMAI.R7N8DF4OVS();
                int R7N8DF4OVS13 = bsUTWEAMAI.R7N8DF4OVS();
                iArr3 = new int[R7N8DF4OVS12];
                int i29 = 0;
                while (i29 < R7N8DF4OVS12) {
                    iArr3[i29] = (i29 > 0 ? iArr3[i29 - 1] : 0) - (bsUTWEAMAI.R7N8DF4OVS() + 1);
                    bsUTWEAMAI.OooO00o();
                    i29++;
                }
                iArr4 = new int[R7N8DF4OVS13];
                int i30 = 0;
                while (i30 < R7N8DF4OVS13) {
                    iArr4[i30] = bsUTWEAMAI.R7N8DF4OVS() + 1 + (i30 > 0 ? iArr4[i30 - 1] : 0);
                    bsUTWEAMAI.OooO00o();
                    i30++;
                }
                int i31 = R7N8DF4OVS13;
                i27 = R7N8DF4OVS12;
                i11 = i31;
            } else {
                i10 = R7N8DF4OVS11;
                int i32 = i27 + i28;
                int R7N8DF4OVS14 = (1 - ((bsUTWEAMAI.DxDJysLV5r() ? 1 : 0) * true)) * (bsUTWEAMAI.R7N8DF4OVS() + 1);
                i9 = i21;
                int i33 = i32 + 1;
                i8 = BsUTWEAMAI4;
                boolean[] zArr = new boolean[i33];
                iArr = iArr2;
                for (int i34 = 0; i34 <= i32; i34++) {
                    if (!bsUTWEAMAI.DxDJysLV5r()) {
                        zArr[i34] = bsUTWEAMAI.DxDJysLV5r();
                    } else {
                        zArr[i34] = true;
                    }
                }
                int[] iArr5 = new int[i33];
                int[] iArr6 = new int[i33];
                int i35 = 0;
                for (int i36 = i28 - 1; i36 >= 0; i36--) {
                    int i37 = iArr4[i36] + R7N8DF4OVS14;
                    if (i37 < 0 && zArr[i27 + i36]) {
                        iArr5[i35] = i37;
                        i35++;
                    }
                }
                if (R7N8DF4OVS14 < 0 && zArr[i32]) {
                    iArr5[i35] = R7N8DF4OVS14;
                    i35++;
                }
                i7 = i13;
                int i38 = i35;
                i6 = BsUTWEAMAI3;
                for (int i39 = 0; i39 < i27; i39++) {
                    int i40 = iArr3[i39] + R7N8DF4OVS14;
                    if (i40 < 0 && zArr[i39]) {
                        iArr5[i38] = i40;
                        i38++;
                    }
                }
                int[] copyOf = Arrays.copyOf(iArr5, i38);
                int i41 = 0;
                for (int i42 = i27 - 1; i42 >= 0; i42--) {
                    int i43 = iArr3[i42] + R7N8DF4OVS14;
                    if (i43 > 0 && zArr[i42]) {
                        iArr6[i41] = i43;
                        i41++;
                    }
                }
                if (R7N8DF4OVS14 > 0 && zArr[i32]) {
                    iArr6[i41] = R7N8DF4OVS14;
                    i41++;
                }
                i11 = i41;
                for (int i44 = 0; i44 < i28; i44++) {
                    int i45 = iArr4[i44] + R7N8DF4OVS14;
                    if (i45 > 0 && zArr[i27 + i44]) {
                        iArr6[i11] = i45;
                        i11++;
                    }
                }
                iArr4 = Arrays.copyOf(iArr6, i11);
                iArr3 = copyOf;
                i27 = i38;
            }
            i26++;
            i28 = i11;
            R7N8DF4OVS11 = i10;
            i21 = i9;
            BsUTWEAMAI4 = i8;
            iArr2 = iArr;
            i13 = i7;
            BsUTWEAMAI3 = i6;
        }
        int i46 = BsUTWEAMAI3;
        int i47 = i13;
        int[] iArr7 = iArr2;
        int i48 = BsUTWEAMAI4;
        int i49 = i21;
        if (bsUTWEAMAI.DxDJysLV5r()) {
            int R7N8DF4OVS15 = bsUTWEAMAI.R7N8DF4OVS();
            for (int i50 = 0; i50 < R7N8DF4OVS15; i50++) {
                bsUTWEAMAI.OooO0O0(R7N8DF4OVS10 + 5);
            }
        }
        int i51 = 2;
        bsUTWEAMAI.OooO0O0(2);
        float f = 1.0f;
        if (bsUTWEAMAI.DxDJysLV5r()) {
            if (bsUTWEAMAI.DxDJysLV5r()) {
                int BsUTWEAMAI5 = bsUTWEAMAI.BsUTWEAMAI(8);
                if (BsUTWEAMAI5 == 255) {
                    int BsUTWEAMAI6 = bsUTWEAMAI.BsUTWEAMAI(16);
                    int BsUTWEAMAI7 = bsUTWEAMAI.BsUTWEAMAI(16);
                    if (!(BsUTWEAMAI6 == 0 || BsUTWEAMAI7 == 0)) {
                        f = ((float) BsUTWEAMAI6) / ((float) BsUTWEAMAI7);
                    }
                } else if (BsUTWEAMAI5 < 17) {
                    f = Wja3o2vx62[BsUTWEAMAI5];
                } else {
                    C8900eyd3OXAZgV.OooO00o(BsUTWEAMAI5, "Unexpected aspect_ratio_idc value: ", TAG);
                }
            }
            if (bsUTWEAMAI.DxDJysLV5r()) {
                bsUTWEAMAI.OooO00o();
            }
            if (bsUTWEAMAI.DxDJysLV5r()) {
                bsUTWEAMAI.OooO0O0(3);
                if (bsUTWEAMAI.DxDJysLV5r()) {
                    i51 = 1;
                }
                if (bsUTWEAMAI.DxDJysLV5r()) {
                    int BsUTWEAMAI8 = bsUTWEAMAI.BsUTWEAMAI(8);
                    int BsUTWEAMAI9 = bsUTWEAMAI.BsUTWEAMAI(8);
                    bsUTWEAMAI.OooO0O0(8);
                    i20 = OooO0OO.cWbN6pumKk(BsUTWEAMAI8);
                    i5 = OooO0OO.SJowARcXwM(BsUTWEAMAI9);
                } else {
                    i5 = -1;
                }
            } else {
                i51 = -1;
                i5 = -1;
            }
            if (bsUTWEAMAI.DxDJysLV5r()) {
                bsUTWEAMAI.R7N8DF4OVS();
                bsUTWEAMAI.R7N8DF4OVS();
            }
            bsUTWEAMAI.OooO00o();
            if (bsUTWEAMAI.DxDJysLV5r()) {
                i18 *= 2;
            }
            i3 = i51;
            i4 = i18;
        } else {
            i4 = i18;
            i5 = -1;
            i3 = -1;
        }
        return new HISPj7KHQ7(BsUTWEAMAI2, DxDJysLV5r, i46, i47, R7N8DF4OVS8, R7N8DF4OVS9, iArr7, i48, i19, i4, f, i49, i20, i3, i5);
    }
}
