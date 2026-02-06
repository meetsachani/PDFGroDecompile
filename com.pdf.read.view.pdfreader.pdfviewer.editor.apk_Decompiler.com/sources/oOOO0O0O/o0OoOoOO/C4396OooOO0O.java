package oOOO0O0O.o0OOoOOO;

import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o0Ooo0oO.C5383OooOo0;

/* renamed from: oOOO0O0O.o0OOoOOO.OooOO0O  reason: case insensitive filesystem */
public final class C4396OooOO0O {
    private static final C5383OooOo0 ASTERISK_SPLITTER = C5383OooOo0.DxDJysLV5r('*');
    private static final C5383OooOo0 COLON_SPLITTER = C5383OooOo0.DxDJysLV5r(':');
    private static final int LENGTH_OF_ONE_SDR = 12;
    private static final int SAMSUNG_TAIL_SIGNATURE = 1397048916;
    private static final int STATE_CHECKING_FOR_SEF = 1;
    private static final int STATE_READING_SDRS = 2;
    private static final int STATE_READING_SEF_DATA = 3;
    private static final int STATE_SHOULD_CHECK_FOR_SEF = 0;
    private static final String TAG = "SefReader";
    private static final int TAIL_FOOTER_LENGTH = 8;
    private static final int TAIL_HEADER_LENGTH = 12;
    private static final int TYPE_SLOW_MOTION_DATA = 2192;
    private static final int TYPE_SUPER_SLOW_DEFLICKERING_ON = 2820;
    private static final int TYPE_SUPER_SLOW_MOTION_BGM = 2817;
    private static final int TYPE_SUPER_SLOW_MOTION_DATA = 2816;
    private static final int TYPE_SUPER_SLOW_MOTION_EDIT_DATA = 2819;
    private final List<C4395OooOO0> dataReferences = new ArrayList();
    private int readerState = 0;
    private int tailLength;

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0OOo0oO.C4318OooO0oO r31, oOOO0O0O.o0OOo0oO.C4329OooOOoo r32, java.util.List r33) {
        /*
            r30 = this;
            r1 = r30
            r0 = r31
            r2 = r32
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 8
            r8 = 1
            int r9 = r1.readerState
            if (r9 == 0) goto L_0x0200
            if (r9 == r8) goto L_0x01cc
            r12 = 2817(0xb01, float:3.947E-42)
            r13 = 2820(0xb04, float:3.952E-42)
            r14 = 2816(0xb00, float:3.946E-42)
            r15 = 2819(0xb03, float:3.95E-42)
            r10 = 2192(0x890, float:3.072E-42)
            if (r9 == r5) goto L_0x015d
            if (r9 != r4) goto L_0x0157
            long r16 = r31.getPosition()
            long r18 = r31.getLength()
            long r20 = r31.getPosition()
            long r18 = r18 - r20
            int r9 = r1.tailLength
            long r8 = (long) r9
            long r8 = r18 - r8
            int r8 = (int) r8
            oOOO0O0O.o0Oo0Oo.OooOoo0 r9 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r9.<init>((int) r8)
            byte[] r11 = r9.DxDJysLV5r()
            r0.readFully(r11, r6, r8)
            r0 = r6
        L_0x0042:
            java.util.List<oOOO0O0O.o0OOoOOO.OooOO0> r8 = r1.dataReferences
            int r8 = r8.size()
            if (r0 >= r8) goto L_0x0151
            java.util.List<oOOO0O0O.o0OOoOOO.OooOO0> r8 = r1.dataReferences
            java.lang.Object r8 = r8.get(r0)
            oOOO0O0O.o0OOoOOO.OooOO0 r8 = (oOOO0O0O.o0OOoOOO.C4395OooOO0) r8
            long r5 = r8.HISPj7KHQ7
            long r5 = r5 - r16
            int r5 = (int) r5
            r9.OooOoOO(r5)
            r9.OooOoo0(r3)
            int r5 = r9.OooO0Oo()
            java.nio.charset.Charset r6 = oOOO0O0O.o0Ooo0oO.C5391OyIbF7L6XB.eyd3OXAZgV
            java.lang.String r11 = r9.OooOOO(r5, r6)
            r3 = 0
            r22 = -1
            int r23 = r11.hashCode()
            switch(r23) {
                case -1711564334: goto L_0x00a0;
                case -1332107749: goto L_0x0095;
                case -1251387154: goto L_0x008a;
                case -830665521: goto L_0x007f;
                case 1760745220: goto L_0x0074;
                default: goto L_0x0071;
            }
        L_0x0071:
            r11 = r22
            goto L_0x00aa
        L_0x0074:
            java.lang.String r4 = "Super_SlowMotion_BGM"
            boolean r4 = r11.equals(r4)
            if (r4 != 0) goto L_0x007d
            goto L_0x0071
        L_0x007d:
            r11 = 4
            goto L_0x00aa
        L_0x007f:
            java.lang.String r4 = "Super_SlowMotion_Deflickering_On"
            boolean r4 = r11.equals(r4)
            if (r4 != 0) goto L_0x0088
            goto L_0x0071
        L_0x0088:
            r11 = 3
            goto L_0x00aa
        L_0x008a:
            java.lang.String r4 = "Super_SlowMotion_Data"
            boolean r4 = r11.equals(r4)
            if (r4 != 0) goto L_0x0093
            goto L_0x0071
        L_0x0093:
            r11 = 2
            goto L_0x00aa
        L_0x0095:
            java.lang.String r4 = "Super_SlowMotion_Edit_Data"
            boolean r4 = r11.equals(r4)
            if (r4 != 0) goto L_0x009e
            goto L_0x0071
        L_0x009e:
            r11 = 1
            goto L_0x00aa
        L_0x00a0:
            java.lang.String r4 = "SlowMotion_Data"
            boolean r4 = r11.equals(r4)
            if (r4 != 0) goto L_0x00a9
            goto L_0x0071
        L_0x00a9:
            r11 = 0
        L_0x00aa:
            switch(r11) {
                case 0: goto L_0x00bc;
                case 1: goto L_0x00ba;
                case 2: goto L_0x00b8;
                case 3: goto L_0x00b6;
                case 4: goto L_0x00b4;
                default: goto L_0x00ad;
            }
        L_0x00ad:
            java.lang.String r0 = "Invalid SEF name"
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r0, r3)
            throw r0
        L_0x00b4:
            r4 = r12
            goto L_0x00bd
        L_0x00b6:
            r4 = r13
            goto L_0x00bd
        L_0x00b8:
            r4 = r14
            goto L_0x00bd
        L_0x00ba:
            r4 = r15
            goto L_0x00bd
        L_0x00bc:
            r4 = r10
        L_0x00bd:
            int r5 = r5 + r7
            int r8 = r8.Wja3o2vx62
            int r8 = r8 - r5
            if (r4 == r10) goto L_0x00d6
            if (r4 == r14) goto L_0x00d2
            if (r4 == r12) goto L_0x00d2
            if (r4 == r15) goto L_0x00d2
            if (r4 != r13) goto L_0x00cc
            goto L_0x00d2
        L_0x00cc:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x00d2:
            r4 = r33
        L_0x00d4:
            r3 = 1
            goto L_0x0148
        L_0x00d6:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.String r5 = r9.OooOOO(r8, r6)
            oOOO0O0O.o0Ooo0oO.OooOo0 r6 = ASTERISK_SPLITTER
            java.util.List r5 = r6.BsUTWEAMAI(r5)
            r6 = 0
        L_0x00e6:
            int r8 = r5.size()
            if (r6 >= r8) goto L_0x013d
            oOOO0O0O.o0Ooo0oO.OooOo0 r8 = COLON_SPLITTER
            java.lang.Object r11 = r5.get(r6)
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            java.util.List r8 = r8.BsUTWEAMAI(r11)
            int r11 = r8.size()
            r7 = 3
            if (r11 != r7) goto L_0x0138
            r7 = 0
            java.lang.Object r11 = r8.get(r7)     // Catch:{ NumberFormatException -> 0x0132 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ NumberFormatException -> 0x0132 }
            long r25 = java.lang.Long.parseLong(r11)     // Catch:{ NumberFormatException -> 0x0132 }
            r7 = 1
            java.lang.Object r18 = r8.get(r7)     // Catch:{ NumberFormatException -> 0x0132 }
            java.lang.String r18 = (java.lang.String) r18     // Catch:{ NumberFormatException -> 0x0132 }
            long r27 = java.lang.Long.parseLong(r18)     // Catch:{ NumberFormatException -> 0x0132 }
            r7 = 2
            java.lang.Object r8 = r8.get(r7)     // Catch:{ NumberFormatException -> 0x0132 }
            java.lang.String r8 = (java.lang.String) r8     // Catch:{ NumberFormatException -> 0x0132 }
            int r7 = java.lang.Integer.parseInt(r8)     // Catch:{ NumberFormatException -> 0x0132 }
            r8 = 1
            int r7 = r7 - r8
            int r29 = r8 << r7
            com.google.android.exoplayer2.metadata.mp4.SlowMotionData$Segment r7 = new com.google.android.exoplayer2.metadata.mp4.SlowMotionData$Segment     // Catch:{ NumberFormatException -> 0x0132 }
            r24 = r7
            r24.<init>(r25, r27, r29)     // Catch:{ NumberFormatException -> 0x0132 }
            r4.add(r7)     // Catch:{ NumberFormatException -> 0x0132 }
            int r6 = r6 + r8
            r7 = 8
            goto L_0x00e6
        L_0x0132:
            r0 = move-exception
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r3, r0)
            throw r0
        L_0x0138:
            com.google.android.exoplayer2.ParserException r0 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r3, r3)
            throw r0
        L_0x013d:
            com.google.android.exoplayer2.metadata.mp4.SlowMotionData r3 = new com.google.android.exoplayer2.metadata.mp4.SlowMotionData
            r3.<init>(r4)
            r4 = r33
            r4.add(r3)
            goto L_0x00d4
        L_0x0148:
            int r0 = r0 + r3
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 8
            goto L_0x0042
        L_0x0151:
            r5 = 0
            r2.HISPj7KHQ7 = r5
            goto L_0x021a
        L_0x0157:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>()
            throw r0
        L_0x015d:
            long r3 = r31.getLength()
            int r5 = r1.tailLength
            int r5 = r5 + -20
            oOOO0O0O.o0Oo0Oo.OooOoo0 r6 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r6.<init>((int) r5)
            byte[] r7 = r6.DxDJysLV5r()
            r8 = 0
            r0.readFully(r7, r8, r5)
            r7 = 0
        L_0x0173:
            int r0 = r5 / 12
            if (r7 >= r0) goto L_0x01ae
            r0 = 2
            r6.OooOoo0(r0)
            short r0 = r6.OooO0o()
            if (r0 == r10) goto L_0x0190
            if (r0 == r14) goto L_0x0190
            if (r0 == r12) goto L_0x0190
            if (r0 == r15) goto L_0x0190
            if (r0 == r13) goto L_0x0190
            r0 = 8
            r6.OooOoo0(r0)
        L_0x018e:
            r0 = 1
            goto L_0x01aa
        L_0x0190:
            int r0 = r1.tailLength
            long r8 = (long) r0
            long r8 = r3 - r8
            int r0 = r6.OooO0Oo()
            long r10 = (long) r0
            long r8 = r8 - r10
            int r0 = r6.OooO0Oo()
            java.util.List<oOOO0O0O.o0OOoOOO.OooOO0> r10 = r1.dataReferences
            oOOO0O0O.o0OOoOOO.OooOO0 r11 = new oOOO0O0O.o0OOoOOO.OooOO0
            r11.<init>(r8, r0)
            r10.add(r11)
            goto L_0x018e
        L_0x01aa:
            int r7 = r7 + r0
            r10 = 2192(0x890, float:3.072E-42)
            goto L_0x0173
        L_0x01ae:
            java.util.List<oOOO0O0O.o0OOoOOO.OooOO0> r0 = r1.dataReferences
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x01bb
            r3 = 0
            r2.HISPj7KHQ7 = r3
            goto L_0x021a
        L_0x01bb:
            r0 = 3
            r1.readerState = r0
            java.util.List<oOOO0O0O.o0OOoOOO.OooOO0> r0 = r1.dataReferences
            r3 = 0
            java.lang.Object r0 = r0.get(r3)
            oOOO0O0O.o0OOoOOO.OooOO0 r0 = (oOOO0O0O.o0OOoOOO.C4395OooOO0) r0
            long r3 = r0.HISPj7KHQ7
            r2.HISPj7KHQ7 = r3
            goto L_0x021a
        L_0x01cc:
            r3 = r6
            oOOO0O0O.o0Oo0Oo.OooOoo0 r4 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r5 = 8
            r4.<init>((int) r5)
            byte[] r6 = r4.DxDJysLV5r()
            r0.readFully(r6, r3, r5)
            int r3 = r4.OooO0Oo()
            int r3 = r3 + r5
            r1.tailLength = r3
            int r3 = r4.OooO00o()
            r4 = 1397048916(0x53454654, float:8.4728847E11)
            if (r3 == r4) goto L_0x01f0
            r3 = 0
            r2.HISPj7KHQ7 = r3
            goto L_0x021a
        L_0x01f0:
            long r3 = r31.getPosition()
            int r0 = r1.tailLength
            int r0 = r0 + -12
            long r5 = (long) r0
            long r3 = r3 - r5
            r2.HISPj7KHQ7 = r3
            r0 = 2
            r1.readerState = r0
            goto L_0x021a
        L_0x0200:
            r3 = 0
            long r5 = r31.getLength()
            r7 = -1
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 == 0) goto L_0x0215
            r7 = 8
            int r0 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r0 >= 0) goto L_0x0213
            goto L_0x0215
        L_0x0213:
            long r3 = r5 - r7
        L_0x0215:
            r2.HISPj7KHQ7 = r3
            r0 = 1
            r1.readerState = r0
        L_0x021a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOOO.C4396OooOO0O.HISPj7KHQ7(oOOO0O0O.o0OOo0oO.OooO0oO, oOOO0O0O.o0OOo0oO.OooOOoo, java.util.List):void");
    }

    public final void Wja3o2vx62() {
        this.dataReferences.clear();
        this.readerState = 0;
    }
}
