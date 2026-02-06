package oOOO0O0O.o0OOoOo;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.OooOo;

/* renamed from: oOOO0O0O.o0OOoOo.OooO0o  reason: case insensitive filesystem */
public final class C4415OooO0o implements C4411OooO00o {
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
    private final C4414OooO0Oo csdBuffer;
    private String formatId;
    private boolean hasOutputFormat;
    private C4336OooOoO0 output;
    private long pesTimeUs;
    private final boolean[] prefixFlags = new boolean[4];
    private C4416OooO0o0 sampleReader;
    private long totalBytesWritten;
    @Nullable
    private final C4424OooOOOO userData;
    @Nullable
    private final C4643OooOoo0 userDataParsable;
    @Nullable
    private final C4445Oooo0OO userDataReader;

    /* JADX WARNING: type inference failed for: r3v3, types: [oOOO0O0O.o0OOoOo.OooO0Oo, java.lang.Object] */
    public C4415OooO0o(C4445Oooo0OO oooo0OO) {
        this.userDataReader = oooo0OO;
        ? obj = new Object();
        obj.eyd3OXAZgV = new byte[128];
        this.csdBuffer = obj;
        this.pesTimeUs = C.TIME_UNSET;
        this.userData = new C4424OooOOOO(START_CODE_VALUE_USER_DATA);
        this.userDataParsable = new C4643OooOoo0();
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x011d  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0134  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0193  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r19) {
        /*
            r18 = this;
            r0 = r18
            r2 = 3
            oOOO0O0O.o0OOoOo.OooO0o0 r4 = r0.sampleReader
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r4)
            oOOO0O0O.o0OOo0oO.OooOoO0 r4 = r0.output
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r4)
            int r4 = r19.BsUTWEAMAI()
            int r5 = r19.R7N8DF4OVS()
            byte[] r6 = r19.DxDJysLV5r()
            long r7 = r0.totalBytesWritten
            int r9 = r19.HISPj7KHQ7()
            long r9 = (long) r9
            long r7 = r7 + r9
            r0.totalBytesWritten = r7
            oOOO0O0O.o0OOo0oO.OooOoO0 r7 = r0.output
            int r8 = r19.HISPj7KHQ7()
            r9 = r19
            r7.DxDJysLV5r(r8, r9)
        L_0x002e:
            boolean[] r7 = r0.prefixFlags
            int r7 = oOOO0O0O.o0Oo0Oo.OooOo.Wja3o2vx62(r6, r4, r5, r7)
            if (r7 != r5) goto L_0x004c
            boolean r1 = r0.hasOutputFormat
            if (r1 != 0) goto L_0x003f
            oOOO0O0O.o0OOoOo.OooO0Oo r1 = r0.csdBuffer
            r1.HISPj7KHQ7(r6, r4, r5)
        L_0x003f:
            oOOO0O0O.o0OOoOo.OooO0o0 r1 = r0.sampleReader
            r1.HISPj7KHQ7(r6, r4, r5)
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.userData
            if (r1 == 0) goto L_0x004b
            r1.HISPj7KHQ7(r6, r4, r5)
        L_0x004b:
            return
        L_0x004c:
            byte[] r8 = r19.DxDJysLV5r()
            int r10 = r7 + 3
            byte r8 = r8[r10]
            r8 = r8 & 255(0xff, float:3.57E-43)
            int r11 = r7 - r4
            boolean r12 = r0.hasOutputFormat
            if (r12 != 0) goto L_0x0187
            if (r11 <= 0) goto L_0x0063
            oOOO0O0O.o0OOoOo.OooO0Oo r12 = r0.csdBuffer
            r12.HISPj7KHQ7(r6, r4, r7)
        L_0x0063:
            if (r11 >= 0) goto L_0x0067
            int r12 = -r11
            goto L_0x0068
        L_0x0067:
            r12 = 0
        L_0x0068:
            oOOO0O0O.o0OOoOo.OooO0Oo r14 = r0.csdBuffer
            boolean r12 = r14.Wja3o2vx62(r8, r12)
            if (r12 == 0) goto L_0x0187
            oOOO0O0O.o0OOo0oO.OooOoO0 r12 = r0.output
            oOOO0O0O.o0OOoOo.OooO0Oo r14 = r0.csdBuffer
            int r15 = r14.Wja3o2vx62
            java.lang.String r13 = r0.formatId
            r13.getClass()
            byte[] r3 = r14.eyd3OXAZgV
            int r14 = r14.HISPj7KHQ7
            byte[] r3 = java.util.Arrays.copyOf(r3, r14)
            oOOO0O0O.o0Oo0Oo.OooOoOO r14 = new oOOO0O0O.o0Oo0Oo.OooOoOO
            int r1 = r3.length
            r14.<init>(r3, r1)
            r14.OooO0o(r15)
            r1 = 4
            r14.OooO0o(r1)
            r14.OooO0Oo()
            r15 = 8
            r14.OooO0o0(r15)
            boolean r16 = r14.cWbN6pumKk()
            if (r16 == 0) goto L_0x00a4
            r14.OooO0o0(r1)
            r14.OooO0o0(r2)
        L_0x00a4:
            int r1 = r14.SJowARcXwM(r1)
            r16 = 1065353216(0x3f800000, float:1.0)
            java.lang.String r2 = "Invalid aspect ratio"
            java.lang.String r15 = "H263Reader"
            r9 = 15
            if (r1 != r9) goto L_0x00cb
            r9 = 8
            int r1 = r14.SJowARcXwM(r9)
            int r9 = r14.SJowARcXwM(r9)
            if (r9 != 0) goto L_0x00c2
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r15, r2)
            goto L_0x00c6
        L_0x00c2:
            float r1 = (float) r1
            float r2 = (float) r9
            float r16 = r1 / r2
        L_0x00c6:
            r17 = r10
        L_0x00c8:
            r1 = r16
            goto L_0x00d9
        L_0x00cb:
            float[] r9 = PIXEL_WIDTH_HEIGHT_RATIO_BY_ASPECT_RATIO_INFO
            r17 = r10
            int r10 = r9.length
            if (r1 >= r10) goto L_0x00d5
            r16 = r9[r1]
            goto L_0x00c8
        L_0x00d5:
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r15, r2)
            goto L_0x00c8
        L_0x00d9:
            boolean r2 = r14.cWbN6pumKk()
            if (r2 == 0) goto L_0x0115
            r2 = 2
            r14.OooO0o0(r2)
            r2 = 1
            r14.OooO0o0(r2)
            boolean r2 = r14.cWbN6pumKk()
            if (r2 == 0) goto L_0x0115
            r2 = 15
            r14.OooO0o0(r2)
            r14.OooO0Oo()
            r14.OooO0o0(r2)
            r14.OooO0Oo()
            r14.OooO0o0(r2)
            r14.OooO0Oo()
            r9 = 3
            r14.OooO0o0(r9)
            r10 = 11
            r14.OooO0o0(r10)
            r14.OooO0Oo()
            r14.OooO0o0(r2)
            r14.OooO0Oo()
        L_0x0113:
            r2 = 2
            goto L_0x0117
        L_0x0115:
            r9 = 3
            goto L_0x0113
        L_0x0117:
            int r10 = r14.SJowARcXwM(r2)
            if (r10 == 0) goto L_0x0122
            java.lang.String r2 = "Unhandled video object layer shape"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r15, r2)
        L_0x0122:
            r14.OooO0Oo()
            r2 = 16
            int r2 = r14.SJowARcXwM(r2)
            r14.OooO0Oo()
            boolean r10 = r14.cWbN6pumKk()
            if (r10 == 0) goto L_0x0148
            if (r2 != 0) goto L_0x013c
            java.lang.String r2 = "Invalid vop_increment_time_resolution"
            oOOO0O0O.o0Oo0Oo.C4632OooOOOo.R7N8DF4OVS(r15, r2)
            goto L_0x0148
        L_0x013c:
            int r2 = r2 + -1
            r10 = 0
        L_0x013f:
            if (r2 <= 0) goto L_0x0145
            r15 = 1
            int r10 = r10 + r15
            int r2 = r2 >> r15
            goto L_0x013f
        L_0x0145:
            r14.OooO0o0(r10)
        L_0x0148:
            r14.OooO0Oo()
            r2 = 13
            int r10 = r14.SJowARcXwM(r2)
            r14.OooO0Oo()
            int r2 = r14.SJowARcXwM(r2)
            r14.OooO0Oo()
            r14.OooO0Oo()
            oOOO0O0O.o0OOo0O.OooOooo r14 = new oOOO0O0O.o0OOo0O.OooOooo
            r14.<init>()
            r14.Oooo0(r13)
            java.lang.String r13 = "video/mp4v-es"
            r14.OoooOO0(r13)
            r14.OoooOoO(r10)
            r14.Oooo00O(r2)
            r14.OoooO00(r1)
            java.util.List r1 = java.util.Collections.singletonList(r3)
            r14.Oooo0O0(r1)
            oOOO0O0O.o0OOo0O.Oooo000 r1 = new oOOO0O0O.o0OOo0O.Oooo000
            r1.<init>(r14)
            r12.Wja3o2vx62(r1)
            r1 = 1
            r0.hasOutputFormat = r1
            goto L_0x018a
        L_0x0187:
            r9 = r2
            r17 = r10
        L_0x018a:
            oOOO0O0O.o0OOoOo.OooO0o0 r1 = r0.sampleReader
            r1.HISPj7KHQ7(r6, r4, r7)
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.userData
            if (r1 == 0) goto L_0x01d7
            if (r11 <= 0) goto L_0x019a
            r1.HISPj7KHQ7(r6, r4, r7)
            r13 = 0
            goto L_0x019b
        L_0x019a:
            int r13 = -r11
        L_0x019b:
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.userData
            boolean r1 = r1.Wja3o2vx62(r13)
            if (r1 == 0) goto L_0x01c1
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.userData
            byte[] r2 = r1.HISPj7KHQ7
            int r1 = r1.Wja3o2vx62
            int r1 = oOOO0O0O.o0Oo0Oo.OooOo.BsUTWEAMAI(r2, r1)
            oOOO0O0O.o0Oo0Oo.OooOoo0 r2 = r0.userDataParsable
            int r3 = oOOO0O0O.o0Oo0Oo.C4650Oooo0o0.HISPj7KHQ7
            oOOO0O0O.o0OOoOo.OooOOOO r3 = r0.userData
            byte[] r3 = r3.HISPj7KHQ7
            r2.OooOoO0(r3, r1)
            oOOO0O0O.o0OOoOo.Oooo0OO r1 = r0.userDataReader
            long r2 = r0.pesTimeUs
            oOOO0O0O.o0Oo0Oo.OooOoo0 r4 = r0.userDataParsable
            r1.HISPj7KHQ7(r2, r4)
        L_0x01c1:
            r1 = 178(0xb2, float:2.5E-43)
            if (r8 != r1) goto L_0x01d7
            byte[] r1 = r19.DxDJysLV5r()
            r2 = 2
            int r3 = r7 + 2
            byte r1 = r1[r3]
            r3 = 1
            if (r1 != r3) goto L_0x01d9
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.userData
            r1.BsUTWEAMAI(r8)
            goto L_0x01d9
        L_0x01d7:
            r2 = 2
            r3 = 1
        L_0x01d9:
            int r1 = r5 - r7
            long r10 = r0.totalBytesWritten
            long r12 = (long) r1
            long r10 = r10 - r12
            oOOO0O0O.o0OOoOo.OooO0o0 r4 = r0.sampleReader
            boolean r7 = r0.hasOutputFormat
            r4.Wja3o2vx62(r10, r1, r7)
            oOOO0O0O.o0OOoOo.OooO0o0 r1 = r0.sampleReader
            long r10 = r0.pesTimeUs
            r1.eyd3OXAZgV(r8, r10)
            r2 = r9
            r4 = r17
            r9 = r19
            goto L_0x002e
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4415OooO0o.HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.OooOoo0):void");
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        oooo0.HISPj7KHQ7();
        this.formatId = oooo0.Wja3o2vx62();
        C4336OooOoO0 track = oooO0oo.track(oooo0.eyd3OXAZgV(), 2);
        this.output = track;
        this.sampleReader = new C4416OooO0o0(track);
        C4445Oooo0OO oooo0OO = this.userDataReader;
        if (oooo0OO != null) {
            oooo0OO.Wja3o2vx62(oooO0oo, oooo0);
        }
    }

    public final void eyd3OXAZgV(int i, long j) {
        if (j != C.TIME_UNSET) {
            this.pesTimeUs = j;
        }
    }

    public final void packetFinished() {
    }

    public final void seek() {
        OooOo.HISPj7KHQ7(this.prefixFlags);
        this.csdBuffer.eyd3OXAZgV();
        C4416OooO0o0 oooO0o0 = this.sampleReader;
        if (oooO0o0 != null) {
            oooO0o0.DxDJysLV5r();
        }
        C4424OooOOOO oooOOOO = this.userData;
        if (oooOOOO != null) {
            oooOOOO.DxDJysLV5r();
        }
        this.totalBytesWritten = 0;
        this.pesTimeUs = C.TIME_UNSET;
    }
}
