package oOOO0O0O.o00OOO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oOO00O.DxDJysLV5r;

/* renamed from: oOOO0O0O.o00OOO.OooO0oO  reason: case insensitive filesystem */
public final class C2298OooO0oO implements OooO0O0 {
    private static final float[] PIXEL_WIDTH_HEIGHT_RATIO_BY_ASPECT_RATIO_INFO = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private static final int START_CODE_VALUE_GROUP_OF_VOP = 179;
    private static final int START_CODE_VALUE_MAX_VIDEO_OBJECT = 31;
    private static final int START_CODE_VALUE_UNSET = -1;
    private static final int START_CODE_VALUE_USER_DATA = 178;
    private static final int START_CODE_VALUE_VISUAL_OBJECT = 181;
    private static final int START_CODE_VALUE_VISUAL_OBJECT_SEQUENCE = 176;
    private static final int START_CODE_VALUE_VOP = 182;
    private static final String TAG = "H263Reader";
    private static final int VIDEO_OBJECT_LAYER_SHAPE_RECTANGULAR = 0;
    private final C2297OooO0o0 csdBuffer;
    private String formatId;
    private boolean hasOutputFormat;
    private C2210OoooO00 output;
    private long pesTimeUs;
    private final boolean[] prefixFlags = new boolean[4];
    private OooO0o sampleReader;
    private long totalBytesWritten;
    private final C2304OooOOoo userData;
    private final C1913OooOOOo userDataParsable;
    private final C2322Oooo0oo userDataReader;

    /* JADX WARNING: type inference failed for: r3v3, types: [java.lang.Object, oOOO0O0O.o00OOO.OooO0o0] */
    public C2298OooO0oO(C2322Oooo0oo oooo0oo) {
        this.userDataReader = oooo0oo;
        ? obj = new Object();
        obj.eyd3OXAZgV = new byte[128];
        this.csdBuffer = obj;
        this.pesTimeUs = C.TIME_UNSET;
        this.userData = new C2304OooOOoo(START_CODE_VALUE_USER_DATA);
        this.userDataParsable = new C1913OooOOOo();
    }

