package com.ping.comed.util.concurrent;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.AbstractQueuedSynchronizer;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

final class AbstractFuture$Sync<V> extends AbstractQueuedSynchronizer {
    static final int CANCELLED = 4;
    static final int COMPLETED = 2;
    static final int COMPLETING = 1;
    static final int INTERRUPTED = 8;
    static final int RUNNING = 0;
    private static final long serialVersionUID = 0;
    private Throwable exception;
    private V value;

    private boolean complete(V v, Throwable th, int i) {
        boolean compareAndSetState = compareAndSetState(0, 1);
        if (compareAndSetState) {
            this.value = v;
            if ((i & 12) != 0) {
                th = new CancellationException("Future.cancel() was called.");
            }
            this.exception = th;
            releaseShared(i);
        } else if (getState() == 1) {
            acquireShared(-1);
        }
        return compareAndSetState;
    }

    private V getValue() throws CancellationException, ExecutionException {
        int state = getState();
        if (state == 2) {
            Throwable th = this.exception;
            if (th == null) {
                return this.value;
            }
            throw new ExecutionException(th);
        } else if (state == 4 || state == 8) {
            Throwable th2 = this.exception;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th2);
            throw cancellationException;
        } else {
            throw new IllegalStateException(C2371HISPj7KHQ7.OooO(state, "Error, synchronizer in invalid state: ").toString());
        }
    }

    public boolean cancel(boolean z) {
        return complete((Object) null, (Throwable) null, z ? 8 : 4);
    }

    public V get() throws CancellationException, ExecutionException, InterruptedException {
        acquireSharedInterruptibly(-1);
        return getValue();
    }

    public boolean isCancelled() {
        return (getState() & 12) != 0;
    }

    public boolean isDone() {
        return (getState() & 14) != 0;
    }

    public boolean set(V v) {
        return complete(v, (Throwable) null, 2);
    }

    public boolean setException(Throwable th) {
        return complete((Object) null, th, 2);
    }

    public int tryAcquireShared(int i) {
        return isDone() ? 1 : -1;
    }

    public boolean tryReleaseShared(int i) {
        setState(i);
        return true;
    }

    public boolean wasInterrupted() {
        return getState() == 8;
    }

    public V get(long j) throws TimeoutException, CancellationException, ExecutionException, InterruptedException {
        if (tryAcquireSharedNanos(-1, j)) {
            return getValue();
        }
        throw new TimeoutException("Timeout waiting for task.");
    }
}
