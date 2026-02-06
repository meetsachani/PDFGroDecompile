package oOOO0O0O.oO00OOOo;

import com.ping.comed.cache.OyIbF7L6XB;

public final class HISPj7KHQ7 implements Wja3o2vx62 {
    private final C7308OooOoO0 evictionCount = OyIbF7L6XB.HISPj7KHQ7();
    private final C7308OooOoO0 hitCount = OyIbF7L6XB.HISPj7KHQ7();
    private final C7308OooOoO0 loadExceptionCount = OyIbF7L6XB.HISPj7KHQ7();
    private final C7308OooOoO0 loadSuccessCount = OyIbF7L6XB.HISPj7KHQ7();
    private final C7308OooOoO0 missCount = OyIbF7L6XB.HISPj7KHQ7();
    private final C7308OooOoO0 totalLoadTime = OyIbF7L6XB.HISPj7KHQ7();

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

    public final cWbN6pumKk R7N8DF4OVS() {
        return new cWbN6pumKk(this.hitCount.sum(), this.missCount.sum(), this.loadSuccessCount.sum(), this.loadExceptionCount.sum(), this.totalLoadTime.sum(), this.evictionCount.sum());
    }

    public final void Wja3o2vx62(int i) {
        this.missCount.add((long) i);
    }

    public final void cWbN6pumKk(Wja3o2vx62 wja3o2vx62) {
        cWbN6pumKk R7N8DF4OVS = wja3o2vx62.R7N8DF4OVS();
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
