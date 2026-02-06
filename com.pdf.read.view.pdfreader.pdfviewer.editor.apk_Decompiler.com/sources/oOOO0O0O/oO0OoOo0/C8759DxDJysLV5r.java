package oOOO0O0O.oO0ooOO0;

import java.util.concurrent.TimeUnit;

/* renamed from: oOOO0O0O.oO0ooOO0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8759DxDJysLV5r {
    private float amountPerMs;
    private long emittingTime;

    public C8759DxDJysLV5r(C8762eyd3OXAZgV eyd3oxazgv) {
        this.emittingTime = TimeUnit.MILLISECONDS.convert(eyd3oxazgv.HISPj7KHQ7(), eyd3oxazgv.Wja3o2vx62());
    }

    public final float HISPj7KHQ7() {
        return this.amountPerMs;
    }

    public final long Wja3o2vx62() {
        return this.emittingTime;
    }

    public final void eyd3OXAZgV() {
        this.amountPerMs = ((float) (this.emittingTime / ((long) 100))) / 1000.0f;
    }
}
