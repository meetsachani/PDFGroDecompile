package oOOO0O0O.o00O0OoO;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* renamed from: oOOO0O0O.o00O0OoO.Oooo0oO  reason: case insensitive filesystem */
public final class C2206Oooo0oO implements C2203Oooo0OO {
    private final long durationUs = C.TIME_UNSET;
    private final long startPosition = 0;

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final Oooo0 getSeekPoints(long j) {
        C2205Oooo0o0 oooo0o0 = new C2205Oooo0o0(j, this.startPosition);
        return new Oooo0(oooo0o0, oooo0o0);
    }

    public final boolean isSeekable() {
        return true;
    }
}
