package oOOO0O0O.o00O0OoO;

/* renamed from: oOOO0O0O.o00O0OoO.OooOoO  reason: case insensitive filesystem */
public abstract class C2192OooOoO implements C2203Oooo0OO {
    private final C2203Oooo0OO seekMap;

    public C2192OooOoO(C2203Oooo0OO oooo0OO) {
        this.seekMap = oooo0OO;
    }

    public long getDurationUs() {
        return this.seekMap.getDurationUs();
    }

    public Oooo0 getSeekPoints(long j) {
        return this.seekMap.getSeekPoints(j);
    }

    public final boolean isSeekable() {
        return this.seekMap.isSeekable();
    }
}
