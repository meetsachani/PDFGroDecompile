package oOOO0O0O.o00OOO;

import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0OoO.C2181OooOO0o;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;

public final class cWbN6pumKk implements OooO0O0 {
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
    private final OooOOOO adtsScratch = new OooOOOO(new byte[7], 7);
    private int bytesRead = 0;
    private int currentFrameVersion;
    private C2210OoooO00 currentOutput;
    private long currentSampleDuration;
    private final boolean exposeId3;
    private int firstFrameSampleRateIndex = -1;
    private int firstFrameVersion = -1;
    private String formatId;
    private boolean foundFirstFrame;
    private boolean hasCrc;
    private boolean hasOutputFormat;
    private final C1913OooOOOo id3HeaderBuffer = new C1913OooOOOo(Arrays.copyOf(ID3_IDENTIFIER, 10));
    private C2210OoooO00 id3Output;
    private final String language;
    private int matchState = 256;
    private C2210OoooO00 output;
    private final int roleFlags;
    private long sampleDurationUs = C.TIME_UNSET;
    private int sampleSize;
    private int state = 0;
    private long timeUs = C.TIME_UNSET;

    public cWbN6pumKk(int i, String str, boolean z) {
        this.exposeId3 = z;
        this.language = str;
        this.roleFlags = i;
    }

    public final void BsUTWEAMAI(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        oooo0o.HISPj7KHQ7();
        this.formatId = oooo0o.Wja3o2vx62();
        C2210OoooO00 track = oooOOo.track(oooo0o.eyd3OXAZgV(), 1);
        this.output = track;
        this.currentOutput = track;
        if (this.exposeId3) {
            oooo0o.HISPj7KHQ7();
            C2210OoooO00 track2 = oooOOo.track(oooo0o.eyd3OXAZgV(), 5);
            this.id3Output = track2;
            OooOO0O oooOO0O = new OooOO0O();
            oooOO0O.OoooO0(oooo0o.Wja3o2vx62());
            oooOO0O.OooooOo(MimeTypes.APPLICATION_ID3);
            track2.Wja3o2vx62(new Wja3o2vx62(oooOO0O));
            return;
        }
        this.id3Output = new C2181OooOO0o();
    }

    public final void DxDJysLV5r(boolean z) {
    }

