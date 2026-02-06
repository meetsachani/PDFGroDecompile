package oOOO0O0O.oOo0000O;

import java.util.Random;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oOo0000O.Oooooo0  reason: case insensitive filesystem */
public final class C9646Oooooo0 implements C9606OooOO0o {
    private long initialBackoffNanos = TimeUnit.SECONDS.toNanos(1);
    private double jitter = 0.2d;
    private long maxBackoffNanos = TimeUnit.MINUTES.toNanos(2);
    private double multiplier = 1.6d;
    private long nextBackoffNanos = this.initialBackoffNanos;
    private Random random = new Random();

    public final long HISPj7KHQ7() {
        long j = this.nextBackoffNanos;
        double d = (double) j;
        this.nextBackoffNanos = Math.min((long) (this.multiplier * d), this.maxBackoffNanos);
        double d2 = this.jitter;
        double d3 = (-d2) * d;
        double d4 = d2 * d;
        C5505OooOOO0.Oooo0o(d4 >= d3);
        return j + ((long) ((this.random.nextDouble() * (d4 - d3)) + d3));
    }
}
