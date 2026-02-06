package oOOO0O0O.o00O0OO0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O000.C1894OoooO;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O0Oo0.C2164Wja3o2vx62;

public final class OooOo00 extends oo000o {
    private boolean hasRealTimeline;
    private boolean hasStartedPreparing;
    private boolean isPrepared;
    private final C1897OoooO0O period;
    private C2084OooOOo timeline;
    private C2085OooOOo0 unpreparedMaskingMediaPeriod;
    private final boolean useLazyPreparation;
    private final C1894OoooO window;

    public OooOo00(C2092OooOoOO oooOoOO, boolean z) {
        super(oooOoOO);
        this.useLazyPreparation = z && oooOoOO.Wja3o2vx62();
        this.window = new C1894OoooO();
        this.period = new C1897OoooO0O();
        C1898OoooOO0 eyd3OXAZgV = oooOoOO.eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            this.timeline = new C2084OooOOo(eyd3OXAZgV, (Object) null, (Object) null);
            this.hasRealTimeline = true;
            return;
        }
        this.timeline = new C2084OooOOo(new C2086OooOOoo(oooOoOO.HISPj7KHQ7()), C1894OoooO.OooO0oo, C2084OooOOo.eyd3OXAZgV);
    }

    public final void DxDJysLV5r(C2089OooOo0o oooOo0o) {
        ((C2085OooOOo0) oooOo0o).OooO0O0();
        if (oooOo0o == this.unpreparedMaskingMediaPeriod) {
            this.unpreparedMaskingMediaPeriod = null;
        }
    }

    public final void OooOOO() {
        this.isPrepared = false;
        this.hasStartedPreparing = false;
        super.OooOOO();
    }

    public final C2091OooOoO0 OooOo0O(C2091OooOoO0 oooOoO0) {
        Object obj = oooOoO0.HISPj7KHQ7;
        if (this.timeline.replacedInternalPeriodUid != null && this.timeline.replacedInternalPeriodUid.equals(obj)) {
            obj = C2084OooOOo.eyd3OXAZgV;
        }
        return oooOoO0.HISPj7KHQ7(obj);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00cd  */
    /* JADX WARNING: Removed duplicated region for block: B:37:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOo0o(oOOO0O0O.o00O000.C1898OoooOO0 r15) {
        /*
            r14 = this;
            boolean r0 = r14.isPrepared
            if (r0 == 0) goto L_0x0019
            oOOO0O0O.o00O0OO0.OooOOo r0 = r14.timeline
            oOOO0O0O.o00O0OO0.OooOOo r15 = r0.OooOO0(r15)
            r14.timeline = r15
            oOOO0O0O.o00O0OO0.OooOOo0 r15 = r14.unpreparedMaskingMediaPeriod
            if (r15 == 0) goto L_0x00c0
            long r0 = r15.SJowARcXwM()
            r14.OooOoo0(r0)
            goto L_0x00c0
        L_0x0019:
            boolean r0 = r15.OooO0oo()
            if (r0 == 0) goto L_0x0038
            boolean r0 = r14.hasRealTimeline
            if (r0 == 0) goto L_0x002a
            oOOO0O0O.o00O0OO0.OooOOo r0 = r14.timeline
            oOOO0O0O.o00O0OO0.OooOOo r15 = r0.OooOO0(r15)
            goto L_0x0034
        L_0x002a:
            java.lang.Object r0 = oOOO0O0O.o00O000.C1894OoooO.OooO0oo
            java.lang.Object r1 = oOOO0O0O.o00O0OO0.C2084OooOOo.eyd3OXAZgV
            oOOO0O0O.o00O0OO0.OooOOo r2 = new oOOO0O0O.o00O0OO0.OooOOo
            r2.<init>(r15, r0, r1)
            r15 = r2
        L_0x0034:
            r14.timeline = r15
            goto L_0x00c0
        L_0x0038:
            oOOO0O0O.o00O000.OoooO r0 = r14.window
            r1 = 0
            r15.OooO0o(r1, r0)
            oOOO0O0O.o00O000.OoooO r0 = r14.window
            long r2 = r0.OooO0OO
            java.lang.Object r0 = r0.HISPj7KHQ7
            oOOO0O0O.o00O0OO0.OooOOo0 r4 = r14.unpreparedMaskingMediaPeriod
            if (r4 == 0) goto L_0x006f
            long r4 = r4.OyIbF7L6XB()
            oOOO0O0O.o00O0OO0.OooOOo r6 = r14.timeline
            oOOO0O0O.o00O0OO0.OooOOo0 r7 = r14.unpreparedMaskingMediaPeriod
            oOOO0O0O.o00O0OO0.OooOoO0 r7 = r7.o0000OO0
            java.lang.Object r7 = r7.HISPj7KHQ7
            oOOO0O0O.o00O000.OoooO0O r8 = r14.period
            r6.SJowARcXwM(r7, r8)
            oOOO0O0O.o00O000.OoooO0O r6 = r14.period
            long r6 = r6.BsUTWEAMAI
            long r6 = r6 + r4
            oOOO0O0O.o00O0OO0.OooOOo r4 = r14.timeline
            oOOO0O0O.o00O000.OoooO r5 = r14.window
            r8 = 0
            r4.OooO0o0(r1, r5, r8)
            long r4 = r5.OooO0OO
            int r1 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r1 == 0) goto L_0x006f
            r12 = r6
            goto L_0x0070
        L_0x006f:
            r12 = r2
        L_0x0070:
            oOOO0O0O.o00O000.OoooO r9 = r14.window
            oOOO0O0O.o00O000.OoooO0O r10 = r14.period
            r11 = 0
            r8 = r15
            android.util.Pair r1 = r8.OooO00o(r9, r10, r11, r12)
            java.lang.Object r2 = r1.first
            java.lang.Object r1 = r1.second
            java.lang.Long r1 = (java.lang.Long) r1
            long r3 = r1.longValue()
            boolean r1 = r14.hasRealTimeline
            if (r1 == 0) goto L_0x008f
            oOOO0O0O.o00O0OO0.OooOOo r0 = r14.timeline
            oOOO0O0O.o00O0OO0.OooOOo r15 = r0.OooOO0(r15)
            goto L_0x0095
        L_0x008f:
            oOOO0O0O.o00O0OO0.OooOOo r1 = new oOOO0O0O.o00O0OO0.OooOOo
            r1.<init>(r15, r0, r2)
            r15 = r1
        L_0x0095:
            r14.timeline = r15
            oOOO0O0O.o00O0OO0.OooOOo0 r15 = r14.unpreparedMaskingMediaPeriod
            if (r15 == 0) goto L_0x00c0
            boolean r0 = r14.OooOoo0(r3)
            if (r0 == 0) goto L_0x00c0
            oOOO0O0O.o00O0OO0.OooOoO0 r15 = r15.o0000OO0
            java.lang.Object r0 = r15.HISPj7KHQ7
            oOOO0O0O.o00O0OO0.OooOOo r1 = r14.timeline
            java.lang.Object r1 = r1.replacedInternalPeriodUid
            if (r1 == 0) goto L_0x00bb
            java.lang.Object r1 = oOOO0O0O.o00O0OO0.C2084OooOOo.eyd3OXAZgV
            boolean r1 = r0.equals(r1)
            if (r1 == 0) goto L_0x00bb
            oOOO0O0O.o00O0OO0.OooOOo r0 = r14.timeline
            java.lang.Object r0 = r0.replacedInternalPeriodUid
        L_0x00bb:
            oOOO0O0O.o00O0OO0.OooOoO0 r15 = r15.HISPj7KHQ7(r0)
            goto L_0x00c1
        L_0x00c0:
            r15 = 0
        L_0x00c1:
            r0 = 1
            r14.hasRealTimeline = r0
            r14.isPrepared = r0
            oOOO0O0O.o00O0OO0.OooOOo r0 = r14.timeline
            r14.OooOO0o(r0)
            if (r15 == 0) goto L_0x00d5
            oOOO0O0O.o00O0OO0.OooOOo0 r0 = r14.unpreparedMaskingMediaPeriod
            r0.getClass()
            r0.cWbN6pumKk(r15)
        L_0x00d5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.OooOo00.OooOo0o(oOOO0O0O.o00O000.OoooOO0):void");
    }

    /* renamed from: OooOoO */
    public final C2085OooOOo0 BsUTWEAMAI(C2091OooOoO0 oooOoO0, C2164Wja3o2vx62 wja3o2vx62, long j) {
        C2085OooOOo0 oooOOo0 = new C2085OooOOo0(oooOoO0, wja3o2vx62, j);
        oooOOo0.OooO0OO(this.HISPj7KHQ7);
        if (this.isPrepared) {
            Object OooO = this.timeline.replacedInternalPeriodUid;
            Object obj = oooOoO0.HISPj7KHQ7;
            if (OooO != null && obj.equals(C2084OooOOo.eyd3OXAZgV)) {
                obj = this.timeline.replacedInternalPeriodUid;
            }
            oooOOo0.cWbN6pumKk(oooOoO0.HISPj7KHQ7(obj));
        } else {
            this.unpreparedMaskingMediaPeriod = oooOOo0;
            if (!this.hasStartedPreparing) {
                this.hasStartedPreparing = true;
                OooOo();
            }
        }
        return oooOOo0;
    }

    public final void OooOoO0() {
        if (!this.useLazyPreparation) {
            this.hasStartedPreparing = true;
            OooOo();
        }
    }

    public final C2084OooOOo OooOoOO() {
        return this.timeline;
    }

    public final boolean OooOoo0(long j) {
        C2085OooOOo0 oooOOo0 = this.unpreparedMaskingMediaPeriod;
        int Wja3o2vx62 = this.timeline.Wja3o2vx62(oooOOo0.o0000OO0.HISPj7KHQ7);
        if (Wja3o2vx62 == -1) {
            return false;
        }
        C2084OooOOo oooOOo = this.timeline;
        C1897OoooO0O ooooO0O = this.period;
        oooOOo.cWbN6pumKk(Wja3o2vx62, ooooO0O, false);
        long j2 = ooooO0O.DxDJysLV5r;
        if (j2 != C.TIME_UNSET && j >= j2) {
            j = Math.max(0, j2 - 1);
        }
        oooOOo0.OooO00o(j);
        return true;
    }

    public final void R7N8DF4OVS(C1881OooOoo oooOoo) {
        if (this.hasRealTimeline) {
            this.timeline = this.timeline.OooOO0(new C2125o00o0O(this.timeline.Wja3o2vx62, oooOoo));
        } else {
            this.timeline = new C2084OooOOo(new C2086OooOOoo(oooOoo), C1894OoooO.OooO0oo, C2084OooOOo.eyd3OXAZgV);
        }
        this.HISPj7KHQ7.R7N8DF4OVS(oooOoo);
    }

    public final void maybeThrowSourceInfoRefreshError() {
    }
}
