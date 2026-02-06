package oOOO0O0O.o0OOo0oO;

/* renamed from: oOOO0O0O.o0OOo0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C4310HISPj7KHQ7 implements C4333OooOo0O {
    /* access modifiers changed from: private */
    public final long approxBytesPerFrame;
    /* access modifiers changed from: private */
    public final long ceilingBytePosition;
    /* access modifiers changed from: private */
    public final long ceilingTimePosition;
    private final long durationUs;
    /* access modifiers changed from: private */
    public final long floorBytePosition;
    /* access modifiers changed from: private */
    public final long floorTimePosition = 0;
    private final C4346eyd3OXAZgV seekTimestampConverter;

    public C4310HISPj7KHQ7(C4346eyd3OXAZgV eyd3oxazgv, long j, long j2, long j3, long j4, long j5) {
        this.seekTimestampConverter = eyd3oxazgv;
        this.durationUs = j;
        this.ceilingTimePosition = j2;
        this.floorBytePosition = j3;
        this.ceilingBytePosition = j4;
        this.approxBytesPerFrame = j5;
    }

    public final long cWbN6pumKk(long j) {
        return this.seekTimestampConverter.DxDJysLV5r(j);
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final C4332OooOo00 getSeekPoints(long j) {
        C4334OooOo0o oooOo0o = new C4334OooOo0o(j, C4344Wja3o2vx62.SJowARcXwM(this.seekTimestampConverter.DxDJysLV5r(j), this.floorTimePosition, this.ceilingTimePosition, this.floorBytePosition, this.ceilingBytePosition, this.approxBytesPerFrame));
        return new C4332OooOo00(oooOo0o, oooOo0o);
    }

    public final boolean isSeekable() {
        return true;
    }
}
