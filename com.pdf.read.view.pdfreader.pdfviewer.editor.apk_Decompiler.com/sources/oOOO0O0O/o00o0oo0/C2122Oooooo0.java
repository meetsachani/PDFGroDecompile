package oOOO0O0O.o00O0OO0;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o00O000.C1876OooOo0O;
import oOOO0O0O.o00O000.C1881OooOoo;
import oOOO0O0O.o00O000.C1897OoooO0O;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O000.OooOOOO;
import oOOO0O0O.o00O000.Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O0OO0.Oooooo0  reason: case insensitive filesystem */
public final class C2122Oooooo0 extends C1898OoooOO0 {
    private static final C1881OooOoo MEDIA_ITEM;
    private static final Object UID = new Object();
    private final long elapsedRealtimeEpochOffsetMs;
    private final boolean isDynamic;
    private final boolean isSeekable;
    private final C1876OooOo0O liveConfiguration;
    private final Object manifest;
    private final C1881OooOoo mediaItem;
    private final long periodDurationUs;
    private final long presentationStartTimeMs;
    private final boolean suppressPositionProjection;
    private final long windowDefaultStartPositionUs;
    private final long windowDurationUs;
    private final long windowPositionInPeriodUs;
    private final long windowStartTimeMs;

    static {
        OooOOOO oooOOOO = new OooOOOO();
        oooOOOO.eyd3OXAZgV("SinglePeriodTimeline");
        oooOOOO.R7N8DF4OVS(Uri.EMPTY);
        MEDIA_ITEM = oooOOOO.HISPj7KHQ7();
    }

    public C2122Oooooo0(long j, boolean z, boolean z2, C1881OooOoo oooOoo) {
        C1876OooOo0O oooOo0O = z2 ? oooOoo.eyd3OXAZgV : null;
        this.presentationStartTimeMs = C.TIME_UNSET;
        this.windowStartTimeMs = C.TIME_UNSET;
        this.elapsedRealtimeEpochOffsetMs = C.TIME_UNSET;
        this.periodDurationUs = j;
        this.windowDurationUs = j;
        this.windowPositionInPeriodUs = 0;
        this.windowDefaultStartPositionUs = 0;
        this.isSeekable = z;
        this.isDynamic = false;
        this.suppressPositionProjection = false;
        this.manifest = null;
        oooOoo.getClass();
        this.mediaItem = oooOoo;
        this.liveConfiguration = oooOo0O;
    }

    public final Object OooO0Oo(int i) {
        C8253OooO0Oo.OooOO0(i, 1);
        return UID;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0029, code lost:
        if (r1 > r3) goto L_0x0023;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o00O000.C1894OoooO OooO0o0(int r22, oOOO0O0O.o00O000.C1894OoooO r23, long r24) {
        /*
            r21 = this;
            r0 = r21
            r1 = 1
            r2 = r22
            oOOO0O0O.oO0oOO0O.C8253OooO0Oo.OooOO0(r2, r1)
            long r1 = r0.windowDefaultStartPositionUs
            boolean r13 = r0.isDynamic
            if (r13 == 0) goto L_0x002c
            boolean r3 = r0.suppressPositionProjection
            if (r3 != 0) goto L_0x002c
            r3 = 0
            int r3 = (r24 > r3 ? 1 : (r24 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x002c
            long r3 = r0.windowDurationUs
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x0025
        L_0x0023:
            r15 = r5
            goto L_0x002d
        L_0x0025:
            long r1 = r1 + r24
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x002c
            goto L_0x0023
        L_0x002c:
            r15 = r1
        L_0x002d:
            java.lang.Object r1 = oOOO0O0O.o00O000.C1894OoooO.OooO0oo
            oOOO0O0O.o00O000.OooOoo r4 = r0.mediaItem
            java.lang.Object r5 = r0.manifest
            long r6 = r0.presentationStartTimeMs
            long r8 = r0.windowStartTimeMs
            long r10 = r0.elapsedRealtimeEpochOffsetMs
            boolean r12 = r0.isSeekable
            oOOO0O0O.o00O000.OooOo0O r14 = r0.liveConfiguration
            long r1 = r0.windowDurationUs
            r17 = r1
            long r1 = r0.windowPositionInPeriodUs
            r19 = r1
            r3 = r23
            r3.Wja3o2vx62(r4, r5, r6, r8, r10, r12, r13, r14, r15, r17, r19)
            return r23
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O0OO0.C2122Oooooo0.OooO0o0(int, oOOO0O0O.o00O000.OoooO, long):oOOO0O0O.o00O000.OoooO");
    }

    public final int OooO0oO() {
        return 1;
    }

    public final int OyIbF7L6XB() {
        return 1;
    }

    public final int Wja3o2vx62(Object obj) {
        return UID.equals(obj) ? 0 : -1;
    }

    public final C1897OoooO0O cWbN6pumKk(int i, C1897OoooO0O ooooO0O, boolean z) {
        C8253OooO0Oo.OooOO0(i, 1);
        Object obj = z ? UID : null;
        ooooO0O.getClass();
        ooooO0O.OooO0oo((Object) null, obj, 0, this.periodDurationUs, -this.windowPositionInPeriodUs, Wja3o2vx62.R7N8DF4OVS, false);
        return ooooO0O;
    }
}
