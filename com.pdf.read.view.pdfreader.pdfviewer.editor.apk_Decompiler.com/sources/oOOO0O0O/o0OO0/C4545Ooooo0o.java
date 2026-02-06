package oOOO0O0O.o0Oo0;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4173Oooo0o0;
import oOOO0O0O.o0OOo0O.C4179OoooO0O;
import oOOO0O0O.o0OOo0O.C4184OoooOoO;
import oOOO0O0O.o0OOo0O.C4203o00000o0;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0ooO0O0.C4869Wja3o2vx62;

/* renamed from: oOOO0O0O.o0Oo0.Ooooo0o  reason: case insensitive filesystem */
public final class C4545Ooooo0o extends C4204o00000oO {
    private static final C4184OoooOoO MEDIA_ITEM;
    private static final Object UID = new Object();
    private final long elapsedRealtimeEpochOffsetMs;
    private final boolean isDynamic;
    private final boolean isSeekable;
    @Nullable
    private final C4179OoooO0O liveConfiguration;
    @Nullable
    private final Object manifest;
    @Nullable
    private final C4184OoooOoO mediaItem;
    private final long periodDurationUs;
    private final long presentationStartTimeMs;
    private final boolean suppressPositionProjection;
    private final long windowDefaultStartPositionUs;
    private final long windowDurationUs;
    private final long windowPositionInPeriodUs;
    private final long windowStartTimeMs;

    static {
        C4173Oooo0o0 oooo0o0 = new C4173Oooo0o0();
        oooo0o0.DxDJysLV5r("SinglePeriodTimeline");
        oooo0o0.cWbN6pumKk(Uri.EMPTY);
        MEDIA_ITEM = oooo0o0.HISPj7KHQ7();
    }

    public C4545Ooooo0o(long j, boolean z, boolean z2, C4184OoooOoO ooooOoO) {
        C4179OoooO0O ooooO0O = z2 ? ooooOoO.o0000OOO : null;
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
        ooooOoO.getClass();
        this.mediaItem = ooooOoO;
        this.liveConfiguration = ooooO0O;
    }

    public final Object OooO0Oo(int i) {
        C3607eyd3OXAZgV.OooO0OO(i, 1);
        return UID;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002a, code lost:
        if (r1 > r3) goto L_0x0023;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.o0OOo0O.o0000Ooo OooO0o0(int r25, oOOO0O0O.o0OOo0O.o0000Ooo r26, long r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = 1
            r2 = r25
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0OO(r2, r1)
            long r1 = r0.windowDefaultStartPositionUs
            boolean r14 = r0.isDynamic
            if (r14 == 0) goto L_0x002d
            boolean r3 = r0.suppressPositionProjection
            if (r3 != 0) goto L_0x002d
            r3 = 0
            int r3 = (r27 > r3 ? 1 : (r27 == r3 ? 0 : -1))
            if (r3 == 0) goto L_0x002d
            long r3 = r0.windowDurationUs
            r5 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r7 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r7 != 0) goto L_0x0026
        L_0x0023:
            r16 = r5
            goto L_0x002f
        L_0x0026:
            long r1 = r1 + r27
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x002d
            goto L_0x0023
        L_0x002d:
            r16 = r1
        L_0x002f:
            java.lang.Object r4 = oOOO0O0O.o0OOo0O.o0000Ooo.o000O000
            oOOO0O0O.o0OOo0O.OoooOoO r5 = r0.mediaItem
            java.lang.Object r6 = r0.manifest
            long r7 = r0.presentationStartTimeMs
            long r9 = r0.windowStartTimeMs
            long r11 = r0.elapsedRealtimeEpochOffsetMs
            boolean r13 = r0.isSeekable
            oOOO0O0O.o0OOo0O.OoooO0O r15 = r0.liveConfiguration
            long r1 = r0.windowDurationUs
            r18 = r1
            long r1 = r0.windowPositionInPeriodUs
            r22 = r1
            r20 = 0
            r21 = 0
            r3 = r26
            r3.eyd3OXAZgV(r4, r5, r6, r7, r9, r11, r13, r14, r15, r16, r18, r20, r21, r22)
            return r26
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0Oo0.C4545Ooooo0o.OooO0o0(int, oOOO0O0O.o0OOo0O.o0000Ooo, long):oOOO0O0O.o0OOo0O.o0000Ooo");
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

    public final C4203o00000o0 cWbN6pumKk(int i, C4203o00000o0 o00000o0, boolean z) {
        C3607eyd3OXAZgV.OooO0OO(i, 1);
        Object obj = z ? UID : null;
        o00000o0.getClass();
        o00000o0.OooO0oO((Object) null, obj, 0, this.periodDurationUs, -this.windowPositionInPeriodUs, C4869Wja3o2vx62.o0000Oo, false);
        return o00000o0;
    }
}
