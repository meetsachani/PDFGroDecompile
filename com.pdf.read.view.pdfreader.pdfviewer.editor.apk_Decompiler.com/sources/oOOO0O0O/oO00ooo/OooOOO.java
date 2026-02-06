package oOOO0O0O.oO00OOO;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.TimeUnit;

public final class OooOOO {
    private long elapsedNanos;
    private boolean isRunning;
    private long startTick;
    private final C7294OooOOo0 ticker;

    public OooOOO() {
        C7294OooOOo0 Wja3o2vx62 = C7294OooOOo0.Wja3o2vx62();
        C6887OooO0oo.OooOOO(Wja3o2vx62, "ticker");
        this.ticker = Wja3o2vx62;
    }

    public final long HISPj7KHQ7(TimeUnit timeUnit) {
        return timeUnit.convert(this.isRunning ? (this.ticker.HISPj7KHQ7() - this.startTick) + this.elapsedNanos : this.elapsedNanos, TimeUnit.NANOSECONDS);
    }

    public final void Wja3o2vx62() {
        C6887OooO0oo.OooOOo(!this.isRunning, "This stopwatch is already running.");
        this.isRunning = true;
        this.startTick = this.ticker.HISPj7KHQ7();
    }

    public final void eyd3OXAZgV() {
        long HISPj7KHQ7 = this.ticker.HISPj7KHQ7();
        C6887OooO0oo.OooOOo(this.isRunning, "This stopwatch is already stopped.");
        this.isRunning = false;
        this.elapsedNanos = (HISPj7KHQ7 - this.startTick) + this.elapsedNanos;
    }

    public final String toString() {
        String str;
        long HISPj7KHQ7 = this.isRunning ? (this.ticker.HISPj7KHQ7() - this.startTick) + this.elapsedNanos : this.elapsedNanos;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(HISPj7KHQ7, timeUnit2) <= 0) {
            timeUnit = TimeUnit.MILLISECONDS;
            if (timeUnit.convert(HISPj7KHQ7, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MICROSECONDS;
                if (timeUnit.convert(HISPj7KHQ7, timeUnit2) <= 0) {
                    timeUnit = timeUnit2;
                }
            }
        }
        double d = (double) HISPj7KHQ7;
        double convert = (double) timeUnit2.convert(1, timeUnit);
        Double.isNaN(d);
        Double.isNaN(convert);
        Double.isNaN(d);
        Double.isNaN(convert);
        Double.isNaN(d);
        Double.isNaN(convert);
        Double valueOf = Double.valueOf(d / convert);
        int i = OooOOO0.HISPj7KHQ7[timeUnit.ordinal()];
        if (i == 1) {
            str = "ns";
        } else if (i == 2) {
            str = "μs";
        } else if (i == 3) {
            str = "ms";
        } else if (i == 4) {
            str = "s";
        } else {
            throw new AssertionError();
        }
        return String.format("%.4g %s", new Object[]{valueOf, str});
    }
}
