package oOOO0O0O.o0OOoOo;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0O.Oooo000;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4641OooOoOO;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;

/* renamed from: oOOO0O0O.o0OOoOo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C4408DxDJysLV5r implements C4411OooO00o {
    private static final int STATE_FINDING_SYNC = 0;
    private static final int STATE_READING_HEADER = 1;
    private static final int STATE_READING_SAMPLE = 2;
    private int bytesRead = 0;
    private Oooo000 format;
    private String formatId;
    private boolean hasCRC = false;
    private final C4641OooOoOO headerScratchBits;
    private final C4643OooOoo0 headerScratchBytes;
    @Nullable
    private final String language;
    private boolean lastByteWasAC = false;
    private C4336OooOoO0 output;
    private long sampleDurationUs;
    private int sampleSize;
    private int state = 0;
    private long timeUs = C.TIME_UNSET;

    public C4408DxDJysLV5r(String str) {
        byte[] bArr = new byte[16];
        this.headerScratchBits = new C4641OooOoOO(bArr, 16);
        this.headerScratchBytes = new C4643OooOoo0(bArr);
        this.language = str;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0109, code lost:
        r11.hasCRC = r0 == 65;
        r11.state = 1;
        r11.headerScratchBytes.DxDJysLV5r()[0] = -84;
        r0 = r11.headerScratchBytes.DxDJysLV5r();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x011f, code lost:
        if (r11.hasCRC == false) goto L_0x0122;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0122, code lost:
        r4 = 64;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0123, code lost:
        r0[1] = (byte) r4;
        r11.bytesRead = 2;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r12) {
        /*
            r11 = this;
            oOOO0O0O.o0OOo0oO.OooOoO0 r0 = r11.output
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r0)
        L_0x0005:
            int r0 = r12.HISPj7KHQ7()
            if (r0 <= 0) goto L_0x012a
            int r0 = r11.state
            r1 = 2
            r2 = 1
            r3 = 0
            if (r0 == 0) goto L_0x00d9
            if (r0 == r2) goto L_0x004f
            if (r0 == r1) goto L_0x0017
            goto L_0x0005
        L_0x0017:
            int r0 = r12.HISPj7KHQ7()
            int r1 = r11.sampleSize
            int r2 = r11.bytesRead
            int r1 = r1 - r2
            int r0 = java.lang.Math.min(r0, r1)
            oOOO0O0O.o0OOo0oO.OooOoO0 r1 = r11.output
            r1.DxDJysLV5r(r0, r12)
            int r1 = r11.bytesRead
            int r1 = r1 + r0
            r11.bytesRead = r1
            int r8 = r11.sampleSize
            if (r1 != r8) goto L_0x0005
            long r5 = r11.timeUs
            r0 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x004c
            oOOO0O0O.o0OOo0oO.OooOoO0 r4 = r11.output
            r10 = 0
            r7 = 1
            r9 = 0
            r4.HISPj7KHQ7(r5, r7, r8, r9, r10)
            long r0 = r11.timeUs
            long r4 = r11.sampleDurationUs
            long r0 = r0 + r4
            r11.timeUs = r0
        L_0x004c:
            r11.state = r3
            goto L_0x0005
        L_0x004f:
            oOOO0O0O.o0Oo0Oo.OooOoo0 r0 = r11.headerScratchBytes
            byte[] r0 = r0.DxDJysLV5r()
            int r2 = r12.HISPj7KHQ7()
            int r4 = r11.bytesRead
            r5 = 16
            int r4 = 16 - r4
            int r2 = java.lang.Math.min(r2, r4)
            int r4 = r11.bytesRead
            r12.OyIbF7L6XB(r0, r4, r2)
            int r0 = r11.bytesRead
            int r0 = r0 + r2
            r11.bytesRead = r0
            if (r0 != r5) goto L_0x0005
            oOOO0O0O.o0Oo0Oo.OooOoOO r0 = r11.headerScratchBits
            r0.OooO0OO(r3)
            oOOO0O0O.o0Oo0Oo.OooOoOO r0 = r11.headerScratchBits
            oOOO0O0O.o00O0OoO.BsUTWEAMAI r0 = oOOO0O0O.o0OOo0Oo.C4227DxDJysLV5r.Wja3o2vx62(r0)
            oOOO0O0O.o0OOo0O.Oooo000 r2 = r11.format
            java.lang.String r4 = "audio/ac4"
            int r6 = r0.HISPj7KHQ7
            if (r2 == 0) goto L_0x0092
            int r7 = r2.o000O00O
            if (r1 != r7) goto L_0x0092
            int r7 = r2.o000O0
            if (r6 != r7) goto L_0x0092
            java.lang.String r2 = r2.o0000oO0
            boolean r2 = r4.equals(r2)
            if (r2 != 0) goto L_0x00b6
        L_0x0092:
            oOOO0O0O.o0OOo0O.OooOooo r2 = new oOOO0O0O.o0OOo0O.OooOooo
            r2.<init>()
            java.lang.String r7 = r11.formatId
            r2.Oooo0(r7)
            r2.OoooOO0(r4)
            r2.OooOo(r1)
            r2.o000oOoO(r6)
            java.lang.String r4 = r11.language
            r2.Oooo0o0(r4)
            oOOO0O0O.o0OOo0O.Oooo000 r4 = new oOOO0O0O.o0OOo0O.Oooo000
            r4.<init>(r2)
            r11.format = r4
            oOOO0O0O.o0OOo0oO.OooOoO0 r2 = r11.output
            r2.Wja3o2vx62(r4)
        L_0x00b6:
            int r2 = r0.Wja3o2vx62
            r11.sampleSize = r2
            int r0 = r0.eyd3OXAZgV
            long r6 = (long) r0
            r8 = 1000000(0xf4240, double:4.940656E-318)
            long r6 = r6 * r8
            oOOO0O0O.o0OOo0O.Oooo000 r0 = r11.format
            int r0 = r0.o000O0
            long r8 = (long) r0
            long r6 = r6 / r8
            r11.sampleDurationUs = r6
            oOOO0O0O.o0Oo0Oo.OooOoo0 r0 = r11.headerScratchBytes
            r0.OooOoOO(r3)
            oOOO0O0O.o0OOo0oO.OooOoO0 r0 = r11.output
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r11.headerScratchBytes
            r0.DxDJysLV5r(r5, r2)
            r11.state = r1
            goto L_0x0005
        L_0x00d9:
            int r0 = r12.HISPj7KHQ7()
            if (r0 <= 0) goto L_0x0005
            boolean r0 = r11.lastByteWasAC
            r4 = 172(0xac, float:2.41E-43)
            if (r0 != 0) goto L_0x00f1
            int r0 = r12.OooOOOo()
            if (r0 != r4) goto L_0x00ed
            r0 = r2
            goto L_0x00ee
        L_0x00ed:
            r0 = r3
        L_0x00ee:
            r11.lastByteWasAC = r0
            goto L_0x00d9
        L_0x00f1:
            int r0 = r12.OooOOOo()
            if (r0 != r4) goto L_0x00f9
            r4 = r2
            goto L_0x00fa
        L_0x00f9:
            r4 = r3
        L_0x00fa:
            r11.lastByteWasAC = r4
            r4 = 65
            r5 = 64
            if (r0 == r5) goto L_0x0104
            if (r0 != r4) goto L_0x00d9
        L_0x0104:
            if (r0 != r4) goto L_0x0108
            r0 = r2
            goto L_0x0109
        L_0x0108:
            r0 = r3
        L_0x0109:
            r11.hasCRC = r0
            r11.state = r2
            oOOO0O0O.o0Oo0Oo.OooOoo0 r0 = r11.headerScratchBytes
            byte[] r0 = r0.DxDJysLV5r()
            r6 = -84
            r0[r3] = r6
            oOOO0O0O.o0Oo0Oo.OooOoo0 r0 = r11.headerScratchBytes
            byte[] r0 = r0.DxDJysLV5r()
            boolean r3 = r11.hasCRC
            if (r3 == 0) goto L_0x0122
            goto L_0x0123
        L_0x0122:
            r4 = r5
        L_0x0123:
            byte r3 = (byte) r4
            r0[r2] = r3
            r11.bytesRead = r1
            goto L_0x0005
        L_0x012a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4408DxDJysLV5r.HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.OooOoo0):void");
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
        this.lastByteWasAC = false;
        this.hasCRC = false;
        this.timeUs = C.TIME_UNSET;
    }
}
