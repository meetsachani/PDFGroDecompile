package oOOO0O0O.oO0oooOO;

import com.ironsource.e4;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public class Oooo0 {
    @NotNull
    public static final C8800Oooo00o Companion = new Object();
    @NotNull
    public static final Oooo0 NONE = new Object();
    private long deadlineNanoTime;
    private boolean hasDeadline;
    private long timeoutNanos;

    public final void awaitSignal(@NotNull Condition condition) throws InterruptedIOException {
        C8255OooO0o0.OooOOO0(condition, "condition");
        try {
            boolean hasDeadline2 = hasDeadline();
            long timeoutNanos2 = timeoutNanos();
            long j = 0;
            if (hasDeadline2 || timeoutNanos2 != 0) {
                long nanoTime = System.nanoTime();
                if (hasDeadline2 && timeoutNanos2 != 0) {
                    timeoutNanos2 = Math.min(timeoutNanos2, deadlineNanoTime() - nanoTime);
                } else if (hasDeadline2) {
                    timeoutNanos2 = deadlineNanoTime() - nanoTime;
                }
                if (timeoutNanos2 > 0) {
                    condition.await(timeoutNanos2, TimeUnit.NANOSECONDS);
                    j = System.nanoTime() - nanoTime;
                }
                if (j >= timeoutNanos2) {
                    throw new InterruptedIOException(e4.f);
                }
                return;
            }
            condition.await();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    @NotNull
    public Oooo0 clearDeadline() {
        this.hasDeadline = false;
        return this;
    }

    @NotNull
    public Oooo0 clearTimeout() {
        this.timeoutNanos = 0;
        return this;
    }

    @NotNull
    public final Oooo0 deadline(long j, @NotNull TimeUnit timeUnit) {
        C8255OooO0o0.OooOOO0(timeUnit, "unit");
        if (j > 0) {
            return deadlineNanoTime(timeUnit.toNanos(j) + System.nanoTime());
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "duration <= 0: ").toString());
    }

    public long deadlineNanoTime() {
        if (this.hasDeadline) {
            return this.deadlineNanoTime;
        }
        throw new IllegalStateException("No deadline".toString());
    }

    public boolean hasDeadline() {
        return this.hasDeadline;
    }

    public final <T> T intersectWith(@NotNull Oooo0 oooo0, @NotNull Function0<? extends T> function0) {
        C8255OooO0o0.OooOOO0(oooo0, "other");
        C8255OooO0o0.OooOOO0(function0, "block");
        long timeoutNanos2 = timeoutNanos();
        C8800Oooo00o oooo00o = Companion;
        long timeoutNanos3 = oooo0.timeoutNanos();
        long timeoutNanos4 = timeoutNanos();
        oooo00o.getClass();
        if (timeoutNanos3 == 0 || (timeoutNanos4 != 0 && timeoutNanos3 >= timeoutNanos4)) {
            timeoutNanos3 = timeoutNanos4;
        }
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        timeout(timeoutNanos3, timeUnit);
        if (hasDeadline()) {
            long deadlineNanoTime2 = deadlineNanoTime();
            if (oooo0.hasDeadline()) {
                deadlineNanoTime(Math.min(deadlineNanoTime(), oooo0.deadlineNanoTime()));
            }
            try {
                T invoke = function0.invoke();
                timeout(timeoutNanos2, timeUnit);
                if (oooo0.hasDeadline()) {
                    deadlineNanoTime(deadlineNanoTime2);
                }
                return invoke;
            } catch (Throwable th) {
                timeout(timeoutNanos2, TimeUnit.NANOSECONDS);
                if (oooo0.hasDeadline()) {
                    deadlineNanoTime(deadlineNanoTime2);
                }
                throw th;
            }
        } else {
            if (oooo0.hasDeadline()) {
                deadlineNanoTime(oooo0.deadlineNanoTime());
            }
            try {
                T invoke2 = function0.invoke();
                timeout(timeoutNanos2, timeUnit);
                if (oooo0.hasDeadline()) {
                    clearDeadline();
                }
                return invoke2;
            } catch (Throwable th2) {
                timeout(timeoutNanos2, TimeUnit.NANOSECONDS);
                if (oooo0.hasDeadline()) {
                    clearDeadline();
                }
                throw th2;
            }
        }
    }

    public void throwIfReached() throws IOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        } else if (this.hasDeadline && this.deadlineNanoTime - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    @NotNull
    public Oooo0 timeout(long j, @NotNull TimeUnit timeUnit) {
        C8255OooO0o0.OooOOO0(timeUnit, "unit");
        if (j >= 0) {
            this.timeoutNanos = timeUnit.toNanos(j);
            return this;
        }
        throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "timeout < 0: ").toString());
    }

    public long timeoutNanos() {
        return this.timeoutNanos;
    }

    public final void waitUntilNotified(@NotNull Object obj) throws InterruptedIOException {
        C8255OooO0o0.OooOOO0(obj, "monitor");
        try {
            boolean hasDeadline2 = hasDeadline();
            long timeoutNanos2 = timeoutNanos();
            long j = 0;
            if (hasDeadline2 || timeoutNanos2 != 0) {
                long nanoTime = System.nanoTime();
                if (hasDeadline2 && timeoutNanos2 != 0) {
                    timeoutNanos2 = Math.min(timeoutNanos2, deadlineNanoTime() - nanoTime);
                } else if (hasDeadline2) {
                    timeoutNanos2 = deadlineNanoTime() - nanoTime;
                }
                if (timeoutNanos2 > 0) {
                    long j2 = timeoutNanos2 / 1000000;
                    obj.wait(j2, (int) (timeoutNanos2 - (1000000 * j2)));
                    j = System.nanoTime() - nanoTime;
                }
                if (j >= timeoutNanos2) {
                    throw new InterruptedIOException(e4.f);
                }
                return;
            }
            obj.wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
    }

    @NotNull
    public Oooo0 deadlineNanoTime(long j) {
        this.hasDeadline = true;
        this.deadlineNanoTime = j;
        return this;
    }
}
