package oOOO0O0O.o00OOO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oOO00O.DxDJysLV5r;

/* renamed from: oOOO0O0O.o00OOO.OooOO0o  reason: case insensitive filesystem */
public final class C2300OooOO0o implements OooO0O0 {
    private static final int AUD_NUT = 35;
    private static final int BLA_W_LP = 16;
    private static final int CRA_NUT = 21;
    private static final int PPS_NUT = 34;
    private static final int PREFIX_SEI_NUT = 39;
    private static final int RASL_R = 9;
    private static final int SPS_NUT = 33;
    private static final int SUFFIX_SEI_NUT = 40;
    private static final String TAG = "H265Reader";
    private static final int VPS_NUT = 32;
    private String formatId;
    private boolean hasOutputFormat;
    private C2210OoooO00 output;
    private long pesTimeUs = C.TIME_UNSET;
    private final C2304OooOOoo pps = new C2304OooOOoo(34);
    private final boolean[] prefixFlags = new boolean[3];
    private final C2304OooOOoo prefixSei = new C2304OooOOoo(39);
    private OooOO0O sampleReader;
    private final C2311OooOoo seiReader;
    private final C1913OooOOOo seiWrapper = new C1913OooOOOo();
    private final C2304OooOOoo sps = new C2304OooOOoo(33);
    private final C2304OooOOoo suffixSei = new C2304OooOOoo(40);
    private long totalBytesWritten;
    private final C2304OooOOoo vps = new C2304OooOOoo(32);

    public C2300OooOO0o(C2311OooOoo oooOoo) {
        this.seiReader = oooOoo;
    }

    public final void BsUTWEAMAI(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        oooo0o.HISPj7KHQ7();
        this.formatId = oooo0o.Wja3o2vx62();
        C2210OoooO00 track = oooOOo.track(oooo0o.eyd3OXAZgV(), 2);
        this.output = track;
        this.sampleReader = new OooOO0O(track);
        this.seiReader.Wja3o2vx62(oooOOo, oooo0o);
    }

    public final void DxDJysLV5r(boolean z) {
        C8253OooO0Oo.OooOOOO(this.output);
        int i = C1919OooOo0o.HISPj7KHQ7;
        if (z) {
            this.sampleReader.HISPj7KHQ7(this.totalBytesWritten);
        }
    }

