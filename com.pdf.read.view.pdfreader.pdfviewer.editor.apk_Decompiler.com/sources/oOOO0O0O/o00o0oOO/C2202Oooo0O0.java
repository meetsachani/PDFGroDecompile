package oOOO0O0O.o00O0OoO;

/* renamed from: oOOO0O0O.o00O0OoO.Oooo0O0  reason: case insensitive filesystem */
public class C2202Oooo0O0 implements C2203Oooo0OO {
    private final long durationUs;
    private final Oooo0 startSeekPoints;

    public C2202Oooo0O0(long j) {
        this(j, 0);
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final Oooo0 getSeekPoints(long j) {
        return this.startSeekPoints;
    }

    public final boolean isSeekable() {
        return false;
    }

    public C2202Oooo0O0(long j, long j2) {
        this.durationUs = j;
        C2205Oooo0o0 oooo0o0 = j2 == 0 ? C2205Oooo0o0.eyd3OXAZgV : new C2205Oooo0o0(0, j2);
        this.startSeekPoints = new Oooo0(oooo0o0, oooo0o0);
    }
}
