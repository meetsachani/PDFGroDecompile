package oOOO0O0O.oo0oOO0;

import android.content.Context;
import android.os.SystemClock;
import android.view.Surface;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O00O.C1914OooOOo;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00O.Wja3o2vx62;

public final class OooOO0 {
    private static final long MAX_EARLY_US_THRESHOLD = 50000;
    private final long allowedJoiningTimeMs;
    private Wja3o2vx62 clock = Wja3o2vx62.HISPj7KHQ7;
    private int firstFrameState = 0;
    private final OooOOO frameReleaseHelper;
    private final OooO frameTimingEvaluator;
    private long initialPositionUs = C.TIME_UNSET;
    private long joiningDeadlineMs = C.TIME_UNSET;
    private boolean joiningRenderNextFrameImmediately;
    private long lastPresentationTimeUs = C.TIME_UNSET;
    private long lastReleaseRealtimeUs;
    private float playbackSpeed = 1.0f;
    private boolean started;

    public OooOO0(Context context, OooO oooO, long j) {
        this.frameTimingEvaluator = oooO;
        this.allowedJoiningTimeMs = j;
        this.frameReleaseHelper = new OooOOO(context);
    }

    public final void BsUTWEAMAI(int i) {
        this.firstFrameState = Math.min(this.firstFrameState, i);
    }

    public final void DxDJysLV5r(boolean z) {
        long j;
        this.joiningRenderNextFrameImmediately = z;
        if (this.allowedJoiningTimeMs > 0) {
            ((C1914OooOOo) this.clock).getClass();
            j = SystemClock.elapsedRealtime() + this.allowedJoiningTimeMs;
        } else {
            j = C.TIME_UNSET;
        }
        this.joiningDeadlineMs = j;
    }

    public final void HISPj7KHQ7() {
        if (this.firstFrameState == 0) {
            this.firstFrameState = 1;
        }
    }

    public final void OooO00o() {
        this.frameReleaseHelper.OooO00o();
        this.lastPresentationTimeUs = C.TIME_UNSET;
        this.initialPositionUs = C.TIME_UNSET;
        BsUTWEAMAI(1);
        this.joiningDeadlineMs = C.TIME_UNSET;
    }

    public final void OooO0O0(int i) {
        this.frameReleaseHelper.OooO0O0(i);
    }

    public final void OooO0OO(Wja3o2vx62 wja3o2vx62) {
        this.clock = wja3o2vx62;
    }

    public final void OooO0Oo(float f) {
        this.frameReleaseHelper.DxDJysLV5r(f);
    }

    public final void OooO0o(float f) {
        if (f != this.playbackSpeed) {
            this.playbackSpeed = f;
            this.frameReleaseHelper.R7N8DF4OVS(f);
        }
    }

    public final void OooO0o0(Surface surface) {
        this.frameReleaseHelper.OyIbF7L6XB(surface);
        BsUTWEAMAI(1);
    }

    public final void OyIbF7L6XB() {
        this.started = false;
        this.joiningDeadlineMs = C.TIME_UNSET;
        this.frameReleaseHelper.SJowARcXwM();
    }

    public final void R7N8DF4OVS(boolean z) {
        this.firstFrameState = z ? 1 : 0;
    }

