package oOOO0O0O.o0OOoOo;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.OooOo;

/* renamed from: oOOO0O0O.o0OOoOo.OooOO0O  reason: case insensitive filesystem */
public final class C4420OooOO0O implements C4411OooO00o {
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
    private C4336OooOoO0 output;
    private long pesTimeUs = C.TIME_UNSET;
    private final C4424OooOOOO pps = new C4424OooOOOO(34);
    private final boolean[] prefixFlags = new boolean[3];
    private final C4424OooOOOO prefixSei = new C4424OooOOOO(39);
    private C4419OooOO0 sampleReader;
    private final C4434OooOoO seiReader;
    private final C4643OooOoo0 seiWrapper = new C4643OooOoo0();
    private final C4424OooOOOO sps = new C4424OooOOOO(33);
    private final C4424OooOOOO suffixSei = new C4424OooOOOO(40);
    private long totalBytesWritten;
    private final C4424OooOOOO vps = new C4424OooOOOO(32);

    public C4420OooOO0O(C4434OooOoO oooOoO) {
        this.seiReader = oooOoO;
    }

    public final void DxDJysLV5r(int i, int i2, byte[] bArr) {
        this.sampleReader.Wja3o2vx62(bArr, i, i2);
        if (!this.hasOutputFormat) {
            this.vps.HISPj7KHQ7(bArr, i, i2);
            this.sps.HISPj7KHQ7(bArr, i, i2);
            this.pps.HISPj7KHQ7(bArr, i, i2);
        }
        this.prefixSei.HISPj7KHQ7(bArr, i, i2);
        this.suffixSei.HISPj7KHQ7(bArr, i, i2);
    }

