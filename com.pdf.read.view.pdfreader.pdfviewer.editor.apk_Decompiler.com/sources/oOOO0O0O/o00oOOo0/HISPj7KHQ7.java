package oOOO0O0O.o00OOOO0;

import androidx.media3.common.ParserException;
import androidx.media3.common.Wja3o2vx62;
import com.facebook.internal.FacebookRequestErrorClassification;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.math.RoundingMode;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;

public final class HISPj7KHQ7 implements Wja3o2vx62 {
    private static final int[] INDEX_TABLE = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] STEP_TABLE = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, FacebookRequestErrorClassification.EC_INVALID_TOKEN, Sdk$SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final C1913OooOOOo decodedData;
    private final C2186OooOOo extractorOutput;
    private final Wja3o2vx62 format;
    private final int framesPerBlock;
    private final byte[] inputData;
    private long outputFrameCount;
    private int pendingInputBytes;
    private int pendingOutputBytes;
    private long startTimeUs;
    private final int targetSampleSizeFrames;
    private final C2210OoooO00 trackOutput;
    private final BsUTWEAMAI wavFormat;

    public HISPj7KHQ7(C2186OooOOo oooOOo, C2210OoooO00 ooooO00, BsUTWEAMAI bsUTWEAMAI) {
        this.extractorOutput = oooOOo;
        this.trackOutput = ooooO00;
        this.wavFormat = bsUTWEAMAI;
        int i = bsUTWEAMAI.Wja3o2vx62;
        int max = Math.max(1, i / 10);
        this.targetSampleSizeFrames = max;
        C1913OooOOOo oooOOOo = new C1913OooOOOo(bsUTWEAMAI.BsUTWEAMAI);
        oooOOOo.OooOO0O();
        int OooOO0O = oooOOOo.OooOO0O();
        this.framesPerBlock = OooOO0O;
        int i2 = bsUTWEAMAI.HISPj7KHQ7;
        int i3 = bsUTWEAMAI.eyd3OXAZgV;
        int i4 = (((i3 - (i2 * 4)) * 8) / (bsUTWEAMAI.DxDJysLV5r * i2)) + 1;
        if (OooOO0O == i4) {
            int R7N8DF4OVS = C1919OooOo0o.R7N8DF4OVS(max, OooOO0O);
            this.inputData = new byte[(R7N8DF4OVS * i3)];
            this.decodedData = new C1913OooOOOo(OooOO0O * 2 * i2 * R7N8DF4OVS);
            int i5 = ((i3 * i) * 8) / OooOO0O;
            OooOO0O oooOO0O = new OooOO0O();
            oooOO0O.OooooOo(MimeTypes.AUDIO_RAW);
            oooOO0O.OooOooO(i5);
            oooOO0O.OoooOoo(i5);
            oooOO0O.OoooOOO(max * 2 * i2);
            oooOO0O.OooOooo(i2);
            oooOO0O.Oooooo0(i);
            oooOO0O.OoooOoO(2);
            this.format = new Wja3o2vx62(oooOO0O);
            return;
        }
        throw ParserException.createForMalformedContainer("Expected frames per block: " + i4 + "; got: " + OooOO0O, (Throwable) null);
    }

    public final void DxDJysLV5r(int i) {
        long j = this.startTimeUs;
        long j2 = this.outputFrameCount;
        long j3 = (long) this.wavFormat.Wja3o2vx62;
        int i2 = C1919OooOo0o.HISPj7KHQ7;
        long OooOoo0 = j + C1919OooOo0o.OooOoo0(j2, 1000000, j3, RoundingMode.FLOOR);
        int i3 = i * 2 * this.wavFormat.HISPj7KHQ7;
        this.trackOutput.HISPj7KHQ7(OooOoo0, 1, i3, this.pendingOutputBytes - i3, (C2199Oooo) null);
        this.outputFrameCount += (long) i;
        this.pendingOutputBytes -= i3;
    }

    public final void HISPj7KHQ7(int i, long j) {
        this.extractorOutput.SJowARcXwM(new SJowARcXwM(this.wavFormat, this.framesPerBlock, (long) i, j));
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
    public final boolean eyd3OXAZgV(oOOO0O0O.o00O0OoO.C2187OooOOo0 r21, long r22) {
        /*
            r20 = this;
            r0 = r20
            r1 = r22
            int r3 = r0.targetSampleSizeFrames
            int r4 = r0.pendingOutputBytes
            oOOO0O0O.o00OOOO0.BsUTWEAMAI r5 = r0.wavFormat
            int r5 = r5.HISPj7KHQ7
            int r5 = r5 * 2
            int r4 = r4 / r5
            int r3 = r3 - r4
            int r4 = r0.framesPerBlock
            int r3 = oOOO0O0O.o00O00O.C1919OooOo0o.R7N8DF4OVS(r3, r4)
            oOOO0O0O.o00OOOO0.BsUTWEAMAI r4 = r0.wavFormat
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
            oOOO0O0O.o00OOOO0.BsUTWEAMAI r2 = r0.wavFormat
            int r2 = r2.eyd3OXAZgV
            int r1 = r1 / r2
            if (r1 <= 0) goto L_0x0156
            byte[] r2 = r0.inputData
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.decodedData
            r7 = 0
        L_0x0054:
            if (r7 >= r1) goto L_0x0117
            r8 = 0
        L_0x0057:
            oOOO0O0O.o00OOOO0.BsUTWEAMAI r9 = r0.wavFormat
            int r9 = r9.HISPj7KHQ7
            if (r8 >= r9) goto L_0x010f
            byte[] r9 = r3.DxDJysLV5r()
            oOOO0O0O.o00OOOO0.BsUTWEAMAI r10 = r0.wavFormat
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
            int r14 = oOOO0O0O.o00O00O.C1919OooOo0o.SJowARcXwM(r14, r4, r15)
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
            int r13 = oOOO0O0O.o00O00O.C1919OooOo0o.SJowARcXwM(r13, r15, r4)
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
            oOOO0O0O.o00OOOO0.BsUTWEAMAI r4 = r0.wavFormat
            int r4 = r4.HISPj7KHQ7
            int r2 = r2 * 2
            int r2 = r2 * r4
            r4 = 0
            r3.OooOooO(r4)
            r3.OooOoo(r2)
            int r2 = r0.pendingInputBytes
            oOOO0O0O.o00OOOO0.BsUTWEAMAI r3 = r0.wavFormat
            int r3 = r3.eyd3OXAZgV
            int r1 = r1 * r3
            int r2 = r2 - r1
            r0.pendingInputBytes = r2
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.decodedData
            int r1 = r1.R7N8DF4OVS()
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.trackOutput
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.decodedData
            r4 = 0
            r2.eyd3OXAZgV(r3, r1, r4)
            int r2 = r0.pendingOutputBytes
            int r2 = r2 + r1
            r0.pendingOutputBytes = r2
            oOOO0O0O.o00OOOO0.BsUTWEAMAI r1 = r0.wavFormat
            int r1 = r1.HISPj7KHQ7
            int r1 = r1 * 2
            int r2 = r2 / r1
            int r1 = r0.targetSampleSizeFrames
            if (r2 < r1) goto L_0x0158
            r0.DxDJysLV5r(r1)
            goto L_0x0158
        L_0x0156:
            r17 = r4
        L_0x0158:
            if (r17 == 0) goto L_0x0168
            int r1 = r0.pendingOutputBytes
            oOOO0O0O.o00OOOO0.BsUTWEAMAI r2 = r0.wavFormat
            int r2 = r2.HISPj7KHQ7
            int r2 = r2 * 2
            int r1 = r1 / r2
            if (r1 <= 0) goto L_0x0168
            r0.DxDJysLV5r(r1)
        L_0x0168:
            return r17
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOOO0.HISPj7KHQ7.eyd3OXAZgV(oOOO0O0O.o00O0OoO.OooOOo0, long):boolean");
    }
}