    public final void BsUTWEAMAI(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        oooo0o.HISPj7KHQ7();
        this.formatId = oooo0o.Wja3o2vx62();
        C2210OoooO00 track = oooOOo.track(oooo0o.eyd3OXAZgV(), 2);
        this.output = track;
        this.sampleReader = new OooO0o(track);
        C2322Oooo0oo oooo0oo = this.userDataReader;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62(oooOOo, oooo0o);
        }
    }

    public final void DxDJysLV5r(boolean z) {
        C8253OooO0Oo.OooOOOO(this.sampleReader);
        if (z) {
            this.sampleReader.Wja3o2vx62(this.totalBytesWritten, 0, this.hasOutputFormat);
            this.sampleReader.DxDJysLV5r();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x011e  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0135  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0194  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o00O00O.C1913OooOOOo r19) {
        /*
            r18 = this;
            r0 = r18
            r2 = 3
            oOOO0O0O.o00OOO.OooO0o r4 = r0.sampleReader
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r4)
            oOOO0O0O.o00O0OoO.OoooO00 r4 = r0.output
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r4)
            int r4 = r19.BsUTWEAMAI()
            int r5 = r19.R7N8DF4OVS()
            byte[] r6 = r19.DxDJysLV5r()
            long r7 = r0.totalBytesWritten
            int r9 = r19.HISPj7KHQ7()
            long r9 = (long) r9
            long r7 = r7 + r9
            r0.totalBytesWritten = r7
            oOOO0O0O.o00O0OoO.OoooO00 r7 = r0.output
            int r8 = r19.HISPj7KHQ7()
            r9 = 0
            r10 = r19
            r7.eyd3OXAZgV(r10, r8, r9)
        L_0x002f:
            boolean[] r7 = r0.prefixFlags
            int r7 = oOOO0O0O.oOO00O.DxDJysLV5r.Wja3o2vx62(r6, r4, r5, r7)
            if (r7 != r5) goto L_0x004d
            boolean r1 = r0.hasOutputFormat
            if (r1 != 0) goto L_0x0040
            oOOO0O0O.o00OOO.OooO0o0 r1 = r0.csdBuffer
            r1.HISPj7KHQ7(r6, r4, r5)
        L_0x0040:
            oOOO0O0O.o00OOO.OooO0o r1 = r0.sampleReader
            r1.HISPj7KHQ7(r6, r4, r5)
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.userData
            if (r1 == 0) goto L_0x004c
            r1.HISPj7KHQ7(r6, r4, r5)
        L_0x004c:
            return
        L_0x004d:
            byte[] r8 = r19.DxDJysLV5r()
            int r11 = r7 + 3
            byte r8 = r8[r11]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r12 = r7 - r4
            boolean r13 = r0.hasOutputFormat
            if (r13 != 0) goto L_0x0188
            if (r12 <= 0) goto L_0x0064
            oOOO0O0O.o00OOO.OooO0o0 r13 = r0.csdBuffer
            r13.HISPj7KHQ7(r6, r4, r7)
        L_0x0064:
            if (r12 >= 0) goto L_0x0068
            int r13 = -r12
            goto L_0x0069
        L_0x0068:
            r13 = r9
        L_0x0069:
            oOOO0O0O.o00OOO.OooO0o0 r14 = r0.csdBuffer
            boolean r13 = r14.Wja3o2vx62(r8, r13)
            if (r13 == 0) goto L_0x0188
            oOOO0O0O.o00O0OoO.OoooO00 r13 = r0.output
            oOOO0O0O.o00OOO.OooO0o0 r14 = r0.csdBuffer
            int r15 = r14.Wja3o2vx62
            java.lang.String r9 = r0.formatId
            r9.getClass()
            byte[] r3 = r14.eyd3OXAZgV
            int r14 = r14.HISPj7KHQ7
            byte[] r3 = java.util.Arrays.copyOf(r3, r14)
            oOOO0O0O.o00O00O.OooOOOO r14 = new oOOO0O0O.o00O00O.OooOOOO
            int r1 = r3.length
            r14.<init>(r3, r1)
            r14.OooO0oo(r15)
            r1 = 4
            r14.OooO0oo(r1)
            r14.OooO0o()
            r15 = 8
            r14.OooO0oO(r15)
            boolean r16 = r14.cWbN6pumKk()
            if (r16 == 0) goto L_0x00a5
            r14.OooO0oO(r1)
            r14.OooO0oO(r2)
        L_0x00a5:
            int r1 = r14.SJowARcXwM(r1)
            r16 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r2 = "Invalid aspect ratio"
            java.lang.String r15 = "H263Reader"
            r10 = 15
            if (r1 != r10) goto L_0x00cc
            r10 = 8
            int r1 = r14.SJowARcXwM(r10)
            int r10 = r14.SJowARcXwM(r10)
            if (r10 != 0) goto L_0x00c3
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r15, r2)
            goto L_0x00c7
        L_0x00c3:
            float r1 = (float) r1
            float r2 = (float) r10
            float r16 = r1 / r2
        L_0x00c7:
            r17 = r11
        L_0x00c9:
            r1 = r16
            goto L_0x00da
        L_0x00cc:
            float[] r10 = PIXEL_WIDTH_HEIGHT_RATIO_BY_ASPECT_RATIO_INFO
            r17 = r11
            int r11 = r10.length
            if (r1 >= r11) goto L_0x00d6
            r16 = r10[r1]
            goto L_0x00c9
        L_0x00d6:
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r15, r2)
            goto L_0x00c9
        L_0x00da:
            boolean r2 = r14.cWbN6pumKk()
            if (r2 == 0) goto L_0x0116
            r2 = 2
            r14.OooO0oO(r2)
            r2 = 1
            r14.OooO0oO(r2)
            boolean r2 = r14.cWbN6pumKk()
            if (r2 == 0) goto L_0x0116
            r2 = 15
            r14.OooO0oO(r2)
            r14.OooO0o()
            r14.OooO0oO(r2)
            r14.OooO0o()
            r14.OooO0oO(r2)
            r14.OooO0o()
            r10 = 3
            r14.OooO0oO(r10)
            r11 = 11
            r14.OooO0oO(r11)
            r14.OooO0o()
            r14.OooO0oO(r2)
            r14.OooO0o()
        L_0x0114:
            r2 = 2
            goto L_0x0118
        L_0x0116:
            r10 = 3
            goto L_0x0114
        L_0x0118:
            int r11 = r14.SJowARcXwM(r2)
            if (r11 == 0) goto L_0x0123
            java.lang.String r2 = "Unhandled video object layer shape"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r15, r2)
        L_0x0123:
            r14.OooO0o()
            r2 = 16
            int r2 = r14.SJowARcXwM(r2)
            r14.OooO0o()
            boolean r11 = r14.cWbN6pumKk()
            if (r11 == 0) goto L_0x0149
            if (r2 != 0) goto L_0x013d
            java.lang.String r2 = "Invalid vop_increment_time_resolution"
            oOOO0O0O.o00O00O.OooO.R7N8DF4OVS(r15, r2)
            goto L_0x0149
        L_0x013d:
            int r2 = r2 + -1
            r11 = 0
        L_0x0140:
            if (r2 <= 0) goto L_0x0146
            r15 = 1
            int r11 = r11 + r15
            int r2 = r2 >> r15
            goto L_0x0140
        L_0x0146:
            r14.OooO0oO(r11)
        L_0x0149:
            r14.OooO0o()
            r2 = 13
            int r11 = r14.SJowARcXwM(r2)
            r14.OooO0o()
            int r2 = r14.SJowARcXwM(r2)
            r14.OooO0o()
            r14.OooO0o()
            oOOO0O0O.o00O000.OooOO0O r14 = new oOOO0O0O.o00O000.OooOO0O
            r14.<init>()
            r14.OoooO0(r9)
            java.lang.String r9 = "video/mp4v-es"
            r14.OooooOo(r9)
            r14.o00O0O(r11)
            r14.Oooo(r2)
            r14.Ooooo00(r1)
            java.util.List r1 = java.util.Collections.singletonList(r3)
            r14.OoooO0O(r1)
            androidx.media3.common.Wja3o2vx62 r1 = new androidx.media3.common.Wja3o2vx62
            r1.<init>(r14)
            r13.Wja3o2vx62(r1)
            r1 = 1
            r0.hasOutputFormat = r1
            goto L_0x018b
        L_0x0188:
            r10 = r2
            r17 = r11
        L_0x018b:
            oOOO0O0O.o00OOO.OooO0o r1 = r0.sampleReader
            r1.HISPj7KHQ7(r6, r4, r7)
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.userData
            if (r1 == 0) goto L_0x01d8
            if (r12 <= 0) goto L_0x019b
            r1.HISPj7KHQ7(r6, r4, r7)
            r1 = 0
            goto L_0x019c
        L_0x019b:
            int r1 = -r12
        L_0x019c:
            oOOO0O0O.o00OOO.OooOOoo r2 = r0.userData
            boolean r1 = r2.Wja3o2vx62(r1)
            if (r1 == 0) goto L_0x01c2
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.userData
            byte[] r2 = r1.HISPj7KHQ7
            int r1 = r1.Wja3o2vx62
            int r1 = oOOO0O0O.oOO00O.DxDJysLV5r.R7N8DF4OVS(r2, r1)
            oOOO0O0O.o00O00O.OooOOOo r2 = r0.userDataParsable
            int r3 = oOOO0O0O.o00O00O.C1919OooOo0o.HISPj7KHQ7
            oOOO0O0O.o00OOO.OooOOoo r3 = r0.userData
            byte[] r3 = r3.HISPj7KHQ7
            r2.OooOoo0(r3, r1)
            oOOO0O0O.o00OOO.Oooo0oo r1 = r0.userDataReader
            long r2 = r0.pesTimeUs
            oOOO0O0O.o00O00O.OooOOOo r4 = r0.userDataParsable
            r1.HISPj7KHQ7(r2, r4)
        L_0x01c2:
            r1 = 178(0xb2, float:2.5E-43)
            if (r8 != r1) goto L_0x01d8
            byte[] r1 = r19.DxDJysLV5r()
            r2 = 2
            int r3 = r7 + 2
            byte r1 = r1[r3]
            r3 = 1
            if (r1 != r3) goto L_0x01da
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.userData
            r1.BsUTWEAMAI(r8)
            goto L_0x01da
        L_0x01d8:
            r2 = 2
            r3 = 1
        L_0x01da:
            int r1 = r5 - r7
            long r11 = r0.totalBytesWritten
            long r13 = (long) r1
            long r11 = r11 - r13
            oOOO0O0O.o00OOO.OooO0o r4 = r0.sampleReader
            boolean r7 = r0.hasOutputFormat
            r4.Wja3o2vx62(r11, r1, r7)
            oOOO0O0O.o00OOO.OooO0o r1 = r0.sampleReader
            long r11 = r0.pesTimeUs
            r1.eyd3OXAZgV(r8, r11)
            r2 = r10
            r4 = r17
            r9 = 0
            r10 = r19
            goto L_0x002f
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.C2298OooO0oO.Wja3o2vx62(oOOO0O0O.o00O00O.OooOOOo):void");
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.pesTimeUs = j;
    }

    public final void seek() {
        DxDJysLV5r.HISPj7KHQ7(this.prefixFlags);
        this.csdBuffer.eyd3OXAZgV();
        OooO0o oooO0o = this.sampleReader;
        if (oooO0o != null) {
            oooO0o.DxDJysLV5r();
        }
        C2304OooOOoo oooOOoo = this.userData;
        if (oooOOoo != null) {
            oooOOoo.DxDJysLV5r();
        }
        this.totalBytesWritten = 0;
        this.pesTimeUs = C.TIME_UNSET;
    }
}
