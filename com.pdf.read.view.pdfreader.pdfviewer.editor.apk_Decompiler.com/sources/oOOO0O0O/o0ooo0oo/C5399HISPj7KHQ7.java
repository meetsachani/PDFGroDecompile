package oOOO0O0O.o0Ooo0oo;

import com.google.common.cache.OyIbF7L6XB;

/* renamed from: oOOO0O0O.o0Ooo0oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C5399HISPj7KHQ7 implements C5433Wja3o2vx62 {
    private final C5424OooOoO evictionCount = OyIbF7L6XB.HISPj7KHQ7();
    private final C5424OooOoO hitCount = OyIbF7L6XB.HISPj7KHQ7();
    private final C5424OooOoO loadExceptionCount = OyIbF7L6XB.HISPj7KHQ7();
    private final C5424OooOoO loadSuccessCount = OyIbF7L6XB.HISPj7KHQ7();
    private final C5424OooOoO missCount = OyIbF7L6XB.HISPj7KHQ7();
    private final C5424OooOoO totalLoadTime = OyIbF7L6XB.HISPj7KHQ7();

    public static long SJowARcXwM(long j) {
        if (j >= 0) {
            return j;
        }
        return Long.MAX_VALUE;
    }

    public final void BsUTWEAMAI(long j) {
        this.loadSuccessCount.increment();
        this.totalLoadTime.add(j);
    }

    public final void DxDJysLV5r(long j) {
        this.loadExceptionCount.increment();
        this.totalLoadTime.add(j);
    }

    public final void HISPj7KHQ7(int i) {
        this.hitCount.add((long) i);
    }

    public final C5432SJowARcXwM R7N8DF4OVS() {
        return new C5432SJowARcXwM(SJowARcXwM(this.hitCount.sum()), SJowARcXwM(this.missCount.sum()), SJowARcXwM(this.loadSuccessCount.sum()), SJowARcXwM(this.loadExceptionCount.sum()), SJowARcXwM(this.totalLoadTime.sum()), SJowARcXwM(this.evictionCount.sum()));
    }

    public final void Wja3o2vx62(int i) {
        this.missCount.add((long) i);
    }

    public final void cWbN6pumKk(C5433Wja3o2vx62 wja3o2vx62) {
        C5432SJowARcXwM R7N8DF4OVS = wja3o2vx62.R7N8DF4OVS();
        this.hitCount.add(R7N8DF4OVS.Wja3o2vx62());
        this.missCount.add(R7N8DF4OVS.BsUTWEAMAI());
        this.loadSuccessCount.add(R7N8DF4OVS.DxDJysLV5r());
        this.loadExceptionCount.add(R7N8DF4OVS.eyd3OXAZgV());
        this.totalLoadTime.add(R7N8DF4OVS.R7N8DF4OVS());
        this.evictionCount.add(R7N8DF4OVS.HISPj7KHQ7());
    }

    public final void eyd3OXAZgV() {
        this.evictionCount.increment();
    }
}
