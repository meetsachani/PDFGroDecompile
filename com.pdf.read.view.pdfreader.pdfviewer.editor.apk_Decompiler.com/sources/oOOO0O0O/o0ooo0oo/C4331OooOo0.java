package oOOO0O0O.o0OOo0oO;

/* renamed from: oOOO0O0O.o0OOo0oO.OooOo0  reason: case insensitive filesystem */
public class C4331OooOo0 implements C4333OooOo0O {
    private final long durationUs;
    private final C4332OooOo00 startSeekPoints;

    public C4331OooOo0(long j) {
        this(j, 0);
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        return this.startSeekPoints;
    }

    public final boolean isSeekable() {
        return false;
    }

    public C4331OooOo0(long j, long j2) {
        this.durationUs = j;
        C4334OooOo0o oooOo0o = j2 == 0 ? C4334OooOo0o.eyd3OXAZgV : new C4334OooOo0o(0, j2);
        this.startSeekPoints = new C4332OooOo00(oooOo0o, oooOo0o);
    }
}
