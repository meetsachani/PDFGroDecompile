package oOOO0O0O.o00OOO;

import androidx.media3.common.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.OooOOOO;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;

public final class OooOOO implements OooO0O0 {
    private static final int INITIAL_BUFFER_SIZE = 1024;
    private static final int STATE_FINDING_SYNC_1 = 0;
    private static final int STATE_FINDING_SYNC_2 = 1;
    private static final int STATE_READING_HEADER = 2;
    private static final int STATE_READING_SAMPLE = 3;
    private static final int SYNC_BYTE_FIRST = 86;
    private static final int SYNC_BYTE_SECOND = 224;
    private int audioMuxVersionA;
    private int bytesRead;
    private int channelCount;
    private String codecs;
    private Wja3o2vx62 format;
    private String formatId;
    private int frameLengthType;
    private final String language;
    private int numSubframes;
    private long otherDataLenBits;
    private boolean otherDataPresent;
    private C2210OoooO00 output;
    private final int roleFlags;
    private final OooOOOO sampleBitArray;
    private final C1913OooOOOo sampleDataBuffer;
    private long sampleDurationUs;
    private int sampleRateHz;
    private int sampleSize;
    private int secondHeaderByte;
    private int state;
    private boolean streamMuxRead;
    private long timeUs = C.TIME_UNSET;

    public OooOOO(String str, int i) {
        this.language = str;
        this.roleFlags = i;
        C1913OooOOOo oooOOOo = new C1913OooOOOo(1024);
        this.sampleDataBuffer = oooOOOo;
        byte[] DxDJysLV5r = oooOOOo.DxDJysLV5r();
        this.sampleBitArray = new OooOOOO(DxDJysLV5r, DxDJysLV5r.length);
    }

    public final void BsUTWEAMAI(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        oooo0o.HISPj7KHQ7();
        this.output = oooOOo.track(oooo0o.eyd3OXAZgV(), 1);
        this.formatId = oooo0o.Wja3o2vx62();
    }

    public final void DxDJysLV5r(boolean z) {
    }