    /* JADX WARNING: Removed duplicated region for block: B:157:0x0377  */
    /* JADX WARNING: Removed duplicated region for block: B:160:0x039f  */
    /* JADX WARNING: Removed duplicated region for block: B:163:0x03d7  */
    /* JADX WARNING: Removed duplicated region for block: B:164:0x03e9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r36) {
        /*
            r35 = this;
            r0 = r35
            r2 = 3
            r4 = 1
            oOOO0O0O.o0OOo0oO.OooOoO0 r5 = r0.output
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r5)
            int r5 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
        L_0x000b:
            int r5 = r36.HISPj7KHQ7()
            if (r5 <= 0) goto L_0x0406
            int r5 = r36.BsUTWEAMAI()
            int r6 = r36.R7N8DF4OVS()
            byte[] r7 = r36.DxDJysLV5r()
            long r8 = r0.totalBytesWritten
            int r10 = r36.HISPj7KHQ7()
            long r10 = (long) r10
            long r8 = r8 + r10
            r0.totalBytesWritten = r8
            oOOO0O0O.o0OOo0oO.OooOoO0 r8 = r0.output
            int r9 = r36.HISPj7KHQ7()
            r10 = r36
            r8.DxDJysLV5r(r9, r10)
        L_0x0032:
            if (r5 >= r6) goto L_0x0401
            boolean[] r8 = r0.prefixFlags
            int r8 = oOOO0O0O.o0Oo0Oo.OooOo.Wja3o2vx62(r7, r5, r6, r8)
            if (r8 != r6) goto L_0x0040
            r0.DxDJysLV5r(r5, r6, r7)
            return
        L_0x0040:
            int r9 = r8 + 3
            byte r11 = r7[r9]
            r11 = r11 & 126(0x7e, float:1.77E-43)
            int r11 = r11 >> r4
            int r12 = r8 - r5
            if (r12 <= 0) goto L_0x004e
            r0.DxDJysLV5r(r5, r8, r7)
        L_0x004e:
            int r15 = r6 - r8
            long r13 = r0.totalBytesWritten
            long r3 = (long) r15
            long r13 = r13 - r3
            if (r12 >= 0) goto L_0x005a
            int r4 = -r12
            r20 = r6
            goto L_0x005d
        L_0x005a:
            r20 = r6
            r4 = 0
        L_0x005d:
            long r5 = r0.pesTimeUs
            oOOO0O0O.o0OOoOo.OooOO0 r8 = r0.sampleReader
            boolean r12 = r0.hasOutputFormat
            r8.HISPj7KHQ7(r13, r15, r12)
            boolean r8 = r0.hasOutputFormat
            if (r8 != 0) goto L_0x0361
            oOOO0O0O.o0OOoOo.OooOOOO r8 = r0.vps
            r8.Wja3o2vx62(r4)
            oOOO0O0O.o0OOoOo.OooOOOO r8 = r0.sps
            r8.Wja3o2vx62(r4)
            oOOO0O0O.o0OOoOo.OooOOOO r8 = r0.pps
            r8.Wja3o2vx62(r4)
            oOOO0O0O.o0OOoOo.OooOOOO r8 = r0.vps
            boolean r8 = r8.eyd3OXAZgV()
            if (r8 == 0) goto L_0x0361
            oOOO0O0O.o0OOoOo.OooOOOO r8 = r0.sps
            boolean r8 = r8.eyd3OXAZgV()
            if (r8 == 0) goto L_0x0361
            oOOO0O0O.o0OOoOo.OooOOOO r8 = r0.pps
            boolean r8 = r8.eyd3OXAZgV()
            if (r8 == 0) goto L_0x0361
            oOOO0O0O.o0OOo0oO.OooOoO0 r8 = r0.output
            java.lang.String r12 = r0.formatId
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.vps
            oOOO0O0O.o0OOoOo.OooOOOO r2 = r0.sps
            oOOO0O0O.o0OOoOo.OooOOOO r3 = r0.pps
            r21 = r7
            int r7 = r1.Wja3o2vx62
            r22 = r8
            int r8 = r2.Wja3o2vx62
            int r8 = r8 + r7
            r23 = r9
            int r9 = r3.Wja3o2vx62
            int r8 = r8 + r9
            byte[] r9 = new byte[r8]
            byte[] r8 = r1.HISPj7KHQ7
            r10 = 0
            java.lang.System.arraycopy(r8, r10, r9, r10, r7)
            byte[] r7 = r2.HISPj7KHQ7
            int r8 = r1.Wja3o2vx62
            r24 = r11
            int r11 = r2.Wja3o2vx62
            java.lang.System.arraycopy(r7, r10, r9, r8, r11)
            byte[] r7 = r3.HISPj7KHQ7
            int r1 = r1.Wja3o2vx62
            int r8 = r2.Wja3o2vx62
            int r1 = r1 + r8
            int r3 = r3.Wja3o2vx62
            java.lang.System.arraycopy(r7, r10, r9, r1, r3)
            oOOO0O0O.o0Oo0Oo.OooOoo r1 = new oOOO0O0O.o0Oo0Oo.OooOoo
            byte[] r3 = r2.HISPj7KHQ7
            int r2 = r2.Wja3o2vx62
            r1.<init>(r3, r10, r2)
            r2 = 44
            r1.OooO0O0(r2)
            r2 = 3
            int r3 = r1.BsUTWEAMAI(r2)
            r1.OooO00o()
            r2 = 2
            int r25 = r1.BsUTWEAMAI(r2)
            boolean r26 = r1.DxDJysLV5r()
            r2 = 5
            int r27 = r1.BsUTWEAMAI(r2)
            r2 = r10
            r28 = r2
        L_0x00ef:
            r7 = 32
            if (r2 >= r7) goto L_0x0102
            boolean r7 = r1.DxDJysLV5r()
            if (r7 == 0) goto L_0x00ff
            r7 = 1
            int r8 = r7 << r2
            r28 = r28 | r8
            goto L_0x0100
        L_0x00ff:
            r7 = 1
        L_0x0100:
            int r2 = r2 + r7
            goto L_0x00ef
        L_0x0102:
            r7 = 1
            r2 = 6
            int[] r11 = new int[r2]
            r8 = r10
        L_0x0107:
            if (r8 >= r2) goto L_0x0118
            r10 = 8
            int r16 = r1.BsUTWEAMAI(r10)
            r11[r8] = r16
            int r16 = r8 + 1
            r8 = r16
            r7 = 1
            r10 = 0
            goto L_0x0107
        L_0x0118:
            r7 = r22
            r10 = 8
            int r30 = r1.BsUTWEAMAI(r10)
            r2 = 0
            r8 = 0
        L_0x0122:
            if (r8 >= r3) goto L_0x013a
            boolean r22 = r1.DxDJysLV5r()
            if (r22 == 0) goto L_0x012c
            int r2 = r2 + 89
        L_0x012c:
            boolean r22 = r1.DxDJysLV5r()
            if (r22 == 0) goto L_0x0133
            int r2 = r2 + r10
        L_0x0133:
            r16 = 1
            int r22 = r8 + 1
            r8 = r22
            goto L_0x0122
        L_0x013a:
            r1.OooO0O0(r2)
            if (r3 <= 0) goto L_0x0148
            int r2 = 8 - r3
            r16 = 2
            int r2 = r2 * 2
            r1.OooO0O0(r2)
        L_0x0148:
            r1.R7N8DF4OVS()
            int r2 = r1.R7N8DF4OVS()
            r8 = 3
            if (r2 != r8) goto L_0x0155
            r1.OooO00o()
        L_0x0155:
            int r22 = r1.R7N8DF4OVS()
            int r29 = r1.R7N8DF4OVS()
            boolean r8 = r1.DxDJysLV5r()
            if (r8 == 0) goto L_0x018e
            int r31 = r1.R7N8DF4OVS()
            int r32 = r1.R7N8DF4OVS()
            int r33 = r1.R7N8DF4OVS()
            int r34 = r1.R7N8DF4OVS()
            r8 = 1
            if (r2 == r8) goto L_0x017c
            r10 = 2
            if (r2 != r10) goto L_0x017a
            goto L_0x017c
        L_0x017a:
            r10 = r8
            goto L_0x017d
        L_0x017c:
            r10 = 2
        L_0x017d:
            if (r2 != r8) goto L_0x0181
            r2 = 2
            goto L_0x0182
        L_0x0181:
            r2 = 1
        L_0x0182:
            int r31 = r31 + r32
            int r31 = r31 * r10
            int r22 = r22 - r31
            int r33 = r33 + r34
            int r33 = r33 * r2
            int r29 = r29 - r33
        L_0x018e:
            r2 = r22
            r1.R7N8DF4OVS()
            r1.R7N8DF4OVS()
            int r10 = r1.R7N8DF4OVS()
            boolean r22 = r1.DxDJysLV5r()
            if (r22 == 0) goto L_0x01a3
            r22 = 0
            goto L_0x01a5
        L_0x01a3:
            r22 = r3
        L_0x01a5:
            r8 = r22
        L_0x01a7:
            if (r8 > r3) goto L_0x01b9
            r1.R7N8DF4OVS()
            r1.R7N8DF4OVS()
            r1.R7N8DF4OVS()
            r22 = 1
            int r31 = r8 + 1
            r8 = r31
            goto L_0x01a7
        L_0x01b9:
            r1.R7N8DF4OVS()
            r1.R7N8DF4OVS()
            r1.R7N8DF4OVS()
            r1.R7N8DF4OVS()
            r1.R7N8DF4OVS()
            r1.R7N8DF4OVS()
            boolean r3 = r1.DxDJysLV5r()
            r8 = 4
            if (r3 == 0) goto L_0x0222
            boolean r3 = r1.DxDJysLV5r()
            if (r3 == 0) goto L_0x0222
            r3 = 0
        L_0x01d9:
            if (r3 >= r8) goto L_0x0222
            r17 = r15
            r8 = 6
            r15 = 0
        L_0x01df:
            if (r15 >= r8) goto L_0x0217
            boolean r32 = r1.DxDJysLV5r()
            if (r32 != 0) goto L_0x01ef
            r1.R7N8DF4OVS()
            r33 = r13
            r8 = 1
        L_0x01ed:
            r13 = 3
            goto L_0x020d
        L_0x01ef:
            r8 = 1
            int r22 = r3 << 1
            r31 = 4
            int r22 = r22 + 4
            r33 = r13
            int r13 = r8 << r22
            r14 = 64
            int r13 = java.lang.Math.min(r14, r13)
            if (r3 <= r8) goto L_0x0205
            r1.cWbN6pumKk()
        L_0x0205:
            r14 = 0
        L_0x0206:
            if (r14 >= r13) goto L_0x01ed
            r1.cWbN6pumKk()
            int r14 = r14 + r8
            goto L_0x0206
        L_0x020d:
            if (r3 != r13) goto L_0x0211
            r14 = r13
            goto L_0x0212
        L_0x0211:
            r14 = r8
        L_0x0212:
            int r15 = r15 + r14
            r13 = r33
            r8 = 6
            goto L_0x01df
        L_0x0217:
            r33 = r13
            r8 = 1
            r13 = 3
            int r3 = r3 + r8
            r15 = r17
            r13 = r33
            r8 = 4
            goto L_0x01d9
        L_0x0222:
            r33 = r13
            r17 = r15
            r13 = 3
            r3 = 2
            r1.OooO0O0(r3)
            boolean r3 = r1.DxDJysLV5r()
            if (r3 == 0) goto L_0x023f
            r3 = 8
            r1.OooO0O0(r3)
            r1.R7N8DF4OVS()
            r1.R7N8DF4OVS()
            r1.OooO00o()
        L_0x023f:
            int r14 = r1.R7N8DF4OVS()
            r3 = 0
            r15 = 0
            r16 = 0
        L_0x0247:
            if (r15 >= r14) goto L_0x0297
            if (r15 == 0) goto L_0x024f
            boolean r16 = r1.DxDJysLV5r()
        L_0x024f:
            if (r16 == 0) goto L_0x026b
            r1.OooO00o()
            r1.R7N8DF4OVS()
            r8 = 0
        L_0x0258:
            if (r8 > r3) goto L_0x0268
            boolean r32 = r1.DxDJysLV5r()
            if (r32 == 0) goto L_0x0263
            r1.OooO00o()
        L_0x0263:
            r22 = 1
            int r8 = r8 + 1
            goto L_0x0258
        L_0x0268:
            r22 = 1
            goto L_0x0293
        L_0x026b:
            int r3 = r1.R7N8DF4OVS()
            int r8 = r1.R7N8DF4OVS()
            int r32 = r3 + r8
            r13 = 0
        L_0x0276:
            if (r13 >= r3) goto L_0x0283
            r1.R7N8DF4OVS()
            r1.OooO00o()
            r22 = 1
            int r13 = r13 + 1
            goto L_0x0276
        L_0x0283:
            r22 = 1
            r3 = 0
        L_0x0286:
            if (r3 >= r8) goto L_0x0291
            r1.R7N8DF4OVS()
            r1.OooO00o()
            int r3 = r3 + 1
            goto L_0x0286
        L_0x0291:
            r3 = r32
        L_0x0293:
            int r15 = r15 + 1
            r13 = 3
            goto L_0x0247
        L_0x0297:
            r22 = 1
            boolean r3 = r1.DxDJysLV5r()
            if (r3 == 0) goto L_0x02af
            r3 = 0
        L_0x02a0:
            int r8 = r1.R7N8DF4OVS()
            if (r3 >= r8) goto L_0x02af
            r8 = 5
            int r13 = r10 + 5
            r1.OooO0O0(r13)
            int r3 = r3 + 1
            goto L_0x02a0
        L_0x02af:
            r3 = 2
            r1.OooO0O0(r3)
            boolean r3 = r1.DxDJysLV5r()
            r10 = 1065353216(0x3f800000, float:1.0)
            if (r3 == 0) goto L_0x032b
            boolean r3 = r1.DxDJysLV5r()
            if (r3 == 0) goto L_0x02ee
            r3 = 8
            int r13 = r1.BsUTWEAMAI(r3)
            r14 = 255(0xff, float:3.57E-43)
            if (r13 != r14) goto L_0x02dd
            r13 = 16
            int r14 = r1.BsUTWEAMAI(r13)
            int r13 = r1.BsUTWEAMAI(r13)
            if (r14 == 0) goto L_0x02f0
            if (r13 == 0) goto L_0x02f0
            float r10 = (float) r14
            float r13 = (float) r13
            float r10 = r10 / r13
            goto L_0x02f0
        L_0x02dd:
            r14 = 17
            if (r13 >= r14) goto L_0x02e6
            float[] r10 = oOOO0O0O.o0Oo0Oo.OooOo.Wja3o2vx62
            r10 = r10[r13]
            goto L_0x02f0
        L_0x02e6:
            java.lang.String r14 = "Unexpected aspect_ratio_idc value: "
            java.lang.String r15 = "H265Reader"
            oOOO0O0O.o00oO0o.C3038OoooO.OooOO0(r13, r14, r15)
            goto L_0x02f0
        L_0x02ee:
            r3 = 8
        L_0x02f0:
            boolean r13 = r1.DxDJysLV5r()
            if (r13 == 0) goto L_0x02f9
            r1.OooO00o()
        L_0x02f9:
            boolean r13 = r1.DxDJysLV5r()
            if (r13 == 0) goto L_0x030e
            r13 = 4
            r1.OooO0O0(r13)
            boolean r13 = r1.DxDJysLV5r()
            if (r13 == 0) goto L_0x030e
            r13 = 24
            r1.OooO0O0(r13)
        L_0x030e:
            boolean r13 = r1.DxDJysLV5r()
            if (r13 == 0) goto L_0x031a
            r1.R7N8DF4OVS()
            r1.R7N8DF4OVS()
        L_0x031a:
            r1.OooO00o()
            boolean r1 = r1.DxDJysLV5r()
            if (r1 == 0) goto L_0x0329
            r1 = 2
            int r29 = r29 * 2
        L_0x0326:
            r13 = r29
            goto L_0x032f
        L_0x0329:
            r1 = 2
            goto L_0x0326
        L_0x032b:
            r1 = 2
            r3 = 8
            goto L_0x0326
        L_0x032f:
            r29 = r11
            java.lang.String r11 = oOOO0O0O.o0Oo0Oo.C4625DxDJysLV5r.HISPj7KHQ7(r25, r26, r27, r28, r29, r30)
            oOOO0O0O.o0OOo0O.OooOooo r14 = new oOOO0O0O.o0OOo0O.OooOooo
            r14.<init>()
            r14.Oooo0(r12)
            java.lang.String r12 = "video/hevc"
            r14.OoooOO0(r12)
            r14.OooOoO0(r11)
            r14.OoooOoO(r2)
            r14.Oooo00O(r13)
            r14.OoooO00(r10)
            java.util.List r2 = java.util.Collections.singletonList(r9)
            r14.Oooo0O0(r2)
            oOOO0O0O.o0OOo0O.Oooo000 r2 = new oOOO0O0O.o0OOo0O.Oooo000
            r2.<init>(r14)
            r7.Wja3o2vx62(r2)
            r2 = 1
            r0.hasOutputFormat = r2
            goto L_0x036f
        L_0x0361:
            r21 = r7
            r23 = r9
            r24 = r11
            r33 = r13
            r17 = r15
            r1 = 2
            r2 = 1
            r3 = 8
        L_0x036f:
            oOOO0O0O.o0OOoOo.OooOOOO r7 = r0.prefixSei
            boolean r7 = r7.Wja3o2vx62(r4)
            if (r7 == 0) goto L_0x0397
            oOOO0O0O.o0OOoOo.OooOOOO r7 = r0.prefixSei
            byte[] r8 = r7.HISPj7KHQ7
            int r7 = r7.Wja3o2vx62
            int r7 = oOOO0O0O.o0Oo0Oo.OooOo.BsUTWEAMAI(r8, r7)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r8 = r0.seiWrapper
            oOOO0O0O.o0OOoOo.OooOOOO r9 = r0.prefixSei
            byte[] r9 = r9.HISPj7KHQ7
            r8.OooOoO0(r9, r7)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = r0.seiWrapper
            r8 = 5
            r7.OooOoo0(r8)
            oOOO0O0O.o0OOoOo.OooOoO r7 = r0.seiReader
            oOOO0O0O.o0Oo0Oo.OooOoo0 r8 = r0.seiWrapper
            r7.HISPj7KHQ7(r5, r8)
        L_0x0397:
            oOOO0O0O.o0OOoOo.OooOOOO r7 = r0.suffixSei
            boolean r4 = r7.Wja3o2vx62(r4)
            if (r4 == 0) goto L_0x03bf
            oOOO0O0O.o0OOoOo.OooOOOO r4 = r0.suffixSei
            byte[] r7 = r4.HISPj7KHQ7
            int r4 = r4.Wja3o2vx62
            int r4 = oOOO0O0O.o0Oo0Oo.OooOo.BsUTWEAMAI(r7, r4)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = r0.seiWrapper
            oOOO0O0O.o0OOoOo.OooOOOO r8 = r0.suffixSei
            byte[] r8 = r8.HISPj7KHQ7
            r7.OooOoO0(r8, r4)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r4 = r0.seiWrapper
            r7 = 5
            r4.OooOoo0(r7)
            oOOO0O0O.o0OOoOo.OooOoO r4 = r0.seiReader
            oOOO0O0O.o0Oo0Oo.OooOoo0 r7 = r0.seiWrapper
            r4.HISPj7KHQ7(r5, r7)
        L_0x03bf:
            long r4 = r0.pesTimeUs
            oOOO0O0O.o0OOoOo.OooOO0 r12 = r0.sampleReader
            boolean r6 = r0.hasOutputFormat
            r7 = 3
            r13 = r33
            r15 = r17
            r16 = r24
            r17 = r4
            r19 = r6
            r12.DxDJysLV5r(r13, r15, r16, r17, r19)
            boolean r4 = r0.hasOutputFormat
            if (r4 != 0) goto L_0x03e9
            oOOO0O0O.o0OOoOo.OooOOOO r4 = r0.vps
            r5 = r24
            r4.BsUTWEAMAI(r5)
            oOOO0O0O.o0OOoOo.OooOOOO r4 = r0.sps
            r4.BsUTWEAMAI(r5)
            oOOO0O0O.o0OOoOo.OooOOOO r4 = r0.pps
            r4.BsUTWEAMAI(r5)
            goto L_0x03eb
        L_0x03e9:
            r5 = r24
        L_0x03eb:
            oOOO0O0O.o0OOoOo.OooOOOO r4 = r0.prefixSei
            r4.BsUTWEAMAI(r5)
            oOOO0O0O.o0OOoOo.OooOOOO r4 = r0.suffixSei
            r4.BsUTWEAMAI(r5)
            r10 = r36
            r4 = r2
            r2 = r7
            r6 = r20
            r7 = r21
            r5 = r23
            goto L_0x0032
        L_0x0401:
            r1 = 2
            r3 = 8
            goto L_0x000b
        L_0x0406:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4420OooOO0O.HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.OooOoo0):void");
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        oooo0.HISPj7KHQ7();
        this.formatId = oooo0.Wja3o2vx62();
        C4336OooOoO0 track = oooO0oo.track(oooo0.eyd3OXAZgV(), 2);
        this.output = track;
        this.sampleReader = new C4419OooOO0(track);
        this.seiReader.Wja3o2vx62(oooO0oo, oooo0);
    }

    public final void eyd3OXAZgV(int i, long j) {
        if (j != C.TIME_UNSET) {
            this.pesTimeUs = j;
        }
    }

    public final void packetFinished() {
    }

    public final void seek() {
        this.totalBytesWritten = 0;
        this.pesTimeUs = C.TIME_UNSET;
        OooOo.HISPj7KHQ7(this.prefixFlags);
        this.vps.DxDJysLV5r();
        this.sps.DxDJysLV5r();
        this.pps.DxDJysLV5r();
        this.prefixSei.DxDJysLV5r();
        this.suffixSei.DxDJysLV5r();
        C4419OooOO0 oooOO0 = this.sampleReader;
        if (oooOO0 != null) {
            oooOO0.eyd3OXAZgV();
        }
    }
}
