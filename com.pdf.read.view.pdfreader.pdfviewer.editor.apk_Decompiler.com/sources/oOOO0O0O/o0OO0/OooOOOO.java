package oOOO0O0O.o0Oo0;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0O.o0000Ooo;
import oOOO0O0O.o0Oo0Oo0.C4678Wja3o2vx62;

public final class OooOOOO extends C4553ooOO {
    private boolean hasRealTimeline;
    private boolean hasStartedPreparing;
    private boolean isPrepared;
    private final C4203o00000o0 period;
    private OooOOO0 timeline;
    @Nullable
    private C4510OooOO0o unpreparedMaskingMediaPeriod;
    private final boolean useLazyPreparation;
    private final o0000Ooo window;

    public OooOOOO(C4516OooOo0O oooOo0O, boolean z) {
        super(oooOo0O);
        this.useLazyPreparation = z && oooOo0O.Wja3o2vx62();
        this.window = new o0000Ooo();
        this.period = new C4203o00000o0();
        C4204o00000oO eyd3OXAZgV = oooOo0O.eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            this.timeline = new OooOOO0(eyd3OXAZgV, (Object) null, (Object) null);
            this.hasRealTimeline = true;
            return;
        }
        this.timeline = new OooOOO0(new OooOOO(oooOo0O.HISPj7KHQ7()), o0000Ooo.o000O000, OooOOO0.o0000OOO);
    }

    public final void DxDJysLV5r(C4513OooOOo0 oooOOo0) {
        ((C4510OooOO0o) oooOOo0).OooO00o();
        if (oooOOo0 == this.unpreparedMaskingMediaPeriod) {
            this.unpreparedMaskingMediaPeriod = null;
        }
    }

    public final void OooOOO0() {
        this.isPrepared = false;
        this.hasStartedPreparing = false;
        super.OooOOO0();
    }

    public final void OooOo() {
        if (!this.useLazyPreparation) {
            this.hasStartedPreparing = true;
            OooOo0o();
        }
    }

    public final OooOo00 OooOo0(OooOo00 oooOo00) {
        Object obj = oooOo00.HISPj7KHQ7;
        if (this.timeline.replacedInternalPeriodUid != null && this.timeline.replacedInternalPeriodUid.equals(obj)) {
            obj = OooOOO0.o0000OOO;
        }
        return oooOo00.Wja3o2vx62(obj);
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x009a  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00c7  */
    /* JADX WARNING: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooOo0O(oOOO0O0O.o0OOo0O.C4204o00000oO r13) {
        /*
            r12 = this;
            boolean r0 = r12.isPrepared
            if (r0 == 0) goto L_0x0019
            oOOO0O0O.o0Oo0.OooOOO0 r0 = r12.timeline
            oOOO0O0O.o0Oo0.OooOOO0 r0 = r0.OooOO0(r13)
            r12.timeline = r0
            oOOO0O0O.o0Oo0.OooOO0o r0 = r12.unpreparedMaskingMediaPeriod
            if (r0 == 0) goto L_0x00ba
            long r0 = r0.R7N8DF4OVS()
            r12.OooOoOO(r0)
            goto L_0x00ba
        L_0x0019:
            boolean r0 = r13.OooO0oo()
            java.lang.Object r6 = oOOO0O0O.o0Oo0.OooOOO0.o0000OOO
            if (r0 == 0) goto L_0x0038
            boolean r0 = r12.hasRealTimeline
            if (r0 == 0) goto L_0x002c
            oOOO0O0O.o0Oo0.OooOOO0 r0 = r12.timeline
            oOOO0O0O.o0Oo0.OooOOO0 r0 = r0.OooOO0(r13)
            goto L_0x0034
        L_0x002c:
            java.lang.Object r0 = oOOO0O0O.o0OOo0O.o0000Ooo.o000O000
            oOOO0O0O.o0Oo0.OooOOO0 r1 = new oOOO0O0O.o0Oo0.OooOOO0
            r1.<init>(r13, r0, r6)
            r0 = r1
        L_0x0034:
            r12.timeline = r0
            goto L_0x00ba
        L_0x0038:
            oOOO0O0O.o0OOo0O.o0000Ooo r0 = r12.window
            r1 = 0
            r13.OooO0o(r1, r0)
            oOOO0O0O.o0OOo0O.o0000Ooo r0 = r12.window
            long r2 = r0.o0000oOO
            java.lang.Object r7 = r0.o0000OO0
            oOOO0O0O.o0Oo0.OooOO0o r0 = r12.unpreparedMaskingMediaPeriod
            if (r0 == 0) goto L_0x006f
            long r4 = r0.SJowARcXwM()
            oOOO0O0O.o0Oo0.OooOOO0 r0 = r12.timeline
            oOOO0O0O.o0Oo0.OooOO0o r8 = r12.unpreparedMaskingMediaPeriod
            oOOO0O0O.o0Oo0.OooOo00 r8 = r8.o0000OO0
            java.lang.Object r8 = r8.HISPj7KHQ7
            oOOO0O0O.o0OOo0O.o00000o0 r9 = r12.period
            r0.SJowARcXwM(r8, r9)
            oOOO0O0O.o0OOo0O.o00000o0 r0 = r12.period
            long r8 = r0.o0000Oo0
            long r8 = r8 + r4
            oOOO0O0O.o0Oo0.OooOOO0 r0 = r12.timeline
            oOOO0O0O.o0OOo0O.o0000Ooo r4 = r12.window
            r10 = 0
            r0.OooO0o0(r1, r4, r10)
            long r0 = r4.o0000oOO
            int r0 = (r8 > r0 ? 1 : (r8 == r0 ? 0 : -1))
            if (r0 == 0) goto L_0x006f
            r4 = r8
            goto L_0x0070
        L_0x006f:
            r4 = r2
        L_0x0070:
            oOOO0O0O.o0OOo0O.o0000Ooo r1 = r12.window
            oOOO0O0O.o0OOo0O.o00000o0 r2 = r12.period
            r3 = 0
            r0 = r13
            android.util.Pair r0 = r0.OooO00o(r1, r2, r3, r4)
            java.lang.Object r1 = r0.first
            java.lang.Object r0 = r0.second
            java.lang.Long r0 = (java.lang.Long) r0
            long r2 = r0.longValue()
            boolean r0 = r12.hasRealTimeline
            if (r0 == 0) goto L_0x008f
            oOOO0O0O.o0Oo0.OooOOO0 r0 = r12.timeline
            oOOO0O0O.o0Oo0.OooOOO0 r0 = r0.OooOO0(r13)
            goto L_0x0094
        L_0x008f:
            oOOO0O0O.o0Oo0.OooOOO0 r0 = new oOOO0O0O.o0Oo0.OooOOO0
            r0.<init>(r13, r7, r1)
        L_0x0094:
            r12.timeline = r0
            oOOO0O0O.o0Oo0.OooOO0o r0 = r12.unpreparedMaskingMediaPeriod
            if (r0 == 0) goto L_0x00ba
            r12.OooOoOO(r2)
            oOOO0O0O.o0Oo0.OooOo00 r0 = r0.o0000OO0
            java.lang.Object r1 = r0.HISPj7KHQ7
            oOOO0O0O.o0Oo0.OooOOO0 r2 = r12.timeline
            java.lang.Object r2 = r2.replacedInternalPeriodUid
            if (r2 == 0) goto L_0x00b5
            boolean r2 = r1.equals(r6)
            if (r2 == 0) goto L_0x00b5
            oOOO0O0O.o0Oo0.OooOOO0 r1 = r12.timeline
            java.lang.Object r1 = r1.replacedInternalPeriodUid
        L_0x00b5:
            oOOO0O0O.o0Oo0.OooOo00 r0 = r0.Wja3o2vx62(r1)
            goto L_0x00bb
        L_0x00ba:
            r0 = 0
        L_0x00bb:
            r1 = 1
            r12.hasRealTimeline = r1
            r12.isPrepared = r1
            oOOO0O0O.o0Oo0.OooOOO0 r1 = r12.timeline
            r12.OooOO0O(r1)
            if (r0 == 0) goto L_0x00cf
            oOOO0O0O.o0Oo0.OooOO0o r1 = r12.unpreparedMaskingMediaPeriod
            r1.getClass()
            r1.BsUTWEAMAI(r0)
        L_0x00cf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0.OooOOOO.OooOo0O(oOOO0O0O.o0OOo0O.o00000oO):void");
    }

    public final OooOOO0 OooOoO() {
        return this.timeline;
    }

    /* renamed from: OooOoO0 */
    public final C4510OooOO0o BsUTWEAMAI(OooOo00 oooOo00, C4678Wja3o2vx62 wja3o2vx62, long j) {
        C4510OooOO0o oooOO0o = new C4510OooOO0o(oooOo00, wja3o2vx62, j);
        oooOO0o.OooO0O0(this.HISPj7KHQ7);
        if (this.isPrepared) {
            Object OooO = this.timeline.replacedInternalPeriodUid;
            Object obj = oooOo00.HISPj7KHQ7;
            if (OooO != null && obj.equals(OooOOO0.o0000OOO)) {
                obj = this.timeline.replacedInternalPeriodUid;
            }
            oooOO0o.BsUTWEAMAI(oooOo00.Wja3o2vx62(obj));
        } else {
            this.unpreparedMaskingMediaPeriod = oooOO0o;
            if (!this.hasStartedPreparing) {
                this.hasStartedPreparing = true;
                OooOo0o();
            }
        }
        return oooOO0o;
    }

    public final void OooOoOO(long j) {
        C4510OooOO0o oooOO0o = this.unpreparedMaskingMediaPeriod;
        int Wja3o2vx62 = this.timeline.Wja3o2vx62(oooOO0o.o0000OO0.HISPj7KHQ7);
        if (Wja3o2vx62 != -1) {
            OooOOO0 oooOOO0 = this.timeline;
            C4203o00000o0 o00000o0 = this.period;
            oooOOO0.cWbN6pumKk(Wja3o2vx62, o00000o0, false);
            long j2 = o00000o0.o0000OOo;
            if (j2 != C.TIME_UNSET && j >= j2) {
                j = Math.max(0, j2 - 1);
            }
            oooOO0o.OyIbF7L6XB(j);
        }
    }

    public final void maybeThrowSourceInfoRefreshError() {
    }
}
