package oOOO0O0O.o00OOO;

import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o00O000.OooOO0O;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2182OooOOO;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;

public final class OyIbF7L6XB implements OooO0O0 {
    private static final int CORE_HEADER_SIZE = 18;
    private static final int STATE_FINDING_EXTSS_HEADER_SIZE = 2;
    private static final int STATE_FINDING_SYNC = 0;
    private static final int STATE_FINDING_UHD_HEADER_SIZE = 4;
    private static final int STATE_READING_CORE_HEADER = 1;
    private static final int STATE_READING_EXTSS_HEADER = 3;
    private static final int STATE_READING_SAMPLE = 6;
    private static final int STATE_READING_UHD_HEADER = 5;
    private int bytesRead;
    private int extensionSubstreamHeaderSize = -1;
    private Wja3o2vx62 format;
    private String formatId;
    private int frameType;
    private final C1913OooOOOo headerScratchBytes;
    private final String language;
    private C2210OoooO00 output;
    private final int roleFlags;
    private long sampleDurationUs;
    private int sampleSize;
    private int state = 0;
    private int syncBytes;
    private long timeUs = C.TIME_UNSET;
    private final AtomicInteger uhdAudioChunkId = new AtomicInteger();
    private int uhdHeaderSize = -1;

    public OyIbF7L6XB(String str, int i, int i2) {
        this.headerScratchBytes = new C1913OooOOOo(new byte[i2]);
        this.language = str;
        this.roleFlags = i;
    }

    public final void BsUTWEAMAI(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        oooo0o.HISPj7KHQ7();
        this.formatId = oooo0o.Wja3o2vx62();
        this.output = oooOOo.track(oooo0o.eyd3OXAZgV(), 1);
    }

    public final void DxDJysLV5r(boolean z) {
    }

    public final boolean HISPj7KHQ7(C1913OooOOOo oooOOOo, byte[] bArr, int i) {
        int min = Math.min(oooOOOo.HISPj7KHQ7(), i - this.bytesRead);
        oooOOOo.OooO00o(bArr, this.bytesRead, min);
        int i2 = this.bytesRead + min;
        this.bytesRead = i2;
        return i2 == i;
    }

