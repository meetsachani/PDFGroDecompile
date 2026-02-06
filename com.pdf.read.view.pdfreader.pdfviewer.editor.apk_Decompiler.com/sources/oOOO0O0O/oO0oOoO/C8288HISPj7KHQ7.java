package oOOO0O0O.oO0oOOo;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOo0.C8291HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO0oOOo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C8288HISPj7KHQ7 extends C8291HISPj7KHQ7 {
    public final Random getImpl() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        C8255OooO0o0.OooOO0o(current, "current(...)");
        return current;
    }

    public final double nextDouble(double d) {
        return ThreadLocalRandom.current().nextDouble(d);
    }

    public final int nextInt(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    public final long nextLong(long j) {
        return ThreadLocalRandom.current().nextLong(j);
    }

    public final long nextLong(long j, long j2) {
        return ThreadLocalRandom.current().nextLong(j, j2);
    }
}
