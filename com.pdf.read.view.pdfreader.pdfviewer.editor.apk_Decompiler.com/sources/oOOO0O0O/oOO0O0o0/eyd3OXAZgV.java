package oOOO0O0O.oOO0o0o0;

public final class eyd3OXAZgV {
    private int COND_BYTES;
    private int GFBITS;
    private int GFMASK;
    private int IRR_BYTES;
    private int PK_NCOLS;
    private int PK_NROWS;
    private int PK_ROW_BYTES;
    private int SYND_BYTES;
    private int SYS_N;
    private int SYS_T;
    private Wja3o2vx62 benes;
    private boolean countErrorIndices;
    private final int defaultKeySize;
    private OyIbF7L6XB gf;
    private int[] poly;
    private boolean usePadding;
    private boolean usePivots;

    /* JADX WARNING: type inference failed for: r2v2, types: [oOOO0O0O.oOO0o0o0.Wja3o2vx62] */
    /* JADX WARNING: type inference failed for: r2v5 */
    /* JADX WARNING: type inference failed for: r2v6 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public eyd3OXAZgV(int r2, boolean r3, int r4, int r5, int[] r6, int r7) {
        /*
            r1 = this;
            r1.<init>()
            r1.usePivots = r3
            r1.SYS_N = r4
            r1.SYS_T = r5
            r1.GFBITS = r2
            r1.poly = r6
            r1.defaultKeySize = r7
            int r3 = r5 * 2
            r1.IRR_BYTES = r3
            int r3 = r2 + -4
            r6 = 1
            int r3 = r6 << r3
            int r7 = r2 * 2
            int r7 = r7 - r6
            int r7 = r7 * r3
            r1.COND_BYTES = r7
            int r3 = r5 * r2
            r1.PK_NROWS = r3
            int r7 = r4 - r3
            r1.PK_NCOLS = r7
            int r7 = r7 + 7
            int r7 = r7 / 8
            r1.PK_ROW_BYTES = r7
            int r3 = r3 + 7
            int r3 = r3 / 8
            r1.SYND_BYTES = r3
            int r3 = r6 << r2
            int r7 = r3 + -1
            r1.GFMASK = r7
            r7 = 12
            if (r2 != r7) goto L_0x004c
            oOOO0O0O.oOO0o0o0.SJowARcXwM r7 = new oOOO0O0O.oOO0o0o0.SJowARcXwM
            r0 = 0
            r7.<init>(r2, r0)
            r1.gf = r7
            oOOO0O0O.oOO0o0o0.HISPj7KHQ7 r2 = new oOOO0O0O.oOO0o0o0.HISPj7KHQ7
            r2.<init>()
        L_0x0049:
            r1.benes = r2
            goto L_0x005a
        L_0x004c:
            oOOO0O0O.oOO0o0o0.SJowARcXwM r7 = new oOOO0O0O.oOO0o0o0.SJowARcXwM
            r0 = 1
            r7.<init>(r2, r0)
            r1.gf = r7
            oOOO0O0O.oOO0o0o0.HISPj7KHQ7 r2 = new oOOO0O0O.oOO0o0o0.HISPj7KHQ7
            r2.<init>()
            goto L_0x0049
        L_0x005a:
            int r5 = r5 % 8
            r2 = 0
            if (r5 == 0) goto L_0x0061
            r5 = r6
            goto L_0x0062
        L_0x0061:
            r5 = r2
        L_0x0062:
            r1.usePadding = r5
            if (r3 <= r4) goto L_0x0067
            goto L_0x0068
        L_0x0067:
            r6 = r2
        L_0x0068:
            r1.countErrorIndices = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0o0o0.eyd3OXAZgV.<init>(int, boolean, int, int, int[], int):void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v0, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v1, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v2, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v41, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r32v4, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v54, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v56, resolved type: boolean} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(byte[] r36) {
        /*
            r35 = this;
            r0 = r35
            r1 = r36
            int r2 = r35.Wja3o2vx62()
            byte[] r2 = new byte[r2]
            int r3 = r0.GFBITS
            r4 = 1
            int r3 = r4 << r3
            short[] r5 = new short[r3]
            int[] r6 = new int[r3]
            int r7 = r0.SYS_N
            r8 = 8
            int r7 = r7 / r8
            int r3 = r3 * 4
            int r7 = r7 + r3
            byte[] r9 = new byte[r7]
            int r10 = r7 + -32
            int r11 = r0.IRR_BYTES
            int r10 = r10 - r11
            int r10 = r10 - r3
            oOOO0O0O.oOO00o0.OooO0O0 r3 = new oOOO0O0O.oOO00o0.OooO0O0
            r11 = 256(0x100, float:3.59E-43)
            r3.<init>(r11)
            r11 = 64
            r3.Wja3o2vx62(r11)
            r12 = 0
            r13 = 32
            r3.cWbN6pumKk(r12, r13, r1)
            r3.OooO0OO(r12, r7, r9)
            r3 = r12
        L_0x0039:
            int r7 = r0.GFBITS
            int r7 = r4 << r7
            if (r3 >= r7) goto L_0x004b
            int r7 = r3 * 4
            int r7 = r7 + r10
            int r7 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0(r7, r9)
            r6[r3] = r7
            int r3 = r3 + 1
            goto L_0x0039
        L_0x004b:
            int r3 = r0.SYS_T
            int r7 = r3 + 1
            short[] r7 = new short[r7]
            r7[r3] = r4
            r3 = r12
        L_0x0054:
            int r9 = r0.SYS_T
            if (r3 >= r9) goto L_0x0072
            int r9 = r3 * 2
            int r10 = r9 + 40
            int r14 = r0.GFMASK
            byte r10 = r1[r10]
            r10 = r10 & 255(0xff, float:3.57E-43)
            int r9 = r9 + 41
            byte r9 = r1[r9]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r9 = r9 << r8
            r9 = r9 | r10
            short r9 = (short) r9
            r9 = r9 & r14
            short r9 = (short) r9
            r7[r3] = r9
            int r3 = r3 + 1
            goto L_0x0054
        L_0x0072:
            int r1 = r0.GFBITS
            int r1 = r4 << r1
            long[] r3 = new long[r1]
            r9 = r12
        L_0x0079:
            int r10 = r0.GFBITS
            int r10 = r4 << r10
            r14 = 31
            if (r9 >= r10) goto L_0x009e
            r10 = r6[r9]
            long r11 = (long) r10
            r3[r9] = r11
            long r10 = r11 << r14
            r3[r9] = r10
            long r13 = (long) r9
            long r10 = r10 | r13
            r3[r9] = r10
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            long r10 = r10 & r13
            r3[r9] = r10
            int r9 = r9 + 1
            r11 = 64
            r12 = 0
            r13 = 32
            goto L_0x0079
        L_0x009e:
            r6 = 2
            r9 = 63
            if (r1 >= r6) goto L_0x00a7
        L_0x00a3:
            r23 = r7
            goto L_0x011f
        L_0x00a7:
            r10 = r4
        L_0x00a8:
            int r11 = r1 - r10
            if (r10 >= r11) goto L_0x00ae
            int r10 = r10 + r10
            goto L_0x00a8
        L_0x00ae:
            r11 = r10
        L_0x00af:
            if (r11 <= 0) goto L_0x00a3
            r13 = 0
        L_0x00b2:
            int r12 = r1 - r11
            if (r13 >= r12) goto L_0x00de
            r12 = r13 & r11
            if (r12 != 0) goto L_0x00d6
            int r12 = r13 + r11
            r17 = r3[r12]
            r19 = r3[r13]
            long r21 = r17 - r19
            r23 = r7
            long r6 = r21 >>> r9
            long r6 = -r6
            long r17 = r19 ^ r17
            long r6 = r6 & r17
            long r17 = r19 ^ r6
            r3[r13] = r17
            r17 = r3[r12]
            long r6 = r17 ^ r6
            r3[r12] = r6
            goto L_0x00d8
        L_0x00d6:
            r23 = r7
        L_0x00d8:
            int r13 = r13 + 1
            r7 = r23
            r6 = 2
            goto L_0x00b2
        L_0x00de:
            r23 = r7
            r7 = r10
            r6 = 0
        L_0x00e2:
            if (r7 <= r11) goto L_0x0117
        L_0x00e4:
            int r12 = r1 - r7
            if (r6 >= r12) goto L_0x0112
            r12 = r6 & r11
            if (r12 != 0) goto L_0x010d
            int r12 = r6 + r11
            r17 = r3[r12]
            r13 = r7
        L_0x00f1:
            if (r13 <= r11) goto L_0x010b
            int r19 = r6 + r13
            r20 = r3[r19]
            long r25 = r20 - r17
            long r14 = r25 >>> r9
            long r14 = -r14
            long r25 = r17 ^ r20
            long r14 = r14 & r25
            long r17 = r17 ^ r14
            long r14 = r20 ^ r14
            r3[r19] = r14
            int r13 = r13 >>> 1
            r14 = 31
            goto L_0x00f1
        L_0x010b:
            r3[r12] = r17
        L_0x010d:
            int r6 = r6 + 1
            r14 = 31
            goto L_0x00e4
        L_0x0112:
            int r7 = r7 >>> 1
            r14 = 31
            goto L_0x00e2
        L_0x0117:
            int r11 = r11 >>> 1
            r7 = r23
            r6 = 2
            r14 = 31
            goto L_0x00af
        L_0x011f:
            r1 = r4
        L_0x0120:
            int r6 = r0.GFBITS
            int r6 = r4 << r6
            if (r1 >= r6) goto L_0x0139
            int r6 = r1 + -1
            r6 = r3[r6]
            r10 = 31
            long r6 = r6 >> r10
            r11 = r3[r1]
            long r11 = r11 >> r10
            int r6 = (r6 > r11 ? 1 : (r6 == r11 ? 0 : -1))
            if (r6 != 0) goto L_0x0136
            goto L_0x0582
        L_0x0136:
            int r1 = r1 + 1
            goto L_0x0120
        L_0x0139:
            int r1 = r0.SYS_N
            short[] r1 = new short[r1]
            r6 = 0
        L_0x013e:
            int r7 = r0.GFBITS
            int r7 = r4 << r7
            if (r6 >= r7) goto L_0x0151
            r10 = r3[r6]
            int r7 = r0.GFMASK
            long r12 = (long) r7
            long r10 = r10 & r12
            int r7 = (int) r10
            short r7 = (short) r7
            r5[r6] = r7
            int r6 = r6 + 1
            goto L_0x013e
        L_0x0151:
            r3 = 0
        L_0x0152:
            int r6 = r0.SYS_N
            if (r3 >= r6) goto L_0x0195
            short r6 = r5[r3]
            int r7 = r0.GFBITS
            r10 = r6 & 255(0xff, float:3.57E-43)
            int r10 = r10 << r8
            r11 = 65280(0xff00, float:9.1477E-41)
            r6 = r6 & r11
            int r6 = r6 >> r8
            r6 = r6 | r10
            short r6 = (short) r6
            r10 = r6 & 3855(0xf0f, float:5.402E-42)
            int r10 = r10 << 4
            r11 = 61680(0xf0f0, float:8.6432E-41)
            r6 = r6 & r11
            int r6 = r6 >> 4
            r6 = r6 | r10
            short r6 = (short) r6
            r10 = r6 & 13107(0x3333, float:1.8367E-41)
            r11 = 2
            int r10 = r10 << r11
            r12 = 52428(0xcccc, float:7.3467E-41)
            r6 = r6 & r12
            int r6 = r6 >> r11
            r6 = r6 | r10
            short r6 = (short) r6
            r10 = r6 & 21845(0x5555, float:3.0611E-41)
            int r10 = r10 << r4
            r11 = 43690(0xaaaa, float:6.1223E-41)
            r6 = r6 & r11
            int r6 = r6 >> r4
            r6 = r6 | r10
            short r6 = (short) r6
            r10 = 12
            if (r7 != r10) goto L_0x018d
            int r6 = r6 >> 4
        L_0x018b:
            short r6 = (short) r6
            goto L_0x0190
        L_0x018d:
            int r6 = r6 >> 3
            goto L_0x018b
        L_0x0190:
            r1[r3] = r6
            int r3 = r3 + 1
            goto L_0x0152
        L_0x0195:
            short[] r3 = new short[r6]
            r6 = 0
        L_0x0198:
            int r7 = r0.SYS_N
            if (r6 >= r7) goto L_0x01bc
            short r7 = r1[r6]
            int r10 = r0.SYS_T
            short r11 = r23[r10]
            int r10 = r10 - r4
        L_0x01a3:
            if (r10 < 0) goto L_0x01b7
            oOOO0O0O.oOO0o0o0.OyIbF7L6XB r12 = r0.gf
            short r11 = r12.Wja3o2vx62(r11, r7)
            oOOO0O0O.oOO0o0o0.OyIbF7L6XB r12 = r0.gf
            short r13 = r23[r10]
            r12.getClass()
            r11 = r11 ^ r13
            short r11 = (short) r11
            int r10 = r10 + -1
            goto L_0x01a3
        L_0x01b7:
            r3[r6] = r11
            int r6 = r6 + 1
            goto L_0x0198
        L_0x01bc:
            r6 = 0
        L_0x01bd:
            int r7 = r0.SYS_N
            if (r6 >= r7) goto L_0x01ce
            oOOO0O0O.oOO0o0o0.OyIbF7L6XB r7 = r0.gf
            short r10 = r3[r6]
            short r7 = r7.HISPj7KHQ7(r10)
            r3[r6] = r7
            int r6 = r6 + 1
            goto L_0x01bd
        L_0x01ce:
            int r6 = r0.PK_NROWS
            int r7 = r7 / r8
            r10 = 2
            int[] r10 = new int[r10]
            r10[r4] = r7
            r7 = 0
            r10[r7] = r6
            java.lang.Class r6 = java.lang.Byte.TYPE
            java.lang.Object r6 = java.lang.reflect.Array.newInstance(r6, r10)
            byte[][] r6 = (byte[][]) r6
            r7 = 0
        L_0x01e2:
            int r10 = r0.PK_NROWS
            if (r7 >= r10) goto L_0x01f7
            r10 = 0
        L_0x01e7:
            int r11 = r0.SYS_N
            int r11 = r11 / r8
            if (r10 >= r11) goto L_0x01f4
            r11 = r6[r7]
            r12 = 0
            r11[r10] = r12
            int r10 = r10 + 1
            goto L_0x01e7
        L_0x01f4:
            int r7 = r7 + 1
            goto L_0x01e2
        L_0x01f7:
            r7 = 0
        L_0x01f8:
            int r10 = r0.SYS_T
            if (r7 >= r10) goto L_0x0276
            r10 = 0
        L_0x01fd:
            int r11 = r0.SYS_N
            if (r10 >= r11) goto L_0x025f
            r11 = 0
        L_0x0202:
            int r12 = r0.GFBITS
            if (r11 >= r12) goto L_0x025c
            int r13 = r10 + 7
            short r13 = r3[r13]
            int r13 = r13 >>> r11
            r13 = r13 & r4
            byte r13 = (byte) r13
            int r13 = r13 << r4
            byte r13 = (byte) r13
            int r14 = r10 + 6
            short r14 = r3[r14]
            int r14 = r14 >>> r11
            r14 = r14 & r4
            r13 = r13 | r14
            byte r13 = (byte) r13
            int r13 = r13 << r4
            byte r13 = (byte) r13
            int r14 = r10 + 5
            short r14 = r3[r14]
            int r14 = r14 >>> r11
            r14 = r14 & r4
            r13 = r13 | r14
            byte r13 = (byte) r13
            int r13 = r13 << r4
            byte r13 = (byte) r13
            int r14 = r10 + 4
            short r14 = r3[r14]
            int r14 = r14 >>> r11
            r14 = r14 & r4
            r13 = r13 | r14
            byte r13 = (byte) r13
            int r13 = r13 << r4
            byte r13 = (byte) r13
            int r14 = r10 + 3
            short r14 = r3[r14]
            int r14 = r14 >>> r11
            r14 = r14 & r4
            r13 = r13 | r14
            byte r13 = (byte) r13
            int r13 = r13 << r4
            byte r13 = (byte) r13
            int r14 = r10 + 2
            short r14 = r3[r14]
            int r14 = r14 >>> r11
            r14 = r14 & r4
            r13 = r13 | r14
            byte r13 = (byte) r13
            int r13 = r13 << r4
            byte r13 = (byte) r13
            int r14 = r10 + 1
            short r14 = r3[r14]
            int r14 = r14 >>> r11
            r14 = r14 & r4
            r13 = r13 | r14
            byte r13 = (byte) r13
            int r13 = r13 << r4
            byte r13 = (byte) r13
            short r14 = r3[r10]
            int r14 = r14 >>> r11
            r14 = r14 & r4
            r13 = r13 | r14
            byte r13 = (byte) r13
            int r12 = r12 * r7
            int r12 = r12 + r11
            r12 = r6[r12]
            int r14 = r10 / 8
            r12[r14] = r13
            int r11 = r11 + 1
            goto L_0x0202
        L_0x025c:
            int r10 = r10 + 8
            goto L_0x01fd
        L_0x025f:
            r10 = 0
        L_0x0260:
            int r11 = r0.SYS_N
            if (r10 >= r11) goto L_0x0273
            oOOO0O0O.oOO0o0o0.OyIbF7L6XB r11 = r0.gf
            short r12 = r3[r10]
            short r13 = r1[r10]
            short r11 = r11.Wja3o2vx62(r12, r13)
            r3[r10] = r11
            int r10 = r10 + 1
            goto L_0x0260
        L_0x0273:
            int r7 = r7 + 1
            goto L_0x01f8
        L_0x0276:
            r7 = 0
        L_0x0277:
            int r1 = r0.PK_NROWS
            int r3 = r1 + 7
            int r3 = r3 / r8
            if (r7 >= r3) goto L_0x0517
            r1 = 0
        L_0x027f:
            if (r1 >= r8) goto L_0x0288
            int r3 = r7 * 8
            int r3 = r3 + r1
            int r11 = r0.PK_NROWS
            if (r3 < r11) goto L_0x028e
        L_0x0288:
            r31 = r2
            r8 = 32
            goto L_0x050c
        L_0x028e:
            boolean r12 = r0.usePivots
            if (r12 == 0) goto L_0x0489
            int r11 = r11 + -32
            if (r3 != r11) goto L_0x0489
            r12 = 64
            long[] r13 = new long[r12]
            r12 = 32
            long[] r14 = new long[r12]
            r15 = 9
            byte[] r10 = new byte[r15]
            int r9 = r11 / 8
            int r18 = r11 % 8
            boolean r4 = r0.usePadding
            if (r4 == 0) goto L_0x02e6
            r4 = 0
        L_0x02ab:
            if (r4 >= r12) goto L_0x02f9
            r12 = 0
        L_0x02ae:
            if (r12 >= r15) goto L_0x02bd
            int r21 = r11 + r4
            r21 = r6[r21]
            int r23 = r9 + r12
            byte r21 = r21[r23]
            r10[r12] = r21
            int r12 = r12 + 1
            goto L_0x02ae
        L_0x02bd:
            r12 = 0
        L_0x02be:
            if (r12 >= r8) goto L_0x02d8
            byte r8 = r10[r12]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 >> r18
            int r23 = r12 + 1
            byte r24 = r10[r23]
            int r25 = 8 - r18
            int r24 = r24 << r25
            r8 = r8 | r24
            byte r8 = (byte) r8
            r10[r12] = r8
            r12 = r23
            r8 = 8
            goto L_0x02be
        L_0x02d8:
            r8 = 0
            long r23 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0OO(r8, r10)
            r13[r4] = r23
            int r4 = r4 + 1
            r8 = 8
            r12 = 32
            goto L_0x02ab
        L_0x02e6:
            r8 = r12
            r4 = 0
        L_0x02e8:
            if (r4 >= r8) goto L_0x02f9
            int r8 = r11 + r4
            r8 = r6[r8]
            long r23 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0OO(r9, r8)
            r13[r4] = r23
            int r4 = r4 + 1
            r8 = 32
            goto L_0x02e8
        L_0x02f9:
            r4 = 0
        L_0x02fa:
            r23 = 1
            r8 = 32
            if (r4 >= r8) goto L_0x0382
            r25 = r13[r4]
            int r20 = r4 + 1
            r12 = r20
        L_0x0306:
            if (r12 >= r8) goto L_0x0313
            r8 = r12
            r27 = r13[r8]
            long r25 = r25 | r27
            int r8 = r8 + 1
            r12 = r8
            r8 = 32
            goto L_0x0306
        L_0x0313:
            r27 = 0
            int r8 = (r25 > r27 ? 1 : (r25 == r27 ? 0 : -1))
            if (r8 != 0) goto L_0x031b
            goto L_0x0582
        L_0x031b:
            r8 = 0
            r12 = 0
            r15 = 64
            r27 = 0
        L_0x0321:
            if (r8 >= r15) goto L_0x033f
            long r29 = r25 >> r8
            r32 = r1
            r31 = r2
            long r1 = r29 & r23
            int r1 = (int) r1
            r27 = r27 | r1
            r2 = r27 ^ 1
            r19 = 1
            r1 = r1 ^ 1
            r1 = r1 & r2
            int r12 = r12 + r1
            int r8 = r8 + 1
            r2 = r31
            r1 = r32
            r15 = 64
            goto L_0x0321
        L_0x033f:
            r32 = r1
            r31 = r2
            long r1 = (long) r12
            r14[r4] = r1
            r2 = r20
        L_0x0348:
            r1 = 32
            if (r2 >= r1) goto L_0x035f
            r25 = r13[r4]
            long r29 = r25 >> r12
            long r29 = r29 & r23
            long r29 = r29 - r23
            r33 = r13[r2]
            long r29 = r33 & r29
            long r25 = r25 ^ r29
            r13[r4] = r25
            int r2 = r2 + 1
            goto L_0x0348
        L_0x035f:
            r2 = r20
        L_0x0361:
            r1 = 32
            if (r2 >= r1) goto L_0x0378
            r25 = r13[r2]
            long r29 = r25 >> r12
            r8 = r2
            long r1 = r29 & r23
            long r1 = -r1
            r29 = r13[r4]
            long r1 = r29 & r1
            long r1 = r25 ^ r1
            r13[r8] = r1
            int r2 = r8 + 1
            goto L_0x0361
        L_0x0378:
            r4 = r20
            r2 = r31
            r1 = r32
            r15 = 9
            goto L_0x02fa
        L_0x0382:
            r32 = r1
            r31 = r2
            r2 = r8
            r1 = 0
        L_0x0388:
            if (r1 >= r2) goto L_0x03cc
            int r2 = r1 + 1
            r8 = r2
        L_0x038d:
            r4 = 64
            if (r8 >= r4) goto L_0x03c5
            int r13 = r11 + r1
            short r15 = r5[r13]
            int r20 = r11 + r8
            short r22 = r5[r20]
            r4 = r15 ^ r22
            r26 = r13
            long r12 = (long) r4
            short r4 = (short) r8
            r29 = r2
            r27 = r3
            r2 = r14[r1]
            int r2 = (int) r2
            short r2 = (short) r2
            r2 = r2 ^ r4
            long r2 = (long) r2
            long r2 = r2 - r23
            r4 = 63
            long r2 = r2 >>> r4
            long r2 = -r2
            long r2 = r2 & r12
            long r12 = (long) r15
            long r12 = r12 ^ r2
            int r12 = (int) r12
            short r12 = (short) r12
            r5[r26] = r12
            short r12 = r5[r20]
            long r12 = (long) r12
            long r2 = r2 ^ r12
            int r2 = (int) r2
            short r2 = (short) r2
            r5[r20] = r2
            int r8 = r8 + 1
            r3 = r27
            r2 = r29
            goto L_0x038d
        L_0x03c5:
            r29 = r2
            r1 = r29
            r2 = 32
            goto L_0x0388
        L_0x03cc:
            r27 = r3
            r4 = 63
            r1 = 0
        L_0x03d1:
            int r2 = r0.PK_NROWS
            if (r1 >= r2) goto L_0x0486
            boolean r2 = r0.usePadding
            if (r2 == 0) goto L_0x0407
            r2 = 0
            r3 = 9
        L_0x03dc:
            if (r2 >= r3) goto L_0x03e9
            r8 = r6[r1]
            int r11 = r9 + r2
            byte r8 = r8[r11]
            r10[r2] = r8
            int r2 = r2 + 1
            goto L_0x03dc
        L_0x03e9:
            r2 = 0
        L_0x03ea:
            r8 = 8
            if (r2 >= r8) goto L_0x0401
            byte r8 = r10[r2]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 >> r18
            int r11 = r2 + 1
            byte r12 = r10[r11]
            int r13 = 8 - r18
            int r12 = r12 << r13
            r8 = r8 | r12
            byte r8 = (byte) r8
            r10[r2] = r8
            r2 = r11
            goto L_0x03ea
        L_0x0401:
            r2 = 0
            long r11 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0OO(r2, r10)
            goto L_0x040f
        L_0x0407:
            r3 = 9
            r2 = r6[r1]
            long r11 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.Oooo0OO(r9, r2)
        L_0x040f:
            r2 = 0
            r8 = 32
        L_0x0412:
            if (r2 >= r8) goto L_0x042c
            long r28 = r11 >> r2
            r3 = r14[r2]
            int r3 = (int) r3
            long r33 = r11 >> r3
            long r28 = r28 ^ r33
            long r28 = r28 & r23
            long r3 = r28 << r3
            long r3 = r3 ^ r11
            long r11 = r28 << r2
            long r11 = r11 ^ r3
            int r2 = r2 + 1
            r3 = 9
            r4 = 63
            goto L_0x0412
        L_0x042c:
            boolean r2 = r0.usePadding
            if (r2 == 0) goto L_0x047b
            r2 = 0
            oOOO0O0O.o0ooO00o.C6676OooO0o.o00000oo(r11, r10, r2)
            r2 = r6[r1]
            int r3 = r9 + 8
            byte r4 = r2[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 >>> r18
            int r4 = r4 << r18
            r11 = 7
            byte r12 = r10[r11]
            r11 = r12 & 255(0xff, float:3.57E-43)
            int r12 = 8 - r18
            int r11 = r11 >>> r12
            r4 = r4 | r11
            byte r4 = (byte) r4
            r2[r3] = r4
            r3 = 0
            byte r4 = r10[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << r18
            byte r11 = r2[r9]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r11 = r11 << r12
            int r11 = r11 >>> r12
            r4 = r4 | r11
            byte r4 = (byte) r4
            r2[r9] = r4
            r2 = 1
            r11 = 7
        L_0x045f:
            if (r11 < r2) goto L_0x0480
            r2 = r6[r1]
            int r4 = r9 + r11
            byte r15 = r10[r11]
            r15 = r15 & 255(0xff, float:3.57E-43)
            int r15 = r15 << r18
            int r16 = r11 + -1
            byte r3 = r10[r16]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 >>> r12
            r3 = r3 | r15
            byte r3 = (byte) r3
            r2[r4] = r3
            int r11 = r11 + -1
            r2 = 1
            r3 = 0
            goto L_0x045f
        L_0x047b:
            r2 = r6[r1]
            oOOO0O0O.o0ooO00o.C6676OooO0o.o00000oo(r11, r2, r9)
        L_0x0480:
            int r1 = r1 + 1
            r4 = 63
            goto L_0x03d1
        L_0x0486:
            r8 = 32
            goto L_0x0490
        L_0x0489:
            r32 = r1
            r31 = r2
            r27 = r3
            goto L_0x0486
        L_0x0490:
            int r3 = r27 + 1
        L_0x0492:
            int r1 = r0.PK_NROWS
            if (r3 >= r1) goto L_0x04c3
            r1 = r6[r27]
            byte r1 = r1[r7]
            r2 = r6[r3]
            byte r2 = r2[r7]
            r1 = r1 ^ r2
            byte r1 = (byte) r1
            int r1 = r1 >> r32
            byte r1 = (byte) r1
            r2 = 1
            r1 = r1 & r2
            byte r1 = (byte) r1
            int r1 = -r1
            byte r1 = (byte) r1
            r2 = 0
        L_0x04a9:
            int r4 = r0.SYS_N
            r9 = 8
            int r4 = r4 / r9
            if (r2 >= r4) goto L_0x04c0
            r4 = r6[r27]
            byte r9 = r4[r2]
            r10 = r6[r3]
            byte r10 = r10[r2]
            r10 = r10 & r1
            r9 = r9 ^ r10
            byte r9 = (byte) r9
            r4[r2] = r9
            int r2 = r2 + 1
            goto L_0x04a9
        L_0x04c0:
            int r3 = r3 + 1
            goto L_0x0492
        L_0x04c3:
            r1 = r6[r27]
            byte r1 = r1[r7]
            int r1 = r1 >> r32
            r2 = 1
            r1 = r1 & r2
            if (r1 != 0) goto L_0x04cf
            goto L_0x0582
        L_0x04cf:
            r1 = 0
        L_0x04d0:
            int r3 = r0.PK_NROWS
            if (r1 >= r3) goto L_0x0501
            r3 = r27
            if (r1 == r3) goto L_0x04fb
            r4 = r6[r1]
            byte r4 = r4[r7]
            int r4 = r4 >> r32
            byte r4 = (byte) r4
            r4 = r4 & r2
            byte r2 = (byte) r4
            int r2 = -r2
            byte r2 = (byte) r2
            r4 = 0
        L_0x04e4:
            int r9 = r0.SYS_N
            r10 = 8
            int r9 = r9 / r10
            if (r4 >= r9) goto L_0x04fb
            r9 = r6[r1]
            byte r10 = r9[r4]
            r11 = r6[r3]
            byte r11 = r11[r4]
            r11 = r11 & r2
            r10 = r10 ^ r11
            byte r10 = (byte) r10
            r9[r4] = r10
            int r4 = r4 + 1
            goto L_0x04e4
        L_0x04fb:
            int r1 = r1 + 1
            r27 = r3
            r2 = 1
            goto L_0x04d0
        L_0x0501:
            int r1 = r32 + 1
            r2 = r31
            r4 = 1
            r8 = 8
            r9 = 63
            goto L_0x027f
        L_0x050c:
            int r7 = r7 + 1
            r2 = r31
            r4 = 1
            r8 = 8
            r9 = 63
            goto L_0x0277
        L_0x0517:
            r31 = r2
            boolean r2 = r0.usePadding
            if (r2 == 0) goto L_0x055b
            r2 = 8
            int r1 = r1 % r2
            r12 = 0
            r20 = 0
        L_0x0523:
            int r3 = r0.PK_NROWS
            if (r12 >= r3) goto L_0x0582
            int r3 = r3 + -1
            int r3 = r3 / r2
        L_0x052a:
            int r4 = r0.SYS_N
            int r4 = r4 / r2
            r2 = 1
            int r4 = r4 - r2
            int r2 = r20 + 1
            if (r3 >= r4) goto L_0x054a
            r4 = r6[r12]
            byte r5 = r4[r3]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r5 = r5 >>> r1
            int r3 = r3 + 1
            byte r4 = r4[r3]
            int r7 = 8 - r1
            int r4 = r4 << r7
            r4 = r4 | r5
            byte r4 = (byte) r4
            r31[r20] = r4
            r20 = r2
            r2 = 8
            goto L_0x052a
        L_0x054a:
            r4 = r6[r12]
            byte r3 = r4[r3]
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 >>> r1
            byte r3 = (byte) r3
            r31[r20] = r3
            int r12 = r12 + 1
            r20 = r2
            r2 = 8
            goto L_0x0523
        L_0x055b:
            r7 = 0
        L_0x055c:
            int r1 = r0.PK_NROWS
            if (r7 >= r1) goto L_0x0582
            r1 = 0
            r2 = 0
        L_0x0562:
            int r3 = r0.SYS_N
            int r4 = r0.PK_NROWS
            int r3 = r3 - r4
            r5 = 7
            int r3 = r3 + r5
            r8 = 8
            int r3 = r3 / r8
            if (r1 >= r3) goto L_0x057e
            int r3 = r3 * r7
            int r3 = r3 + r2
            r9 = r6[r7]
            int r4 = r4 / 8
            int r4 = r4 + r1
            byte r4 = r9[r4]
            r31[r3] = r4
            r3 = 1
            int r2 = r2 + r3
            int r1 = r1 + 1
            goto L_0x0562
        L_0x057e:
            r3 = 1
            int r7 = r7 + 1
            goto L_0x055c
        L_0x0582:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oOO0o0o0.eyd3OXAZgV.HISPj7KHQ7(byte[]):void");
    }

    public final int Wja3o2vx62() {
        if (!this.usePadding) {
            return (this.PK_NROWS * this.PK_NCOLS) / 8;
        }
        int i = this.PK_NROWS;
        return ((this.SYS_N / 8) - ((i - 1) / 8)) * i;
    }
}