    public final void R7N8DF4OVS(C2182OooOOO oooOOO) {
        int i;
        int i2 = oooOOO.Wja3o2vx62;
        if (i2 != -2147483647 && (i = oooOOO.eyd3OXAZgV) != -1) {
            Wja3o2vx62 wja3o2vx62 = this.format;
            String str = oooOOO.HISPj7KHQ7;
            if (wja3o2vx62 == null || i != wja3o2vx62.OooOOoo || i2 != wja3o2vx62.OooOo00 || !C1919OooOo0o.HISPj7KHQ7(str, wja3o2vx62.OooO0o0)) {
                Wja3o2vx62 wja3o2vx622 = this.format;
                OooOO0O oooOO0O = wja3o2vx622 == null ? new OooOO0O() : new OooOO0O(wja3o2vx622);
                oooOO0O.OoooO0(this.formatId);
                oooOO0O.OooooOo(str);
                oooOO0O.OooOooo(i);
                oooOO0O.Oooooo0(i2);
                oooOO0O.o000oOoO(this.language);
                oooOO0O.OooooO0(this.roleFlags);
                Wja3o2vx62 wja3o2vx623 = new Wja3o2vx62(oooOO0O);
                this.format = wja3o2vx623;
                this.output.Wja3o2vx62(wja3o2vx623);
            }
        }
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:100:0x0271, code lost:
        r2 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:101:0x0272, code lost:
        r0.frameType = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:103:0x0276, code lost:
        r2 = r0.headerScratchBytes.DxDJysLV5r();
        r3 = r0.syncBytes;
        r2[0] = (byte) ((r3 >> 24) & 255);
        r2[1] = (byte) ((r3 >> 16) & 255);
        r2[2] = (byte) ((r3 >> 8) & 255);
        r2[3] = (byte) (r3 & 255);
        r0.bytesRead = 4;
        r0.syncBytes = 0;
        r2 = r0.frameType;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:104:0x02a0, code lost:
        if (r2 == 3) goto L_0x02af;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:105:0x02a2, code lost:
        if (r2 != 4) goto L_0x02a5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:106:0x02a5, code lost:
        if (r2 != 1) goto L_0x02ab;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:107:0x02a7, code lost:
        r0.state = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:108:0x02ab, code lost:
        r0.state = 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:109:0x02af, code lost:
        r0.state = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:0x0225, code lost:
        if (r24.HISPj7KHQ7() <= 0) goto L_0x0009;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:76:0x0227, code lost:
        r2 = r0.syncBytes << 8;
        r0.syncBytes = r2;
        r2 = r2 | r24.OooOOo();
        r0.syncBytes = r2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:0x0236, code lost:
        if (r2 == 2147385345) goto L_0x0271;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:79:0x023b, code lost:
        if (r2 == -25230976) goto L_0x0271;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:81:0x0240, code lost:
        if (r2 == 536864768) goto L_0x0271;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:83:0x0245, code lost:
        if (r2 != -14745368) goto L_0x0248;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:85:0x024b, code lost:
        if (r2 == 1683496997) goto L_0x026f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:87:0x0250, code lost:
        if (r2 != 622876772) goto L_0x0253;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:89:0x0256, code lost:
        if (r2 == 1078008818) goto L_0x026d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:91:0x025b, code lost:
        if (r2 != -233094848) goto L_0x025e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:93:0x0261, code lost:
        if (r2 == 1908687592) goto L_0x026b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:95:0x0266, code lost:
        if (r2 != -398277519) goto L_0x0269;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:96:0x0269, code lost:
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:97:0x026b, code lost:
        r2 = 4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:98:0x026d, code lost:
        r2 = 3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:99:0x026f, code lost:
        r2 = 2;
     */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x01cd  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x01d5  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01f4  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o00O00O.C1913OooOOOo r24) {
        /*
            r23 = this;
            r0 = r23
            r1 = r24
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.output
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r2)
        L_0x0009:
            int r2 = r24.HISPj7KHQ7()
            if (r2 <= 0) goto L_0x02b3
            int r2 = r0.state
            r3 = 8
            r4 = 12
            r5 = 7
            r6 = 5
            r9 = 2
            r10 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            r12 = 6
            r13 = 3
            r14 = 4
            r15 = 1
            r7 = 0
            switch(r2) {
                case 0: goto L_0x0221;
                case 1: goto L_0x014e;
                case 2: goto L_0x0121;
                case 3: goto L_0x00e6;
                case 4: goto L_0x00b9;
                case 5: goto L_0x0078;
                case 6: goto L_0x002b;
                default: goto L_0x0025;
            }
        L_0x0025:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x002b:
            int r2 = r24.HISPj7KHQ7()
            int r3 = r0.sampleSize
            int r4 = r0.bytesRead
            int r3 = r3 - r4
            int r2 = java.lang.Math.min(r2, r3)
            oOOO0O0O.o00O0OoO.OoooO00 r3 = r0.output
            r3.eyd3OXAZgV(r1, r2, r7)
            int r3 = r0.bytesRead
            int r3 = r3 + r2
            r0.bytesRead = r3
            int r2 = r0.sampleSize
            if (r3 != r2) goto L_0x0009
            long r2 = r0.timeUs
            int r2 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r2 == 0) goto L_0x004e
            r2 = r15
            goto L_0x004f
        L_0x004e:
            r2 = r7
        L_0x004f:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r2)
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.output
            long r3 = r0.timeUs
            int r5 = r0.frameType
            if (r5 != r14) goto L_0x005d
            r19 = r7
            goto L_0x005f
        L_0x005d:
            r19 = r15
        L_0x005f:
            int r5 = r0.sampleSize
            r21 = 0
            r22 = 0
            r16 = r2
            r17 = r3
            r20 = r5
            r16.HISPj7KHQ7(r17, r19, r20, r21, r22)
            long r2 = r0.timeUs
            long r4 = r0.sampleDurationUs
            long r2 = r2 + r4
            r0.timeUs = r2
            r0.state = r7
            goto L_0x0009
        L_0x0078:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            int r3 = r0.uhdHeaderSize
            boolean r2 = r0.HISPj7KHQ7(r1, r2, r3)
            if (r2 == 0) goto L_0x0009
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            java.util.concurrent.atomic.AtomicInteger r3 = r0.uhdAudioChunkId
            oOOO0O0O.o00O0OoO.OooOOO r2 = oOOO0O0O.o00O0OoO.C2184OooOOOO.DxDJysLV5r(r2, r3)
            int r3 = r0.frameType
            if (r3 != r13) goto L_0x0099
            r0.R7N8DF4OVS(r2)
        L_0x0099:
            int r3 = r2.DxDJysLV5r
            r0.sampleSize = r3
            long r2 = r2.BsUTWEAMAI
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 != 0) goto L_0x00a5
            r2 = 0
        L_0x00a5:
            r0.sampleDurationUs = r2
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            r2.OooOooO(r7)
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.output
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.headerScratchBytes
            int r4 = r0.uhdHeaderSize
            r2.eyd3OXAZgV(r3, r4, r7)
            r0.state = r12
            goto L_0x0009
        L_0x00b9:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            boolean r2 = r0.HISPj7KHQ7(r1, r2, r12)
            if (r2 == 0) goto L_0x0009
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            int r2 = oOOO0O0O.o00O0OoO.C2184OooOOOO.BsUTWEAMAI(r2)
            r0.uhdHeaderSize = r2
            int r3 = r0.bytesRead
            if (r3 <= r2) goto L_0x00e2
            int r2 = r3 - r2
            int r3 = r3 - r2
            r0.bytesRead = r3
            int r3 = r24.BsUTWEAMAI()
            int r3 = r3 - r2
            r1.OooOooO(r3)
        L_0x00e2:
            r0.state = r6
            goto L_0x0009
        L_0x00e6:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            int r3 = r0.extensionSubstreamHeaderSize
            boolean r2 = r0.HISPj7KHQ7(r1, r2, r3)
            if (r2 == 0) goto L_0x0009
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            oOOO0O0O.o00O0OoO.OooOOO r2 = oOOO0O0O.o00O0OoO.C2184OooOOOO.eyd3OXAZgV(r2)
            r0.R7N8DF4OVS(r2)
            int r3 = r2.DxDJysLV5r
            r0.sampleSize = r3
            long r2 = r2.BsUTWEAMAI
            int r4 = (r2 > r10 ? 1 : (r2 == r10 ? 0 : -1))
            if (r4 != 0) goto L_0x010d
            r2 = 0
        L_0x010d:
            r0.sampleDurationUs = r2
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            r2.OooOooO(r7)
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.output
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.headerScratchBytes
            int r4 = r0.extensionSubstreamHeaderSize
            r2.eyd3OXAZgV(r3, r4, r7)
            r0.state = r12
            goto L_0x0009
        L_0x0121:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            boolean r2 = r0.HISPj7KHQ7(r1, r2, r5)
            if (r2 == 0) goto L_0x0009
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            oOOO0O0O.o00O00O.OooOOOO r2 = oOOO0O0O.o00O0OoO.C2184OooOOOO.HISPj7KHQ7(r2)
            r5 = 42
            r2.OooO0oO(r5)
            boolean r5 = r2.cWbN6pumKk()
            if (r5 == 0) goto L_0x0143
            r3 = r4
        L_0x0143:
            int r2 = r2.SJowARcXwM(r3)
            int r2 = r2 + r15
            r0.extensionSubstreamHeaderSize = r2
            r0.state = r13
            goto L_0x0009
        L_0x014e:
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            r8 = 18
            boolean r2 = r0.HISPj7KHQ7(r1, r2, r8)
            if (r2 == 0) goto L_0x0009
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            androidx.media3.common.Wja3o2vx62 r10 = r0.format
            if (r10 != 0) goto L_0x0177
            java.lang.String r10 = r0.formatId
            java.lang.String r11 = r0.language
            int r8 = r0.roleFlags
            androidx.media3.common.Wja3o2vx62 r8 = oOOO0O0O.o00O0OoO.C2184OooOOOO.Wja3o2vx62(r10, r11, r8, r2)
            r0.format = r8
            oOOO0O0O.o00O0OoO.OoooO00 r10 = r0.output
            r10.Wja3o2vx62(r8)
        L_0x0177:
            byte r8 = r2[r7]
            r10 = 31
            r11 = -1
            r7 = -2
            if (r8 == r7) goto L_0x01be
            if (r8 == r11) goto L_0x01ab
            if (r8 == r10) goto L_0x0196
            byte r3 = r2[r6]
            r3 = r3 & r13
            int r3 = r3 << r4
            byte r4 = r2[r12]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << r14
            r3 = r3 | r4
            byte r4 = r2[r5]
        L_0x018f:
            r4 = r4 & 240(0xf0, float:3.36E-43)
            int r4 = r4 >> r14
            r3 = r3 | r4
            int r3 = r3 + r15
            r4 = 0
            goto L_0x01cb
        L_0x0196:
            byte r18 = r2[r12]
            r13 = r18 & 3
            int r4 = r13 << 12
            byte r13 = r2[r5]
            r13 = r13 & 255(0xff, float:3.57E-43)
            int r13 = r13 << r14
            r4 = r4 | r13
            byte r3 = r2[r3]
            r3 = r3 & 60
            int r3 = r3 >> r9
            r3 = r3 | r4
        L_0x01a8:
            int r3 = r3 + r15
            r4 = r15
            goto L_0x01cb
        L_0x01ab:
            byte r3 = r2[r5]
            r3 = r3 & r13
            int r3 = r3 << r4
            byte r4 = r2[r12]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << r14
            r3 = r3 | r4
            r4 = 9
            byte r4 = r2[r4]
            r4 = r4 & 60
            int r4 = r4 >> r9
            r3 = r3 | r4
            goto L_0x01a8
        L_0x01be:
            byte r3 = r2[r14]
            r3 = r3 & r13
            int r3 = r3 << r4
            byte r4 = r2[r5]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << r14
            r3 = r3 | r4
            byte r4 = r2[r12]
            goto L_0x018f
        L_0x01cb:
            if (r4 == 0) goto L_0x01d1
            int r3 = r3 * 16
            int r3 = r3 / 14
        L_0x01d1:
            r0.sampleSize = r3
            if (r8 == r7) goto L_0x01f4
            if (r8 == r11) goto L_0x01ed
            if (r8 == r10) goto L_0x01e4
            byte r3 = r2[r14]
            r3 = r3 & r15
            int r3 = r3 << r12
            byte r2 = r2[r6]
        L_0x01df:
            r2 = r2 & 252(0xfc, float:3.53E-43)
        L_0x01e1:
            int r2 = r2 >> r9
            r2 = r2 | r3
            goto L_0x01fb
        L_0x01e4:
            byte r3 = r2[r6]
            r3 = r3 & r5
            int r3 = r3 << r14
            byte r2 = r2[r12]
        L_0x01ea:
            r2 = r2 & 60
            goto L_0x01e1
        L_0x01ed:
            byte r3 = r2[r14]
            r3 = r3 & r5
            int r3 = r3 << r14
            byte r2 = r2[r5]
            goto L_0x01ea
        L_0x01f4:
            byte r3 = r2[r6]
            r3 = r3 & r15
            int r3 = r3 << r12
            byte r2 = r2[r14]
            goto L_0x01df
        L_0x01fb:
            int r2 = r2 + r15
            int r2 = r2 * 32
            long r2 = (long) r2
            androidx.media3.common.Wja3o2vx62 r4 = r0.format
            int r4 = r4.OooOo00
            long r2 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOoO(r4, r2)
            int r2 = com.google.common.primitives.HISPj7KHQ7.Wja3o2vx62(r2)
            long r2 = (long) r2
            r0.sampleDurationUs = r2
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            r3 = 0
            r2.OooOooO(r3)
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.output
            oOOO0O0O.o00O00O.OooOOOo r4 = r0.headerScratchBytes
            r5 = 18
            r2.eyd3OXAZgV(r4, r5, r3)
            r0.state = r12
            goto L_0x0009
        L_0x0221:
            int r2 = r24.HISPj7KHQ7()
            if (r2 <= 0) goto L_0x0009
            int r2 = r0.syncBytes
            int r2 = r2 << r3
            r0.syncBytes = r2
            int r4 = r24.OooOOo()
            r2 = r2 | r4
            r0.syncBytes = r2
            r4 = 2147385345(0x7ffe8001, float:NaN)
            if (r2 == r4) goto L_0x0271
            r4 = -25230976(0xfffffffffe7f0180, float:-8.474023E37)
            if (r2 == r4) goto L_0x0271
            r4 = 536864768(0x1fffe800, float:1.0838051E-19)
            if (r2 == r4) goto L_0x0271
            r4 = -14745368(0xffffffffff1f00e8, float:-2.1135196E38)
            if (r2 != r4) goto L_0x0248
            goto L_0x0271
        L_0x0248:
            r4 = 1683496997(0x64582025, float:1.5947252E22)
            if (r2 == r4) goto L_0x026f
            r4 = 622876772(0x25205864, float:1.3907736E-16)
            if (r2 != r4) goto L_0x0253
            goto L_0x026f
        L_0x0253:
            r4 = 1078008818(0x40411bf2, float:3.0173306)
            if (r2 == r4) goto L_0x026d
            r4 = -233094848(0xfffffffff21b4140, float:-3.0751398E30)
            if (r2 != r4) goto L_0x025e
            goto L_0x026d
        L_0x025e:
            r4 = 1908687592(0x71c442e8, float:1.9436783E30)
            if (r2 == r4) goto L_0x026b
            r4 = -398277519(0xffffffffe842c471, float:-3.6790512E24)
            if (r2 != r4) goto L_0x0269
            goto L_0x026b
        L_0x0269:
            r2 = 0
            goto L_0x0272
        L_0x026b:
            r2 = r14
            goto L_0x0272
        L_0x026d:
            r2 = r13
            goto L_0x0272
        L_0x026f:
            r2 = r9
            goto L_0x0272
        L_0x0271:
            r2 = r15
        L_0x0272:
            r0.frameType = r2
            if (r2 == 0) goto L_0x0221
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            int r3 = r0.syncBytes
            int r4 = r3 >> 24
            r4 = r4 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r4
            r5 = 0
            r2[r5] = r4
            int r4 = r3 >> 16
            r4 = r4 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r4
            r2[r15] = r4
            int r4 = r3 >> 8
            r4 = r4 & 255(0xff, float:3.57E-43)
            byte r4 = (byte) r4
            r2[r9] = r4
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r2[r13] = r3
            r0.bytesRead = r14
            r2 = 0
            r0.syncBytes = r2
            int r2 = r0.frameType
            if (r2 == r13) goto L_0x02af
            if (r2 != r14) goto L_0x02a5
            goto L_0x02af
        L_0x02a5:
            if (r2 != r15) goto L_0x02ab
            r0.state = r15
            goto L_0x0009
        L_0x02ab:
            r0.state = r9
            goto L_0x0009
        L_0x02af:
            r0.state = r14
            goto L_0x0009
        L_0x02b3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.OyIbF7L6XB.Wja3o2vx62(oOOO0O0O.o00O00O.OooOOOo):void");
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.timeUs = j;
    }

    public final void seek() {
        this.state = 0;
        this.bytesRead = 0;
        this.syncBytes = 0;
        this.timeUs = C.TIME_UNSET;
        this.uhdAudioChunkId.set(0);
    }
}
