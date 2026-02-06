package oOOO0O0O.o0OOoo0;

import oOOO0O0O.o0OOo0oO.C4316OooO0o;
import oOOO0O0O.o0OOo0oO.C4318OooO0oO;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;

/* renamed from: oOOO0O0O.o0OOoo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4468DxDJysLV5r implements C4316OooO0o {
    private static final int STATE_READING_FILE_TYPE = 0;
    private static final int STATE_READING_FORMAT = 2;
    private static final int STATE_READING_RF64_SAMPLE_DATA_SIZE = 1;
    private static final int STATE_READING_SAMPLE_DATA = 4;
    private static final int STATE_SKIPPING_TO_SAMPLE_DATA = 3;
    private static final String TAG = "WavExtractor";
    private static final int TARGET_SAMPLES_PER_SECOND = 10;
    private long dataEndPosition = -1;
    private int dataStartPosition = -1;
    private C4319OooO0oo extractorOutput;
    private C4471Wja3o2vx62 outputWriter;
    private long rf64SampleDataSize = -1;
    private int state = 0;
    private C4336OooOoO0 trackOutput;

    public final boolean DxDJysLV5r(C4318OooO0oO oooO0oO) {
        return C4470R7N8DF4OVS.HISPj7KHQ7(oooO0oO);
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo) {
        this.extractorOutput = oooO0oo;
        this.trackOutput = oooO0oo.track(0, 1);
        oooO0oo.endTracks();
    }

    /* JADX WARNING: Removed duplicated region for block: B:57:0x0195  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x01ad  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int eyd3OXAZgV(oOOO0O0O.o0OOo0oO.C4318OooO0oO r26, oOOO0O0O.o0OOo0oO.C4329OooOOoo r27) {
        /*
            r25 = this;
            r0 = r25
            r1 = r26
            oOOO0O0O.o0OOo0oO.OooOoO0 r2 = r0.trackOutput
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r2)
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            int r2 = r0.state
            r3 = -1
            r4 = 4
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x01f1
            r7 = 8
            r8 = 2
            r9 = -1
            if (r2 == r5) goto L_0x01c0
            r11 = 3
            if (r2 == r8) goto L_0x00cf
            if (r2 == r11) goto L_0x0047
            if (r2 != r4) goto L_0x0041
            long r7 = r0.dataEndPosition
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 == 0) goto L_0x0028
            goto L_0x0029
        L_0x0028:
            r5 = r6
        L_0x0029:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r5)
            long r4 = r0.dataEndPosition
            long r7 = r26.getPosition()
            long r4 = r4 - r7
            oOOO0O0O.o0OOoo0.Wja3o2vx62 r2 = r0.outputWriter
            r2.getClass()
            boolean r1 = r2.eyd3OXAZgV(r1, r4)
            if (r1 == 0) goto L_0x003f
            goto L_0x0040
        L_0x003f:
            r3 = r6
        L_0x0040:
            return r3
        L_0x0041:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0047:
            r26.resetPeekPosition()
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r2.<init>((int) r7)
            r3 = 1684108385(0x64617461, float:1.6635614E22)
            oOOO0O0O.o00OOOO0.R7N8DF4OVS r2 = oOOO0O0O.o0OOoo0.C4470R7N8DF4OVS.Wja3o2vx62(r3, r1, r2)
            r1.skipFully(r7)
            long r7 = r26.getPosition()
            java.lang.Long r3 = java.lang.Long.valueOf(r7)
            long r7 = r2.Wja3o2vx62
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            android.util.Pair r2 = android.util.Pair.create(r3, r2)
            java.lang.Object r3 = r2.first
            java.lang.Long r3 = (java.lang.Long) r3
            int r3 = r3.intValue()
            r0.dataStartPosition = r3
            java.lang.Object r2 = r2.second
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
            long r7 = r0.rf64SampleDataSize
            int r5 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r5 == 0) goto L_0x008d
            r11 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r5 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r5 != 0) goto L_0x008d
            r2 = r7
        L_0x008d:
            int r5 = r0.dataStartPosition
            long r7 = (long) r5
            long r7 = r7 + r2
            r0.dataEndPosition = r7
            long r1 = r26.getLength()
            int r3 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r3 == 0) goto L_0x00c0
            long r7 = r0.dataEndPosition
            int r3 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r3 <= 0) goto L_0x00c0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "Data exceeds input length: "
            r3.<init>(r5)
            long r7 = r0.dataEndPosition
            r3.append(r7)
            java.lang.String r5 = ", "
            r3.append(r5)
            r3.append(r1)
            java.lang.String r3 = r3.toString()
            java.lang.String r5 = "WavExtractor"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r5, r3)
            r0.dataEndPosition = r1
        L_0x00c0:
            oOOO0O0O.o0OOoo0.Wja3o2vx62 r1 = r0.outputWriter
            r1.getClass()
            int r2 = r0.dataStartPosition
            long r7 = r0.dataEndPosition
            r1.HISPj7KHQ7(r2, r7)
            r0.state = r4
            return r6
        L_0x00cf:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r3 = 16
            r2.<init>((int) r3)
            r7 = 1718449184(0x666d7420, float:2.8033575E23)
            oOOO0O0O.o00OOOO0.R7N8DF4OVS r7 = oOOO0O0O.o0OOoo0.C4470R7N8DF4OVS.Wja3o2vx62(r7, r1, r2)
            long r7 = r7.Wja3o2vx62
            r9 = 16
            int r9 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r9 < 0) goto L_0x00e7
            r9 = r5
            goto L_0x00e8
        L_0x00e7:
            r9 = r6
        L_0x00e8:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r9)
            byte[] r9 = r2.DxDJysLV5r()
            r1.peekFully(r9, r6, r3)
            r2.OooOoOO(r6)
            int r9 = r2.OooO()
            int r14 = r2.OooO()
            int r15 = r2.OooO0oo()
            r2.OooO0oo()
            int r16 = r2.OooO()
            int r2 = r2.OooO()
            int r7 = (int) r7
            int r7 = r7 - r3
            if (r7 <= 0) goto L_0x0118
            byte[] r3 = new byte[r7]
            r1.peekFully(r3, r6, r7)
        L_0x0115:
            r18 = r3
            goto L_0x011b
        L_0x0118:
            byte[] r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.R7N8DF4OVS
            goto L_0x0115
        L_0x011b:
            long r7 = r26.getPeekPosition()
            long r12 = r26.getPosition()
            long r7 = r7 - r12
            int r3 = (int) r7
            r1.skipFully(r3)
            oOOO0O0O.o0OOoo0.BsUTWEAMAI r1 = new oOOO0O0O.o0OOoo0.BsUTWEAMAI
            r12 = r1
            r13 = r9
            r17 = r2
            r12.<init>(r13, r14, r15, r16, r17, r18)
            r3 = 17
            if (r9 != r3) goto L_0x0142
            oOOO0O0O.o0OOoo0.HISPj7KHQ7 r2 = new oOOO0O0O.o0OOoo0.HISPj7KHQ7
            oOOO0O0O.o0OOo0oO.OooO0oo r3 = r0.extractorOutput
            oOOO0O0O.o0OOo0oO.OooOoO0 r4 = r0.trackOutput
            r2.<init>(r3, r4, r1)
            r0.outputWriter = r2
            goto L_0x01aa
        L_0x0142:
            r3 = 6
            if (r9 != r3) goto L_0x015d
            oOOO0O0O.o0OOoo0.eyd3OXAZgV r2 = new oOOO0O0O.o0OOoo0.eyd3OXAZgV
            oOOO0O0O.o0OOo0oO.OooO0oo r3 = r0.extractorOutput
            oOOO0O0O.o0OOo0oO.OooOoO0 r4 = r0.trackOutput
            java.lang.String r23 = "audio/g711-alaw"
            r24 = -1
            r19 = r2
            r20 = r3
            r21 = r4
            r22 = r1
            r19.<init>(r20, r21, r22, r23, r24)
            r0.outputWriter = r2
            goto L_0x01aa
        L_0x015d:
            r3 = 7
            if (r9 != r3) goto L_0x0178
            oOOO0O0O.o0OOoo0.eyd3OXAZgV r2 = new oOOO0O0O.o0OOoo0.eyd3OXAZgV
            oOOO0O0O.o0OOo0oO.OooO0oo r3 = r0.extractorOutput
            oOOO0O0O.o0OOo0oO.OooOoO0 r4 = r0.trackOutput
            java.lang.String r23 = "audio/g711-mlaw"
            r24 = -1
            r19 = r2
            r20 = r3
            r21 = r4
            r22 = r1
            r19.<init>(r20, r21, r22, r23, r24)
            r0.outputWriter = r2
            goto L_0x01aa
        L_0x0178:
            if (r9 == r5) goto L_0x018d
            if (r9 == r11) goto L_0x0184
            r3 = 65534(0xfffe, float:9.1833E-41)
            if (r9 == r3) goto L_0x018d
            r24 = r6
            goto L_0x0193
        L_0x0184:
            r3 = 32
            if (r2 != r3) goto L_0x0189
            goto L_0x018a
        L_0x0189:
            r4 = r6
        L_0x018a:
            r24 = r4
            goto L_0x0193
        L_0x018d:
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OooO(r2)
            r24 = r2
        L_0x0193:
            if (r24 == 0) goto L_0x01ad
            oOOO0O0O.o0OOoo0.eyd3OXAZgV r2 = new oOOO0O0O.o0OOoo0.eyd3OXAZgV
            oOOO0O0O.o0OOo0oO.OooO0oo r3 = r0.extractorOutput
            oOOO0O0O.o0OOo0oO.OooOoO0 r4 = r0.trackOutput
            java.lang.String r23 = "audio/raw"
            r19 = r2
            r20 = r3
            r21 = r4
            r22 = r1
            r19.<init>(r20, r21, r22, r23, r24)
            r0.outputWriter = r2
        L_0x01aa:
            r0.state = r11
            return r6
        L_0x01ad:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Unsupported WAV format type: "
            r1.<init>(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForUnsupportedContainerFeature(r1)
            throw r1
        L_0x01c0:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = new oOOO0O0O.o0Oo0Oo.OooOoo0
            r2.<init>((int) r7)
            oOOO0O0O.o00OOOO0.R7N8DF4OVS r3 = oOOO0O0O.o00OOOO0.R7N8DF4OVS.Wja3o2vx62(r1, r2)
            int r4 = r3.HISPj7KHQ7
            r5 = 1685272116(0x64733634, float:1.7945858E22)
            if (r4 == r5) goto L_0x01d4
            r26.resetPeekPosition()
            goto L_0x01ec
        L_0x01d4:
            r1.advancePeekPosition(r7)
            r2.OooOoOO(r6)
            byte[] r4 = r2.DxDJysLV5r()
            r1.peekFully(r4, r6, r7)
            long r9 = r2.OooO0o0()
            long r2 = r3.Wja3o2vx62
            int r2 = (int) r2
            int r2 = r2 + r7
            r1.skipFully(r2)
        L_0x01ec:
            r0.rf64SampleDataSize = r9
            r0.state = r8
            return r6
        L_0x01f1:
            long r7 = r26.getPosition()
            r9 = 0
            int r2 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r2 != 0) goto L_0x01fd
            r2 = r5
            goto L_0x01fe
        L_0x01fd:
            r2 = r6
        L_0x01fe:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0Oo(r2)
            int r2 = r0.dataStartPosition
            if (r2 == r3) goto L_0x020b
            r1.skipFully(r2)
            r0.state = r4
            goto L_0x0220
        L_0x020b:
            boolean r2 = oOOO0O0O.o0OOoo0.C4470R7N8DF4OVS.HISPj7KHQ7(r26)
            if (r2 == 0) goto L_0x0221
            long r2 = r26.getPeekPosition()
            long r7 = r26.getPosition()
            long r2 = r2 - r7
            int r2 = (int) r2
            r1.skipFully(r2)
            r0.state = r5
        L_0x0220:
            return r6
        L_0x0221:
            java.lang.String r1 = "Unsupported or unrecognized wav file type."
            r2 = 0
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r1, r2)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0.C4468DxDJysLV5r.eyd3OXAZgV(oOOO0O0O.o0OOo0oO.OooO0oO, oOOO0O0O.o0OOo0oO.OooOOoo):int");
    }

    public final void release() {
    }

    public final void seek(long j, long j2) {
        this.state = j == 0 ? 0 : 4;
        C4471Wja3o2vx62 wja3o2vx62 = this.outputWriter;
        if (wja3o2vx62 != null) {
            wja3o2vx62.Wja3o2vx62(j2);
        }
    }
}