    public final void SJowARcXwM() {
        this.started = true;
        ((C1914OooOOo) this.clock).getClass();
        this.lastReleaseRealtimeUs = C1919OooOo0o.OooOo0O(SystemClock.elapsedRealtime());
        this.frameReleaseHelper.cWbN6pumKk();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x008d, code lost:
        if (r6 > 100000) goto L_0x009a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0098, code lost:
        if (r4 >= r26) goto L_0x009a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x00a0 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00a1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int Wja3o2vx62(long r20, long r22, long r24, long r26, boolean r28, oOOO0O0O.oo0oOO0.C3537OooO0oo r29) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r4 = r22
            r8 = r29
            oOOO0O0O.oo0oOO0.C3537OooO0oo.HISPj7KHQ7(r29)
            long r6 = r0.initialPositionUs
            r9 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r3 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x0018
            r0.initialPositionUs = r4
        L_0x0018:
            long r6 = r0.lastPresentationTimeUs
            int r3 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r3 == 0) goto L_0x0025
            oOOO0O0O.oo0oOO0.OooOOO r3 = r0.frameReleaseHelper
            r3.BsUTWEAMAI(r1)
            r0.lastPresentationTimeUs = r1
        L_0x0025:
            long r1 = r1 - r4
            double r1 = (double) r1
            float r3 = r0.playbackSpeed
            double r6 = (double) r3
            double r1 = r1 / r6
            long r1 = (long) r1
            boolean r3 = r0.started
            if (r3 == 0) goto L_0x0042
            oOOO0O0O.o00O00O.Wja3o2vx62 r3 = r0.clock
            oOOO0O0O.o00O00O.OooOOo r3 = (oOOO0O0O.o00O00O.C1914OooOOo) r3
            r3.getClass()
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r6 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOo0O(r6)
            long r6 = r6 - r24
            long r1 = r1 - r6
        L_0x0042:
            r8.earlyUs = r1
            long r1 = r29.earlyUs
            long r6 = r0.joiningDeadlineMs
            int r3 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            r11 = -30000(0xffffffffffff8ad0, double:NaN)
            r13 = 3
            r14 = 2
            r15 = 1
            r16 = 0
            if (r3 == 0) goto L_0x005d
            boolean r3 = r0.joiningRenderNextFrameImmediately
            if (r3 != 0) goto L_0x005d
        L_0x005a:
            r1 = r16
            goto L_0x009e
        L_0x005d:
            int r3 = r0.firstFrameState
            if (r3 == 0) goto L_0x009c
            if (r3 == r15) goto L_0x009a
            if (r3 == r14) goto L_0x0096
            if (r3 != r13) goto L_0x0090
            oOOO0O0O.o00O00O.Wja3o2vx62 r3 = r0.clock
            oOOO0O0O.o00O00O.OooOOo r3 = (oOOO0O0O.o00O00O.C1914OooOOo) r3
            r3.getClass()
            long r6 = android.os.SystemClock.elapsedRealtime()
            long r6 = oOOO0O0O.o00O00O.C1919OooOo0o.OooOo0O(r6)
            long r13 = r0.lastReleaseRealtimeUs
            long r6 = r6 - r13
            boolean r3 = r0.started
            if (r3 == 0) goto L_0x005a
            oOOO0O0O.oo0oOO0.OooO r3 = r0.frameTimingEvaluator
            oOOO0O0O.oo0oOO0.OooO0o0 r3 = (oOOO0O0O.oo0oOO0.C3535OooO0o0) r3
            r3.getClass()
            int r1 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r1 >= 0) goto L_0x005a
            r1 = 100000(0x186a0, double:4.94066E-319)
            int r1 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x005a
            goto L_0x009a
        L_0x0090:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>()
            throw r1
        L_0x0096:
            int r1 = (r4 > r26 ? 1 : (r4 == r26 ? 0 : -1))
            if (r1 < 0) goto L_0x005a
        L_0x009a:
            r1 = r15
            goto L_0x009e
        L_0x009c:
            boolean r1 = r0.started
        L_0x009e:
            if (r1 == 0) goto L_0x00a1
            return r16
        L_0x00a1:
            boolean r1 = r0.started
            r13 = 5
            if (r1 == 0) goto L_0x0120
            long r1 = r0.initialPositionUs
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 != 0) goto L_0x00ae
            goto L_0x0120
        L_0x00ae:
            oOOO0O0O.o00O00O.Wja3o2vx62 r1 = r0.clock
            oOOO0O0O.o00O00O.OooOOo r1 = (oOOO0O0O.o00O00O.C1914OooOOo) r1
            r1.getClass()
            long r1 = java.lang.System.nanoTime()
            oOOO0O0O.oo0oOO0.OooOOO r3 = r0.frameReleaseHelper
            long r6 = r29.earlyUs
            r17 = 1000(0x3e8, double:4.94E-321)
            long r6 = r6 * r17
            long r6 = r6 + r1
            long r6 = r3.Wja3o2vx62(r6)
            r8.releaseTimeNs = r6
            long r6 = r29.releaseTimeNs
            long r6 = r6 - r1
            long r6 = r6 / r17
            r8.earlyUs = r6
            long r1 = r0.joiningDeadlineMs
            int r1 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            if (r1 == 0) goto L_0x00e1
            boolean r1 = r0.joiningRenderNextFrameImmediately
            if (r1 != 0) goto L_0x00e1
            r9 = r15
            goto L_0x00e3
        L_0x00e1:
            r9 = r16
        L_0x00e3:
            oOOO0O0O.oo0oOO0.OooO r1 = r0.frameTimingEvaluator
            long r2 = r29.earlyUs
            oOOO0O0O.oo0oOO0.OooO0o0 r1 = (oOOO0O0O.oo0oOO0.C3535OooO0o0) r1
            r4 = r22
            r6 = r28
            r7 = r9
            boolean r1 = r1.o0000oO0(r2, r4, r6, r7)
            if (r1 == 0) goto L_0x00f8
            r1 = 4
            return r1
        L_0x00f8:
            oOOO0O0O.oo0oOO0.OooO r1 = r0.frameTimingEvaluator
            long r2 = r29.earlyUs
            oOOO0O0O.oo0oOO0.OooO0o0 r1 = (oOOO0O0O.oo0oOO0.C3535OooO0o0) r1
            r1.getClass()
            int r1 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r1 >= 0) goto L_0x010b
            if (r28 != 0) goto L_0x010b
            r16 = r15
        L_0x010b:
            if (r16 == 0) goto L_0x0113
            if (r9 == 0) goto L_0x0111
            r13 = 3
            goto L_0x0112
        L_0x0111:
            r13 = 2
        L_0x0112:
            return r13
        L_0x0113:
            long r1 = r29.earlyUs
            r3 = 50000(0xc350, double:2.47033E-319)
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x011f
            return r13
        L_0x011f:
            return r15
        L_0x0120:
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oo0oOO0.OooOO0.Wja3o2vx62(long, long, long, long, boolean, oOOO0O0O.oo0oOO0.OooO0oo):int");
    }

    public final boolean cWbN6pumKk() {
        boolean z = this.firstFrameState != 3;
        this.firstFrameState = 3;
        ((C1914OooOOo) this.clock).getClass();
        this.lastReleaseRealtimeUs = C1919OooOo0o.OooOo0O(SystemClock.elapsedRealtime());
        return z;
    }

    public final boolean eyd3OXAZgV(boolean z) {
        if (z && this.firstFrameState == 3) {
            this.joiningDeadlineMs = C.TIME_UNSET;
            return true;
        } else if (this.joiningDeadlineMs == C.TIME_UNSET) {
            return false;
        } else {
            ((C1914OooOOo) this.clock).getClass();
            if (SystemClock.elapsedRealtime() < this.joiningDeadlineMs) {
                return true;
            }
            this.joiningDeadlineMs = C.TIME_UNSET;
            return false;
        }
    }
}
