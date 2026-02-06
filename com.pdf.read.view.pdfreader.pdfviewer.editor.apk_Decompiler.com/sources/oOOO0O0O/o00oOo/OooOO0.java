package oOOO0O0O.o00OOO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oOO00O.DxDJysLV5r;

public final class OooOO0 implements OooO0O0 {
    private final boolean allowNonIdrKeyframes;
    private final boolean detectAccessUnits;
    private String formatId;
    private boolean hasOutputFormat;
    private C2210OoooO00 output;
    private long pesTimeUs = C.TIME_UNSET;
    private final C2304OooOOoo pps = new C2304OooOOoo(8);
    private final boolean[] prefixFlags = new boolean[3];
    private boolean randomAccessIndicator;
    private OooO sampleReader;
    private final C2304OooOOoo sei = new C2304OooOOoo(6);
    private final C2311OooOoo seiReader;
    private final C1913OooOOOo seiWrapper = new C1913OooOOOo();
    private final C2304OooOOoo sps = new C2304OooOOoo(7);
    private long totalBytesWritten;

    public OooOO0(C2311OooOoo oooOoo, boolean z, boolean z2) {
        this.seiReader = oooOoo;
        this.allowNonIdrKeyframes = z;
        this.detectAccessUnits = z2;
    }

    public final void BsUTWEAMAI(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        oooo0o.HISPj7KHQ7();
        this.formatId = oooo0o.Wja3o2vx62();
        C2210OoooO00 track = oooOOo.track(oooo0o.eyd3OXAZgV(), 2);
        this.output = track;
        this.sampleReader = new OooO(track, this.allowNonIdrKeyframes, this.detectAccessUnits);
        this.seiReader.Wja3o2vx62(oooOOo, oooo0o);
    }

    public final void DxDJysLV5r(boolean z) {
        C8253OooO0Oo.OooOOOO(this.output);
        int i = C1919OooOo0o.HISPj7KHQ7;
        if (z) {
            this.sampleReader.Wja3o2vx62(this.totalBytesWritten);
        }
    }

