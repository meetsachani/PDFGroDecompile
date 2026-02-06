package oOOO0O0O.o00O0OoO;

/* renamed from: oOOO0O0O.o00O0OoO.SJowARcXwM  reason: case insensitive filesystem */
public final class C2216SJowARcXwM implements C2203Oooo0OO {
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
    private final C2171OooO00o seekTimestampConverter;

    public C2216SJowARcXwM(C2171OooO00o oooO00o, long j, long j2, long j3, long j4, long j5) {
        this.seekTimestampConverter = oooO00o;
        this.durationUs = j;
        this.ceilingTimePosition = j2;
        this.floorBytePosition = j3;
        this.ceilingBytePosition = j4;
        this.approxBytesPerFrame = j5;
    }

    public final long SJowARcXwM(long j) {
        return this.seekTimestampConverter.DxDJysLV5r(j);
    }

    public final long getDurationUs() {
        return this.durationUs;
    }

    public final Oooo0 getSeekPoints(long j) {
        C2205Oooo0o0 oooo0o0 = new C2205Oooo0o0(j, C2214OyIbF7L6XB.SJowARcXwM(this.seekTimestampConverter.DxDJysLV5r(j), this.floorTimePosition, this.ceilingTimePosition, this.floorBytePosition, this.ceilingBytePosition, this.approxBytesPerFrame));
        return new Oooo0(oooo0o0, oooo0o0);
    }

    public final boolean isSeekable() {
        return true;
    }
}
