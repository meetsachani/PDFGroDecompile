package oOOO0O0O.o00OOO;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1913OooOOOo;
import oOOO0O0O.o00O0OoO.C2186OooOOo;
import oOOO0O0O.o00O0OoO.C2199Oooo;
import oOOO0O0O.o00O0OoO.C2210OoooO00;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oOO00O.DxDJysLV5r;

/* renamed from: oOOO0O0O.o00OOO.OooO0Oo  reason: case insensitive filesystem */
public final class C2296OooO0Oo implements OooO0O0 {
    private static final double[] FRAME_RATE_VALUES = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private static final int START_EXTENSION = 181;
    private static final int START_GROUP = 184;
    private static final int START_PICTURE = 0;
    private static final int START_SEQUENCE_HEADER = 179;
    private static final int START_USER_DATA = 178;
    private final OooO0OO csdBuffer;
    private String formatId;
    private long frameDurationUs;
    private boolean hasOutputFormat;
    private C2210OoooO00 output;
    private long pesTimeUs;
    private final boolean[] prefixFlags = new boolean[4];
    private boolean sampleHasPicture;
    private boolean sampleIsKeyframe;
    private long samplePosition;
    private long sampleTimeUs;
    private boolean startedFirstSample;
    private long totalBytesWritten;
    private final C2304OooOOoo userData;
    private final C1913OooOOOo userDataParsable;
    private final C2322Oooo0oo userDataReader;

    /* JADX WARNING: type inference failed for: r0v2, types: [java.lang.Object, oOOO0O0O.o00OOO.OooO0OO] */
    public C2296OooO0Oo(C2322Oooo0oo oooo0oo) {
        this.userDataReader = oooo0oo;
        ? obj = new Object();
        obj.eyd3OXAZgV = new byte[128];
        this.csdBuffer = obj;
        if (oooo0oo != null) {
            this.userData = new C2304OooOOoo(START_USER_DATA);
            this.userDataParsable = new C1913OooOOOo();
        } else {
            this.userData = null;
            this.userDataParsable = null;
        }
        this.pesTimeUs = C.TIME_UNSET;
        this.sampleTimeUs = C.TIME_UNSET;
    }

    public final void BsUTWEAMAI(C2186OooOOo oooOOo, C2319Oooo0o oooo0o) {
        oooo0o.HISPj7KHQ7();
        this.formatId = oooo0o.Wja3o2vx62();
        this.output = oooOOo.track(oooo0o.eyd3OXAZgV(), 2);
        C2322Oooo0oo oooo0oo = this.userDataReader;
        if (oooo0oo != null) {
            oooo0oo.Wja3o2vx62(oooOOo, oooo0o);
        }
    }