    public final void HISPj7KHQ7(byte[] bArr, int i, int i2) {
        if (!this.hasOutputFormat || this.sampleReader.DxDJysLV5r()) {
            this.sps.HISPj7KHQ7(bArr, i, i2);
            this.pps.HISPj7KHQ7(bArr, i, i2);
        }
        this.sei.HISPj7KHQ7(bArr, i, i2);
        this.sampleReader.HISPj7KHQ7(bArr, i, i2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x01c0  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x01ea  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x01ee  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x01fd  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0207 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o00O00O.C1913OooOOOo r19) {
        /*
            r18 = this;
            r0 = r18
            r1 = 3
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.output
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r2)
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            int r2 = r19.BsUTWEAMAI()
            int r3 = r19.R7N8DF4OVS()
            byte[] r4 = r19.DxDJysLV5r()
            long r5 = r0.totalBytesWritten
            int r7 = r19.HISPj7KHQ7()
            long r7 = (long) r7
            long r5 = r5 + r7
            r0.totalBytesWritten = r5
            oOOO0O0O.o00O0OoO.OoooO00 r5 = r0.output
            int r6 = r19.HISPj7KHQ7()
            r7 = 0
            r8 = r19
            r5.eyd3OXAZgV(r8, r6, r7)
        L_0x002c:
            boolean[] r5 = r0.prefixFlags
            int r5 = oOOO0O0O.oOO00O.DxDJysLV5r.Wja3o2vx62(r4, r2, r3, r5)
            if (r5 != r3) goto L_0x0038
            r0.HISPj7KHQ7(r4, r2, r3)
            return
        L_0x0038:
            int r6 = r5 + 3
            byte r8 = r4[r6]
            r12 = r8 & 31
            int r8 = r5 - r2
            if (r8 <= 0) goto L_0x0045
            r0.HISPj7KHQ7(r4, r2, r5)
        L_0x0045:
            int r2 = r3 - r5
            long r9 = r0.totalBytesWritten
            long r13 = (long) r2
            long r10 = r9 - r13
            if (r8 >= 0) goto L_0x0050
            int r5 = -r8
            goto L_0x0051
        L_0x0050:
            r5 = r7
        L_0x0051:
            long r8 = r0.pesTimeUs
            boolean r13 = r0.hasOutputFormat
            r14 = 4
            if (r13 == 0) goto L_0x0068
            oOOO0O0O.o00OOO.OooO r13 = r0.sampleReader
            boolean r13 = r13.DxDJysLV5r()
            if (r13 == 0) goto L_0x0061
            goto L_0x0068
        L_0x0061:
            r16 = r3
            r17 = r4
            r4 = r1
            goto L_0x01b8
        L_0x0068:
            oOOO0O0O.o00OOO.OooOOoo r13 = r0.sps
            r13.Wja3o2vx62(r5)
            oOOO0O0O.o00OOO.OooOOoo r13 = r0.pps
            r13.Wja3o2vx62(r5)
            boolean r13 = r0.hasOutputFormat
            if (r13 != 0) goto L_0x0163
            oOOO0O0O.o00OOO.OooOOoo r13 = r0.sps
            boolean r13 = r13.eyd3OXAZgV()
            if (r13 == 0) goto L_0x0061
            oOOO0O0O.o00OOO.OooOOoo r13 = r0.pps
            boolean r13 = r13.eyd3OXAZgV()
            if (r13 == 0) goto L_0x0061
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            oOOO0O0O.o00OOO.OooOOoo r15 = r0.sps
            byte[] r7 = r15.HISPj7KHQ7
            int r15 = r15.Wja3o2vx62
            byte[] r7 = java.util.Arrays.copyOf(r7, r15)
            r13.add(r7)
            oOOO0O0O.o00OOO.OooOOoo r7 = r0.pps
            byte[] r15 = r7.HISPj7KHQ7
            int r7 = r7.Wja3o2vx62
            byte[] r7 = java.util.Arrays.copyOf(r15, r7)
            r13.add(r7)
            oOOO0O0O.o00OOO.OooOOoo r7 = r0.sps
            byte[] r15 = r7.HISPj7KHQ7
            int r7 = r7.Wja3o2vx62
            oOOO0O0O.oOO00O.eyd3OXAZgV r7 = oOOO0O0O.oOO00O.DxDJysLV5r.DxDJysLV5r(r1, r7, r15)
            oOOO0O0O.o00OOO.OooOOoo r15 = r0.pps
            byte[] r1 = r15.HISPj7KHQ7
            int r15 = r15.Wja3o2vx62
            r16 = r3
            oOOO0O0O.oOO00O.BsUTWEAMAI r3 = new oOOO0O0O.oOO00O.BsUTWEAMAI
            r3.<init>(r1, r14, r15)
            int r1 = r3.R7N8DF4OVS()
            int r15 = r3.R7N8DF4OVS()
            r3.OooO00o()
            boolean r3 = r3.DxDJysLV5r()
            oOOO0O0O.oOO00O.Wja3o2vx62 r14 = new oOOO0O0O.oOO00O.Wja3o2vx62
            r14.<init>(r1, r15, r3)
            int r1 = r7.HISPj7KHQ7
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            int r3 = r7.Wja3o2vx62
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r15 = r7.eyd3OXAZgV
            java.lang.Integer r15 = java.lang.Integer.valueOf(r15)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r3, r15}
            java.lang.String r3 = "avc1.%02X%02X%02X"
            java.lang.String r1 = java.lang.String.format(r3, r1)
            oOOO0O0O.o00O0OoO.OoooO00 r3 = r0.output
            oOOO0O0O.o00O000.OooOO0O r15 = new oOOO0O0O.o00O000.OooOO0O
            r15.<init>()
            r17 = r4
            java.lang.String r4 = r0.formatId
            r15.OoooO0(r4)
            java.lang.String r4 = "video/avc"
            r15.OooooOo(r4)
            r15.Oooo000(r1)
            int r1 = r7.BsUTWEAMAI
            r15.o00O0O(r1)
            int r1 = r7.R7N8DF4OVS
            r15.Oooo(r1)
            oOOO0O0O.o00O000.OooO0O0 r1 = new oOOO0O0O.o00O000.OooO0O0
            r1.<init>()
            int r4 = r7.OooO0oO
            r1.DxDJysLV5r(r4)
            int r4 = r7.OooO0oo
            r1.eyd3OXAZgV(r4)
            int r4 = r7.OooO
            r1.BsUTWEAMAI(r4)
            int r4 = r7.SJowARcXwM
            int r4 = r4 + 8
            r1.cWbN6pumKk(r4)
            int r4 = r7.OyIbF7L6XB
            int r4 = r4 + 8
            r1.Wja3o2vx62(r4)
            oOOO0O0O.o00O000.OooO0OO r1 = r1.HISPj7KHQ7()
            r15.Oooo00O(r1)
            float r1 = r7.cWbN6pumKk
            r15.Ooooo00(r1)
            r15.OoooO0O(r13)
            int r1 = r7.OooOO0
            r15.OoooOOo(r1)
            androidx.media3.common.Wja3o2vx62 r1 = new androidx.media3.common.Wja3o2vx62
            r1.<init>(r15)
            r3.Wja3o2vx62(r1)
            r1 = 1
            r0.hasOutputFormat = r1
            oOOO0O0O.o00OOO.OooO r1 = r0.sampleReader
            r1.R7N8DF4OVS(r7)
            oOOO0O0O.o00OOO.OooO r1 = r0.sampleReader
            r1.BsUTWEAMAI(r14)
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.sps
            r1.DxDJysLV5r()
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.pps
            r1.DxDJysLV5r()
            r4 = 3
            goto L_0x01b8
        L_0x0163:
            r16 = r3
            r17 = r4
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.sps
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 == 0) goto L_0x0185
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.sps
            byte[] r3 = r1.HISPj7KHQ7
            int r1 = r1.Wja3o2vx62
            r4 = 3
            oOOO0O0O.oOO00O.eyd3OXAZgV r1 = oOOO0O0O.oOO00O.DxDJysLV5r.DxDJysLV5r(r4, r1, r3)
            oOOO0O0O.o00OOO.OooO r3 = r0.sampleReader
            r3.R7N8DF4OVS(r1)
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.sps
            r1.DxDJysLV5r()
            goto L_0x01b8
        L_0x0185:
            r4 = 3
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.pps
            boolean r1 = r1.eyd3OXAZgV()
            if (r1 == 0) goto L_0x01b8
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.pps
            byte[] r3 = r1.HISPj7KHQ7
            int r1 = r1.Wja3o2vx62
            oOOO0O0O.oOO00O.BsUTWEAMAI r7 = new oOOO0O0O.oOO00O.BsUTWEAMAI
            r13 = 4
            r7.<init>(r3, r13, r1)
            int r1 = r7.R7N8DF4OVS()
            int r3 = r7.R7N8DF4OVS()
            r7.OooO00o()
            boolean r7 = r7.DxDJysLV5r()
            oOOO0O0O.oOO00O.Wja3o2vx62 r13 = new oOOO0O0O.oOO00O.Wja3o2vx62
            r13.<init>(r1, r3, r7)
            oOOO0O0O.o00OOO.OooO r1 = r0.sampleReader
            r1.BsUTWEAMAI(r13)
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.pps
            r1.DxDJysLV5r()
        L_0x01b8:
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.sei
            boolean r1 = r1.Wja3o2vx62(r5)
            if (r1 == 0) goto L_0x01e0
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.sei
            byte[] r3 = r1.HISPj7KHQ7
            int r1 = r1.Wja3o2vx62
            int r1 = oOOO0O0O.oOO00O.DxDJysLV5r.R7N8DF4OVS(r3, r1)
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.seiWrapper
            oOOO0O0O.o00OOO.OooOOoo r5 = r0.sei
            byte[] r5 = r5.HISPj7KHQ7
            r3.OooOoo0(r5, r1)
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.seiWrapper
            r3 = 4
            r1.OooOooO(r3)
            oOOO0O0O.o00OOO.OooOoo r1 = r0.seiReader
            oOOO0O0O.o00O00O.OooOOOo r3 = r0.seiWrapper
            r1.HISPj7KHQ7(r8, r3)
        L_0x01e0:
            oOOO0O0O.o00OOO.OooO r1 = r0.sampleReader
            boolean r3 = r0.hasOutputFormat
            boolean r1 = r1.eyd3OXAZgV(r10, r2, r3)
            if (r1 == 0) goto L_0x01ee
            r1 = 0
            r0.randomAccessIndicator = r1
            goto L_0x01ef
        L_0x01ee:
            r1 = 0
        L_0x01ef:
            long r13 = r0.pesTimeUs
            boolean r2 = r0.hasOutputFormat
            if (r2 == 0) goto L_0x01fd
            oOOO0O0O.o00OOO.OooO r2 = r0.sampleReader
            boolean r2 = r2.DxDJysLV5r()
            if (r2 == 0) goto L_0x0207
        L_0x01fd:
            oOOO0O0O.o00OOO.OooOOoo r2 = r0.sps
            r2.BsUTWEAMAI(r12)
            oOOO0O0O.o00OOO.OooOOoo r2 = r0.pps
            r2.BsUTWEAMAI(r12)
        L_0x0207:
            oOOO0O0O.o00OOO.OooOOoo r2 = r0.sei
            r2.BsUTWEAMAI(r12)
            oOOO0O0O.o00OOO.OooO r9 = r0.sampleReader
            boolean r15 = r0.randomAccessIndicator
            r9.OyIbF7L6XB(r10, r12, r13, r15)
            r7 = r1
            r1 = r4
            r2 = r6
            r3 = r16
            r4 = r17
            goto L_0x002c
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.OooOO0.Wja3o2vx62(oOOO0O0O.o00O00O.OooOOOo):void");
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.pesTimeUs = j;
        this.randomAccessIndicator = ((i & 2) != 0) | this.randomAccessIndicator;
    }

    public final void seek() {
        this.totalBytesWritten = 0;
        this.randomAccessIndicator = false;
        this.pesTimeUs = C.TIME_UNSET;
        DxDJysLV5r.HISPj7KHQ7(this.prefixFlags);
        this.sps.DxDJysLV5r();
        this.pps.DxDJysLV5r();
        this.sei.DxDJysLV5r();
        OooO oooO = this.sampleReader;
        if (oooO != null) {
            oooO.cWbN6pumKk();
        }
    }
}
