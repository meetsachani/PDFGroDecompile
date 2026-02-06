package oOOO0O0O.o0OOoOo;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo.OooOOO0  reason: case insensitive filesystem */
public final class C4423OooOOO0 implements C4411OooO00o {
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
    @Nullable
    private String codecs;
    private Oooo000 format;
    private String formatId;
    private int frameLengthType;
    @Nullable
    private final String language;
    private int numSubframes;
    private long otherDataLenBits;
    private boolean otherDataPresent;
    private C4336OooOoO0 output;
    private final C4641OooOoOO sampleBitArray;
    private final C4643OooOoo0 sampleDataBuffer;
    private long sampleDurationUs;
    private int sampleRateHz;
    private int sampleSize;
    private int secondHeaderByte;
    private int state;
    private boolean streamMuxRead;
    private long timeUs = C.TIME_UNSET;

    public C4423OooOOO0(String str) {
        this.language = str;
        C4643OooOoo0 oooOoo0 = new C4643OooOoo0(1024);
        this.sampleDataBuffer = oooOoo0;
        byte[] DxDJysLV5r = oooOoo0.DxDJysLV5r();
        this.sampleBitArray = new C4641OooOoOO(DxDJysLV5r, DxDJysLV5r.length);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:64:0x0197, code lost:
        if (r0.streamMuxRead == false) goto L_0x01fd;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r18) {
        /*
            r17 = this;
            r0 = r17
            oOOO0O0O.o0OOo0oO.OooOoO0 r1 = r0.output
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r1)
        L_0x0007:
            int r1 = r18.HISPj7KHQ7()
            if (r1 <= 0) goto L_0x026f
            int r1 = r0.state
            r2 = 1
            r3 = 86
            if (r1 == 0) goto L_0x0263
            r4 = 2
            r5 = 0
            if (r1 == r2) goto L_0x024b
            r3 = 3
            r6 = 8
            if (r1 == r4) goto L_0x0218
            if (r1 != r3) goto L_0x0212
            int r1 = r18.HISPj7KHQ7()
            int r7 = r0.sampleSize
            int r8 = r0.bytesRead
            int r7 = r7 - r8
            int r1 = java.lang.Math.min(r1, r7)
            oOOO0O0O.o0Oo0Oo.OooOoOO r7 = r0.sampleBitArray
            byte[] r7 = r7.HISPj7KHQ7
            int r8 = r0.bytesRead
            r9 = r18
            r9.OyIbF7L6XB(r7, r8, r1)
            int r7 = r0.bytesRead
            int r7 = r7 + r1
            r0.bytesRead = r7
            int r1 = r0.sampleSize
            if (r7 != r1) goto L_0x0007
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.sampleBitArray
            r1.OooO0OO(r5)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.sampleBitArray
            boolean r7 = r1.cWbN6pumKk()
            r8 = 0
            if (r7 != 0) goto L_0x0195
            r0.streamMuxRead = r2
            int r7 = r1.SJowARcXwM(r2)
            if (r7 != r2) goto L_0x005b
            int r10 = r1.SJowARcXwM(r2)
            goto L_0x005c
        L_0x005b:
            r10 = r5
        L_0x005c:
            r0.audioMuxVersionA = r10
            if (r10 != 0) goto L_0x0190
            if (r7 != r2) goto L_0x006b
            int r10 = r1.SJowARcXwM(r4)
            int r10 = r10 + r2
            int r10 = r10 * r6
            r1.SJowARcXwM(r10)
        L_0x006b:
            boolean r10 = r1.cWbN6pumKk()
            if (r10 == 0) goto L_0x018b
            r10 = 6
            int r11 = r1.SJowARcXwM(r10)
            r0.numSubframes = r11
            r11 = 4
            int r12 = r1.SJowARcXwM(r11)
            int r13 = r1.SJowARcXwM(r3)
            if (r12 != 0) goto L_0x0186
            if (r13 != 0) goto L_0x0186
            if (r7 != 0) goto L_0x00f8
            int r12 = r1.BsUTWEAMAI()
            int r13 = r1.Wja3o2vx62()
            oOOO0O0O.o00O0OoO.HISPj7KHQ7 r14 = oOOO0O0O.o0OOo0Oo.C4228HISPj7KHQ7.Wja3o2vx62(r1, r2)
            java.lang.String r15 = r14.eyd3OXAZgV
            r0.codecs = r15
            int r15 = r14.HISPj7KHQ7
            r0.sampleRateHz = r15
            int r14 = r14.Wja3o2vx62
            r0.channelCount = r14
            int r14 = r1.Wja3o2vx62()
            int r13 = r13 - r14
            r1.OooO0OO(r12)
            int r12 = r13 + 7
            int r12 = r12 / r6
            byte[] r12 = new byte[r12]
            r1.OyIbF7L6XB(r13, r12)
            oOOO0O0O.o0OOo0O.OooOooo r13 = new oOOO0O0O.o0OOo0O.OooOooo
            r13.<init>()
            java.lang.String r14 = r0.formatId
            r13.Oooo0(r14)
            java.lang.String r14 = "audio/mp4a-latm"
            r13.OoooOO0(r14)
            java.lang.String r14 = r0.codecs
            r13.OooOoO0(r14)
            int r14 = r0.channelCount
            r13.OooOo(r14)
            int r14 = r0.sampleRateHz
            r13.o000oOoO(r14)
            java.util.List r12 = java.util.Collections.singletonList(r12)
            r13.Oooo0O0(r12)
            java.lang.String r12 = r0.language
            r13.Oooo0o0(r12)
            oOOO0O0O.o0OOo0O.Oooo000 r12 = new oOOO0O0O.o0OOo0O.Oooo000
            r12.<init>(r13)
            oOOO0O0O.o0OOo0O.Oooo000 r13 = r0.format
            boolean r13 = r12.equals(r13)
            if (r13 != 0) goto L_0x0121
            r0.format = r12
            int r13 = r12.o000O0
            long r13 = (long) r13
            r15 = 1024000000(0x3d090000, double:5.059232213E-315)
            long r13 = r15 / r13
            r0.sampleDurationUs = r13
            oOOO0O0O.o0OOo0oO.OooOoO0 r13 = r0.output
            r13.Wja3o2vx62(r12)
            goto L_0x0121
        L_0x00f8:
            int r12 = r1.SJowARcXwM(r4)
            int r12 = r12 + r2
            int r12 = r12 * r6
            int r12 = r1.SJowARcXwM(r12)
            long r12 = (long) r12
            int r12 = (int) r12
            int r13 = r1.Wja3o2vx62()
            oOOO0O0O.o00O0OoO.HISPj7KHQ7 r14 = oOOO0O0O.o0OOo0Oo.C4228HISPj7KHQ7.Wja3o2vx62(r1, r2)
            java.lang.String r15 = r14.eyd3OXAZgV
            r0.codecs = r15
            int r15 = r14.HISPj7KHQ7
            r0.sampleRateHz = r15
            int r14 = r14.Wja3o2vx62
            r0.channelCount = r14
            int r14 = r1.Wja3o2vx62()
            int r13 = r13 - r14
            int r12 = r12 - r13
            r1.OooO0o0(r12)
        L_0x0121:
            int r12 = r1.SJowARcXwM(r3)
            r0.frameLengthType = r12
            if (r12 == 0) goto L_0x014c
            if (r12 == r2) goto L_0x0146
            if (r12 == r3) goto L_0x0142
            if (r12 == r11) goto L_0x0142
            r3 = 5
            if (r12 == r3) goto L_0x0142
            if (r12 == r10) goto L_0x013e
            r3 = 7
            if (r12 != r3) goto L_0x0138
            goto L_0x013e
        L_0x0138:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x013e:
            r1.OooO0o0(r2)
            goto L_0x014f
        L_0x0142:
            r1.OooO0o0(r10)
            goto L_0x014f
        L_0x0146:
            r3 = 9
            r1.OooO0o0(r3)
            goto L_0x014f
        L_0x014c:
            r1.OooO0o0(r6)
        L_0x014f:
            boolean r3 = r1.cWbN6pumKk()
            r0.otherDataPresent = r3
            r10 = 0
            r0.otherDataLenBits = r10
            if (r3 == 0) goto L_0x017c
            if (r7 != r2) goto L_0x016b
            int r3 = r1.SJowARcXwM(r4)
            int r3 = r3 + r2
            int r3 = r3 * r6
            int r2 = r1.SJowARcXwM(r3)
            long r2 = (long) r2
            r0.otherDataLenBits = r2
            goto L_0x017c
        L_0x016b:
            boolean r2 = r1.cWbN6pumKk()
            long r3 = r0.otherDataLenBits
            long r3 = r3 << r6
            int r7 = r1.SJowARcXwM(r6)
            long r10 = (long) r7
            long r3 = r3 + r10
            r0.otherDataLenBits = r3
            if (r2 != 0) goto L_0x016b
        L_0x017c:
            boolean r2 = r1.cWbN6pumKk()
            if (r2 == 0) goto L_0x019a
            r1.OooO0o0(r6)
            goto L_0x019a
        L_0x0186:
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r8, r8)
            throw r1
        L_0x018b:
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r8, r8)
            throw r1
        L_0x0190:
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r8, r8)
            throw r1
        L_0x0195:
            boolean r2 = r0.streamMuxRead
            if (r2 != 0) goto L_0x019a
            goto L_0x01fd
        L_0x019a:
            int r2 = r0.audioMuxVersionA
            if (r2 != 0) goto L_0x020d
            int r2 = r0.numSubframes
            if (r2 != 0) goto L_0x0208
            int r2 = r0.frameLengthType
            if (r2 != 0) goto L_0x0203
            r2 = r5
        L_0x01a7:
            int r3 = r1.SJowARcXwM(r6)
            int r14 = r2 + r3
            r2 = 255(0xff, float:3.57E-43)
            if (r3 == r2) goto L_0x0201
            int r2 = r1.BsUTWEAMAI()
            r3 = r2 & 7
            if (r3 != 0) goto L_0x01c1
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.sampleDataBuffer
            int r2 = r2 >> 3
            r3.OooOoOO(r2)
            goto L_0x01d1
        L_0x01c1:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.sampleDataBuffer
            byte[] r2 = r2.DxDJysLV5r()
            int r3 = r14 * 8
            r1.OyIbF7L6XB(r3, r2)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.sampleDataBuffer
            r2.OooOoOO(r5)
        L_0x01d1:
            oOOO0O0O.o0OOo0oO.OooOoO0 r2 = r0.output
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.sampleDataBuffer
            r2.DxDJysLV5r(r14, r3)
            long r11 = r0.timeUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x01f3
            oOOO0O0O.o0OOo0oO.OooOoO0 r10 = r0.output
            r15 = 0
            r16 = 0
            r13 = 1
            r10.HISPj7KHQ7(r11, r13, r14, r15, r16)
            long r2 = r0.timeUs
            long r6 = r0.sampleDurationUs
            long r2 = r2 + r6
            r0.timeUs = r2
        L_0x01f3:
            boolean r2 = r0.otherDataPresent
            if (r2 == 0) goto L_0x01fd
            long r2 = r0.otherDataLenBits
            int r2 = (int) r2
            r1.OooO0o0(r2)
        L_0x01fd:
            r0.state = r5
            goto L_0x0007
        L_0x0201:
            r2 = r14
            goto L_0x01a7
        L_0x0203:
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r8, r8)
            throw r1
        L_0x0208:
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r8, r8)
            throw r1
        L_0x020d:
            com.google.android.exoplayer2.ParserException r1 = com.google.android.exoplayer2.ParserException.createForMalformedContainer(r8, r8)
            throw r1
        L_0x0212:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0218:
            r9 = r18
            int r1 = r0.secondHeaderByte
            r1 = r1 & -225(0xffffffffffffff1f, float:NaN)
            int r1 = r1 << r6
            int r2 = r18.OooOOOo()
            r1 = r1 | r2
            r0.sampleSize = r1
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.sampleDataBuffer
            byte[] r2 = r2.DxDJysLV5r()
            int r2 = r2.length
            if (r1 <= r2) goto L_0x0245
            int r1 = r0.sampleSize
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.sampleDataBuffer
            r2.OooOo(r1)
            oOOO0O0O.o0Oo0Oo.OooOoOO r1 = r0.sampleBitArray
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.sampleDataBuffer
            byte[] r2 = r2.DxDJysLV5r()
            r1.getClass()
            int r4 = r2.length
            r1.OooO0O0(r2, r4)
        L_0x0245:
            r0.bytesRead = r5
            r0.state = r3
            goto L_0x0007
        L_0x024b:
            r9 = r18
            int r1 = r18.OooOOOo()
            r2 = r1 & 224(0xe0, float:3.14E-43)
            r6 = 224(0xe0, float:3.14E-43)
            if (r2 != r6) goto L_0x025d
            r0.secondHeaderByte = r1
            r0.state = r4
            goto L_0x0007
        L_0x025d:
            if (r1 == r3) goto L_0x0007
            r0.state = r5
            goto L_0x0007
        L_0x0263:
            r9 = r18
            int r1 = r18.OooOOOo()
            if (r1 != r3) goto L_0x0007
            r0.state = r2
            goto L_0x0007
        L_0x026f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4423OooOOO0.HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.OooOoo0):void");
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        oooo0.HISPj7KHQ7();
        this.output = oooO0oo.track(oooo0.eyd3OXAZgV(), 1);
        this.formatId = oooo0.Wja3o2vx62();
    }

    public final void eyd3OXAZgV(int i, long j) {
        if (j != C.TIME_UNSET) {
            this.timeUs = j;
        }
    }

    public final void packetFinished() {
    }

    public final void seek() {
        this.state = 0;
        this.timeUs = C.TIME_UNSET;
        this.streamMuxRead = false;
    }
}