    public final void HISPj7KHQ7(int i, int i2, byte[] bArr) {
        this.sampleReader.DxDJysLV5r(bArr, i, i2);
        if (!this.hasOutputFormat) {
            this.vps.HISPj7KHQ7(bArr, i, i2);
            this.sps.HISPj7KHQ7(bArr, i, i2);
            this.pps.HISPj7KHQ7(bArr, i, i2);
        }
        this.prefixSei.HISPj7KHQ7(bArr, i, i2);
        this.suffixSei.HISPj7KHQ7(bArr, i, i2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0161  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0188  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x01bc  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x01ce  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o00O00O.C1913OooOOOo r30) {
        /*
            r29 = this;
            r0 = r29
            r1 = 3
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.output
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r2)
            int r2 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
        L_0x000a:
            int r2 = r30.HISPj7KHQ7()
            if (r2 <= 0) goto L_0x01e6
            int r2 = r30.BsUTWEAMAI()
            int r3 = r30.R7N8DF4OVS()
            byte[] r4 = r30.DxDJysLV5r()
            long r5 = r0.totalBytesWritten
            int r7 = r30.HISPj7KHQ7()
            long r7 = (long) r7
            long r5 = r5 + r7
            r0.totalBytesWritten = r5
            oOOO0O0O.o00O0OoO.OoooO00 r5 = r0.output
            int r6 = r30.HISPj7KHQ7()
            r7 = 0
            r8 = r30
            r5.eyd3OXAZgV(r8, r6, r7)
        L_0x0032:
            if (r2 >= r3) goto L_0x000a
            boolean[] r5 = r0.prefixFlags
            int r5 = oOOO0O0O.oOO00O.DxDJysLV5r.Wja3o2vx62(r4, r2, r3, r5)
            if (r5 != r3) goto L_0x0040
            r0.HISPj7KHQ7(r2, r3, r4)
            return
        L_0x0040:
            int r6 = r5 + 3
            byte r9 = r4[r6]
            r9 = r9 & 126(0x7e, float:1.77E-43)
            r10 = 1
            int r9 = r9 >> r10
            int r11 = r5 - r2
            if (r11 <= 0) goto L_0x004f
            r0.HISPj7KHQ7(r2, r5, r4)
        L_0x004f:
            int r14 = r3 - r5
            long r12 = r0.totalBytesWritten
            long r1 = (long) r14
            long r12 = r12 - r1
            if (r11 >= 0) goto L_0x005a
            int r1 = -r11
            r2 = r6
            goto L_0x005c
        L_0x005a:
            r2 = r6
            r1 = r7
        L_0x005c:
            long r5 = r0.pesTimeUs
            oOOO0O0O.o00OOO.OooOO0O r15 = r0.sampleReader
            boolean r11 = r0.hasOutputFormat
            r15.Wja3o2vx62(r12, r14, r11)
            boolean r11 = r0.hasOutputFormat
            if (r11 != 0) goto L_0x014e
            oOOO0O0O.o00OOO.OooOOoo r11 = r0.vps
            r11.Wja3o2vx62(r1)
            oOOO0O0O.o00OOO.OooOOoo r11 = r0.sps
            r11.Wja3o2vx62(r1)
            oOOO0O0O.o00OOO.OooOOoo r11 = r0.pps
            r11.Wja3o2vx62(r1)
            oOOO0O0O.o00OOO.OooOOoo r11 = r0.vps
            boolean r11 = r11.eyd3OXAZgV()
            if (r11 == 0) goto L_0x014e
            oOOO0O0O.o00OOO.OooOOoo r11 = r0.sps
            boolean r11 = r11.eyd3OXAZgV()
            if (r11 == 0) goto L_0x014e
            oOOO0O0O.o00OOO.OooOOoo r11 = r0.pps
            boolean r11 = r11.eyd3OXAZgV()
            if (r11 == 0) goto L_0x014e
            oOOO0O0O.o00O0OoO.OoooO00 r11 = r0.output
            java.lang.String r15 = r0.formatId
            oOOO0O0O.o00OOO.OooOOoo r10 = r0.vps
            oOOO0O0O.o00OOO.OooOOoo r7 = r0.sps
            r19 = r2
            oOOO0O0O.o00OOO.OooOOoo r2 = r0.pps
            r20 = r3
            int r3 = r10.Wja3o2vx62
            r21 = r4
            int r4 = r7.Wja3o2vx62
            int r4 = r4 + r3
            int r8 = r2.Wja3o2vx62
            int r4 = r4 + r8
            byte[] r4 = new byte[r4]
            byte[] r8 = r10.HISPj7KHQ7
            r22 = r9
            r9 = 0
            java.lang.System.arraycopy(r8, r9, r4, r9, r3)
            byte[] r3 = r7.HISPj7KHQ7
            int r8 = r10.Wja3o2vx62
            r18 = r14
            int r14 = r7.Wja3o2vx62
            java.lang.System.arraycopy(r3, r9, r4, r8, r14)
            byte[] r3 = r2.HISPj7KHQ7
            int r8 = r10.Wja3o2vx62
            int r10 = r7.Wja3o2vx62
            int r8 = r8 + r10
            int r2 = r2.Wja3o2vx62
            java.lang.System.arraycopy(r3, r9, r4, r8, r2)
            byte[] r2 = r7.HISPj7KHQ7
            int r3 = r7.Wja3o2vx62
            r7 = 3
            oOOO0O0O.oOO00O.HISPj7KHQ7 r2 = oOOO0O0O.oOO00O.DxDJysLV5r.eyd3OXAZgV(r7, r3, r2)
            int r3 = r2.eyd3OXAZgV
            int r8 = r2.DxDJysLV5r
            int r10 = r2.HISPj7KHQ7
            boolean r14 = r2.Wja3o2vx62
            int[] r7 = r2.cWbN6pumKk
            int r9 = r2.SJowARcXwM
            r23 = r10
            r24 = r14
            r25 = r3
            r26 = r8
            r27 = r7
            r28 = r9
            java.lang.String r3 = oOOO0O0O.o00O00O.eyd3OXAZgV.HISPj7KHQ7(r23, r24, r25, r26, r27, r28)
            oOOO0O0O.o00O000.OooOO0O r7 = new oOOO0O0O.o00O000.OooOO0O
            r7.<init>()
            r7.OoooO0(r15)
            java.lang.String r8 = "video/hevc"
            r7.OooooOo(r8)
            r7.Oooo000(r3)
            int r3 = r2.OyIbF7L6XB
            r7.o00O0O(r3)
            int r3 = r2.OooO00o
            r7.Oooo(r3)
            oOOO0O0O.o00O000.OooO0O0 r3 = new oOOO0O0O.o00O000.OooO0O0
            r3.<init>()
            int r8 = r2.OooO0Oo
            r3.DxDJysLV5r(r8)
            int r8 = r2.OooO0o0
            r3.eyd3OXAZgV(r8)
            int r8 = r2.OooO0o
            r3.BsUTWEAMAI(r8)
            int r8 = r2.BsUTWEAMAI
            int r8 = r8 + 8
            r3.cWbN6pumKk(r8)
            int r8 = r2.R7N8DF4OVS
            int r8 = r8 + 8
            r3.Wja3o2vx62(r8)
            oOOO0O0O.o00O000.OooO0OO r3 = r3.HISPj7KHQ7()
            r7.Oooo00O(r3)
            float r3 = r2.OooO0O0
            r7.Ooooo00(r3)
            int r2 = r2.OooO0OO
            r7.OoooOOo(r2)
            java.util.List r2 = java.util.Collections.singletonList(r4)
            r7.OoooO0O(r2)
            androidx.media3.common.Wja3o2vx62 r2 = new androidx.media3.common.Wja3o2vx62
            r2.<init>(r7)
            r11.Wja3o2vx62(r2)
            r2 = 1
            r0.hasOutputFormat = r2
            goto L_0x0158
        L_0x014e:
            r19 = r2
            r20 = r3
            r21 = r4
            r22 = r9
            r18 = r14
        L_0x0158:
            oOOO0O0O.o00OOO.OooOOoo r2 = r0.prefixSei
            boolean r2 = r2.Wja3o2vx62(r1)
            r3 = 5
            if (r2 == 0) goto L_0x0180
            oOOO0O0O.o00OOO.OooOOoo r2 = r0.prefixSei
            byte[] r4 = r2.HISPj7KHQ7
            int r2 = r2.Wja3o2vx62
            int r2 = oOOO0O0O.oOO00O.DxDJysLV5r.R7N8DF4OVS(r4, r2)
            oOOO0O0O.o00O00O.OooOOOo r4 = r0.seiWrapper
            oOOO0O0O.o00OOO.OooOOoo r7 = r0.prefixSei
            byte[] r7 = r7.HISPj7KHQ7
            r4.OooOoo0(r7, r2)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.seiWrapper
            r2.OooOooo(r3)
            oOOO0O0O.o00OOO.OooOoo r2 = r0.seiReader
            oOOO0O0O.o00O00O.OooOOOo r4 = r0.seiWrapper
            r2.HISPj7KHQ7(r5, r4)
        L_0x0180:
            oOOO0O0O.o00OOO.OooOOoo r2 = r0.suffixSei
            boolean r1 = r2.Wja3o2vx62(r1)
            if (r1 == 0) goto L_0x01a7
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.suffixSei
            byte[] r2 = r1.HISPj7KHQ7
            int r1 = r1.Wja3o2vx62
            int r1 = oOOO0O0O.oOO00O.DxDJysLV5r.R7N8DF4OVS(r2, r1)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.seiWrapper
            oOOO0O0O.o00OOO.OooOOoo r4 = r0.suffixSei
            byte[] r4 = r4.HISPj7KHQ7
            r2.OooOoo0(r4, r1)
            oOOO0O0O.o00O00O.OooOOOo r1 = r0.seiWrapper
            r1.OooOooo(r3)
            oOOO0O0O.o00OOO.OooOoo r1 = r0.seiReader
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.seiWrapper
            r1.HISPj7KHQ7(r5, r2)
        L_0x01a7:
            long r1 = r0.pesTimeUs
            oOOO0O0O.o00OOO.OooOO0O r11 = r0.sampleReader
            boolean r3 = r0.hasOutputFormat
            r14 = r18
            r15 = r22
            r16 = r1
            r18 = r3
            r11.R7N8DF4OVS(r12, r14, r15, r16, r18)
            boolean r1 = r0.hasOutputFormat
            if (r1 != 0) goto L_0x01ce
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.vps
            r2 = r22
            r1.BsUTWEAMAI(r2)
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.sps
            r1.BsUTWEAMAI(r2)
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.pps
            r1.BsUTWEAMAI(r2)
            goto L_0x01d0
        L_0x01ce:
            r2 = r22
        L_0x01d0:
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.prefixSei
            r1.BsUTWEAMAI(r2)
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.suffixSei
            r1.BsUTWEAMAI(r2)
            r8 = r30
            r2 = r19
            r3 = r20
            r4 = r21
            r1 = 3
            r7 = 0
            goto L_0x0032
        L_0x01e6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.C2300OooOO0o.Wja3o2vx62(oOOO0O0O.o00O00O.OooOOOo):void");
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.pesTimeUs = j;
    }

    public final void seek() {
        this.totalBytesWritten = 0;
        this.pesTimeUs = C.TIME_UNSET;
        DxDJysLV5r.HISPj7KHQ7(this.prefixFlags);
        this.vps.DxDJysLV5r();
        this.sps.DxDJysLV5r();
        this.pps.DxDJysLV5r();
        this.prefixSei.DxDJysLV5r();
        this.suffixSei.DxDJysLV5r();
        OooOO0O oooOO0O = this.sampleReader;
        if (oooOO0O != null) {
            oooOO0O.BsUTWEAMAI();
        }
    }
}
