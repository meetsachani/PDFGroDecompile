package oOOO0O0O.o0OOoOo;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0oO.C4319OooO0oo;
import oOOO0O0O.o0OOo0oO.C4336OooOoO0;
import oOOO0O0O.o0Oo0Oo.C4643OooOoo0;
import oOOO0O0O.o0Oo0Oo.OooOo;

/* renamed from: oOOO0O0O.o0OOoOo.OooO0OO  reason: case insensitive filesystem */
public final class C4413OooO0OO implements C4411OooO00o {
    private static final double[] FRAME_RATE_VALUES = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private static final int START_EXTENSION = 181;
    private static final int START_GROUP = 184;
    private static final int START_PICTURE = 0;
    private static final int START_SEQUENCE_HEADER = 179;
    private static final int START_USER_DATA = 178;
    private final C4412OooO0O0 csdBuffer;
    private String formatId;
    private long frameDurationUs;
    private boolean hasOutputFormat;
    private C4336OooOoO0 output;
    private long pesTimeUs;
    private final boolean[] prefixFlags = new boolean[4];
    private boolean sampleHasPicture;
    private boolean sampleIsKeyframe;
    private long samplePosition;
    private long sampleTimeUs;
    private boolean startedFirstSample;
    private long totalBytesWritten;
    @Nullable
    private final C4424OooOOOO userData;
    @Nullable
    private final C4643OooOoo0 userDataParsable;
    @Nullable
    private final C4445Oooo0OO userDataReader;

    /* JADX WARNING: type inference failed for: r0v2, types: [oOOO0O0O.o0OOoOo.OooO0O0, java.lang.Object] */
    public C4413OooO0OO(C4445Oooo0OO oooo0OO) {
        this.userDataReader = oooo0OO;
        ? obj = new Object();
        obj.eyd3OXAZgV = new byte[128];
        this.csdBuffer = obj;
        if (oooo0OO != null) {
            this.userData = new C4424OooOOOO(START_USER_DATA);
            this.userDataParsable = new C4643OooOoo0();
        } else {
            this.userData = null;
            this.userDataParsable = null;
        }
        this.pesTimeUs = C.TIME_UNSET;
        this.sampleTimeUs = C.TIME_UNSET;
    }

