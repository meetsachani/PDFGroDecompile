package oOOO0O0O.oO0oooOO;

import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOOO0  reason: case insensitive filesystem */
public final class C8781OooOOO0 extends Oooo0 {
    @NotNull
    private Oooo0 delegate;

    public C8781OooOOO0(Oooo0 oooo0) {
        C8255OooO0o0.OooOOO0(oooo0, "delegate");
        this.delegate = oooo0;
    }

    public final Oooo0 HISPj7KHQ7() {
        return this.delegate;
    }

    public final void Wja3o2vx62(Oooo0 oooo0) {
        C8255OooO0o0.OooOOO0(oooo0, "delegate");
        this.delegate = oooo0;
    }

    public final Oooo0 clearDeadline() {
        return this.delegate.clearDeadline();
    }

    public final Oooo0 clearTimeout() {
        return this.delegate.clearTimeout();
    }

    public final long deadlineNanoTime() {
        return this.delegate.deadlineNanoTime();
    }

    public final boolean hasDeadline() {
        return this.delegate.hasDeadline();
    }

    public final void throwIfReached() {
        this.delegate.throwIfReached();
    }

    public final Oooo0 timeout(long j, TimeUnit timeUnit) {
        C8255OooO0o0.OooOOO0(timeUnit, "unit");
        return this.delegate.timeout(j, timeUnit);
    }

    public final long timeoutNanos() {
        return this.delegate.timeoutNanos();
    }

    public final Oooo0 deadlineNanoTime(long j) {
        return this.delegate.deadlineNanoTime(j);
    }
}
