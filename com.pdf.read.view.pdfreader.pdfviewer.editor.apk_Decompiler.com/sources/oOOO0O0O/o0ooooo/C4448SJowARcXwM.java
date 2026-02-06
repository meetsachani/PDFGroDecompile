package oOOO0O0O.o0OOoOo;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo.SJowARcXwM  reason: case insensitive filesystem */
public final class C4448SJowARcXwM implements C4411OooO00o {
    private static final int HEADER_SIZE = 18;
    private static final int STATE_FINDING_SYNC = 0;
    private static final int STATE_READING_HEADER = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private int bytesRead;
    private Oooo000 format;
    private String formatId;
    private final C4643OooOoo0 headerScratchBytes = new C4643OooOoo0(new byte[18]);
    @Nullable
    private final String language;
    private C4336OooOoO0 output;
    private long sampleDurationUs;
    private int sampleSize;
    private int state = 0;
    private int syncBytes;
    private long timeUs = C.TIME_UNSET;

    public C4448SJowARcXwM(String str) {
        this.language = str;
    }

    /* JADX WARNING: Removed duplicated region for block: B:45:0x014e  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0009 A[EDGE_INSN: B:62:0x0009->B:55:0x0009 ?: BREAK  , SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r18) {
        /*
            r17 = this;
            r0 = r17
            r1 = r18
            oOOO0O0O.o0OOo0oO.OooOoO0 r2 = r0.output
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r2)
        L_0x0009:
            int r2 = r18.HISPj7KHQ7()
            if (r2 <= 0) goto L_0x019a
            int r2 = r0.state
            r3 = 8
            r4 = 3
            r5 = 4
            r6 = 2
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L_0x0148
            if (r2 == r7) goto L_0x005c
            if (r2 != r6) goto L_0x0056
            int r2 = r18.HISPj7KHQ7()
            int r3 = r0.sampleSize
            int r4 = r0.bytesRead
            int r3 = r3 - r4
            int r2 = java.lang.Math.min(r2, r3)
            oOOO0O0O.o0OOo0oO.OooOoO0 r3 = r0.output
            r3.DxDJysLV5r(r2, r1)
            int r3 = r0.bytesRead
            int r3 = r3 + r2
            r0.bytesRead = r3
            int r13 = r0.sampleSize
            if (r3 != r13) goto L_0x0009
            long r10 = r0.timeUs
            r2 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r2 = (r10 > r2 ? 1 : (r10 == r2 ? 0 : -1))
            if (r2 == 0) goto L_0x0053
            oOOO0O0O.o0OOo0oO.OooOoO0 r9 = r0.output
            r15 = 0
            r12 = 1
            r14 = 0
            r9.HISPj7KHQ7(r10, r12, r13, r14, r15)
            long r2 = r0.timeUs
            long r4 = r0.sampleDurationUs
            long r2 = r2 + r4
            r0.timeUs = r2
        L_0x0053:
            r0.state = r8
            goto L_0x0009
        L_0x0056:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x005c:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            int r9 = r18.HISPj7KHQ7()
            int r10 = r0.bytesRead
            r11 = 18
            int r10 = 18 - r10
            int r9 = java.lang.Math.min(r9, r10)
            int r10 = r0.bytesRead
            r1.OyIbF7L6XB(r2, r10, r9)
            int r2 = r0.bytesRead
            int r2 = r2 + r9
            r0.bytesRead = r2
            if (r2 != r11) goto L_0x0009
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            oOOO0O0O.o0OOo0O.Oooo000 r9 = r0.format
            if (r9 != 0) goto L_0x0095
            java.lang.String r9 = r0.formatId
            java.lang.String r10 = r0.language
            oOOO0O0O.o0OOo0O.Oooo000 r9 = oOOO0O0O.o0OOo0Oo.C4253Oooo00O.HISPj7KHQ7(r9, r10, r2)
            r0.format = r9
            oOOO0O0O.o0OOo0oO.OooOoO0 r10 = r0.output
            r10.Wja3o2vx62(r9)
        L_0x0095:
            byte r9 = r2[r8]
            r10 = 5
            r12 = 31
            r13 = -1
            r14 = 6
            r15 = 7
            r11 = -2
            if (r9 == r11) goto L_0x00e0
            if (r9 == r13) goto L_0x00cc
            if (r9 == r12) goto L_0x00b7
            byte r3 = r2[r10]
            r3 = r3 & r4
            int r3 = r3 << 12
            byte r4 = r2[r14]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << r5
            r3 = r3 | r4
            byte r4 = r2[r15]
            r4 = r4 & 240(0xf0, float:3.36E-43)
            int r4 = r4 >> r5
            r3 = r3 | r4
            int r3 = r3 + r7
            goto L_0x00f3
        L_0x00b7:
            byte r16 = r2[r14]
            r4 = r16 & 3
            int r4 = r4 << 12
            byte r8 = r2[r15]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r8 = r8 << r5
            r4 = r4 | r8
            byte r3 = r2[r3]
            r3 = r3 & 60
            int r3 = r3 >> r6
            r3 = r3 | r4
        L_0x00c9:
            int r3 = r3 + r7
            r8 = r7
            goto L_0x00f3
        L_0x00cc:
            byte r3 = r2[r15]
            r3 = r3 & r4
            int r3 = r3 << 12
            byte r4 = r2[r14]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << r5
            r3 = r3 | r4
            r4 = 9
            byte r4 = r2[r4]
            r4 = r4 & 60
            int r4 = r4 >> r6
            r3 = r3 | r4
            goto L_0x00c9
        L_0x00e0:
            byte r3 = r2[r5]
            r3 = r3 & r4
            int r3 = r3 << 12
            byte r4 = r2[r15]
            r4 = r4 & 255(0xff, float:3.57E-43)
            int r4 = r4 << r5
            r3 = r3 | r4
            byte r4 = r2[r14]
            r4 = r4 & 240(0xf0, float:3.36E-43)
            int r4 = r4 >> r5
            r3 = r3 | r4
            int r3 = r3 + r7
            r8 = 0
        L_0x00f3:
            if (r8 == 0) goto L_0x00f9
            int r3 = r3 * 16
            int r3 = r3 / 14
        L_0x00f9:
            r0.sampleSize = r3
            if (r9 == r11) goto L_0x011c
            if (r9 == r13) goto L_0x0115
            if (r9 == r12) goto L_0x010c
            byte r3 = r2[r5]
            r3 = r3 & r7
            int r3 = r3 << r14
            byte r2 = r2[r10]
        L_0x0107:
            r2 = r2 & 252(0xfc, float:3.53E-43)
        L_0x0109:
            int r2 = r2 >> r6
            r2 = r2 | r3
            goto L_0x0123
        L_0x010c:
            byte r3 = r2[r10]
            r3 = r3 & r15
            int r3 = r3 << r5
            byte r2 = r2[r14]
        L_0x0112:
            r2 = r2 & 60
            goto L_0x0109
        L_0x0115:
            byte r3 = r2[r5]
            r3 = r3 & r15
            int r3 = r3 << r5
            byte r2 = r2[r15]
            goto L_0x0112
        L_0x011c:
            byte r3 = r2[r10]
            r3 = r3 & r7
            int r3 = r3 << r14
            byte r2 = r2[r5]
            goto L_0x0107
        L_0x0123:
            int r2 = r2 + r7
            int r2 = r2 * 32
            long r2 = (long) r2
            r4 = 1000000(0xf4240, double:4.940656E-318)
            long r2 = r2 * r4
            oOOO0O0O.o0OOo0O.Oooo000 r4 = r0.format
            int r4 = r4.o000O0
            long r4 = (long) r4
            long r2 = r2 / r4
            int r2 = (int) r2
            long r2 = (long) r2
            r0.sampleDurationUs = r2
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.headerScratchBytes
            r3 = 0
            r2.OooOoOO(r3)
            oOOO0O0O.o0OOo0oO.OooOoO0 r2 = r0.output
            oOOO0O0O.o0Oo0Oo.OooOoo0 r3 = r0.headerScratchBytes
            r4 = 18
            r2.DxDJysLV5r(r4, r3)
            r0.state = r6
            goto L_0x0009
        L_0x0148:
            int r2 = r18.HISPj7KHQ7()
            if (r2 <= 0) goto L_0x0009
            int r2 = r0.syncBytes
            int r2 = r2 << r3
            r0.syncBytes = r2
            int r8 = r18.OooOOOo()
            r2 = r2 | r8
            r0.syncBytes = r2
            r8 = 2147385345(0x7ffe8001, float:NaN)
            if (r2 == r8) goto L_0x016e
            r8 = -25230976(0xfffffffffe7f0180, float:-8.474023E37)
            if (r2 == r8) goto L_0x016e
            r8 = 536864768(0x1fffe800, float:1.0838051E-19)
            if (r2 == r8) goto L_0x016e
            r8 = -14745368(0xffffffffff1f00e8, float:-2.1135196E38)
            if (r2 != r8) goto L_0x0148
        L_0x016e:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.headerScratchBytes
            byte[] r2 = r2.DxDJysLV5r()
            int r3 = r0.syncBytes
            int r8 = r3 >> 24
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = (byte) r8
            r9 = 0
            r2[r9] = r8
            int r8 = r3 >> 16
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = (byte) r8
            r2[r7] = r8
            int r8 = r3 >> 8
            r8 = r8 & 255(0xff, float:3.57E-43)
            byte r8 = (byte) r8
            r2[r6] = r8
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r2[r4] = r3
            r0.bytesRead = r5
            r2 = 0
            r0.syncBytes = r2
            r0.state = r7
            goto L_0x0009
        L_0x019a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4448SJowARcXwM.HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.OooOoo0):void");
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        oooo0.HISPj7KHQ7();
        this.formatId = oooo0.Wja3o2vx62();
        this.output = oooO0oo.track(oooo0.eyd3OXAZgV(), 1);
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
        this.bytesRead = 0;
        this.syncBytes = 0;
        this.timeUs = C.TIME_UNSET;
    }
}