    /* JADX WARNING: Code restructure failed: missing block: B:64:0x019c, code lost:
        if (r0.streamMuxRead == false) goto L_0x0209;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o00O00O.C1913OooOOOo r18) {
        /*
            r17 = this;
            r0 = r17
            oOOO0O0O.o00O0OoO.OoooO00 r1 = r0.output
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r1)
        L_0x0007:
            int r1 = r18.HISPj7KHQ7()
            if (r1 <= 0) goto L_0x027b
            int r1 = r0.state
            r2 = 1
            r3 = 86
            if (r1 == 0) goto L_0x026f
            r4 = 2
            r5 = 0
            if (r1 == r2) goto L_0x0257
            r3 = 3
            r6 = 8
            if (r1 == r4) goto L_0x0224
            if (r1 != r3) goto L_0x021e
            int r1 = r18.HISPj7KHQ7()
            int r7 = r0.sampleSize
            int r8 = r0.bytesRead
            int r7 = r7 - r8
            int r1 = java.lang.Math.min(r1, r7)
            oOOO0O0O.o00O00O.OooOOOO r7 = r0.sampleBitArray
            byte[] r7 = r7.HISPj7KHQ7
            int r8 = r0.bytesRead
            r9 = r18
            r9.OooO00o(r7, r8, r1)
            int r7 = r0.bytesRead
            int r7 = r7 + r1
            r0.bytesRead = r7
            int r1 = r0.sampleSize
            if (r7 != r1) goto L_0x0007
            oOOO0O0O.o00O00O.OooOOOO r1 = r0.sampleBitArray
            r1.OooO0o0(r5)
            oOOO0O0O.o00O00O.OooOOOO r1 = r0.sampleBitArray
            boolean r7 = r1.cWbN6pumKk()
            r8 = 0
            if (r7 != 0) goto L_0x019a
            r0.streamMuxRead = r2
            int r7 = r1.SJowARcXwM(r2)
            if (r7 != r2) goto L_0x005b
            int r10 = r1.SJowARcXwM(r2)
            goto L_0x005c
        L_0x005b:
            r10 = r5
        L_0x005c:
            r0.audioMuxVersionA = r10
            if (r10 != 0) goto L_0x0195
            if (r7 != r2) goto L_0x006b
            int r10 = r1.SJowARcXwM(r4)
            int r10 = r10 + r2
            int r10 = r10 * r6
            r1.SJowARcXwM(r10)
        L_0x006b:
            boolean r10 = r1.cWbN6pumKk()
            if (r10 == 0) goto L_0x0190
            r10 = 6
            int r11 = r1.SJowARcXwM(r10)
            r0.numSubframes = r11
            r11 = 4
            int r12 = r1.SJowARcXwM(r11)
            int r13 = r1.SJowARcXwM(r3)
            if (r12 != 0) goto L_0x018b
            if (r13 != 0) goto L_0x018b
            if (r7 != 0) goto L_0x00fd
            int r12 = r1.BsUTWEAMAI()
            int r13 = r1.Wja3o2vx62()
            oOOO0O0O.o00O0OoO.HISPj7KHQ7 r14 = oOOO0O0O.o00O0OoO.C2217Wja3o2vx62.Wja3o2vx62(r1, r2)
            java.lang.String r15 = r14.eyd3OXAZgV
            r0.codecs = r15
            int r15 = r14.HISPj7KHQ7
            r0.sampleRateHz = r15
            int r14 = r14.Wja3o2vx62
            r0.channelCount = r14
            int r14 = r1.Wja3o2vx62()
            int r13 = r13 - r14
            r1.OooO0o0(r12)
            int r12 = r13 + 7
            int r12 = r12 / r6
            byte[] r12 = new byte[r12]
            r1.OyIbF7L6XB(r13, r12)
            oOOO0O0O.o00O000.OooOO0O r13 = new oOOO0O0O.o00O000.OooOO0O
            r13.<init>()
            java.lang.String r14 = r0.formatId
            r13.OoooO0(r14)
            java.lang.String r14 = "audio/mp4a-latm"
            r13.OooooOo(r14)
            java.lang.String r14 = r0.codecs
            r13.Oooo000(r14)
            int r14 = r0.channelCount
            r13.OooOooo(r14)
            int r14 = r0.sampleRateHz
            r13.Oooooo0(r14)
            java.util.List r12 = java.util.Collections.singletonList(r12)
            r13.OoooO0O(r12)
            java.lang.String r12 = r0.language
            r13.o000oOoO(r12)
            int r12 = r0.roleFlags
            r13.OooooO0(r12)
            androidx.media3.common.Wja3o2vx62 r12 = new androidx.media3.common.Wja3o2vx62
            r12.<init>(r13)
            androidx.media3.common.Wja3o2vx62 r13 = r0.format
            boolean r13 = r12.equals(r13)
            if (r13 != 0) goto L_0x0126
            r0.format = r12
            int r13 = r12.OooOo00
            long r13 = (long) r13
            r15 = 1024000000(0x3d090000, double:5.059232213E-315)
            long r13 = r15 / r13
            r0.sampleDurationUs = r13
            oOOO0O0O.o00O0OoO.OoooO00 r13 = r0.output
            r13.Wja3o2vx62(r12)
            goto L_0x0126
        L_0x00fd:
            int r12 = r1.SJowARcXwM(r4)
            int r12 = r12 + r2
            int r12 = r12 * r6
            int r12 = r1.SJowARcXwM(r12)
            long r12 = (long) r12
            int r12 = (int) r12
            int r13 = r1.Wja3o2vx62()
            oOOO0O0O.o00O0OoO.HISPj7KHQ7 r14 = oOOO0O0O.o00O0OoO.C2217Wja3o2vx62.Wja3o2vx62(r1, r2)
            java.lang.String r15 = r14.eyd3OXAZgV
            r0.codecs = r15
            int r15 = r14.HISPj7KHQ7
            r0.sampleRateHz = r15
            int r14 = r14.Wja3o2vx62
            r0.channelCount = r14
            int r14 = r1.Wja3o2vx62()
            int r13 = r13 - r14
            int r12 = r12 - r13
            r1.OooO0oO(r12)
        L_0x0126:
            int r12 = r1.SJowARcXwM(r3)
            r0.frameLengthType = r12
            if (r12 == 0) goto L_0x0151
            if (r12 == r2) goto L_0x014b
            if (r12 == r3) goto L_0x0147
            if (r12 == r11) goto L_0x0147
            r3 = 5
            if (r12 == r3) goto L_0x0147
            if (r12 == r10) goto L_0x0143
            r3 = 7
            if (r12 != r3) goto L_0x013d
            goto L_0x0143
        L_0x013d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0143:
            r1.OooO0oO(r2)
            goto L_0x0154
        L_0x0147:
            r1.OooO0oO(r10)
            goto L_0x0154
        L_0x014b:
            r3 = 9
            r1.OooO0oO(r3)
            goto L_0x0154
        L_0x0151:
            r1.OooO0oO(r6)
        L_0x0154:
            boolean r3 = r1.cWbN6pumKk()
            r0.otherDataPresent = r3
            r10 = 0
            r0.otherDataLenBits = r10
            if (r3 == 0) goto L_0x0181
            if (r7 != r2) goto L_0x0170
            int r3 = r1.SJowARcXwM(r4)
            int r3 = r3 + r2
            int r3 = r3 * r6
            int r3 = r1.SJowARcXwM(r3)
            long r3 = (long) r3
            r0.otherDataLenBits = r3
            goto L_0x0181
        L_0x0170:
            boolean r3 = r1.cWbN6pumKk()
            long r10 = r0.otherDataLenBits
            long r10 = r10 << r6
            int r4 = r1.SJowARcXwM(r6)
            long r12 = (long) r4
            long r10 = r10 + r12
            r0.otherDataLenBits = r10
            if (r3 != 0) goto L_0x0170
        L_0x0181:
            boolean r3 = r1.cWbN6pumKk()
            if (r3 == 0) goto L_0x019f
            r1.OooO0oO(r6)
            goto L_0x019f
        L_0x018b:
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r8, r8)
            throw r1
        L_0x0190:
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r8, r8)
            throw r1
        L_0x0195:
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r8, r8)
            throw r1
        L_0x019a:
            boolean r3 = r0.streamMuxRead
            if (r3 != 0) goto L_0x019f
            goto L_0x0209
        L_0x019f:
            int r3 = r0.audioMuxVersionA
            if (r3 != 0) goto L_0x0219
            int r3 = r0.numSubframes
            if (r3 != 0) goto L_0x0214
            int r3 = r0.frameLengthType
            if (r3 != 0) goto L_0x020f
            r3 = r5
        L_0x01ac:
            int r4 = r1.SJowARcXwM(r6)
            int r14 = r3 + r4
            r3 = 255(0xff, float:3.57E-43)
            if (r4 == r3) goto L_0x020d
            int r3 = r1.BsUTWEAMAI()
            r4 = r3 & 7
            if (r4 != 0) goto L_0x01c6
            oOOO0O0O.o00O00O.OooOOOo r4 = r0.sampleDataBuffer
            int r3 = r3 >> 3
            r4.OooOooO(r3)
            goto L_0x01d6
        L_0x01c6:
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.sampleDataBuffer
            byte[] r3 = r3.DxDJysLV5r()
            int r4 = r14 * 8
            r1.OyIbF7L6XB(r4, r3)
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.sampleDataBuffer
            r3.OooOooO(r5)
        L_0x01d6:
            oOOO0O0O.o00O0OoO.OoooO00 r3 = r0.output
            oOOO0O0O.o00O00O.OooOOOo r4 = r0.sampleDataBuffer
            r3.eyd3OXAZgV(r4, r14, r5)
            long r3 = r0.timeUs
            r6 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r3 == 0) goto L_0x01e9
            goto L_0x01ea
        L_0x01e9:
            r2 = r5
        L_0x01ea:
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOO0(r2)
            oOOO0O0O.o00O0OoO.OoooO00 r10 = r0.output
            long r11 = r0.timeUs
            r15 = 0
            r16 = 0
            r13 = 1
            r10.HISPj7KHQ7(r11, r13, r14, r15, r16)
            long r2 = r0.timeUs
            long r6 = r0.sampleDurationUs
            long r2 = r2 + r6
            r0.timeUs = r2
            boolean r2 = r0.otherDataPresent
            if (r2 == 0) goto L_0x0209
            long r2 = r0.otherDataLenBits
            int r2 = (int) r2
            r1.OooO0oO(r2)
        L_0x0209:
            r0.state = r5
            goto L_0x0007
        L_0x020d:
            r3 = r14
            goto L_0x01ac
        L_0x020f:
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r8, r8)
            throw r1
        L_0x0214:
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r8, r8)
            throw r1
        L_0x0219:
            androidx.media3.common.ParserException r1 = androidx.media3.common.ParserException.createForMalformedContainer(r8, r8)
            throw r1
        L_0x021e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0224:
            r9 = r18
            int r1 = r0.secondHeaderByte
            r1 = r1 & -225(0xffffffffffffff1f, float:NaN)
            int r1 = r1 << r6
            int r2 = r18.OooOOo()
            r1 = r1 | r2
            r0.sampleSize = r1
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.sampleDataBuffer
            byte[] r2 = r2.DxDJysLV5r()
            int r2 = r2.length
            if (r1 <= r2) goto L_0x0251
            int r1 = r0.sampleSize
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.sampleDataBuffer
            r2.OooOoOO(r1)
            oOOO0O0O.o00O00O.OooOOOO r1 = r0.sampleBitArray
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.sampleDataBuffer
            byte[] r2 = r2.DxDJysLV5r()
            r1.getClass()
            int r4 = r2.length
            r1.OooO0Oo(r2, r4)
        L_0x0251:
            r0.bytesRead = r5
            r0.state = r3
            goto L_0x0007
        L_0x0257:
            r9 = r18
            int r1 = r18.OooOOo()
            r2 = r1 & 224(0xe0, float:3.14E-43)
            r6 = 224(0xe0, float:3.14E-43)
            if (r2 != r6) goto L_0x0269
            r0.secondHeaderByte = r1
            r0.state = r4
            goto L_0x0007
        L_0x0269:
            if (r1 == r3) goto L_0x0007
            r0.state = r5
            goto L_0x0007
        L_0x026f:
            r9 = r18
            int r1 = r18.OooOOo()
            if (r1 != r3) goto L_0x0007
            r0.state = r2
            goto L_0x0007
        L_0x027b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.OooOOO.Wja3o2vx62(oOOO0O0O.o00O00O.OooOOOo):void");
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.timeUs = j;
    }

    public final void seek() {
        this.state = 0;
        this.timeUs = C.TIME_UNSET;
        this.streamMuxRead = false;
    }
}
