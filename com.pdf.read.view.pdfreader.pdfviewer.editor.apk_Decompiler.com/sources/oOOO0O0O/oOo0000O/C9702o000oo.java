package oOOO0O0O.oOo0000O;

import java.util.concurrent.atomic.AtomicLong;

/* renamed from: oOOO0O0O.oOo0000O.o000oo  reason: case insensitive filesystem */
public final class C9702o000oo {
    private final AtomicLong bufferUsed = new AtomicLong();

    public final long HISPj7KHQ7(long j) {
        return this.bufferUsed.addAndGet(j);
    }
}
