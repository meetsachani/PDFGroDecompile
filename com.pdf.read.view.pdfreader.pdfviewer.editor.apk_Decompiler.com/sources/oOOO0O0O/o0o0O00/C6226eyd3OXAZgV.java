package oOOO0O0O.o0o0O00;

import oOOO0O0O.o0o0O00O.C6227HISPj7KHQ7;
import oOOO0O0O.o0o0O00O.C6228Wja3o2vx62;
import oOOO0O0O.o0o0O00o.C6229HISPj7KHQ7;
import oOOO0O0O.o0o0O00o.C6231eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0o0O00.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C6226eyd3OXAZgV {
    private static final int MAX_NB_BITS = 32;
    private static final int MAX_NB_BITS_COMPACT = 4;
    private static final int[] WORD_SIZE = {4, 6, 6, 8, 8, 8, 8, 8, 8, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12};

    public static C6227HISPj7KHQ7 DxDJysLV5r(C6227HISPj7KHQ7 hISPj7KHQ7, int i) {
        C6227HISPj7KHQ7 hISPj7KHQ72 = new C6227HISPj7KHQ7();
        int R7N8DF4OVS = hISPj7KHQ7.R7N8DF4OVS();
        int i2 = (1 << i) - 2;
        int i3 = 0;
        while (i3 < R7N8DF4OVS) {
            int i4 = 0;
            for (int i5 = 0; i5 < i; i5++) {
                int i6 = i3 + i5;
                if (i6 >= R7N8DF4OVS || hISPj7KHQ7.BsUTWEAMAI(i6)) {
                    i4 |= 1 << ((i - 1) - i5);
                }
            }
            int i7 = i4 & i2;
            if (i7 == i2) {
                hISPj7KHQ72.eyd3OXAZgV(i7, i);
            } else if (i7 == 0) {
                hISPj7KHQ72.eyd3OXAZgV(i4 | 1, i);
            } else {
                hISPj7KHQ72.eyd3OXAZgV(i4, i);
                i3 += i;
            }
            i3--;
            i3 += i;
        }
        return hISPj7KHQ72;
    }

    public static void HISPj7KHQ7(C6228Wja3o2vx62 wja3o2vx62, int i, int i2) {
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = i - i3;
            int i5 = i4;
            while (true) {
                int i6 = i + i3;
                if (i5 > i6) {
                    break;
                }
                wja3o2vx62.R7N8DF4OVS(i5, i4);
                wja3o2vx62.R7N8DF4OVS(i5, i6);
                wja3o2vx62.R7N8DF4OVS(i4, i5);
                wja3o2vx62.R7N8DF4OVS(i6, i5);
                i5++;
            }
        }
        int i7 = i - i2;
        wja3o2vx62.R7N8DF4OVS(i7, i7);
        int i8 = i7 + 1;
        wja3o2vx62.R7N8DF4OVS(i8, i7);
        wja3o2vx62.R7N8DF4OVS(i7, i8);
        int i9 = i + i2;
        wja3o2vx62.R7N8DF4OVS(i9, i7);
        wja3o2vx62.R7N8DF4OVS(i9, i8);
        wja3o2vx62.R7N8DF4OVS(i9, i9 - 1);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v0, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v26, resolved type: char} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v27, resolved type: char} */
    /* JADX WARNING: type inference failed for: r0v4, types: [oOOO0O0O.o0o0O00.HISPj7KHQ7, java.lang.Object] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0o0O00.C6222HISPj7KHQ7 Wja3o2vx62(int r19, int r20, byte[] r21) {
        /*
            r0 = r20
            oOOO0O0O.o0o0O00.DxDJysLV5r r1 = new oOOO0O0O.o0o0O00.DxDJysLV5r
            r2 = r21
            r1.<init>(r2)
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r1 = r1.HISPj7KHQ7()
            int r2 = r1.R7N8DF4OVS()
            int r2 = r2 * r19
            int r2 = r2 / 100
            r3 = 11
            int r2 = r2 + r3
            int r4 = r1.R7N8DF4OVS()
            int r4 = r4 + r2
            r7 = 32
            r8 = 4
            r10 = 1
            if (r0 == 0) goto L_0x0077
            if (r0 >= 0) goto L_0x0027
            r4 = r10
            goto L_0x0028
        L_0x0027:
            r4 = 0
        L_0x0028:
            int r11 = java.lang.Math.abs(r20)
            if (r4 == 0) goto L_0x002f
            r7 = r8
        L_0x002f:
            if (r11 > r7) goto L_0x0069
            if (r4 == 0) goto L_0x0036
            r5 = 88
            goto L_0x0038
        L_0x0036:
            r5 = 112(0x70, float:1.57E-43)
        L_0x0038:
            int r0 = r11 << 4
            int r5 = r5 + r0
            int r5 = r5 * r11
            int[] r0 = WORD_SIZE
            r0 = r0[r11]
            int r6 = r5 % r0
            int r6 = r5 - r6
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r1 = DxDJysLV5r(r1, r0)
            int r7 = r1.R7N8DF4OVS()
            int r7 = r7 + r2
            java.lang.String r2 = "Data to large for user specified layer"
            if (r7 > r6) goto L_0x0063
            if (r4 == 0) goto L_0x00c8
            int r6 = r1.R7N8DF4OVS()
            int r7 = r0 << 6
            if (r6 > r7) goto L_0x005d
            goto L_0x00c8
        L_0x005d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r2)
            throw r0
        L_0x0063:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r2)
            throw r0
        L_0x0069:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Illegal value "
            java.lang.String r3 = " for layers"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r2, r0, r3)
            r1.<init>(r0)
            throw r1
        L_0x0077:
            r0 = 0
            r11 = 0
            r12 = 0
        L_0x007a:
            if (r11 > r7) goto L_0x029d
            r13 = 3
            if (r11 > r13) goto L_0x0081
            r13 = r10
            goto L_0x0082
        L_0x0081:
            r13 = 0
        L_0x0082:
            if (r13 == 0) goto L_0x0087
            int r14 = r11 + 1
            goto L_0x0088
        L_0x0087:
            r14 = r11
        L_0x0088:
            if (r13 == 0) goto L_0x008d
            r15 = 88
            goto L_0x008f
        L_0x008d:
            r15 = 112(0x70, float:1.57E-43)
        L_0x008f:
            int r16 = r14 << 4
            int r15 = r15 + r16
            int r15 = r15 * r14
            if (r4 > r15) goto L_0x00c1
            if (r0 == 0) goto L_0x00a2
            int[] r16 = WORD_SIZE
            r5 = r16[r14]
            if (r12 == r5) goto L_0x009f
            goto L_0x00a2
        L_0x009f:
            r5 = r0
            r0 = r12
            goto L_0x00aa
        L_0x00a2:
            int[] r0 = WORD_SIZE
            r0 = r0[r14]
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r5 = DxDJysLV5r(r1, r0)
        L_0x00aa:
            int r12 = r15 % r0
            int r12 = r15 - r12
            if (r13 == 0) goto L_0x00b8
            int r6 = r5.R7N8DF4OVS()
            int r7 = r0 << 6
            if (r6 > r7) goto L_0x00bf
        L_0x00b8:
            int r6 = r5.R7N8DF4OVS()
            int r6 = r6 + r2
            if (r6 <= r12) goto L_0x00c4
        L_0x00bf:
            r12 = r0
            r0 = r5
        L_0x00c1:
            r6 = r10
            goto L_0x0296
        L_0x00c4:
            r1 = r5
            r4 = r13
            r11 = r14
            r5 = r15
        L_0x00c8:
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r2 = eyd3OXAZgV(r1, r5, r0)
            int r1 = r1.R7N8DF4OVS()
            int r1 = r1 / r0
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r0 = new oOOO0O0O.o0o0O00O.HISPj7KHQ7
            r0.<init>()
            r5 = 2
            r6 = 5
            if (r4 == 0) goto L_0x00ec
            int r7 = r11 + -1
            r0.eyd3OXAZgV(r7, r5)
            int r7 = r1 + -1
            r12 = 6
            r0.eyd3OXAZgV(r7, r12)
            r7 = 28
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r0 = eyd3OXAZgV(r0, r7, r8)
            goto L_0x00fc
        L_0x00ec:
            int r7 = r11 + -1
            r0.eyd3OXAZgV(r7, r6)
            int r7 = r1 + -1
            r0.eyd3OXAZgV(r7, r3)
            r7 = 40
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r0 = eyd3OXAZgV(r0, r7, r8)
        L_0x00fc:
            if (r4 == 0) goto L_0x00ff
            goto L_0x0101
        L_0x00ff:
            r3 = 14
        L_0x0101:
            int r7 = r11 << 2
            int r3 = r3 + r7
            int[] r7 = new int[r3]
            if (r4 == 0) goto L_0x0112
            r8 = 0
        L_0x0109:
            if (r8 >= r3) goto L_0x0110
            r7[r8] = r8
            int r8 = r8 + 1
            goto L_0x0109
        L_0x0110:
            r13 = r3
            goto L_0x0137
        L_0x0112:
            int r8 = r3 + 1
            int r12 = r3 / 2
            int r13 = r12 + -1
            int r13 = r13 / 15
            int r13 = r13 * r5
            int r13 = r13 + r8
            int r8 = r13 / 2
            r14 = 0
        L_0x011f:
            if (r14 >= r12) goto L_0x0137
            int r15 = r14 / 15
            int r15 = r15 + r14
            int r16 = r12 - r14
            int r16 = r16 + -1
            int r17 = r8 - r15
            int r17 = r17 + -1
            r7[r16] = r17
            int r16 = r12 + r14
            int r15 = r15 + r8
            int r15 = r15 + r10
            r7[r16] = r15
            int r14 = r14 + 1
            goto L_0x011f
        L_0x0137:
            oOOO0O0O.o0o0O00O.Wja3o2vx62 r8 = new oOOO0O0O.o0o0O00O.Wja3o2vx62
            r8.<init>(r13, r13)
            r12 = 0
            r14 = 0
        L_0x013e:
            if (r12 >= r11) goto L_0x01d1
            int r15 = r11 - r12
            int r15 = r15 << r5
            if (r4 == 0) goto L_0x0148
            r16 = 9
            goto L_0x014a
        L_0x0148:
            r16 = 12
        L_0x014a:
            int r15 = r15 + r16
            r9 = 0
        L_0x014d:
            if (r9 >= r15) goto L_0x01c7
            int r16 = r9 << 1
            r10 = 0
        L_0x0152:
            if (r10 >= r5) goto L_0x01c1
            int r18 = r14 + r16
            int r5 = r18 + r10
            boolean r5 = r2.BsUTWEAMAI(r5)
            if (r5 == 0) goto L_0x016a
            int r5 = r12 << 1
            int r18 = r5 + r10
            r6 = r7[r18]
            int r5 = r5 + r9
            r5 = r7[r5]
            r8.R7N8DF4OVS(r6, r5)
        L_0x016a:
            int r5 = r15 << 1
            int r5 = r5 + r14
            int r5 = r5 + r16
            int r5 = r5 + r10
            boolean r5 = r2.BsUTWEAMAI(r5)
            if (r5 == 0) goto L_0x0187
            int r5 = r12 << 1
            int r6 = r5 + r9
            r6 = r7[r6]
            int r18 = r3 + -1
            int r18 = r18 - r5
            int r18 = r18 - r10
            r5 = r7[r18]
            r8.R7N8DF4OVS(r6, r5)
        L_0x0187:
            int r5 = r15 << 2
            int r5 = r5 + r14
            int r5 = r5 + r16
            int r5 = r5 + r10
            boolean r5 = r2.BsUTWEAMAI(r5)
            if (r5 == 0) goto L_0x01a2
            int r5 = r3 + -1
            int r6 = r12 << 1
            int r5 = r5 - r6
            int r6 = r5 - r10
            r6 = r7[r6]
            int r5 = r5 - r9
            r5 = r7[r5]
            r8.R7N8DF4OVS(r6, r5)
        L_0x01a2:
            int r5 = r15 * 6
            int r5 = r5 + r14
            int r5 = r5 + r16
            int r5 = r5 + r10
            boolean r5 = r2.BsUTWEAMAI(r5)
            if (r5 == 0) goto L_0x01bc
            int r5 = r3 + -1
            int r6 = r12 << 1
            int r5 = r5 - r6
            int r5 = r5 - r9
            r5 = r7[r5]
            int r6 = r6 + r10
            r6 = r7[r6]
            r8.R7N8DF4OVS(r5, r6)
        L_0x01bc:
            int r10 = r10 + 1
            r5 = 2
            r6 = 5
            goto L_0x0152
        L_0x01c1:
            int r9 = r9 + 1
            r5 = 2
            r6 = 5
            r10 = 1
            goto L_0x014d
        L_0x01c7:
            int r5 = r15 << 3
            int r14 = r14 + r5
            int r12 = r12 + 1
            r5 = 2
            r6 = 5
            r10 = 1
            goto L_0x013e
        L_0x01d1:
            int r2 = r13 / 2
            r5 = 7
            if (r4 == 0) goto L_0x0211
            r6 = 0
        L_0x01d7:
            if (r6 >= r5) goto L_0x0251
            int r7 = r2 + -3
            int r7 = r7 + r6
            boolean r9 = r0.BsUTWEAMAI(r6)
            if (r9 == 0) goto L_0x01e7
            int r9 = r2 + -5
            r8.R7N8DF4OVS(r7, r9)
        L_0x01e7:
            int r9 = r6 + 7
            boolean r9 = r0.BsUTWEAMAI(r9)
            if (r9 == 0) goto L_0x01f4
            int r9 = r2 + 5
            r8.R7N8DF4OVS(r9, r7)
        L_0x01f4:
            int r9 = 20 - r6
            boolean r9 = r0.BsUTWEAMAI(r9)
            if (r9 == 0) goto L_0x0201
            int r9 = r2 + 5
            r8.R7N8DF4OVS(r7, r9)
        L_0x0201:
            int r9 = 27 - r6
            boolean r9 = r0.BsUTWEAMAI(r9)
            if (r9 == 0) goto L_0x020e
            int r9 = r2 + -5
            r8.R7N8DF4OVS(r9, r7)
        L_0x020e:
            int r6 = r6 + 1
            goto L_0x01d7
        L_0x0211:
            r6 = 0
        L_0x0212:
            r7 = 10
            if (r6 >= r7) goto L_0x0251
            int r7 = r2 + -5
            int r7 = r7 + r6
            int r9 = r6 / 5
            int r9 = r9 + r7
            boolean r7 = r0.BsUTWEAMAI(r6)
            if (r7 == 0) goto L_0x0227
            int r7 = r2 + -7
            r8.R7N8DF4OVS(r9, r7)
        L_0x0227:
            int r7 = r6 + 10
            boolean r7 = r0.BsUTWEAMAI(r7)
            if (r7 == 0) goto L_0x0234
            int r7 = r2 + 7
            r8.R7N8DF4OVS(r7, r9)
        L_0x0234:
            int r7 = 29 - r6
            boolean r7 = r0.BsUTWEAMAI(r7)
            if (r7 == 0) goto L_0x0241
            int r7 = r2 + 7
            r8.R7N8DF4OVS(r9, r7)
        L_0x0241:
            int r7 = 39 - r6
            boolean r7 = r0.BsUTWEAMAI(r7)
            if (r7 == 0) goto L_0x024e
            int r7 = r2 + -7
            r8.R7N8DF4OVS(r7, r9)
        L_0x024e:
            int r6 = r6 + 1
            goto L_0x0212
        L_0x0251:
            if (r4 == 0) goto L_0x0258
            r0 = 5
            HISPj7KHQ7(r8, r2, r0)
            goto L_0x0281
        L_0x0258:
            HISPj7KHQ7(r8, r2, r5)
            r0 = 2
            r9 = 0
            r17 = 0
        L_0x025f:
            int r5 = r3 / 2
            r6 = 1
            int r5 = r5 - r6
            if (r9 >= r5) goto L_0x0281
            r5 = r2 & 1
        L_0x0267:
            if (r5 >= r13) goto L_0x027c
            int r7 = r2 - r17
            r8.R7N8DF4OVS(r7, r5)
            int r10 = r2 + r17
            r8.R7N8DF4OVS(r10, r5)
            r8.R7N8DF4OVS(r5, r7)
            r8.R7N8DF4OVS(r5, r10)
            int r5 = r5 + 2
            goto L_0x0267
        L_0x027c:
            int r9 = r9 + 15
            int r17 = r17 + 16
            goto L_0x025f
        L_0x0281:
            oOOO0O0O.o0o0O00.HISPj7KHQ7 r0 = new oOOO0O0O.o0o0O00.HISPj7KHQ7
            r0.<init>()
            r0.eyd3OXAZgV(r4)
            r0.R7N8DF4OVS(r13)
            r0.DxDJysLV5r(r11)
            r0.Wja3o2vx62(r1)
            r0.BsUTWEAMAI(r8)
            return r0
        L_0x0296:
            int r11 = r11 + 1
            r10 = r6
            r7 = 32
            goto L_0x007a
        L_0x029d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Data too large for an Aztec code"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0o0O00.C6226eyd3OXAZgV.Wja3o2vx62(int, int, byte[]):oOOO0O0O.o0o0O00.HISPj7KHQ7");
    }

    public static C6227HISPj7KHQ7 eyd3OXAZgV(C6227HISPj7KHQ7 hISPj7KHQ7, int i, int i2) {
        C6229HISPj7KHQ7 hISPj7KHQ72;
        int R7N8DF4OVS = hISPj7KHQ7.R7N8DF4OVS() / i2;
        if (i2 == 4) {
            hISPj7KHQ72 = C6229HISPj7KHQ7.DxDJysLV5r;
        } else if (i2 == 6) {
            hISPj7KHQ72 = C6229HISPj7KHQ7.eyd3OXAZgV;
        } else if (i2 == 8) {
            hISPj7KHQ72 = C6229HISPj7KHQ7.R7N8DF4OVS;
        } else if (i2 == 10) {
            hISPj7KHQ72 = C6229HISPj7KHQ7.Wja3o2vx62;
        } else if (i2 == 12) {
            hISPj7KHQ72 = C6229HISPj7KHQ7.HISPj7KHQ7;
        } else {
            throw new IllegalArgumentException("Unsupported word size ".concat(String.valueOf(i2)));
        }
        C6231eyd3OXAZgV eyd3oxazgv = new C6231eyd3OXAZgV(hISPj7KHQ72);
        int i3 = i / i2;
        int[] iArr = new int[i3];
        int R7N8DF4OVS2 = hISPj7KHQ7.R7N8DF4OVS() / i2;
        for (int i4 = 0; i4 < R7N8DF4OVS2; i4++) {
            int i5 = 0;
            for (int i6 = 0; i6 < i2; i6++) {
                i5 |= hISPj7KHQ7.BsUTWEAMAI((i4 * i2) + i6) ? 1 << ((i2 - i6) - 1) : 0;
            }
            iArr[i4] = i5;
        }
        eyd3oxazgv.HISPj7KHQ7(i3 - R7N8DF4OVS, iArr);
        C6227HISPj7KHQ7 hISPj7KHQ73 = new C6227HISPj7KHQ7();
        hISPj7KHQ73.eyd3OXAZgV(0, i % i2);
        for (int i7 = 0; i7 < i3; i7++) {
            hISPj7KHQ73.eyd3OXAZgV(iArr[i7], i2);
        }
        return hISPj7KHQ73;
    }
}
