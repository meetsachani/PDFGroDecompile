package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.OooOo;

/* renamed from: oOOO0O0O.o0OOoOo.OooO  reason: case insensitive filesystem */
public final class C4410OooO implements C4411OooO00o {
    private final boolean allowNonIdrKeyframes;
    private final boolean detectAccessUnits;
    private String formatId;
    private boolean hasOutputFormat;
    private C4336OooOoO0 output;
    private long pesTimeUs = C.TIME_UNSET;
    private final C4424OooOOOO pps = new C4424OooOOOO(8);
    private final boolean[] prefixFlags = new boolean[3];
    private boolean randomAccessIndicator;
    private C4418OooO0oo sampleReader;
    private final C4424OooOOOO sei = new C4424OooOOOO(6);
    private final C4434OooOoO seiReader;
    private final C4643OooOoo0 seiWrapper = new C4643OooOoo0();
    private final C4424OooOOOO sps = new C4424OooOOOO(7);
    private long totalBytesWritten;

    public C4410OooO(C4434OooOoO oooOoO, boolean z, boolean z2) {
        this.seiReader = oooOoO;
        this.allowNonIdrKeyframes = z;
        this.detectAccessUnits = z2;
    }

    public final void DxDJysLV5r(byte[] bArr, int i, int i2) {
        if (!this.hasOutputFormat || this.sampleReader.eyd3OXAZgV()) {
            this.sps.HISPj7KHQ7(bArr, i, i2);
            this.pps.HISPj7KHQ7(bArr, i, i2);
        }
        this.sei.HISPj7KHQ7(bArr, i, i2);
        this.sampleReader.HISPj7KHQ7(bArr, i, i2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0191  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x01bf  */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x01d0  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x01da A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r21) {
        /*
            r20 = this;
            r0 = r20
            r1 = 3
            oOOO0O0O.o0OOo0oO.OooOoO0 r2 = r0.output
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r2)
            int r2 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            int r2 = r21.BsUTWEAMAI()
            int r3 = r21.R7N8DF4OVS()
            byte[] r4 = r21.DxDJysLV5r()
            long r5 = r0.totalBytesWritten
            int r7 = r21.HISPj7KHQ7()
            long r7 = (long) r7
            long r5 = r5 + r7
            r0.totalBytesWritten = r5
            oOOO0O0O.o0OOo0oO.OooOoO0 r5 = r0.output
            int r6 = r21.HISPj7KHQ7()
            r7 = r21
            r5.DxDJysLV5r(r6, r7)
        L_0x002b:
            boolean[] r5 = r0.prefixFlags
            int r5 = oOOO0O0O.o0Oo0Oo.OooOo.Wja3o2vx62(r4, r2, r3, r5)
            if (r5 != r3) goto L_0x0037
            r0.DxDJysLV5r(r4, r2, r3)
            return
        L_0x0037:
            int r6 = r5 + 3
            byte r7 = r4[r6]
            r11 = r7 & 31
            int r7 = r5 - r2
            if (r7 <= 0) goto L_0x0044
            r0.DxDJysLV5r(r4, r2, r5)
        L_0x0044:
            int r13 = r3 - r5
            long r8 = r0.totalBytesWritten
            long r14 = (long) r13
            long r9 = r8 - r14
            if (r7 >= 0) goto L_0x004f
            int r5 = -r7
            goto L_0x0050
        L_0x004f:
            r5 = 0
        L_0x0050:
            long r7 = r0.pesTimeUs
            boolean r12 = r0.hasOutputFormat
            r14 = 4
            if (r12 == 0) goto L_0x0067
            oOOO0O0O.o0OOoOo.OooO0oo r12 = r0.sampleReader
            boolean r12 = r12.eyd3OXAZgV()
            if (r12 == 0) goto L_0x0060
            goto L_0x0067
        L_0x0060:
            r18 = r3
            r19 = r4
            r3 = r1
            goto L_0x0189
        L_0x0067:
            oOOO0O0O.o0OOoOo.OooOOOO r12 = r0.sps
            r12.Wja3o2vx62(r5)
            oOOO0O0O.o0OOoOo.OooOOOO r12 = r0.pps
            r12.Wja3o2vx62(r5)
            boolean r12 = r0.hasOutputFormat
            if (r12 != 0) goto L_0x0134
            oOOO0O0O.o0OOoOo.OooOOOO r12 = r0.sps
            boolean r12 = r12.eyd3OXAZgV()
            if (r12 == 0) goto L_0x0060
            oOOO0O0O.o0OOoOo.OooOOOO r12 = r0.pps
            boolean r12 = r12.eyd3OXAZgV()
            if (r12 == 0) goto L_0x0060
            java.util.ArrayList r12 = new java.util.ArrayList
            r12.<init>()
            oOOO0O0O.o0OOoOo.OooOOOO r15 = r0.sps
            byte[] r2 = r15.HISPj7KHQ7
            int r15 = r15.Wja3o2vx62
            byte[] r2 = java.util.Arrays.copyOf(r2, r15)
            r12.add(r2)
            oOOO0O0O.o0OOoOo.OooOOOO r2 = r0.pps
            byte[] r15 = r2.HISPj7KHQ7
            int r2 = r2.Wja3o2vx62
            byte[] r2 = java.util.Arrays.copyOf(r15, r2)
            r12.add(r2)
            oOOO0O0O.o0OOoOo.OooOOOO r2 = r0.sps
            byte[] r15 = r2.HISPj7KHQ7
            int r2 = r2.Wja3o2vx62
            oOOO0O0O.o0Oo0Oo.OooOo0o r2 = oOOO0O0O.o0Oo0Oo.OooOo.DxDJysLV5r(r1, r2, r15)
            oOOO0O0O.o0OOoOo.OooOOOO r15 = r0.pps
            byte[] r1 = r15.HISPj7KHQ7
            int r15 = r15.Wja3o2vx62
            r18 = r3
            oOOO0O0O.o0Oo0Oo.OooOoo r3 = new oOOO0O0O.o0Oo0Oo.OooOoo
            r3.<init>(r1, r14, r15)
            int r1 = r3.R7N8DF4OVS()
            int r15 = r3.R7N8DF4OVS()
            r3.OooO00o()
            boolean r3 = r3.DxDJysLV5r()
            oOOO0O0O.o0Oo0Oo.OooOo0O r14 = new oOOO0O0O.o0Oo0Oo.OooOo0O
            r14.<init>(r1, r15, r3)
            int r1 = r2.HISPj7KHQ7
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r3 = r2.Wja3o2vx62
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r15 = r2.eyd3OXAZgV
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r3, r15}
            java.lang.String r3 = "avc1.%02X%02X%02X"
            java.lang.String r1 = java.lang.String.format(r3, r1)
            oOOO0O0O.o0OOo0oO.OooOoO0 r3 = r0.output
            oOOO0O0O.o0OOo0O.OooOooo r15 = new oOOO0O0O.o0OOo0O.OooOooo
            r15.<init>()
            r19 = r4
            java.lang.String r4 = r0.formatId
            r15.Oooo0(r4)
            java.lang.String r4 = "video/avc"
            r15.OoooOO0(r4)
            r15.OooOoO0(r1)
            int r1 = r2.BsUTWEAMAI
            r15.OoooOoO(r1)
            int r1 = r2.R7N8DF4OVS
            r15.Oooo00O(r1)
            float r1 = r2.cWbN6pumKk
            r15.OoooO00(r1)
            r15.Oooo0O0(r12)
            oOOO0O0O.o0OOo0O.Oooo000 r1 = new oOOO0O0O.o0OOo0O.Oooo000
            r1.<init>(r15)
            r3.Wja3o2vx62(r1)
            r1 = 1
            r0.hasOutputFormat = r1
            oOOO0O0O.o0OOoOo.OooO0oo r1 = r0.sampleReader
            r1.BsUTWEAMAI(r2)
            oOOO0O0O.o0OOoOo.OooO0oo r1 = r0.sampleReader
            r1.DxDJysLV5r(r14)
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.sps
            r1.DxDJysLV5r()
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.pps
            r1.DxDJysLV5r()
            r3 = 3
            goto L_0x0189
        L_0x0134:
            r18 = r3
            r19 = r4
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.sps
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 == 0) goto L_0x0156
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.sps
            byte[] r2 = r1.HISPj7KHQ7
            int r1 = r1.Wja3o2vx62
            r3 = 3
            oOOO0O0O.o0Oo0Oo.OooOo0o r1 = oOOO0O0O.o0Oo0Oo.OooOo.DxDJysLV5r(r3, r1, r2)
            oOOO0O0O.o0OOoOo.OooO0oo r2 = r0.sampleReader
            r2.BsUTWEAMAI(r1)
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.sps
            r1.DxDJysLV5r()
            goto L_0x0189
        L_0x0156:
            r3 = 3
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.pps
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 == 0) goto L_0x0189
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.pps
            byte[] r2 = r1.HISPj7KHQ7
            int r1 = r1.Wja3o2vx62
            oOOO0O0O.o0Oo0Oo.OooOoo r4 = new oOOO0O0O.o0Oo0Oo.OooOoo
            r12 = 4
            r4.<init>(r2, r12, r1)
            int r1 = r4.R7N8DF4OVS()
            int r2 = r4.R7N8DF4OVS()
            r4.OooO00o()
            boolean r4 = r4.DxDJysLV5r()
            oOOO0O0O.o0Oo0Oo.OooOo0O r12 = new oOOO0O0O.o0Oo0Oo.OooOo0O
            r12.<init>(r1, r2, r4)
            oOOO0O0O.o0OOoOo.OooO0oo r1 = r0.sampleReader
            r1.DxDJysLV5r(r12)
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.pps
            r1.DxDJysLV5r()
        L_0x0189:
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.sei
            boolean r1 = r1.Wja3o2vx62(r5)
            if (r1 == 0) goto L_0x01b1
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.sei
            byte[] r2 = r1.HISPj7KHQ7
            int r1 = r1.Wja3o2vx62
            int r1 = oOOO0O0O.o0Oo0Oo.OooOo.BsUTWEAMAI(r2, r1)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.seiWrapper
            oOOO0O0O.o0OOoOo.OooOOOO r4 = r0.sei
            byte[] r4 = r4.HISPj7KHQ7
            r2.OooOoO0(r4, r1)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r1 = r0.seiWrapper
            r2 = 4
            r1.OooOoOO(r2)
            oOOO0O0O.o0OOoOo.OooOoO r1 = r0.seiReader
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.seiWrapper
            r1.HISPj7KHQ7(r7, r2)
        L_0x01b1:
            oOOO0O0O.o0OOoOo.OooO0oo r12 = r0.sampleReader
            boolean r14 = r0.hasOutputFormat
            boolean r15 = r0.randomAccessIndicator
            r16 = r9
            boolean r1 = r12.Wja3o2vx62(r13, r14, r15, r16)
            if (r1 == 0) goto L_0x01c2
            r1 = 0
            r0.randomAccessIndicator = r1
        L_0x01c2:
            long r12 = r0.pesTimeUs
            boolean r1 = r0.hasOutputFormat
            if (r1 == 0) goto L_0x01d0
            oOOO0O0O.o0OOoOo.OooO0oo r1 = r0.sampleReader
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 == 0) goto L_0x01da
        L_0x01d0:
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.sps
            r1.BsUTWEAMAI(r11)
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.pps
            r1.BsUTWEAMAI(r11)
        L_0x01da:
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.sei
            r1.BsUTWEAMAI(r11)
            oOOO0O0O.o0OOoOo.OooO0oo r8 = r0.sampleReader
            r8.cWbN6pumKk(r9, r11, r12)
            r1 = r3
            r2 = r6
            r3 = r18
            r4 = r19
            goto L_0x002b
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4410OooO.HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.OooOoo0):void");
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        oooo0.HISPj7KHQ7();
        this.formatId = oooo0.Wja3o2vx62();
        C4336OooOoO0 track = oooO0oo.track(oooo0.eyd3OXAZgV(), 2);
        this.output = track;
        this.sampleReader = new C4418OooO0oo(track, this.allowNonIdrKeyframes, this.detectAccessUnits);
        this.seiReader.Wja3o2vx62(oooO0oo, oooo0);
    }

    public final void eyd3OXAZgV(int i, long j) {
        if (j != C.TIME_UNSET) {
            this.pesTimeUs = j;
        }
        this.randomAccessIndicator = ((i & 2) != 0) | this.randomAccessIndicator;
    }

    public final void packetFinished() {
    }

    public final void seek() {
        this.totalBytesWritten = 0;
        this.randomAccessIndicator = false;
        this.pesTimeUs = C.TIME_UNSET;
        OooOo.HISPj7KHQ7(this.prefixFlags);
        this.sps.DxDJysLV5r();
        this.pps.DxDJysLV5r();
        this.sei.DxDJysLV5r();
        C4418OooO0oo oooO0oo = this.sampleReader;
        if (oooO0oo != null) {
            oooO0oo.R7N8DF4OVS();
        }
    }
}
