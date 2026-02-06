package oOOO0O0O.oOo0000O;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oOo0000O.o0000o0O  reason: case insensitive filesystem */
public final class C9662o0000o0O implements ScheduledExecutorService {
    public final ScheduledExecutorService o0000OO0;

    public C9662o0000o0O(ScheduledExecutorService scheduledExecutorService) {
        C5505OooOOO0.OoooO0O(scheduledExecutorService, "delegate");
        this.o0000OO0 = scheduledExecutorService;
    }

    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        return this.o0000OO0.awaitTermination(j, timeUnit);
    }

    public final void execute(Runnable runnable) {
        this.o0000OO0.execute(runnable);
    }

    public final List invokeAll(Collection collection) {
        return this.o0000OO0.invokeAll(collection);
    }

    public final Object invokeAny(Collection collection) {
        return this.o0000OO0.invokeAny(collection);
    }

    public final boolean isShutdown() {
        return this.o0000OO0.isShutdown();
    }

    public final boolean isTerminated() {
        return this.o0000OO0.isTerminated();
    }

    public final ScheduledFuture schedule(Callable callable, long j, TimeUnit timeUnit) {
        return this.o0000OO0.schedule(callable, j, timeUnit);
    }

    public final ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.o0000OO0.scheduleAtFixedRate(runnable, j, j2, timeUnit);
    }

    public final ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit) {
        return this.o0000OO0.scheduleWithFixedDelay(runnable, j, j2, timeUnit);
    }

    public final void shutdown() {
        throw new UnsupportedOperationException("Restricted: shutdown() is not allowed");
    }

    public final List shutdownNow() {
        throw new UnsupportedOperationException("Restricted: shutdownNow() is not allowed");
    }

    public final Future submit(Callable callable) {
        return this.o0000OO0.submit(callable);
    }

    public final List invokeAll(Collection collection, long j, TimeUnit timeUnit) {
        return this.o0000OO0.invokeAll(collection, j, timeUnit);
    }

    public final Object invokeAny(Collection collection, long j, TimeUnit timeUnit) {
        return this.o0000OO0.invokeAny(collection, j, timeUnit);
    }

    public final ScheduledFuture schedule(Runnable runnable, long j, TimeUnit timeUnit) {
        return this.o0000OO0.schedule(runnable, j, timeUnit);
    }

    public final Future submit(Runnable runnable) {
        return this.o0000OO0.submit(runnable);
    }

    public final Future submit(Runnable runnable, Object obj) {
        return this.o0000OO0.submit(runnable, obj);
    }
}
