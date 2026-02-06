package oOOO0O0O.oO00ooOo;

import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* renamed from: oOOO0O0O.oO00ooOo.OooOo0o  reason: case insensitive filesystem */
public final class C7575OooOo0o implements Comparable {
    private static final long MAX_OFFSET;
    private static final long MIN_OFFSET;
    private static final long NANOS_PER_SECOND = TimeUnit.SECONDS.toNanos(1);
    private static final C7572OooOo0 SYSTEM_TICKER = new Object();
    private final long deadlineNanos;
    private volatile boolean expired;
    private final C7574OooOo0O ticker;

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO00ooOo.OooOo0, java.lang.Object] */
    static {
        long nanos = TimeUnit.DAYS.toNanos(36500);
        MAX_OFFSET = nanos;
        MIN_OFFSET = -nanos;
    }

    public C7575OooOo0o(C7574OooOo0O oooOo0O, long j) {
        ((C7572OooOo0) oooOo0O).getClass();
        long nanoTime = System.nanoTime();
        this.ticker = oooOo0O;
        long min = Math.min(MAX_OFFSET, Math.max(MIN_OFFSET, j));
        this.deadlineNanos = nanoTime + min;
        this.expired = min <= 0;
    }

    public static C7572OooOo0 DxDJysLV5r() {
        return SYSTEM_TICKER;
    }

    public static C7575OooOo0o HISPj7KHQ7(long j, TimeUnit timeUnit) {
        C7572OooOo0 oooOo0 = SYSTEM_TICKER;
        if (timeUnit != null) {
            return new C7575OooOo0o(oooOo0, timeUnit.toNanos(j));
        }
        throw new NullPointerException("units");
    }

    public final boolean BsUTWEAMAI() {
        if (!this.expired) {
            long j = this.deadlineNanos;
            ((C7572OooOo0) this.ticker).getClass();
            if (j - System.nanoTime() > 0) {
                return false;
            }
            this.expired = true;
        }
        return true;
    }

    public final long R7N8DF4OVS(TimeUnit timeUnit) {
        ((C7572OooOo0) this.ticker).getClass();
        long nanoTime = System.nanoTime();
        if (!this.expired && this.deadlineNanos - nanoTime <= 0) {
            this.expired = true;
        }
        return timeUnit.convert(this.deadlineNanos - nanoTime, TimeUnit.NANOSECONDS);
    }

    public final void Wja3o2vx62(C7575OooOo0o oooOo0o) {
        if (this.ticker != oooOo0o.ticker) {
            throw new AssertionError("Tickers (" + this.ticker + " and " + oooOo0o.ticker + ") don't match. Custom Ticker should only be used in tests!");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C7575OooOo0o)) {
            return false;
        }
        C7575OooOo0o oooOo0o = (C7575OooOo0o) obj;
        C7574OooOo0O oooOo0O = this.ticker;
        if (oooOo0O != null ? oooOo0O == oooOo0o.ticker : oooOo0o.ticker == null) {
            return this.deadlineNanos == oooOo0o.deadlineNanos;
        }
        return false;
    }

    /* renamed from: eyd3OXAZgV */
    public final int compareTo(C7575OooOo0o oooOo0o) {
        Wja3o2vx62(oooOo0o);
        int i = ((this.deadlineNanos - oooOo0o.deadlineNanos) > 0 ? 1 : ((this.deadlineNanos - oooOo0o.deadlineNanos) == 0 ? 0 : -1));
        if (i < 0) {
            return -1;
        }
        return i > 0 ? 1 : 0;
    }

    public final int hashCode() {
        return Arrays.asList(new Object[]{this.ticker, Long.valueOf(this.deadlineNanos)}).hashCode();
    }

    public final String toString() {
        long R7N8DF4OVS = R7N8DF4OVS(TimeUnit.NANOSECONDS);
        long abs = Math.abs(R7N8DF4OVS);
        long j = NANOS_PER_SECOND;
        long j2 = abs / j;
        long abs2 = Math.abs(R7N8DF4OVS) % j;
        StringBuilder sb = new StringBuilder();
        if (R7N8DF4OVS < 0) {
            sb.append('-');
        }
        sb.append(j2);
        if (abs2 > 0) {
            sb.append(String.format(Locale.US, ".%09d", new Object[]{Long.valueOf(abs2)}));
        }
        sb.append("s from now");
        if (this.ticker != SYSTEM_TICKER) {
            sb.append(" (ticker=" + this.ticker + ")");
        }
        return sb.toString();
    }
}
