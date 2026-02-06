package oOOO0O0O.o0OOoo0;

import com.facebook.internal.FacebookRequestErrorClassification;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4330OooOo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOoo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4469HISPj7KHQ7 implements C4471Wja3o2vx62 {
    private static final int[] INDEX_TABLE = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] STEP_TABLE = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, FacebookRequestErrorClassification.EC_INVALID_TOKEN, Sdk$SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final C4643OooOoo0 decodedData;
    private final C4319OooO0oo extractorOutput;
    private final Oooo000 format;
    private final int framesPerBlock;
    private final byte[] inputData;
    private long outputFrameCount;
    private int pendingInputBytes;
    private int pendingOutputBytes;
    private long startTimeUs;
    private final int targetSampleSizeFrames;
    private final C4336OooOoO0 trackOutput;
    private final C4467BsUTWEAMAI wavFormat;

    public C4469HISPj7KHQ7(C4319OooO0oo oooO0oo, C4336OooOoO0 oooOoO0, C4467BsUTWEAMAI bsUTWEAMAI) {
        this.extractorOutput = oooO0oo;
        this.trackOutput = oooOoO0;
        this.wavFormat = bsUTWEAMAI;
        int i = bsUTWEAMAI.Wja3o2vx62;
        int max = Math.max(1, i / 10);
        this.targetSampleSizeFrames = max;
        C4643OooOoo0 oooOoo0 = new C4643OooOoo0(bsUTWEAMAI.BsUTWEAMAI);
        oooOoo0.OooO();
        int OooO = oooOoo0.OooO();
        this.framesPerBlock = OooO;
        int i2 = bsUTWEAMAI.HISPj7KHQ7;
        int i3 = bsUTWEAMAI.eyd3OXAZgV;
        int i4 = (((i3 - (i2 * 4)) * 8) / (bsUTWEAMAI.DxDJysLV5r * i2)) + 1;
        if (OooO == i4) {
            int cWbN6pumKk = C4650Oooo0o0.cWbN6pumKk(max, OooO);
            this.inputData = new byte[(cWbN6pumKk * i3)];
            this.decodedData = new C4643OooOoo0(OooO * 2 * i2 * cWbN6pumKk);
            int i5 = ((i3 * i) * 8) / OooO;
            C4166OooOooo oooOooo = new C4166OooOooo();
            oooOooo.OoooOO0(MimeTypes.AUDIO_RAW);
            oooOooo.OooOo0o(i5);
            oooOooo.Oooo(i5);
            oooOooo.Oooo0o(max * 2 * i2);
            oooOooo.OooOo(i2);
            oooOooo.o000oOoO(i);
            oooOooo.Oooo0oo(2);
            this.format = new Oooo000(oooOooo);
            return;
        }
        throw ParserException.createForMalformedContainer("Expected frames per block: " + i4 + "; got: " + OooO, (Throwable) null);
    }

    public final void DxDJysLV5r(int i) {
        long OooOoO0 = this.startTimeUs + C4650Oooo0o0.OooOoO0(this.outputFrameCount, 1000000, (long) this.wavFormat.Wja3o2vx62);
        int i2 = i * 2 * this.wavFormat.HISPj7KHQ7;
        this.trackOutput.HISPj7KHQ7(OooOoO0, 1, i2, this.pendingOutputBytes - i2, (C4330OooOo) null);
        this.outputFrameCount += (long) i;
        this.pendingOutputBytes -= i2;
    }

    public final void HISPj7KHQ7(int i, long j) {
        this.extractorOutput.BsUTWEAMAI(new cWbN6pumKk(this.wavFormat, this.framesPerBlock, (long) i, j));
        this.trackOutput.Wja3o2vx62(this.format);
    }

    public final void Wja3o2vx62(long j) {
        this.pendingInputBytes = 0;
        this.startTimeUs = j;
        this.pendingOutputBytes = 0;
        this.outputFrameCount = 0;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:47)
        	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:81)
        */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0046 A[EDGE_INSN: B:39:0x0046->B:10:0x0046 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:5:0x0026  */
    public final boolean eyd3OXAZgV(oOOO0O0O.o0OOo0oO.C4318OooO0oO r21, long r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            int r3 = r0.targetSampleSizeFrames
            int r4 = r0.pendingOutputBytes
            oOOO0O0O.o0OOoo0.BsUTWEAMAI r5 = r0.wavFormat
            int r5 = r5.HISPj7KHQ7
            int r5 = r5 * 2
            int r4 = r4 / r5
            int r3 = r3 - r4
            int r4 = r0.framesPerBlock
            int r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.cWbN6pumKk(r3, r4)
            oOOO0O0O.o0OOoo0.BsUTWEAMAI r4 = r0.wavFormat
            int r4 = r4.eyd3OXAZgV
            int r3 = r3 * r4
            r4 = 0
            int r4 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r4 != 0) goto L_0x0023
        L_0x0021:
            r4 = 1
            goto L_0x0024
        L_0x0023:
            r4 = 0
        L_0x0024:
            if (r4 != 0) goto L_0x0046
            int r7 = r0.pendingInputBytes
            if (r7 >= r3) goto L_0x0046
            int r7 = r3 - r7
            long r7 = (long) r7
            long r7 = java.lang.Math.min(r7, r1)
            int r7 = (int) r7
            byte[] r8 = r0.inputData
            int r9 = r0.pendingInputBytes
            r10 = r21
            int r7 = r10.read(r8, r9, r7)
            r8 = -1
            if (r7 != r8) goto L_0x0040
            goto L_0x0021
        L_0x0040:
            int r8 = r0.pendingInputBytes
            int r8 = r8 + r7
            r0.pendingInputBytes = r8
            goto L_0x0024
        L_0x0046:
            int r1 = r0.pendingInputBytes
            oOOO0O0O.o0OOoo0.BsUTWEAMAI r2 = r0.wavFormat
            int r2 = r2.eyd3OXAZgV
            int r1 = r1 / r2
            if (r1 <= 0) goto L_0x0155
            byte[] r2 = r0.inputData
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.decodedData
            r7 = 0
        L_0x0054:
            if (r7 >= r1) goto L_0x0117
            r8 = 0
        L_0x0057:
            oOOO0O0O.o0OOoo0.BsUTWEAMAI r9 = r0.wavFormat
            int r9 = r9.HISPj7KHQ7
            if (r8 >= r9) goto L_0x010f
            byte[] r9 = r3.DxDJysLV5r()
            oOOO0O0O.o0OOoo0.BsUTWEAMAI r10 = r0.wavFormat
            int r11 = r10.eyd3OXAZgV
            int r12 = r7 * r11
            int r13 = r8 * 4
            int r13 = r13 + r12
            int r10 = r10.HISPj7KHQ7
            int r12 = r10 * 4
            int r12 = r12 + r13
            int r11 = r11 / r10
            int r11 = r11 + -4
            int r14 = r13 + 1
            byte r14 = r2[r14]
            r14 = r14 & 255(0xff, float:3.57E-43)
            int r14 = r14 << 8
            byte r15 = r2[r13]
            r15 = r15 & 255(0xff, float:3.57E-43)
            r14 = r14 | r15
            short r14 = (short) r14
            int r13 = r13 + 2
            byte r13 = r2[r13]
            r13 = r13 & 255(0xff, float:3.57E-43)
            r15 = 88
            int r13 = java.lang.Math.min(r13, r15)
            int[] r15 = STEP_TABLE
            r15 = r15[r13]
            int r6 = r0.framesPerBlock
            int r6 = r6 * r7
            int r6 = r6 * r10
            int r6 = r6 + r8
            int r6 = r6 * 2
            r5 = r14 & 255(0xff, float:3.57E-43)
            byte r5 = (byte) r5
            r9[r6] = r5
            int r5 = r6 + 1
            r21 = r6
            int r6 = r14 >> 8
            byte r6 = (byte) r6
            r9[r5] = r6
            r6 = r21
            r17 = r4
            r5 = 0
        L_0x00aa:
            int r4 = r11 * 2
            if (r5 >= r4) goto L_0x0107
            int r4 = r5 / 8
            int r18 = r5 / 2
            int r18 = r18 % 4
            int r4 = r4 * r10
            int r4 = r4 * 4
            int r4 = r4 + r12
            int r4 = r4 + r18
            byte r4 = r2[r4]
            r18 = r2
            r2 = r4 & 255(0xff, float:3.57E-43)
            int r19 = r5 % 2
            if (r19 != 0) goto L_0x00c7
            r2 = r4 & 15
            goto L_0x00c9
        L_0x00c7:
            int r2 = r2 >> 4
        L_0x00c9:
            r4 = r2 & 7
            int r4 = r4 * 2
            r16 = 1
            int r4 = r4 + 1
            int r4 = r4 * r15
            int r4 = r4 >> 3
            r15 = r2 & 8
            if (r15 == 0) goto L_0x00d9
            int r4 = -r4
        L_0x00d9:
            int r14 = r14 + r4
            r4 = -32768(0xffffffffffff8000, float:NaN)
            r15 = 32767(0x7fff, float:4.5916E-41)
            int r14 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OyIbF7L6XB(r14, r4, r15)
            int r4 = r10 * 2
            int r6 = r6 + r4
            r4 = r14 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r4
            r9[r6] = r4
            int r4 = r6 + 1
            int r15 = r14 >> 8
            byte r15 = (byte) r15
            r9[r4] = r15
            int[] r4 = INDEX_TABLE
            r2 = r4[r2]
            int r13 = r13 + r2
            int[] r2 = STEP_TABLE
            int r4 = r2.length
            r15 = 1
            int r4 = r4 - r15
            r15 = 0
            int r13 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.OyIbF7L6XB(r13, r15, r4)
            r15 = r2[r13]
            int r5 = r5 + 1
            r2 = r18
            goto L_0x00aa
        L_0x0107:
            r18 = r2
            int r8 = r8 + 1
            r4 = r17
            goto L_0x0057
        L_0x010f:
            r18 = r2
            r17 = r4
            int r7 = r7 + 1
            goto L_0x0054
        L_0x0117:
            r17 = r4
            int r2 = r0.framesPerBlock
            int r2 = r2 * r1
            oOOO0O0O.o0OOoo0.BsUTWEAMAI r4 = r0.wavFormat
            int r4 = r4.HISPj7KHQ7
            int r2 = r2 * 2
            int r2 = r2 * r4
            r4 = 0
            r3.OooOoOO(r4)
            r3.OooOoO(r2)
            int r2 = r0.pendingInputBytes
            oOOO0O0O.o0OOoo0.BsUTWEAMAI r3 = r0.wavFormat
            int r3 = r3.eyd3OXAZgV
            int r1 = r1 * r3
            int r2 = r2 - r1
            r0.pendingInputBytes = r2
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.decodedData
            int r1 = r1.R7N8DF4OVS()
            oOOO0O0O.o0OOo0oO.OooOoO0 r2 = r0.trackOutput
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.decodedData
            r2.DxDJysLV5r(r1, r3)
            int r2 = r0.pendingOutputBytes
            int r2 = r2 + r1
            r0.pendingOutputBytes = r2
            oOOO0O0O.o0OOoo0.BsUTWEAMAI r1 = r0.wavFormat
            int r1 = r1.HISPj7KHQ7
            int r1 = r1 * 2
            int r2 = r2 / r1
            int r1 = r0.targetSampleSizeFrames
            if (r2 < r1) goto L_0x0157
            r0.DxDJysLV5r(r1)
            goto L_0x0157
        L_0x0155:
            r17 = r4
        L_0x0157:
            if (r17 == 0) goto L_0x0167
            int r1 = r0.pendingOutputBytes
            oOOO0O0O.o0OOoo0.BsUTWEAMAI r2 = r0.wavFormat
            int r2 = r2.HISPj7KHQ7
            int r2 = r2 * 2
            int r1 = r1 / r2
            if (r1 <= 0) goto L_0x0167
            r0.DxDJysLV5r(r1)
        L_0x0167:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoo0.C4469HISPj7KHQ7.eyd3OXAZgV(oOOO0O0O.o0OOo0oO.OooO0oO, long):boolean");
    }
}