    /* JADX WARNING: Removed duplicated region for block: B:56:0x017a  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x0189  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01c3  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x01c6  */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01ea  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x01ec  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.C4643OooOoo0 r25) {
        /*
            r24 = this;
            r0 = r24
            r2 = 4
            r4 = 3
            oOOO0O0O.o0OOo0oO.OooOoO0 r5 = r0.output
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0o0(r5)
            int r5 = r25.BsUTWEAMAI()
            int r6 = r25.R7N8DF4OVS()
            byte[] r7 = r25.DxDJysLV5r()
            long r8 = r0.totalBytesWritten
            int r10 = r25.HISPj7KHQ7()
            long r10 = (long) r10
            long r8 = r8 + r10
            r0.totalBytesWritten = r8
            oOOO0O0O.o0OOo0oO.OooOoO0 r8 = r0.output
            int r9 = r25.HISPj7KHQ7()
            r10 = r25
            r8.DxDJysLV5r(r9, r10)
        L_0x002a:
            boolean[] r8 = r0.prefixFlags
            int r8 = oOOO0O0O.o0Oo0Oo.OooOo.Wja3o2vx62(r7, r5, r6, r8)
            if (r8 != r6) goto L_0x0043
            boolean r1 = r0.hasOutputFormat
            if (r1 != 0) goto L_0x003b
            oOOO0O0O.o0OOoOo.OooO0O0 r1 = r0.csdBuffer
            r1.HISPj7KHQ7(r7, r5, r6)
        L_0x003b:
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.userData
            if (r1 == 0) goto L_0x0042
            r1.HISPj7KHQ7(r7, r5, r6)
        L_0x0042:
            return
        L_0x0043:
            byte[] r9 = r25.DxDJysLV5r()
            int r11 = r8 + 3
            byte r9 = r9[r11]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r12 = r8 - r5
            boolean r13 = r0.hasOutputFormat
            if (r13 != 0) goto L_0x012a
            if (r12 <= 0) goto L_0x005a
            oOOO0O0O.o0OOoOo.OooO0O0 r13 = r0.csdBuffer
            r13.HISPj7KHQ7(r7, r5, r8)
        L_0x005a:
            if (r12 >= 0) goto L_0x005e
            int r13 = -r12
            goto L_0x005f
        L_0x005e:
            r13 = 0
        L_0x005f:
            oOOO0O0O.o0OOoOo.OooO0O0 r15 = r0.csdBuffer
            boolean r13 = r15.Wja3o2vx62(r9, r13)
            if (r13 == 0) goto L_0x012a
            oOOO0O0O.o0OOoOo.OooO0O0 r13 = r0.csdBuffer
            java.lang.String r15 = r0.formatId
            r15.getClass()
            byte[] r14 = r13.eyd3OXAZgV
            int r3 = r13.HISPj7KHQ7
            byte[] r3 = java.util.Arrays.copyOf(r14, r3)
            byte r14 = r3[r2]
            r14 = r14 & 255(0xff, float:3.57E-43)
            r16 = 5
            byte r4 = r3[r16]
            r1 = r4 & 255(0xff, float:3.57E-43)
            r18 = 6
            byte r10 = r3[r18]
            r10 = r10 & 255(0xff, float:3.57E-43)
            int r14 = r14 << r2
            int r1 = r1 >> r2
            r1 = r1 | r14
            r4 = r4 & 15
            int r4 = r4 << 8
            r4 = r4 | r10
            r10 = 7
            byte r14 = r3[r10]
            r14 = r14 & 240(0xf0, float:3.36E-43)
            int r14 = r14 >> r2
            r10 = 2
            if (r14 == r10) goto L_0x00ae
            r10 = 3
            if (r14 == r10) goto L_0x00a8
            if (r14 == r2) goto L_0x00a0
            r10 = 1065353216(0x3f800000, float:1.0)
        L_0x009e:
            r14 = 3
            goto L_0x00b6
        L_0x00a0:
            int r10 = r4 * 121
            float r10 = (float) r10
            int r14 = r1 * 100
        L_0x00a5:
            float r14 = (float) r14
            float r10 = r10 / r14
            goto L_0x009e
        L_0x00a8:
            int r10 = r4 * 16
            float r10 = (float) r10
            int r14 = r1 * 9
            goto L_0x00a5
        L_0x00ae:
            int r10 = r4 * 4
            float r10 = (float) r10
            r14 = 3
            int r2 = r1 * 3
            float r2 = (float) r2
            float r10 = r10 / r2
        L_0x00b6:
            oOOO0O0O.o0OOo0O.OooOooo r2 = new oOOO0O0O.o0OOo0O.OooOooo
            r2.<init>()
            r2.Oooo0(r15)
            java.lang.String r15 = "video/mpeg2"
            r2.OoooOO0(r15)
            r2.OoooOoO(r1)
            r2.Oooo00O(r4)
            r2.OoooO00(r10)
            java.util.List r1 = java.util.Collections.singletonList(r3)
            r2.Oooo0O0(r1)
            oOOO0O0O.o0OOo0O.Oooo000 r1 = new oOOO0O0O.o0OOo0O.Oooo000
            r1.<init>(r2)
            r2 = 7
            byte r2 = r3[r2]
            r2 = r2 & 15
            r4 = 1
            int r2 = r2 - r4
            if (r2 < 0) goto L_0x010a
            double[] r4 = FRAME_RATE_VALUES
            int r10 = r4.length
            if (r2 >= r10) goto L_0x010a
            r18 = r4[r2]
            int r2 = r13.Wja3o2vx62
            int r2 = r2 + 9
            byte r2 = r3[r2]
            r3 = r2 & 96
            int r3 = r3 >> 5
            r2 = r2 & 31
            if (r3 == r2) goto L_0x0101
            double r3 = (double) r3
            r20 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r20
            r10 = 1
            int r2 = r2 + r10
            double r14 = (double) r2
            double r3 = r3 / r14
            double r18 = r18 * r3
        L_0x0101:
            r2 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r2 = r2 / r18
            long r2 = (long) r2
            goto L_0x010c
        L_0x010a:
            r2 = 0
        L_0x010c:
            java.lang.Long r2 = java.lang.Long.valueOf(r2)
            android.util.Pair r1 = android.util.Pair.create(r1, r2)
            oOOO0O0O.o0OOo0oO.OooOoO0 r2 = r0.output
            java.lang.Object r3 = r1.first
            oOOO0O0O.o0OOo0O.Oooo000 r3 = (oOOO0O0O.o0OOo0O.Oooo000) r3
            r2.Wja3o2vx62(r3)
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            r0.frameDurationUs = r1
            r1 = 1
            r0.hasOutputFormat = r1
        L_0x012a:
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.userData
            if (r1 == 0) goto L_0x0172
            if (r12 <= 0) goto L_0x0135
            r1.HISPj7KHQ7(r7, r5, r8)
            r1 = 0
            goto L_0x0136
        L_0x0135:
            int r1 = -r12
        L_0x0136:
            oOOO0O0O.o0OOoOo.OooOOOO r2 = r0.userData
            boolean r1 = r2.Wja3o2vx62(r1)
            if (r1 == 0) goto L_0x015c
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
            long r2 = r0.sampleTimeUs
            oOOO0O0O.o0Oo0Oo.OooOoo0 r4 = r0.userDataParsable
            r1.HISPj7KHQ7(r2, r4)
        L_0x015c:
            r1 = 178(0xb2, float:2.5E-43)
            if (r9 != r1) goto L_0x0172
            byte[] r1 = r25.DxDJysLV5r()
            r2 = 2
            int r3 = r8 + 2
            byte r1 = r1[r3]
            r3 = 1
            if (r1 != r3) goto L_0x0173
            oOOO0O0O.o0OOoOo.OooOOOO r1 = r0.userData
            r1.BsUTWEAMAI(r9)
            goto L_0x0173
        L_0x0172:
            r2 = 2
        L_0x0173:
            if (r9 == 0) goto L_0x0189
            r1 = 179(0xb3, float:2.51E-43)
            if (r9 != r1) goto L_0x017a
            goto L_0x0189
        L_0x017a:
            r1 = 184(0xb8, float:2.58E-43)
            if (r9 != r1) goto L_0x0185
            r1 = 1
            r0.sampleIsKeyframe = r1
            r3 = r1
            r8 = r11
            goto L_0x01ef
        L_0x0185:
            r8 = r11
            r3 = 1
            goto L_0x01ef
        L_0x0189:
            int r1 = r6 - r8
            boolean r3 = r0.sampleHasPicture
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 == 0) goto L_0x01b9
            boolean r3 = r0.hasOutputFormat
            if (r3 == 0) goto L_0x01b9
            long r12 = r0.sampleTimeUs
            int r3 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x01b9
            boolean r3 = r0.sampleIsKeyframe
            long r14 = r0.totalBytesWritten
            r8 = r11
            long r10 = r0.samplePosition
            long r14 = r14 - r10
            int r10 = (int) r14
            int r21 = r10 - r1
            oOOO0O0O.o0OOo0oO.OooOoO0 r10 = r0.output
            r23 = 0
            r17 = r10
            r18 = r12
            r20 = r3
            r22 = r1
            r17.HISPj7KHQ7(r18, r20, r21, r22, r23)
            goto L_0x01ba
        L_0x01b9:
            r8 = r11
        L_0x01ba:
            boolean r3 = r0.startedFirstSample
            if (r3 == 0) goto L_0x01c6
            boolean r3 = r0.sampleHasPicture
            if (r3 == 0) goto L_0x01c3
            goto L_0x01c6
        L_0x01c3:
            r1 = 0
            r3 = 1
            goto L_0x01e8
        L_0x01c6:
            long r10 = r0.totalBytesWritten
            long r12 = (long) r1
            long r10 = r10 - r12
            r0.samplePosition = r10
            long r10 = r0.pesTimeUs
            int r1 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x01d3
            goto L_0x01de
        L_0x01d3:
            long r10 = r0.sampleTimeUs
            int r1 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x01dd
            long r12 = r0.frameDurationUs
            long r10 = r10 + r12
            goto L_0x01de
        L_0x01dd:
            r10 = r4
        L_0x01de:
            r0.sampleTimeUs = r10
            r1 = 0
            r0.sampleIsKeyframe = r1
            r0.pesTimeUs = r4
            r3 = 1
            r0.startedFirstSample = r3
        L_0x01e8:
            if (r9 != 0) goto L_0x01ec
            r14 = r3
            goto L_0x01ed
        L_0x01ec:
            r14 = r1
        L_0x01ed:
            r0.sampleHasPicture = r14
        L_0x01ef:
            r10 = r25
            r5 = r8
            r2 = 4
            r4 = 3
            goto L_0x002a
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOoOo.C4413OooO0OO.HISPj7KHQ7(oOOO0O0O.o0Oo0Oo.OooOoo0):void");
    }

    public final void Wja3o2vx62(C4319OooO0oo oooO0oo, Oooo0 oooo0) {
        oooo0.HISPj7KHQ7();
        this.formatId = oooo0.Wja3o2vx62();
        this.output = oooO0oo.track(oooo0.eyd3OXAZgV(), 2);
        C4445Oooo0OO oooo0OO = this.userDataReader;
        if (oooo0OO != null) {
            oooo0OO.Wja3o2vx62(oooO0oo, oooo0);
        }
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.pesTimeUs = j;
    }

    public final void packetFinished() {
    }

    public final void seek() {
        OooOo.HISPj7KHQ7(this.prefixFlags);
        this.csdBuffer.eyd3OXAZgV();
        C4424OooOOOO oooOOOO = this.userData;
        if (oooOOOO != null) {
            oooOOOO.DxDJysLV5r();
        }
        this.totalBytesWritten = 0;
        this.startedFirstSample = false;
        this.pesTimeUs = C.TIME_UNSET;
        this.sampleTimeUs = C.TIME_UNSET;
    }
}
