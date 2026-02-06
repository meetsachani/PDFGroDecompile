package oOOO0O0O.o0Ooo0oO;

import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Ooo0oO.OooOo0o  reason: case insensitive filesystem */
public final class C5386OooOo0o {
    private long elapsedNanos;
    private boolean isRunning;
    private long startTick;
    private final C5390OooOoo0 ticker = C5390OooOoo0.Wja3o2vx62();

    public final void DxDJysLV5r() {
        long HISPj7KHQ7 = this.ticker.HISPj7KHQ7();
        C5505OooOOO0.OoooOoO(this.isRunning, "This stopwatch is already stopped.");
        this.isRunning = false;
        this.elapsedNanos = (HISPj7KHQ7 - this.startTick) + this.elapsedNanos;
    }

    public final long HISPj7KHQ7(TimeUnit timeUnit) {
        return timeUnit.convert(this.isRunning ? (this.ticker.HISPj7KHQ7() - this.startTick) + this.elapsedNanos : this.elapsedNanos, TimeUnit.NANOSECONDS);
    }

    public final void Wja3o2vx62() {
        this.elapsedNanos = 0;
        this.isRunning = false;
    }

    public final void eyd3OXAZgV() {
        C5505OooOOO0.OoooOoO(!this.isRunning, "This stopwatch is already running.");
        this.isRunning = true;
        this.startTick = this.ticker.HISPj7KHQ7();
    }

    public final String toString() {
        String str;
        long HISPj7KHQ7 = this.isRunning ? (this.ticker.HISPj7KHQ7() - this.startTick) + this.elapsedNanos : this.elapsedNanos;
        TimeUnit timeUnit = TimeUnit.DAYS;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        if (timeUnit.convert(HISPj7KHQ7, timeUnit2) <= 0) {
            timeUnit = TimeUnit.HOURS;
            if (timeUnit.convert(HISPj7KHQ7, timeUnit2) <= 0) {
                timeUnit = TimeUnit.MINUTES;
                if (timeUnit.convert(HISPj7KHQ7, timeUnit2) <= 0) {
                    timeUnit = TimeUnit.SECONDS;
                    if (timeUnit.convert(HISPj7KHQ7, timeUnit2) <= 0) {
                        timeUnit = TimeUnit.MILLISECONDS;
                        if (timeUnit.convert(HISPj7KHQ7, timeUnit2) <= 0) {
                            timeUnit = TimeUnit.MICROSECONDS;
                            if (timeUnit.convert(HISPj7KHQ7, timeUnit2) <= 0) {
                                timeUnit = timeUnit2;
                            }
                        }
                    }
                }
            }
        }
        double convert = ((double) HISPj7KHQ7) / ((double) timeUnit2.convert(1, timeUnit));
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.ROOT, "%.4g", new Object[]{Double.valueOf(convert)}));
        sb.append(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
        switch (C5385OooOo0O.HISPj7KHQ7[timeUnit.ordinal()]) {
            case 1:
                str = "ns";
                break;
            case 2:
                str = "μs";
                break;
            case 3:
                str = "ms";
                break;
            case 4:
                str = "s";
                break;
            case 5:
                str = "min";
                break;
            case 6:
                str = "h";
                break;
            case 7:
                str = "d";
                break;
            default:
                throw new AssertionError();
        }
        sb.append(str);
        return sb.toString();
    }
}
