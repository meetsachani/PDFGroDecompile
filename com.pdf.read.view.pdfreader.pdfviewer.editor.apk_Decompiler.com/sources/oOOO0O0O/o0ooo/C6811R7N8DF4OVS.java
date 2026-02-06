package oOOO0O0O.o0ooo;

import com.google.zxing.WriterException;

/* renamed from: oOOO0O0O.o0ooo.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C6811R7N8DF4OVS {
    private static final int[][] POSITION_ADJUSTMENT_PATTERN = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};
    private static final int[][] POSITION_ADJUSTMENT_PATTERN_COORDINATE_TABLE;
    private static final int[][] POSITION_DETECTION_PATTERN = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};
    private static final int[][] TYPE_INFO_COORDINATES = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};
    private static final int TYPE_INFO_MASK_PATTERN = 21522;
    private static final int TYPE_INFO_POLY = 1335;
    private static final int VERSION_INFO_POLY = 7973;

    static {
        int[] iArr = new int[7];
        int[] iArr2 = iArr;
        // fill-array-data instruction
        iArr[0] = -1;
        iArr[1] = -1;
        iArr[2] = -1;
        iArr[3] = -1;
        iArr[4] = -1;
        iArr[5] = -1;
        iArr[6] = -1;
        int[] iArr3 = new int[7];
        int[] iArr4 = iArr3;
        // fill-array-data instruction
        iArr3[0] = 6;
        iArr3[1] = 18;
        iArr3[2] = -1;
        iArr3[3] = -1;
        iArr3[4] = -1;
        iArr3[5] = -1;
        iArr3[6] = -1;
        int[] iArr5 = new int[7];
        int[] iArr6 = iArr5;
        // fill-array-data instruction
        iArr5[0] = 6;
        iArr5[1] = 22;
        iArr5[2] = -1;
        iArr5[3] = -1;
        iArr5[4] = -1;
        iArr5[5] = -1;
        iArr5[6] = -1;
        int[] iArr7 = new int[7];
        int[] iArr8 = iArr7;
        // fill-array-data instruction
        iArr7[0] = 6;
        iArr7[1] = 26;
        iArr7[2] = -1;
        iArr7[3] = -1;
        iArr7[4] = -1;
        iArr7[5] = -1;
        iArr7[6] = -1;
        int[] iArr9 = new int[7];
        int[] iArr10 = iArr9;
        // fill-array-data instruction
        iArr9[0] = 6;
        iArr9[1] = 30;
        iArr9[2] = -1;
        iArr9[3] = -1;
        iArr9[4] = -1;
        iArr9[5] = -1;
        iArr9[6] = -1;
        int[] iArr11 = new int[7];
        int[] iArr12 = iArr11;
        // fill-array-data instruction
        iArr11[0] = 6;
        iArr11[1] = 34;
        iArr11[2] = -1;
        iArr11[3] = -1;
        iArr11[4] = -1;
        iArr11[5] = -1;
        iArr11[6] = -1;
        int[] iArr13 = new int[7];
        int[] iArr14 = iArr13;
        // fill-array-data instruction
        iArr13[0] = 6;
        iArr13[1] = 22;
        iArr13[2] = 38;
        iArr13[3] = -1;
        iArr13[4] = -1;
        iArr13[5] = -1;
        iArr13[6] = -1;
        int[] iArr15 = new int[7];
        int[] iArr16 = iArr15;
        // fill-array-data instruction
        iArr15[0] = 6;
        iArr15[1] = 24;
        iArr15[2] = 42;
        iArr15[3] = -1;
        iArr15[4] = -1;
        iArr15[5] = -1;
        iArr15[6] = -1;
        int[] iArr17 = new int[7];
        int[] iArr18 = iArr17;
        // fill-array-data instruction
        iArr17[0] = 6;
        iArr17[1] = 26;
        iArr17[2] = 46;
        iArr17[3] = -1;
        iArr17[4] = -1;
        iArr17[5] = -1;
        iArr17[6] = -1;
        int[] iArr19 = new int[7];
        int[] iArr20 = iArr19;
        // fill-array-data instruction
        iArr19[0] = 6;
        iArr19[1] = 28;
        iArr19[2] = 50;
        iArr19[3] = -1;
        iArr19[4] = -1;
        iArr19[5] = -1;
        iArr19[6] = -1;
        int[] iArr21 = new int[7];
        int[] iArr22 = iArr21;
        // fill-array-data instruction
        iArr21[0] = 6;
        iArr21[1] = 30;
        iArr21[2] = 54;
        iArr21[3] = -1;
        iArr21[4] = -1;
        iArr21[5] = -1;
        iArr21[6] = -1;
        int[] iArr23 = new int[7];
        int[] iArr24 = iArr23;
        // fill-array-data instruction
        iArr23[0] = 6;
        iArr23[1] = 32;
        iArr23[2] = 58;
        iArr23[3] = -1;
        iArr23[4] = -1;
        iArr23[5] = -1;
        iArr23[6] = -1;
        int[] iArr25 = new int[7];
        int[] iArr26 = iArr25;
        // fill-array-data instruction
        iArr25[0] = 6;
        iArr25[1] = 34;
        iArr25[2] = 62;
        iArr25[3] = -1;
        iArr25[4] = -1;
        iArr25[5] = -1;
        iArr25[6] = -1;
        int[] iArr27 = new int[7];
        int[] iArr28 = iArr27;
        // fill-array-data instruction
        iArr27[0] = 6;
        iArr27[1] = 26;
        iArr27[2] = 46;
        iArr27[3] = 66;
        iArr27[4] = -1;
        iArr27[5] = -1;
        iArr27[6] = -1;
        int[] iArr29 = new int[7];
        int[] iArr30 = iArr29;
        // fill-array-data instruction
        iArr29[0] = 6;
        iArr29[1] = 26;
        iArr29[2] = 48;
        iArr29[3] = 70;
        iArr29[4] = -1;
        iArr29[5] = -1;
        iArr29[6] = -1;
        int[] iArr31 = new int[7];
        int[] iArr32 = iArr31;
        // fill-array-data instruction
        iArr31[0] = 6;
        iArr31[1] = 26;
        iArr31[2] = 50;
        iArr31[3] = 74;
        iArr31[4] = -1;
        iArr31[5] = -1;
        iArr31[6] = -1;
        int[] iArr33 = new int[7];
        int[] iArr34 = iArr33;
        // fill-array-data instruction
        iArr33[0] = 6;
        iArr33[1] = 30;
        iArr33[2] = 54;
        iArr33[3] = 78;
        iArr33[4] = -1;
        iArr33[5] = -1;
        iArr33[6] = -1;
        int[] iArr35 = new int[7];
        int[] iArr36 = iArr35;
        // fill-array-data instruction
        iArr35[0] = 6;
        iArr35[1] = 30;
        iArr35[2] = 56;
        iArr35[3] = 82;
        iArr35[4] = -1;
        iArr35[5] = -1;
        iArr35[6] = -1;
        int[] iArr37 = new int[7];
        int[] iArr38 = iArr37;
        // fill-array-data instruction
        iArr37[0] = 6;
        iArr37[1] = 30;
        iArr37[2] = 58;
        iArr37[3] = 86;
        iArr37[4] = -1;
        iArr37[5] = -1;
        iArr37[6] = -1;
        int[] iArr39 = new int[7];
        int[] iArr40 = iArr39;
        // fill-array-data instruction
        iArr39[0] = 6;
        iArr39[1] = 34;
        iArr39[2] = 62;
        iArr39[3] = 90;
        iArr39[4] = -1;
        iArr39[5] = -1;
        iArr39[6] = -1;
        int[] iArr41 = new int[7];
        int[] iArr42 = iArr41;
        // fill-array-data instruction
        iArr41[0] = 6;
        iArr41[1] = 28;
        iArr41[2] = 50;
        iArr41[3] = 72;
        iArr41[4] = 94;
        iArr41[5] = -1;
        iArr41[6] = -1;
        int[] iArr43 = new int[7];
        int[] iArr44 = iArr43;
        // fill-array-data instruction
        iArr43[0] = 6;
        iArr43[1] = 26;
        iArr43[2] = 50;
        iArr43[3] = 74;
        iArr43[4] = 98;
        iArr43[5] = -1;
        iArr43[6] = -1;
        int[] iArr45 = new int[7];
        int[] iArr46 = iArr45;
        // fill-array-data instruction
        iArr45[0] = 6;
        iArr45[1] = 30;
        iArr45[2] = 54;
        iArr45[3] = 78;
        iArr45[4] = 102;
        iArr45[5] = -1;
        iArr45[6] = -1;
        int[] iArr47 = new int[7];
        int[] iArr48 = iArr47;
        // fill-array-data instruction
        iArr47[0] = 6;
        iArr47[1] = 28;
        iArr47[2] = 54;
        iArr47[3] = 80;
        iArr47[4] = 106;
        iArr47[5] = -1;
        iArr47[6] = -1;
        int[] iArr49 = new int[7];
        int[] iArr50 = iArr49;
        // fill-array-data instruction
        iArr49[0] = 6;
        iArr49[1] = 32;
        iArr49[2] = 58;
        iArr49[3] = 84;
        iArr49[4] = 110;
        iArr49[5] = -1;
        iArr49[6] = -1;
        int[] iArr51 = new int[7];
        int[] iArr52 = iArr51;
        // fill-array-data instruction
        iArr51[0] = 6;
        iArr51[1] = 30;
        iArr51[2] = 58;
        iArr51[3] = 86;
        iArr51[4] = 114;
        iArr51[5] = -1;
        iArr51[6] = -1;
        int[] iArr53 = new int[7];
        int[] iArr54 = iArr53;
        // fill-array-data instruction
        iArr53[0] = 6;
        iArr53[1] = 34;
        iArr53[2] = 62;
        iArr53[3] = 90;
        iArr53[4] = 118;
        iArr53[5] = -1;
        iArr53[6] = -1;
        int[] iArr55 = new int[7];
        int[] iArr56 = iArr55;
        // fill-array-data instruction
        iArr55[0] = 6;
        iArr55[1] = 26;
        iArr55[2] = 50;
        iArr55[3] = 74;
        iArr55[4] = 98;
        iArr55[5] = 122;
        iArr55[6] = -1;
        int[] iArr57 = new int[7];
        int[] iArr58 = iArr57;
        // fill-array-data instruction
        iArr57[0] = 6;
        iArr57[1] = 30;
        iArr57[2] = 54;
        iArr57[3] = 78;
        iArr57[4] = 102;
        iArr57[5] = 126;
        iArr57[6] = -1;
        int[] iArr59 = new int[7];
        int[] iArr60 = iArr59;
        // fill-array-data instruction
        iArr59[0] = 6;
        iArr59[1] = 26;
        iArr59[2] = 52;
        iArr59[3] = 78;
        iArr59[4] = 104;
        iArr59[5] = 130;
        iArr59[6] = -1;
        int[] iArr61 = new int[7];
        int[] iArr62 = iArr61;
        // fill-array-data instruction
        iArr61[0] = 6;
        iArr61[1] = 30;
        iArr61[2] = 56;
        iArr61[3] = 82;
        iArr61[4] = 108;
        iArr61[5] = 134;
        iArr61[6] = -1;
        int[] iArr63 = new int[7];
        int[] iArr64 = iArr63;
        // fill-array-data instruction
        iArr63[0] = 6;
        iArr63[1] = 34;
        iArr63[2] = 60;
        iArr63[3] = 86;
        iArr63[4] = 112;
        iArr63[5] = 138;
        iArr63[6] = -1;
        int[] iArr65 = new int[7];
        int[] iArr66 = iArr65;
        // fill-array-data instruction
        iArr65[0] = 6;
        iArr65[1] = 30;
        iArr65[2] = 58;
        iArr65[3] = 86;
        iArr65[4] = 114;
        iArr65[5] = 142;
        iArr65[6] = -1;
        int[] iArr67 = new int[7];
        int[] iArr68 = iArr67;
        // fill-array-data instruction
        iArr67[0] = 6;
        iArr67[1] = 34;
        iArr67[2] = 62;
        iArr67[3] = 90;
        iArr67[4] = 118;
        iArr67[5] = 146;
        iArr67[6] = -1;
        int[] iArr69 = new int[7];
        int[] iArr70 = iArr69;
        // fill-array-data instruction
        iArr69[0] = 6;
        iArr69[1] = 30;
        iArr69[2] = 54;
        iArr69[3] = 78;
        iArr69[4] = 102;
        iArr69[5] = 126;
        iArr69[6] = 150;
        int[] iArr71 = new int[7];
        int[] iArr72 = iArr71;
        // fill-array-data instruction
        iArr71[0] = 6;
        iArr71[1] = 24;
        iArr71[2] = 50;
        iArr71[3] = 76;
        iArr71[4] = 102;
        iArr71[5] = 128;
        iArr71[6] = 154;
        int[] iArr73 = new int[7];
        int[] iArr74 = iArr73;
        // fill-array-data instruction
        iArr73[0] = 6;
        iArr73[1] = 28;
        iArr73[2] = 54;
        iArr73[3] = 80;
        iArr73[4] = 106;
        iArr73[5] = 132;
        iArr73[6] = 158;
        int[] iArr75 = new int[7];
        int[] iArr76 = iArr75;
        // fill-array-data instruction
        iArr75[0] = 6;
        iArr75[1] = 32;
        iArr75[2] = 58;
        iArr75[3] = 84;
        iArr75[4] = 110;
        iArr75[5] = 136;
        iArr75[6] = 162;
        int[] iArr77 = new int[7];
        int[] iArr78 = iArr77;
        // fill-array-data instruction
        iArr77[0] = 6;
        iArr77[1] = 26;
        iArr77[2] = 54;
        iArr77[3] = 82;
        iArr77[4] = 110;
        iArr77[5] = 138;
        iArr77[6] = 166;
        int[] iArr79 = new int[7];
        // fill-array-data instruction
        iArr79[0] = 6;
        iArr79[1] = 30;
        iArr79[2] = 58;
        iArr79[3] = 86;
        iArr79[4] = 114;
        iArr79[5] = 142;
        iArr79[6] = 170;
        POSITION_ADJUSTMENT_PATTERN_COORDINATE_TABLE = new int[][]{iArr2, iArr4, iArr6, iArr8, iArr10, iArr12, iArr14, iArr16, iArr18, iArr20, iArr22, iArr24, iArr26, iArr28, iArr30, iArr32, iArr34, iArr36, iArr38, iArr40, iArr42, iArr44, iArr46, iArr48, iArr50, iArr52, iArr54, iArr56, iArr58, iArr60, iArr62, iArr64, iArr66, iArr68, iArr70, iArr72, iArr74, iArr76, iArr78, iArr79};
    }

    public static void BsUTWEAMAI(int i, int i2, C6812Wja3o2vx62 wja3o2vx62) {
        int i3 = 0;
        while (i3 < 7) {
            int i4 = i2 + i3;
            if (R7N8DF4OVS(wja3o2vx62.Wja3o2vx62(i, i4))) {
                wja3o2vx62.R7N8DF4OVS(i, i4, 0);
                i3++;
            } else {
                throw new WriterException();
            }
        }
    }

    public static void DxDJysLV5r(int i, int i2, C6812Wja3o2vx62 wja3o2vx62) {
        for (int i3 = 0; i3 < 7; i3++) {
            int[] iArr = POSITION_DETECTION_PATTERN[i3];
            for (int i4 = 0; i4 < 7; i4++) {
                wja3o2vx62.R7N8DF4OVS(i + i4, i2 + i3, iArr[i4]);
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0206, code lost:
        r15 = (r15 + r16) & 1;
        r16 = r17;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x021c, code lost:
        r16 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:84:0x023f, code lost:
        if (r15 != 0) goto L_0x0244;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x0241, code lost:
        r15 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:86:0x0244, code lost:
        r15 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0245, code lost:
        if (r15 == false) goto L_0x024c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:88:0x0247, code lost:
        r14 = !r14;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void HISPj7KHQ7(oOOO0O0O.o0o0O00O.C6227HISPj7KHQ7 r19, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r20, oOOO0O0O.oO0Oo.eyd3OXAZgV r21, int r22, oOOO0O0O.o0ooo.C6812Wja3o2vx62 r23) {
        /*
            r0 = r22
            r1 = r23
            r23.HISPj7KHQ7()
            int[][] r2 = POSITION_DETECTION_PATTERN
            r3 = 0
            r2 = r2[r3]
            int r2 = r2.length
            DxDJysLV5r(r3, r3, r1)
            int r4 = r23.BsUTWEAMAI()
            int r4 = r4 - r2
            DxDJysLV5r(r4, r3, r1)
            int r4 = r23.BsUTWEAMAI()
            int r4 = r4 - r2
            DxDJysLV5r(r3, r4, r1)
            r2 = 7
            eyd3OXAZgV(r3, r2, r1)
            int r4 = r23.BsUTWEAMAI()
            r5 = 8
            int r4 = r4 - r5
            eyd3OXAZgV(r4, r2, r1)
            int r4 = r23.BsUTWEAMAI()
            int r4 = r4 - r5
            eyd3OXAZgV(r3, r4, r1)
            BsUTWEAMAI(r2, r3, r1)
            int r4 = r23.DxDJysLV5r()
            int r4 = r4 - r5
            BsUTWEAMAI(r4, r3, r1)
            int r4 = r23.DxDJysLV5r()
            int r4 = r4 - r2
            BsUTWEAMAI(r2, r4, r1)
            int r4 = r23.DxDJysLV5r()
            int r4 = r4 - r5
            byte r4 = r1.Wja3o2vx62(r5, r4)
            if (r4 == 0) goto L_0x02c7
            int r4 = r23.DxDJysLV5r()
            int r4 = r4 - r5
            r6 = 1
            r1.R7N8DF4OVS(r5, r4, r6)
            int r4 = r21.R7N8DF4OVS()
            r7 = 2
            r8 = 5
            if (r4 >= r7) goto L_0x0066
            goto L_0x00bd
        L_0x0066:
            int r4 = r21.R7N8DF4OVS()
            int r4 = r4 - r6
            int[][] r9 = POSITION_ADJUSTMENT_PATTERN_COORDINATE_TABLE
            r4 = r9[r4]
            int r9 = r4.length
            r10 = r3
        L_0x0071:
            if (r10 >= r9) goto L_0x00bd
            r11 = r4[r10]
            if (r11 < 0) goto L_0x00b5
            int r12 = r4.length
            r13 = r3
        L_0x0079:
            if (r13 >= r12) goto L_0x00b5
            r14 = r4[r13]
            if (r14 < 0) goto L_0x00ad
            byte r15 = r1.Wja3o2vx62(r14, r11)
            boolean r15 = R7N8DF4OVS(r15)
            if (r15 == 0) goto L_0x00ad
            int r14 = r14 + -2
            int r15 = r11 + -2
            r7 = r3
        L_0x008e:
            if (r7 >= r8) goto L_0x00ad
            int[][] r17 = POSITION_ADJUSTMENT_PATTERN
            r17 = r17[r7]
            r2 = r3
        L_0x0095:
            if (r2 >= r8) goto L_0x00a6
            int r3 = r14 + r2
            int r6 = r15 + r7
            r8 = r17[r2]
            r1.R7N8DF4OVS(r3, r6, r8)
            int r2 = r2 + 1
            r3 = 0
            r6 = 1
            r8 = 5
            goto L_0x0095
        L_0x00a6:
            int r7 = r7 + 1
            r2 = 7
            r3 = 0
            r6 = 1
            r8 = 5
            goto L_0x008e
        L_0x00ad:
            int r13 = r13 + 1
            r2 = 7
            r3 = 0
            r6 = 1
            r7 = 2
            r8 = 5
            goto L_0x0079
        L_0x00b5:
            int r10 = r10 + 1
            r2 = 7
            r3 = 0
            r6 = 1
            r7 = 2
            r8 = 5
            goto L_0x0071
        L_0x00bd:
            r2 = r5
        L_0x00be:
            int r3 = r23.BsUTWEAMAI()
            int r3 = r3 - r5
            r4 = 6
            if (r2 >= r3) goto L_0x00e6
            int r3 = r2 + 1
            int r6 = r3 % 2
            byte r7 = r1.Wja3o2vx62(r2, r4)
            boolean r7 = R7N8DF4OVS(r7)
            if (r7 == 0) goto L_0x00d7
            r1.R7N8DF4OVS(r2, r4, r6)
        L_0x00d7:
            byte r7 = r1.Wja3o2vx62(r4, r2)
            boolean r7 = R7N8DF4OVS(r7)
            if (r7 == 0) goto L_0x00e4
            r1.R7N8DF4OVS(r4, r2, r6)
        L_0x00e4:
            r2 = r3
            goto L_0x00be
        L_0x00e6:
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r2 = new oOOO0O0O.o0o0O00O.HISPj7KHQ7
            r2.<init>()
            if (r0 < 0) goto L_0x02bf
            if (r0 >= r5) goto L_0x02bf
            int r3 = r20.getBits()
            r6 = 3
            int r3 = r3 << r6
            r3 = r3 | r0
            r7 = 5
            r2.eyd3OXAZgV(r3, r7)
            r7 = 1335(0x537, float:1.871E-42)
            int r3 = Wja3o2vx62(r3, r7)
            r7 = 10
            r2.eyd3OXAZgV(r3, r7)
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r3 = new oOOO0O0O.o0o0O00O.HISPj7KHQ7
            r3.<init>()
            r7 = 21522(0x5412, float:3.0159E-41)
            r8 = 15
            r3.eyd3OXAZgV(r7, r8)
            r2.SJowARcXwM(r3)
            int r3 = r2.R7N8DF4OVS()
            java.lang.String r7 = "should not happen but we got: "
            if (r3 != r8) goto L_0x02a9
            r3 = 0
        L_0x011d:
            int r8 = r2.R7N8DF4OVS()
            if (r3 >= r8) goto L_0x0156
            int r8 = r2.R7N8DF4OVS()
            r9 = 1
            int r8 = r8 - r9
            int r8 = r8 - r3
            boolean r8 = r2.BsUTWEAMAI(r8)
            int[][] r10 = TYPE_INFO_COORDINATES
            r10 = r10[r3]
            r11 = 0
            r12 = r10[r11]
            r10 = r10[r9]
            r1.cWbN6pumKk(r12, r10, r8)
            if (r3 >= r5) goto L_0x0147
            int r10 = r23.BsUTWEAMAI()
            int r10 = r10 - r3
            int r10 = r10 - r9
            r1.cWbN6pumKk(r10, r5, r8)
            r10 = 7
            goto L_0x0153
        L_0x0147:
            int r9 = r23.DxDJysLV5r()
            r10 = 7
            int r9 = r9 - r10
            int r12 = r3 + -8
            int r12 = r12 + r9
            r1.cWbN6pumKk(r5, r12, r8)
        L_0x0153:
            int r3 = r3 + 1
            goto L_0x011d
        L_0x0156:
            r10 = 7
            r11 = 0
            int r2 = r21.R7N8DF4OVS()
            if (r2 >= r10) goto L_0x015f
            goto L_0x01aa
        L_0x015f:
            oOOO0O0O.o0o0O00O.HISPj7KHQ7 r2 = new oOOO0O0O.o0o0O00O.HISPj7KHQ7
            r2.<init>()
            int r3 = r21.R7N8DF4OVS()
            r2.eyd3OXAZgV(r3, r4)
            int r3 = r21.R7N8DF4OVS()
            r5 = 7973(0x1f25, float:1.1173E-41)
            int r3 = Wja3o2vx62(r3, r5)
            r5 = 12
            r2.eyd3OXAZgV(r3, r5)
            int r3 = r2.R7N8DF4OVS()
            r5 = 18
            if (r3 != r5) goto L_0x0293
            r3 = 17
            r5 = r11
        L_0x0185:
            if (r5 >= r4) goto L_0x01aa
            r7 = r11
        L_0x0188:
            if (r7 >= r6) goto L_0x01a7
            boolean r8 = r2.BsUTWEAMAI(r3)
            int r3 = r3 + -1
            int r9 = r23.DxDJysLV5r()
            int r9 = r9 + -11
            int r9 = r9 + r7
            r1.cWbN6pumKk(r5, r9, r8)
            int r9 = r23.DxDJysLV5r()
            int r9 = r9 + -11
            int r9 = r9 + r7
            r1.cWbN6pumKk(r9, r5, r8)
            int r7 = r7 + 1
            goto L_0x0188
        L_0x01a7:
            int r5 = r5 + 1
            goto L_0x0185
        L_0x01aa:
            int r2 = r23.BsUTWEAMAI()
            r3 = 1
            int r2 = r2 - r3
            int r5 = r23.DxDJysLV5r()
            int r5 = r5 - r3
            r3 = -1
            r8 = r3
            r7 = r11
        L_0x01b8:
            if (r2 <= 0) goto L_0x026a
            if (r2 != r4) goto L_0x01be
            int r2 = r2 + -1
        L_0x01be:
            if (r5 < 0) goto L_0x025f
            int r9 = r23.DxDJysLV5r()
            if (r5 >= r9) goto L_0x025f
            r10 = r11
            r9 = 2
        L_0x01c8:
            if (r10 >= r9) goto L_0x0258
            int r12 = r2 - r10
            byte r13 = r1.Wja3o2vx62(r12, r5)
            boolean r13 = R7N8DF4OVS(r13)
            if (r13 == 0) goto L_0x0250
            int r13 = r19.R7N8DF4OVS()
            if (r7 >= r13) goto L_0x01e5
            r13 = r19
            boolean r14 = r13.BsUTWEAMAI(r7)
            int r7 = r7 + 1
            goto L_0x01e8
        L_0x01e5:
            r13 = r19
            r14 = r11
        L_0x01e8:
            if (r0 == r3) goto L_0x024a
            switch(r0) {
                case 0: goto L_0x0239;
                case 1: goto L_0x0236;
                case 2: goto L_0x0233;
                case 3: goto L_0x022f;
                case 4: goto L_0x021f;
                case 5: goto L_0x0215;
                case 6: goto L_0x020d;
                case 7: goto L_0x01fd;
                default: goto L_0x01ed;
            }
        L_0x01ed:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "Invalid mask pattern: "
            java.lang.String r0 = java.lang.String.valueOf(r22)
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        L_0x01fd:
            int r15 = r5 * r12
            int r15 = r15 % r6
            int r16 = r5 + r12
            r17 = 1
            r16 = r16 & 1
        L_0x0206:
            int r15 = r15 + r16
            r15 = r15 & 1
            r16 = r17
            goto L_0x023f
        L_0x020d:
            r17 = 1
            int r15 = r5 * r12
            r16 = r15 & 1
            int r15 = r15 % r6
            goto L_0x0206
        L_0x0215:
            int r15 = r5 * r12
            r16 = r15 & 1
            int r15 = r15 % r6
            int r15 = r15 + r16
        L_0x021c:
            r16 = 1
            goto L_0x023f
        L_0x021f:
            int r15 = r5 / 2
            int r16 = r12 / 3
            int r16 = r16 + r15
            r15 = 1
            r16 = r16 & 1
            r18 = r16
            r16 = r15
            r15 = r18
            goto L_0x023f
        L_0x022f:
            int r15 = r5 + r12
            int r15 = r15 % r6
            goto L_0x021c
        L_0x0233:
            int r15 = r12 % 3
            goto L_0x021c
        L_0x0236:
            r15 = r5 & 1
            goto L_0x021c
        L_0x0239:
            int r15 = r5 + r12
            r16 = 1
            r15 = r15 & 1
        L_0x023f:
            if (r15 != 0) goto L_0x0244
            r15 = r16
            goto L_0x0245
        L_0x0244:
            r15 = r11
        L_0x0245:
            if (r15 == 0) goto L_0x024c
            r14 = r14 ^ 1
            goto L_0x024c
        L_0x024a:
            r16 = 1
        L_0x024c:
            r1.cWbN6pumKk(r12, r5, r14)
            goto L_0x0254
        L_0x0250:
            r16 = 1
            r13 = r19
        L_0x0254:
            int r10 = r10 + 1
            goto L_0x01c8
        L_0x0258:
            r16 = 1
            r13 = r19
            int r5 = r5 + r8
            goto L_0x01be
        L_0x025f:
            r9 = 2
            r16 = 1
            r13 = r19
            int r8 = -r8
            int r5 = r5 + r8
            int r2 = r2 + -2
            goto L_0x01b8
        L_0x026a:
            r13 = r19
            int r0 = r19.R7N8DF4OVS()
            if (r7 != r0) goto L_0x0273
            return
        L_0x0273:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Not all bits consumed: "
            r1.<init>(r2)
            r1.append(r7)
            r2 = 47
            r1.append(r2)
            int r2 = r19.R7N8DF4OVS()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x0293:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r7)
            int r2 = r2.R7N8DF4OVS()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x02a9:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>(r7)
            int r2 = r2.R7N8DF4OVS()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x02bf:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            java.lang.String r1 = "Invalid mask pattern"
            r0.<init>((java.lang.String) r1)
            throw r0
        L_0x02c7:
            com.google.zxing.WriterException r0 = new com.google.zxing.WriterException
            r0.<init>()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0ooo.C6811R7N8DF4OVS.HISPj7KHQ7(oOOO0O0O.o0o0O00O.HISPj7KHQ7, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel, oOOO0O0O.oO0Oo.eyd3OXAZgV, int, oOOO0O0O.o0ooo.Wja3o2vx62):void");
    }

    public static boolean R7N8DF4OVS(int i) {
        return i == -1;
    }

    public static int Wja3o2vx62(int i, int i2) {
        if (i2 != 0) {
            int numberOfLeadingZeros = Integer.numberOfLeadingZeros(i2);
            int i3 = 32 - numberOfLeadingZeros;
            int i4 = i << (31 - numberOfLeadingZeros);
            while (32 - Integer.numberOfLeadingZeros(i4) >= i3) {
                i4 ^= i2 << ((32 - Integer.numberOfLeadingZeros(i4)) - i3);
            }
            return i4;
        }
        throw new IllegalArgumentException("0 polynomial");
    }

    public static void eyd3OXAZgV(int i, int i2, C6812Wja3o2vx62 wja3o2vx62) {
        int i3 = 0;
        while (i3 < 8) {
            int i4 = i + i3;
            if (R7N8DF4OVS(wja3o2vx62.Wja3o2vx62(i4, i2))) {
                wja3o2vx62.R7N8DF4OVS(i4, i2, 0);
                i3++;
            } else {
                throw new WriterException();
            }
        }
    }
}