    public final long HISPj7KHQ7() {
        return this.sampleDurationUs;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:100:0x02d9, code lost:
        r3 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x02da, code lost:
        r0.hasCrc = r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:102:0x02de, code lost:
        if (r0.foundFirstFrame != false) goto L_0x02e5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x02e0, code lost:
        r0.state = 1;
        r0.bytesRead = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x02e5, code lost:
        r0.state = 3;
        r0.bytesRead = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x02ea, code lost:
        r1.OooOooO(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x0249, code lost:
        r11 = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x02cd, code lost:
        r0.currentFrameVersion = (r15 & 8) >> 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x02d5, code lost:
        if ((r15 & 1) != 0) goto L_0x02d9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x02d7, code lost:
        r3 = true;
     */
    /* JADX WARNING: Removed duplicated region for block: B:109:0x02f7  */
    /* JADX WARNING: Removed duplicated region for block: B:121:0x032a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o00O00O.C1913OooOOOo r20) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = 0
            r3 = -1
            r4 = 7
            r5 = 2
            r6 = 1
            oOOO0O0O.o00O0OoO.OoooO00 r7 = r0.output
            r7.getClass()
            int r7 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
        L_0x0010:
            int r7 = r20.HISPj7KHQ7()
            if (r7 <= 0) goto L_0x0341
            int r7 = r0.state
            r8 = 256(0x100, float:3.59E-43)
            r9 = 4
            r10 = 3
            r11 = 13
            if (r7 == 0) goto L_0x01e5
            if (r7 == r6) goto L_0x01a0
            r12 = 10
            if (r7 == r5) goto L_0x015e
            if (r7 == r10) goto L_0x0076
            if (r7 != r9) goto L_0x0070
            int r7 = r20.HISPj7KHQ7()
            int r9 = r0.sampleSize
            int r10 = r0.bytesRead
            int r9 = r9 - r10
            int r7 = java.lang.Math.min(r7, r9)
            oOOO0O0O.o00O0OoO.OoooO00 r9 = r0.currentOutput
            r9.eyd3OXAZgV(r1, r7, r2)
            int r9 = r0.bytesRead
            int r9 = r9 + r7
            r0.bytesRead = r9
            int r7 = r0.sampleSize
            if (r9 != r7) goto L_0x0010
            long r9 = r0.timeUs
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r7 == 0) goto L_0x0052
            r7 = r6
            goto L_0x0053
        L_0x0052:
            r7 = r2
        L_0x0053:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r7)
            oOOO0O0O.o00O0OoO.OoooO00 r9 = r0.currentOutput
            long r10 = r0.timeUs
            int r13 = r0.sampleSize
            r12 = 1
            r14 = 0
            r15 = 0
            r9.HISPj7KHQ7(r10, r12, r13, r14, r15)
            long r9 = r0.timeUs
            long r11 = r0.currentSampleDuration
            long r9 = r9 + r11
            r0.timeUs = r9
            r0.state = r2
            r0.bytesRead = r2
            r0.matchState = r8
            goto L_0x0010
        L_0x0070:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0076:
            boolean r7 = r0.hasCrc
            r8 = 5
            if (r7 == 0) goto L_0x007d
            r7 = r4
            goto L_0x007e
        L_0x007d:
            r7 = r8
        L_0x007e:
            oOOO0O0O.o00O00O.OooOOOO r13 = r0.adtsScratch
            byte[] r13 = r13.HISPj7KHQ7
            int r14 = r20.HISPj7KHQ7()
            int r15 = r0.bytesRead
            int r15 = r7 - r15
            int r14 = java.lang.Math.min(r14, r15)
            int r15 = r0.bytesRead
            r1.OooO00o(r13, r15, r14)
            int r13 = r0.bytesRead
            int r13 = r13 + r14
            r0.bytesRead = r13
            if (r13 != r7) goto L_0x0010
            oOOO0O0O.o00O00O.OooOOOO r7 = r0.adtsScratch
            r7.OooO0o0(r2)
            boolean r7 = r0.hasOutputFormat
            if (r7 != 0) goto L_0x0136
            oOOO0O0O.o00O00O.OooOOOO r7 = r0.adtsScratch
            int r7 = r7.SJowARcXwM(r5)
            int r7 = r7 + r6
            if (r7 == r5) goto L_0x00c5
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r13 = "Detected audio object type: "
            r12.<init>(r13)
            r12.append(r7)
            java.lang.String r7 = ", but assuming AAC LC."
            r12.append(r7)
            java.lang.String r7 = r12.toString()
            java.lang.String r12 = "AdtsReader"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r12, r7)
            r7 = r5
        L_0x00c5:
            oOOO0O0O.o00O00O.OooOOOO r12 = r0.adtsScratch
            r12.OooO0oO(r8)
            oOOO0O0O.o00O00O.OooOOOO r8 = r0.adtsScratch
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
            oOOO0O0O.o00O00O.OooOOOO r7 = new oOOO0O0O.o00O00O.OooOOOO
            r7.<init>(r10, r5)
            oOOO0O0O.o00O0OoO.HISPj7KHQ7 r7 = oOOO0O0O.o00O0OoO.C2217Wja3o2vx62.Wja3o2vx62(r7, r2)
            oOOO0O0O.o00O000.OooOO0O r8 = new oOOO0O0O.o00O000.OooOO0O
            r8.<init>()
            java.lang.String r12 = r0.formatId
            r8.OoooO0(r12)
            java.lang.String r12 = "audio/mp4a-latm"
            r8.OooooOo(r12)
            java.lang.String r12 = r7.eyd3OXAZgV
            r8.Oooo000(r12)
            int r12 = r7.Wja3o2vx62
            r8.OooOooo(r12)
            int r7 = r7.HISPj7KHQ7
            r8.Oooooo0(r7)
            java.util.List r7 = java.util.Collections.singletonList(r10)
            r8.OoooO0O(r7)
            java.lang.String r7 = r0.language
            r8.o000oOoO(r7)
            int r7 = r0.roleFlags
            r8.OooooO0(r7)
            androidx.media3.common.Wja3o2vx62 r7 = new androidx.media3.common.Wja3o2vx62
            r7.<init>(r8)
            int r8 = r7.OooOo00
            long r12 = (long) r8
            r14 = 1024000000(0x3d090000, double:5.059232213E-315)
            long r14 = r14 / r12
            r0.sampleDurationUs = r14
            oOOO0O0O.o00O0OoO.OoooO00 r8 = r0.output
            r8.Wja3o2vx62(r7)
            r0.hasOutputFormat = r6
            goto L_0x013b
        L_0x0136:
            oOOO0O0O.o00O00O.OooOOOO r7 = r0.adtsScratch
            r7.OooO0oO(r12)
        L_0x013b:
            oOOO0O0O.o00O00O.OooOOOO r7 = r0.adtsScratch
            r7.OooO0oO(r9)
            oOOO0O0O.o00O00O.OooOOOO r7 = r0.adtsScratch
            int r7 = r7.SJowARcXwM(r11)
            int r8 = r7 + -7
            boolean r10 = r0.hasCrc
            if (r10 == 0) goto L_0x014e
            int r8 = r7 + -9
        L_0x014e:
            oOOO0O0O.o00O0OoO.OoooO00 r7 = r0.output
            long r10 = r0.sampleDurationUs
            r0.state = r9
            r0.bytesRead = r2
            r0.currentOutput = r7
            r0.currentSampleDuration = r10
            r0.sampleSize = r8
            goto L_0x0010
        L_0x015e:
            oOOO0O0O.o00O00O.OooOOOo r7 = r0.id3HeaderBuffer
            byte[] r7 = r7.DxDJysLV5r()
            int r8 = r20.HISPj7KHQ7()
            int r10 = r0.bytesRead
            int r10 = 10 - r10
            int r8 = java.lang.Math.min(r8, r10)
            int r10 = r0.bytesRead
            r1.OooO00o(r7, r10, r8)
            int r7 = r0.bytesRead
            int r7 = r7 + r8
            r0.bytesRead = r7
            if (r7 != r12) goto L_0x0010
            oOOO0O0O.o00O0OoO.OoooO00 r7 = r0.id3Output
            oOOO0O0O.o00O00O.OooOOOo r8 = r0.id3HeaderBuffer
            r7.eyd3OXAZgV(r8, r12, r2)
            oOOO0O0O.o00O00O.OooOOOo r7 = r0.id3HeaderBuffer
            r8 = 6
            r7.OooOooO(r8)
            oOOO0O0O.o00O0OoO.OoooO00 r7 = r0.id3Output
            oOOO0O0O.o00O00O.OooOOOo r8 = r0.id3HeaderBuffer
            int r8 = r8.OooOOo0()
            int r8 = r8 + r12
            r0.state = r9
            r0.bytesRead = r12
            r0.currentOutput = r7
            r9 = 0
            r0.currentSampleDuration = r9
            r0.sampleSize = r8
            goto L_0x0010
        L_0x01a0:
            int r7 = r20.HISPj7KHQ7()
            if (r7 != 0) goto L_0x01a8
            goto L_0x0010
        L_0x01a8:
            oOOO0O0O.o00O00O.OooOOOO r7 = r0.adtsScratch
            byte[] r7 = r7.HISPj7KHQ7
            byte[] r11 = r20.DxDJysLV5r()
            int r12 = r20.BsUTWEAMAI()
            byte r11 = r11[r12]
            r7[r2] = r11
            oOOO0O0O.o00O00O.OooOOOO r7 = r0.adtsScratch
            r7.OooO0o0(r5)
            oOOO0O0O.o00O00O.OooOOOO r7 = r0.adtsScratch
            int r7 = r7.SJowARcXwM(r9)
            int r9 = r0.firstFrameSampleRateIndex
            if (r9 == r3) goto L_0x01d3
            if (r7 == r9) goto L_0x01d3
            r0.foundFirstFrame = r2
            r0.state = r2
            r0.bytesRead = r2
            r0.matchState = r8
            goto L_0x0010
        L_0x01d3:
            boolean r8 = r0.foundFirstFrame
            if (r8 != 0) goto L_0x01df
            r0.foundFirstFrame = r6
            int r8 = r0.currentFrameVersion
            r0.firstFrameVersion = r8
            r0.firstFrameSampleRateIndex = r7
        L_0x01df:
            r0.state = r10
            r0.bytesRead = r2
            goto L_0x0010
        L_0x01e5:
            byte[] r7 = r20.DxDJysLV5r()
            int r12 = r20.BsUTWEAMAI()
            int r13 = r20.R7N8DF4OVS()
        L_0x01f1:
            if (r12 >= r13) goto L_0x0339
            int r14 = r12 + 1
            byte r15 = r7[r12]
            r8 = r15 & 255(0xff, float:3.57E-43)
            int r10 = r0.matchState
            r4 = 512(0x200, float:7.175E-43)
            if (r10 != r4) goto L_0x02ee
            byte r10 = (byte) r8
            r10 = r10 & 255(0xff, float:3.57E-43)
            r17 = 65280(0xff00, float:9.1477E-41)
            r10 = r17 | r10
            r18 = 65526(0xfff6, float:9.1821E-41)
            r10 = r10 & r18
            r4 = 65520(0xfff0, float:9.1813E-41)
            if (r10 != r4) goto L_0x02ee
            boolean r10 = r0.foundFirstFrame
            if (r10 != 0) goto L_0x02cc
            int r10 = r12 + -1
            r1.OooOooO(r12)
            oOOO0O0O.o00O00O.OooOOOO r4 = r0.adtsScratch
            byte[] r4 = r4.HISPj7KHQ7
            int r11 = r20.HISPj7KHQ7()
            if (r11 >= r6) goto L_0x0226
        L_0x0224:
            goto L_0x02ee
        L_0x0226:
            r1.OooO00o(r4, r2, r6)
            oOOO0O0O.o00O00O.OooOOOO r4 = r0.adtsScratch
            r4.OooO0o0(r9)
            oOOO0O0O.o00O00O.OooOOOO r4 = r0.adtsScratch
            int r4 = r4.SJowARcXwM(r6)
            int r11 = r0.firstFrameVersion
            if (r11 == r3) goto L_0x023b
            if (r4 == r11) goto L_0x023b
            goto L_0x0224
        L_0x023b:
            int r11 = r0.firstFrameSampleRateIndex
            if (r11 == r3) goto L_0x0264
            oOOO0O0O.o00O00O.OooOOOO r11 = r0.adtsScratch
            byte[] r11 = r11.HISPj7KHQ7
            int r3 = r20.HISPj7KHQ7()
            if (r3 >= r6) goto L_0x024c
        L_0x0249:
            r11 = -1
            goto L_0x02cd
        L_0x024c:
            r1.OooO00o(r11, r2, r6)
            oOOO0O0O.o00O00O.OooOOOO r3 = r0.adtsScratch
            r3.OooO0o0(r5)
            oOOO0O0O.o00O00O.OooOOOO r3 = r0.adtsScratch
            int r3 = r3.SJowARcXwM(r9)
            int r11 = r0.firstFrameSampleRateIndex
            if (r3 == r11) goto L_0x0261
        L_0x025e:
            r11 = -1
            goto L_0x02ca
        L_0x0261:
            r1.OooOooO(r14)
        L_0x0264:
            oOOO0O0O.o00O00O.OooOOOO r3 = r0.adtsScratch
            byte[] r3 = r3.HISPj7KHQ7
            int r11 = r20.HISPj7KHQ7()
            if (r11 >= r9) goto L_0x026f
            goto L_0x0249
        L_0x026f:
            r1.OooO00o(r3, r2, r9)
            oOOO0O0O.o00O00O.OooOOOO r3 = r0.adtsScratch
            r11 = 14
            r3.OooO0o0(r11)
            oOOO0O0O.o00O00O.OooOOOO r3 = r0.adtsScratch
            r11 = 13
            int r3 = r3.SJowARcXwM(r11)
            r9 = 7
            if (r3 >= r9) goto L_0x0285
            goto L_0x025e
        L_0x0285:
            byte[] r16 = r20.DxDJysLV5r()
            int r9 = r20.R7N8DF4OVS()
            int r10 = r10 + r3
            if (r10 < r9) goto L_0x0291
            goto L_0x0249
        L_0x0291:
            byte r3 = r16[r10]
            r11 = -1
            if (r3 != r11) goto L_0x02ae
            int r10 = r10 + r6
            if (r10 != r9) goto L_0x029a
            goto L_0x02cd
        L_0x029a:
            byte r3 = r16[r10]
            r9 = r3 & 255(0xff, float:3.57E-43)
            r9 = r17 | r9
            r9 = r9 & r18
            r10 = 65520(0xfff0, float:9.1813E-41)
            if (r9 != r10) goto L_0x02ca
            r3 = r3 & 8
            r9 = 3
            int r3 = r3 >> r9
            if (r3 != r4) goto L_0x02ca
            goto L_0x02cd
        L_0x02ae:
            r4 = 73
            if (r3 == r4) goto L_0x02b3
            goto L_0x02ca
        L_0x02b3:
            int r3 = r10 + 1
            if (r3 != r9) goto L_0x02b8
            goto L_0x02cd
        L_0x02b8:
            byte r3 = r16[r3]
            r4 = 68
            if (r3 == r4) goto L_0x02bf
            goto L_0x02ca
        L_0x02bf:
            int r10 = r10 + r5
            if (r10 != r9) goto L_0x02c3
            goto L_0x02cd
        L_0x02c3:
            byte r3 = r16[r10]
            r4 = 51
            if (r3 != r4) goto L_0x02ca
            goto L_0x02cd
        L_0x02ca:
            r3 = 3
            goto L_0x02f0
        L_0x02cc:
            r11 = r3
        L_0x02cd:
            r3 = r15 & 8
            r4 = 3
            int r3 = r3 >> r4
            r0.currentFrameVersion = r3
            r3 = r15 & 1
            if (r3 != 0) goto L_0x02d9
            r3 = r6
            goto L_0x02da
        L_0x02d9:
            r3 = r2
        L_0x02da:
            r0.hasCrc = r3
            boolean r3 = r0.foundFirstFrame
            if (r3 != 0) goto L_0x02e5
            r0.state = r6
            r0.bytesRead = r2
            goto L_0x02ea
        L_0x02e5:
            r3 = 3
            r0.state = r3
            r0.bytesRead = r2
        L_0x02ea:
            r1.OooOooO(r14)
            goto L_0x033d
        L_0x02ee:
            r11 = r3
            goto L_0x02ca
        L_0x02f0:
            int r4 = r0.matchState
            r8 = r8 | r4
            r9 = 329(0x149, float:4.61E-43)
            if (r8 == r9) goto L_0x032a
            r9 = 511(0x1ff, float:7.16E-43)
            if (r8 == r9) goto L_0x0323
            r9 = 836(0x344, float:1.171E-42)
            if (r8 == r9) goto L_0x031c
            r9 = 1075(0x433, float:1.506E-42)
            if (r8 == r9) goto L_0x030a
            r8 = 256(0x100, float:3.59E-43)
            if (r4 == r8) goto L_0x0330
            r0.matchState = r8
            goto L_0x0331
        L_0x030a:
            r0.state = r5
            byte[] r3 = ID3_IDENTIFIER
            int r3 = r3.length
            r0.bytesRead = r3
            r0.sampleSize = r2
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.id3HeaderBuffer
            r3.OooOooO(r2)
            r1.OooOooO(r14)
            goto L_0x033d
        L_0x031c:
            r8 = 256(0x100, float:3.59E-43)
            r4 = 1024(0x400, float:1.435E-42)
            r0.matchState = r4
            goto L_0x0330
        L_0x0323:
            r4 = 512(0x200, float:7.175E-43)
            r8 = 256(0x100, float:3.59E-43)
            r0.matchState = r4
            goto L_0x0330
        L_0x032a:
            r8 = 256(0x100, float:3.59E-43)
            r4 = 768(0x300, float:1.076E-42)
            r0.matchState = r4
        L_0x0330:
            r12 = r14
        L_0x0331:
            r10 = r3
            r3 = r11
            r4 = 7
            r9 = 4
            r11 = 13
            goto L_0x01f1
        L_0x0339:
            r11 = r3
            r1.OooOooO(r12)
        L_0x033d:
            r3 = r11
            r4 = 7
            goto L_0x0010
        L_0x0341:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.cWbN6pumKk.Wja3o2vx62(oOOO0O0O.o00O00O.OooOOOo):void");
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.timeUs = j;
    }

    public final void seek() {
        this.timeUs = C.TIME_UNSET;
        this.foundFirstFrame = false;
        this.state = 0;
        this.bytesRead = 0;
        this.matchState = 256;
    }
}
