package oOOO0O0O.o0OOoOo;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import oOOO0O0O.o0OOo0O.C4166OooOooo;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4317OooO0o0;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C4447R7N8DF4OVS implements C4411OooO00o {
    private static final int CRC_SIZE = 2;
    private static final int HEADER_SIZE = 5;
    private static final int ID3_HEADER_SIZE = 10;
    private static final byte[] ID3_IDENTIFIER = {73, 68, 51};
    private static final int ID3_SIZE_OFFSET = 6;
    private static final int MATCH_STATE_FF = 512;
    private static final int MATCH_STATE_I = 768;
    private static final int MATCH_STATE_ID = 1024;
    private static final int MATCH_STATE_START = 256;
    private static final int MATCH_STATE_VALUE_SHIFT = 8;
    private static final int STATE_CHECKING_ADTS_HEADER = 1;
    private static final int STATE_FINDING_SAMPLE = 0;
    private static final int STATE_READING_ADTS_HEADER = 3;
    private static final int STATE_READING_ID3_HEADER = 2;
    private static final int STATE_READING_SAMPLE = 4;
    private static final String TAG = "AdtsReader";
    private static final int VERSION_UNSET = -1;
    private final C4641OooOoOO adtsScratch = new C4641OooOoOO(new byte[7], 7);
    private int bytesRead = 0;
    private int currentFrameVersion;
    private C4336OooOoO0 currentOutput;
    private long currentSampleDuration;
    private final boolean exposeId3;
    private int firstFrameSampleRateIndex = -1;
    private int firstFrameVersion = -1;
    private String formatId;
    private boolean foundFirstFrame;
    private boolean hasCrc;
    private boolean hasOutputFormat;
    private final C4643OooOoo0 id3HeaderBuffer = new C4643OooOoo0(Arrays.copyOf(ID3_IDENTIFIER, 10));
    private C4336OooOoO0 id3Output;
    @Nullable
    private final String language;
    private int matchState = 256;
    private C4336OooOoO0 output;
    private long sampleDurationUs = C.TIME_UNSET;
    private int sampleSize;
    private int state = 0;
    private long timeUs = C.TIME_UNSET;

    public C4447R7N8DF4OVS(boolean z, String str) {
        this.exposeId3 = z;
        this.language = str;
    }

    public final long DxDJysLV5r() {
        return this.sampleDurationUs;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x02cc, code lost:
        r0.hasCrc = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02d0, code lost:
        if (r0.foundFirstFrame != false) goto L_0x02d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x02d2, code lost:
        r0.state = 1;
        r0.bytesRead = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x02d7, code lost:
        r0.state = 3;
        r0.bytesRead = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x02dc, code lost:
        r1.OooOoOO(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x023b, code lost:
        r11 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x02bf, code lost:
        r0.currentFrameVersion = (r15 & 8) >> 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x02c7, code lost:
        if ((r15 & 1) != 0) goto L_0x02cb;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x02c9, code lost:
        r3 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x02cb, code lost:
        r3 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:108:0x02e9  */
    /* JADX WARNING: Removed duplicated region for block: B:120:0x031c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = 0
            r3 = -1
            r4 = 7
            r5 = 2
            r6 = 1
            oOOO0O0O.o0OOo0oO.OooOoO0 r7 = r0.output
            r7.getClass()
            int r7 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
        L_0x0010:
            int r7 = r21.HISPj7KHQ7()
            if (r7 <= 0) goto L_0x0333
            int r7 = r0.state
            r8 = 256(0x100, float:3.59E-43)
            r9 = 4
            r10 = 3
            r11 = 13
            if (r7 == 0) goto L_0x01d7
            if (r7 == r6) goto L_0x0192
            r12 = 10
            if (r7 == r5) goto L_0x0150
            if (r7 == r10) goto L_0x006d
            if (r7 != r9) goto L_0x0067
            int r7 = r21.HISPj7KHQ7()
            int r9 = r0.sampleSize
            int r10 = r0.bytesRead
            int r9 = r9 - r10
            int r7 = java.lang.Math.min(r7, r9)
            oOOO0O0O.o0OOo0oO.OooOoO0 r9 = r0.currentOutput
            r9.DxDJysLV5r(r7, r1)
            int r9 = r0.bytesRead
            int r9 = r9 + r7
            r0.bytesRead = r9
            int r14 = r0.sampleSize
            if (r9 != r14) goto L_0x0010
            long r11 = r0.timeUs
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r11 > r9 ? 1 : (r11 == r9 ? 0 : -1))
            if (r7 == 0) goto L_0x0060
            oOOO0O0O.o0OOo0oO.OooOoO0 r10 = r0.currentOutput
            r13 = 1
            r15 = 0
            r16 = 0
            r10.HISPj7KHQ7(r11, r13, r14, r15, r16)
            long r9 = r0.timeUs
            long r11 = r0.currentSampleDuration
            long r9 = r9 + r11
            r0.timeUs = r9
        L_0x0060:
            r0.state = r2
            r0.bytesRead = r2
            r0.matchState = r8
            goto L_0x0010
        L_0x0067:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x006d:
            boolean r7 = r0.hasCrc
            r8 = 5
            if (r7 == 0) goto L_0x0074
            r7 = r4
            goto L_0x0075
        L_0x0074:
            r7 = r8
        L_0x0075:
            oOOO0O0O.o0Oo0Oo.OooOoOO r13 = r0.adtsScratch
            byte[] r13 = r13.HISPj7KHQ7
            int r14 = r21.HISPj7KHQ7()
            int r15 = r0.bytesRead
            int r15 = r7 - r15
            int r14 = java.lang.Math.min(r14, r15)
            int r15 = r0.bytesRead
            r1.OyIbF7L6XB(r13, r15, r14)
            int r13 = r0.bytesRead
            int r13 = r13 + r14
            r0.bytesRead = r13
            if (r13 != r7) goto L_0x0010
            oOOO0O0O.o0Oo0Oo.OooOoOO r7 = r0.adtsScratch
            r7.OooO0OO(r2)
            boolean r7 = r0.hasOutputFormat
            if (r7 != 0) goto L_0x0128
            oOOO0O0O.o0Oo0Oo.OooOoOO r7 = r0.adtsScratch
            int r7 = r7.SJowARcXwM(r5)
            int r7 = r7 + r6
            if (r7 == r5) goto L_0x00bc
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Detected audio object type: "
            r12.<init>(r13)
            r12.append(r7)
            java.lang.String r7 = ", but assuming AAC LC."
            r12.append(r7)
            java.lang.String r7 = r12.toString()
            java.lang.String r12 = "AdtsReader"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r12, r7)
            r7 = r5
        L_0x00bc:
            oOOO0O0O.o0Oo0Oo.OooOoOO r12 = r0.adtsScratch
            r12.OooO0o0(r8)
            oOOO0O0O.o0Oo0Oo.OooOoOO r8 = r0.adtsScratch
            int r8 = r8.SJowARcXwM(r10)
            int r12 = r0.firstFrameSampleRateIndex
            int r7 = r7 << r10
            r7 = r7 & 248(0xf8, float:3.48E-43)
            int r13 = r12 >> 1
            r13 = r13 & r4
            r7 = r7 | r13
            byte r7 = (byte) r7
            int r12 = r12 << r4
            r12 = r12 & 128(0x80, float:1.794E-43)
            int r8 = r8 << r10
            r8 = r8 & 120(0x78, float:1.68E-43)
            r8 = r8 | r12
            byte r8 = (byte) r8
            byte[] r10 = new byte[r5]
            r10[r2] = r7
            r10[r6] = r8
            oOOO0O0O.o0Oo0Oo.OooOoOO r7 = new oOOO0O0O.o0Oo0Oo.OooOoOO
            r7.<init>(r10, r5)
            oOOO0O0O.o00O0OoO.HISPj7KHQ7 r7 = oOOO0O0O.o0OOo0Oo.C4228HISPj7KHQ7.Wja3o2vx62(r7, r2)
            oOOO0O0O.o0OOo0O.OooOooo r8 = new oOOO0O0O.o0OOo0O.OooOooo
            r8.<init>()
            java.lang.String r12 = r0.formatId
            r8.Oooo0(r12)
            java.lang.String r12 = "audio/mp4a-latm"
            r8.OoooOO0(r12)
            java.lang.String r12 = r7.eyd3OXAZgV
            r8.OooOoO0(r12)
            int r12 = r7.Wja3o2vx62
            r8.OooOo(r12)
            int r7 = r7.HISPj7KHQ7
            r8.o000oOoO(r7)
            java.util.List r7 = java.util.Collections.singletonList(r10)
            r8.Oooo0O0(r7)
            java.lang.String r7 = r0.language
            r8.Oooo0o0(r7)
            oOOO0O0O.o0OOo0O.Oooo000 r7 = new oOOO0O0O.o0OOo0O.Oooo000
            r7.<init>(r8)
            int r8 = r7.o000O0
            long r12 = (long) r8
            r14 = 1024000000(0x3d090000, double:5.059232213E-315)
            long r14 = r14 / r12
            r0.sampleDurationUs = r14
            oOOO0O0O.o0OOo0oO.OooOoO0 r8 = r0.output
            r8.Wja3o2vx62(r7)
            r0.hasOutputFormat = r6
            goto L_0x012d
        L_0x0128:
            oOOO0O0O.o0Oo0Oo.OooOoOO r7 = r0.adtsScratch
            r7.OooO0o0(r12)
        L_0x012d:
            oOOO0O0O.o0Oo0Oo.OooOoOO r7 = r0.adtsScratch
            r7.OooO0o0(r9)
            oOOO0O0O.o0Oo0Oo.OooOoOO r7 = r0.adtsScratch
            int r7 = r7.SJowARcXwM(r11)
            int r8 = r7 + -7
            boolean r10 = r0.hasCrc
            if (r10 == 0) goto L_0x0140
            int r8 = r7 + -9
        L_0x0140:
            oOOO0O0O.o0OOo0oO.OooOoO0 r7 = r0.output
            long r10 = r0.sampleDurationUs
            r0.state = r9
            r0.bytesRead = r2
            r0.currentOutput = r7
            r0.currentSampleDuration = r10
            r0.sampleSize = r8
            goto L_0x0010
        L_0x0150:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = r0.id3HeaderBuffer
            byte[] r7 = r7.DxDJysLV5r()
            int r8 = r21.HISPj7KHQ7()
            int r10 = r0.bytesRead
            int r10 = 10 - r10
            int r8 = java.lang.Math.min(r8, r10)
            int r10 = r0.bytesRead
            r1.OyIbF7L6XB(r7, r10, r8)
            int r7 = r0.bytesRead
            int r7 = r7 + r8
            r0.bytesRead = r7
            if (r7 != r12) goto L_0x0010
            oOOO0O0O.o0OOo0oO.OooOoO0 r7 = r0.id3Output
            oOOO0O0O.o0Oo0Oo.OooOoo0 r8 = r0.id3HeaderBuffer
            r7.DxDJysLV5r(r12, r8)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = r0.id3HeaderBuffer
            r8 = 6
            r7.OooOoOO(r8)
            oOOO0O0O.o0OOo0oO.OooOoO0 r7 = r0.id3Output
            oOOO0O0O.o0Oo0Oo.OooOoo0 r8 = r0.id3HeaderBuffer
            int r8 = r8.OooOOOO()
            int r8 = r8 + r12
            r0.state = r9
            r0.bytesRead = r12
            r0.currentOutput = r7
            r9 = 0
            r0.currentSampleDuration = r9
            r0.sampleSize = r8
            goto L_0x0010
        L_0x0192:
            int r7 = r21.HISPj7KHQ7()
            if (r7 != 0) goto L_0x019a
            goto L_0x0010
        L_0x019a:
            oOOO0O0O.o0Oo0Oo.OooOoOO r7 = r0.adtsScratch
            byte[] r7 = r7.HISPj7KHQ7
            byte[] r11 = r21.DxDJysLV5r()
            int r12 = r21.BsUTWEAMAI()
            byte r11 = r11[r12]
            r7[r2] = r11
            oOOO0O0O.o0Oo0Oo.OooOoOO r7 = r0.adtsScratch
            r7.OooO0OO(r5)
            oOOO0O0O.o0Oo0Oo.OooOoOO r7 = r0.adtsScratch
            int r7 = r7.SJowARcXwM(r9)
            int r9 = r0.firstFrameSampleRateIndex
            if (r9 == r3) goto L_0x01c5
            if (r7 == r9) goto L_0x01c5
            r0.foundFirstFrame = r2
            r0.state = r2
            r0.bytesRead = r2
            r0.matchState = r8
            goto L_0x0010
        L_0x01c5:
            boolean r8 = r0.foundFirstFrame
            if (r8 != 0) goto L_0x01d1
            r0.foundFirstFrame = r6
            int r8 = r0.currentFrameVersion
            r0.firstFrameVersion = r8
            r0.firstFrameSampleRateIndex = r7
        L_0x01d1:
            r0.state = r10
            r0.bytesRead = r2
            goto L_0x0010
        L_0x01d7:
            byte[] r7 = r21.DxDJysLV5r()
            int r12 = r21.BsUTWEAMAI()
            int r13 = r21.R7N8DF4OVS()
        L_0x01e3:
            if (r12 >= r13) goto L_0x032b
            int r14 = r12 + 1
            byte r15 = r7[r12]
            r8 = r15 & 255(0xff, float:3.57E-43)
            int r10 = r0.matchState
            r4 = 512(0x200, float:7.175E-43)
            if (r10 != r4) goto L_0x02e0
            byte r10 = (byte) r8
            r10 = r10 & 255(0xff, float:3.57E-43)
            r18 = 65280(0xff00, float:9.1477E-41)
            r10 = r18 | r10
            r19 = 65526(0xfff6, float:9.1821E-41)
            r10 = r10 & r19
            r4 = 65520(0xfff0, float:9.1813E-41)
            if (r10 != r4) goto L_0x02e0
            boolean r10 = r0.foundFirstFrame
            if (r10 != 0) goto L_0x02be
            int r10 = r12 + -1
            r1.OooOoOO(r12)
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.adtsScratch
            byte[] r4 = r4.HISPj7KHQ7
            int r11 = r21.HISPj7KHQ7()
            if (r11 >= r6) goto L_0x0218
        L_0x0216:
            goto L_0x02e0
        L_0x0218:
            r1.OyIbF7L6XB(r4, r2, r6)
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.adtsScratch
            r4.OooO0OO(r9)
            oOOO0O0O.o0Oo0Oo.OooOoOO r4 = r0.adtsScratch
            int r4 = r4.SJowARcXwM(r6)
            int r11 = r0.firstFrameVersion
            if (r11 == r3) goto L_0x022d
            if (r4 == r11) goto L_0x022d
            goto L_0x0216
        L_0x022d:
            int r11 = r0.firstFrameSampleRateIndex
            if (r11 == r3) goto L_0x0256
            oOOO0O0O.o0Oo0Oo.OooOoOO r11 = r0.adtsScratch
            byte[] r11 = r11.HISPj7KHQ7
            int r3 = r21.HISPj7KHQ7()
            if (r3 >= r6) goto L_0x023e
        L_0x023b:
            r11 = -1
            goto L_0x02bf
        L_0x023e:
            r1.OyIbF7L6XB(r11, r2, r6)
            oOOO0O0O.o0Oo0Oo.OooOoOO r3 = r0.adtsScratch
            r3.OooO0OO(r5)
            oOOO0O0O.o0Oo0Oo.OooOoOO r3 = r0.adtsScratch
            int r3 = r3.SJowARcXwM(r9)
            int r11 = r0.firstFrameSampleRateIndex
            if (r3 == r11) goto L_0x0253
        L_0x0250:
            r11 = -1
            goto L_0x02bc
        L_0x0253:
            r1.OooOoOO(r14)
        L_0x0256:
            oOOO0O0O.o0Oo0Oo.OooOoOO r3 = r0.adtsScratch
            byte[] r3 = r3.HISPj7KHQ7
            int r11 = r21.HISPj7KHQ7()
            if (r11 >= r9) goto L_0x0261
            goto L_0x023b
        L_0x0261:
            r1.OyIbF7L6XB(r3, r2, r9)
            oOOO0O0O.o0Oo0Oo.OooOoOO r3 = r0.adtsScratch
            r11 = 14
            r3.OooO0OO(r11)
            oOOO0O0O.o0Oo0Oo.OooOoOO r3 = r0.adtsScratch
            r11 = 13
            int r3 = r3.SJowARcXwM(r11)
            r9 = 7
            if (r3 >= r9) goto L_0x0277
            goto L_0x0250
        L_0x0277:
            byte[] r17 = r21.DxDJysLV5r()
            int r9 = r21.R7N8DF4OVS()
            int r10 = r10 + r3
            if (r10 < r9) goto L_0x0283
            goto L_0x023b
        L_0x0283:
            byte r3 = r17[r10]
            r11 = -1
            if (r3 != r11) goto L_0x02a0
            int r10 = r10 + r6
            if (r10 != r9) goto L_0x028c
            goto L_0x02bf
        L_0x028c:
            byte r3 = r17[r10]
            r9 = r3 & 255(0xff, float:3.57E-43)
            r9 = r18 | r9
            r9 = r9 & r19
            r10 = 65520(0xfff0, float:9.1813E-41)
            if (r9 != r10) goto L_0x02bc
            r3 = r3 & 8
            r9 = 3
            int r3 = r3 >> r9
            if (r3 != r4) goto L_0x02bc
            goto L_0x02bf
        L_0x02a0:
            r4 = 73
            if (r3 == r4) goto L_0x02a5
            goto L_0x02bc
        L_0x02a5:
            int r3 = r10 + 1
            if (r3 != r9) goto L_0x02aa
            goto L_0x02bf
        L_0x02aa:
            byte r3 = r17[r3]
            r4 = 68
            if (r3 == r4) goto L_0x02b1
            goto L_0x02bc
        L_0x02b1:
            int r10 = r10 + r5
            if (r10 != r9) goto L_0x02b5
            goto L_0x02bf
        L_0x02b5:
            byte r3 = r17[r10]
            r4 = 51
            if (r3 != r4) goto L_0x02bc
            goto L_0x02bf
        L_0x02bc:
            r3 = 3
            goto L_0x02e2
        L_0x02be:
            r11 = r3
        L_0x02bf:
            r3 = r15 & 8
            r4 = 3
            int r3 = r3 >> r4
            r0.currentFrameVersion = r3
            r3 = r15 & 1
            if (r3 != 0) goto L_0x02cb
            r3 = r6
            goto L_0x02cc
        L_0x02cb:
            r3 = r2
        L_0x02cc:
            r0.hasCrc = r3
            boolean r3 = r0.foundFirstFrame
            if (r3 != 0) goto L_0x02d7
            r0.state = r6
            r0.bytesRead = r2
            goto L_0x02dc
        L_0x02d7:
            r3 = 3
            r0.state = r3
            r0.bytesRead = r2
        L_0x02dc:
            r1.OooOoOO(r14)
            goto L_0x032f
        L_0x02e0:
            r11 = r3
            goto L_0x02bc
        L_0x02e2:
            int r4 = r0.matchState
            r8 = r8 | r4
            r9 = 329(0x149, float:4.61E-43)
            if (r8 == r9) goto L_0x031c
            r9 = 511(0x1ff, float:7.16E-43)
            if (r8 == r9) goto L_0x0315
            r9 = 836(0x344, float:1.171E-42)
            if (r8 == r9) goto L_0x030e
            r9 = 1075(0x433, float:1.506E-42)
            if (r8 == r9) goto L_0x02fc
            r8 = 256(0x100, float:3.59E-43)
            if (r4 == r8) goto L_0x0322
            r0.matchState = r8
            goto L_0x0323
        L_0x02fc:
            r0.state = r5
            byte[] r3 = ID3_IDENTIFIER
            int r3 = r3.length
            r0.bytesRead = r3
            r0.sampleSize = r2
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.id3HeaderBuffer
            r3.OooOoOO(r2)
            r1.OooOoOO(r14)
            goto L_0x032f
        L_0x030e:
            r8 = 256(0x100, float:3.59E-43)
            r4 = 1024(0x400, float:1.435E-42)
            r0.matchState = r4
            goto L_0x0322
        L_0x0315:
            r4 = 512(0x200, float:7.175E-43)
            r8 = 256(0x100, float:3.59E-43)
            r0.matchState = r4
            goto L_0x0322
        L_0x031c:
            r8 = 256(0x100, float:3.59E-43)
            r4 = 768(0x300, float:1.076E-42)
            r0.matchState = r4
        L_0x0322:
            r12 = r14
        L_0x0323:
            r10 = r3
            r3 = r11
            r4 = 7
            r9 = 4
            r11 = 13
            goto L_0x01e3
        L_0x032b:
            r11 = r3
            r1.OooOoOO(r12)
        L_0x032f:
            r3 = r11
            r4 = 7
            goto L_0x0010
        L_0x0333:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4447R7N8DF4OVS.HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.OooOoo0):void");
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        oooo0.HISPj7KHQ7();
        this.formatId = oooo0.Wja3o2vx62();
        C4336OooOoO0 track = oooO0oo.track(oooo0.eyd3OXAZgV(), 1);
        this.output = track;
        this.currentOutput = track;
        if (this.exposeId3) {
            oooo0.HISPj7KHQ7();
            C4336OooOoO0 track2 = oooO0oo.track(oooo0.eyd3OXAZgV(), 5);
            this.id3Output = track2;
            C4166OooOooo oooOooo = new C4166OooOooo();
            oooOooo.Oooo0(oooo0.Wja3o2vx62());
            oooOooo.OoooOO0(MimeTypes.APPLICATION_ID3);
            track2.Wja3o2vx62(new Oooo000(oooOooo));
            return;
        }
        this.id3Output = new C4317OooO0o0();
    }

    public final void eyd3OXAZgV(int i, long j) {
        if (j != C.TIME_UNSET) {
            this.timeUs = j;
        }
    }

    public final void packetFinished() {
    }

    public final void seek() {
        this.timeUs = C.TIME_UNSET;
        this.foundFirstFrame = false;
        this.state = 0;
        this.bytesRead = 0;
        this.matchState = 256;
    }
}