    public final void DxDJysLV5r(boolean z) {
        C8253OooO0Oo.OooOOOO(this.output);
        if (z) {
            boolean z2 = this.sampleIsKeyframe;
            this.output.HISPj7KHQ7(this.sampleTimeUs, z2 ? 1 : 0, (int) (this.totalBytesWritten - this.samplePosition), 0, (C2199Oooo) null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:42:0x0130  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x017c  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x018a  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x01c4  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01c7  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x01f0  */
    /* JADX WARNING: Removed duplicated region for block: B:84:0x01f2  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void Wja3o2vx62(oOOO0O0O.o00O00O.C1913OooOOOo r25) {
        /*
            r24 = this;
            r0 = r24
            r2 = 4
            r4 = 3
            oOOO0O0O.o00O0OoO.OoooO00 r5 = r0.output
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOOOO(r5)
            int r5 = r25.BsUTWEAMAI()
            int r6 = r25.R7N8DF4OVS()
            byte[] r7 = r25.DxDJysLV5r()
            long r8 = r0.totalBytesWritten
            int r10 = r25.HISPj7KHQ7()
            long r10 = (long) r10
            long r8 = r8 + r10
            r0.totalBytesWritten = r8
            oOOO0O0O.o00O0OoO.OoooO00 r8 = r0.output
            int r9 = r25.HISPj7KHQ7()
            r10 = 0
            r11 = r25
            r8.eyd3OXAZgV(r11, r9, r10)
        L_0x002b:
            boolean[] r8 = r0.prefixFlags
            int r8 = oOOO0O0O.oOO00O.DxDJysLV5r.Wja3o2vx62(r7, r5, r6, r8)
            if (r8 != r6) goto L_0x0044
            boolean r1 = r0.hasOutputFormat
            if (r1 != 0) goto L_0x003c
            oOOO0O0O.o00OOO.OooO0OO r1 = r0.csdBuffer
            r1.HISPj7KHQ7(r7, r5, r6)
        L_0x003c:
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.userData
            if (r1 == 0) goto L_0x0043
            r1.HISPj7KHQ7(r7, r5, r6)
        L_0x0043:
            return
        L_0x0044:
            byte[] r9 = r25.DxDJysLV5r()
            int r12 = r8 + 3
            byte r9 = r9[r12]
            r9 = r9 & 255(0xff, float:3.57E-43)
            int r13 = r8 - r5
            boolean r14 = r0.hasOutputFormat
            if (r14 != 0) goto L_0x012b
            if (r13 <= 0) goto L_0x005b
            oOOO0O0O.o00OOO.OooO0OO r14 = r0.csdBuffer
            r14.HISPj7KHQ7(r7, r5, r8)
        L_0x005b:
            if (r13 >= 0) goto L_0x005f
            int r14 = -r13
            goto L_0x0060
        L_0x005f:
            r14 = r10
        L_0x0060:
            oOOO0O0O.o00OOO.OooO0OO r15 = r0.csdBuffer
            boolean r14 = r15.Wja3o2vx62(r9, r14)
            if (r14 == 0) goto L_0x012b
            oOOO0O0O.o00OOO.OooO0OO r14 = r0.csdBuffer
            java.lang.String r15 = r0.formatId
            r15.getClass()
            byte[] r10 = r14.eyd3OXAZgV
            int r3 = r14.HISPj7KHQ7
            byte[] r3 = java.util.Arrays.copyOf(r10, r3)
            byte r10 = r3[r2]
            r10 = r10 & 255(0xff, float:3.57E-43)
            r16 = 5
            byte r4 = r3[r16]
            r1 = r4 & 255(0xff, float:3.57E-43)
            r18 = 6
            byte r11 = r3[r18]
            r11 = r11 & 255(0xff, float:3.57E-43)
            int r10 = r10 << r2
            int r1 = r1 >> r2
            r1 = r1 | r10
            r4 = r4 & 15
            int r4 = r4 << 8
            r4 = r4 | r11
            r10 = 7
            byte r11 = r3[r10]
            r11 = r11 & 240(0xf0, float:3.36E-43)
            int r11 = r11 >> r2
            r10 = 2
            if (r11 == r10) goto L_0x00af
            r10 = 3
            if (r11 == r10) goto L_0x00a9
            if (r11 == r2) goto L_0x00a1
            r10 = 1065353216(0x3f800000, float:1.0)
        L_0x009f:
            r11 = 3
            goto L_0x00b7
        L_0x00a1:
            int r10 = r4 * 121
            float r10 = (float) r10
            int r11 = r1 * 100
        L_0x00a6:
            float r11 = (float) r11
            float r10 = r10 / r11
            goto L_0x009f
        L_0x00a9:
            int r10 = r4 * 16
            float r10 = (float) r10
            int r11 = r1 * 9
            goto L_0x00a6
        L_0x00af:
            int r10 = r4 * 4
            float r10 = (float) r10
            r11 = 3
            int r2 = r1 * 3
            float r2 = (float) r2
            float r10 = r10 / r2
        L_0x00b7:
            oOOO0O0O.o00O000.OooOO0O r2 = new oOOO0O0O.o00O000.OooOO0O
            r2.<init>()
            r2.OoooO0(r15)
            java.lang.String r15 = "video/mpeg2"
            r2.OooooOo(r15)
            r2.o00O0O(r1)
            r2.Oooo(r4)
            r2.Ooooo00(r10)
            java.util.List r1 = java.util.Collections.singletonList(r3)
            r2.OoooO0O(r1)
            androidx.media3.common.Wja3o2vx62 r1 = new androidx.media3.common.Wja3o2vx62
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
            int r2 = r14.Wja3o2vx62
            int r2 = r2 + 9
            byte r2 = r3[r2]
            r3 = r2 & 96
            int r3 = r3 >> 5
            r2 = r2 & 31
            if (r3 == r2) goto L_0x0101
            double r3 = (double) r3
            r14 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r14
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
            oOOO0O0O.o00O0OoO.OoooO00 r2 = r0.output
            java.lang.Object r3 = r1.first
            androidx.media3.common.Wja3o2vx62 r3 = (androidx.media3.common.Wja3o2vx62) r3
            r2.Wja3o2vx62(r3)
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r1 = r1.longValue()
            r0.frameDurationUs = r1
            r1 = 1
            r0.hasOutputFormat = r1
            goto L_0x012c
        L_0x012b:
            r11 = r4
        L_0x012c:
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.userData
            if (r1 == 0) goto L_0x0174
            if (r13 <= 0) goto L_0x0137
            r1.HISPj7KHQ7(r7, r5, r8)
            r1 = 0
            goto L_0x0138
        L_0x0137:
            int r1 = -r13
        L_0x0138:
            oOOO0O0O.o00OOO.OooOOoo r2 = r0.userData
            boolean r1 = r2.Wja3o2vx62(r1)
            if (r1 == 0) goto L_0x015e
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
            long r2 = r0.sampleTimeUs
            oOOO0O0O.o00O00O.OooOOOo r4 = r0.userDataParsable
            r1.HISPj7KHQ7(r2, r4)
        L_0x015e:
            r1 = 178(0xb2, float:2.5E-43)
            if (r9 != r1) goto L_0x0174
            byte[] r1 = r25.DxDJysLV5r()
            r2 = 2
            int r3 = r8 + 2
            byte r1 = r1[r3]
            r3 = 1
            if (r1 != r3) goto L_0x0175
            oOOO0O0O.o00OOO.OooOOoo r1 = r0.userData
            r1.BsUTWEAMAI(r9)
            goto L_0x0175
        L_0x0174:
            r2 = 2
        L_0x0175:
            if (r9 == 0) goto L_0x018a
            r1 = 179(0xb3, float:2.51E-43)
            if (r9 != r1) goto L_0x017c
            goto L_0x018a
        L_0x017c:
            r1 = 184(0xb8, float:2.58E-43)
            if (r9 != r1) goto L_0x0187
            r1 = 1
            r0.sampleIsKeyframe = r1
            r8 = r12
        L_0x0184:
            r4 = 0
            goto L_0x01f5
        L_0x0187:
            r8 = r12
            r1 = 1
            goto L_0x0184
        L_0x018a:
            int r1 = r6 - r8
            boolean r3 = r0.sampleHasPicture
            r4 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r3 == 0) goto L_0x01ba
            boolean r3 = r0.hasOutputFormat
            if (r3 == 0) goto L_0x01ba
            long r13 = r0.sampleTimeUs
            int r3 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r3 == 0) goto L_0x01ba
            boolean r3 = r0.sampleIsKeyframe
            r8 = r12
            long r11 = r0.totalBytesWritten
            long r4 = r0.samplePosition
            long r11 = r11 - r4
            int r4 = (int) r11
            int r21 = r4 - r1
            oOOO0O0O.o00O0OoO.OoooO00 r4 = r0.output
            r23 = 0
            r17 = r4
            r18 = r13
            r20 = r3
            r22 = r1
            r17.HISPj7KHQ7(r18, r20, r21, r22, r23)
            goto L_0x01bb
        L_0x01ba:
            r8 = r12
        L_0x01bb:
            boolean r3 = r0.startedFirstSample
            if (r3 == 0) goto L_0x01c7
            boolean r3 = r0.sampleHasPicture
            if (r3 == 0) goto L_0x01c4
            goto L_0x01c7
        L_0x01c4:
            r1 = 1
            r4 = 0
            goto L_0x01ee
        L_0x01c7:
            long r3 = r0.totalBytesWritten
            long r11 = (long) r1
            long r3 = r3 - r11
            r0.samplePosition = r3
            long r3 = r0.pesTimeUs
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r1 == 0) goto L_0x01d9
            goto L_0x01e4
        L_0x01d9:
            long r3 = r0.sampleTimeUs
            int r1 = (r3 > r11 ? 1 : (r3 == r11 ? 0 : -1))
            if (r1 == 0) goto L_0x01e3
            long r13 = r0.frameDurationUs
            long r3 = r3 + r13
            goto L_0x01e4
        L_0x01e3:
            r3 = r11
        L_0x01e4:
            r0.sampleTimeUs = r3
            r4 = 0
            r0.sampleIsKeyframe = r4
            r0.pesTimeUs = r11
            r1 = 1
            r0.startedFirstSample = r1
        L_0x01ee:
            if (r9 != 0) goto L_0x01f2
            r3 = r1
            goto L_0x01f3
        L_0x01f2:
            r3 = r4
        L_0x01f3:
            r0.sampleHasPicture = r3
        L_0x01f5:
            r11 = r25
            r10 = r4
            r5 = r8
            r2 = 4
            r4 = 3
            goto L_0x002b
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00OOO.C2296OooO0Oo.Wja3o2vx62(oOOO0O0O.o00O00O.OooOOOo):void");
    }

    public final void eyd3OXAZgV(int i, long j) {
        this.pesTimeUs = j;
    }

    public final void seek() {
        DxDJysLV5r.HISPj7KHQ7(this.prefixFlags);
        this.csdBuffer.eyd3OXAZgV();
        C2304OooOOoo oooOOoo = this.userData;
        if (oooOOoo != null) {
            oooOOoo.DxDJysLV5r();
        }
        this.totalBytesWritten = 0;
        this.startedFirstSample = false;
        this.pesTimeUs = C.TIME_UNSET;
        this.sampleTimeUs = C.TIME_UNSET;
    }
}
