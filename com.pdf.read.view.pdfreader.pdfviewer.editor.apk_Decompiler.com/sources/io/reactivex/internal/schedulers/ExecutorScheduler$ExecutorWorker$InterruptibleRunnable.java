package io.reactivex.internal.schedulers;

import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo.C7861HISPj7KHQ7;

final class ExecutorScheduler$ExecutorWorker$InterruptibleRunnable extends AtomicInteger implements Runnable, Wja3o2vx62 {
    static final int FINISHED = 2;
    static final int INTERRUPTED = 4;
    static final int INTERRUPTING = 3;
    static final int READY = 0;
    static final int RUNNING = 1;
    private static final long serialVersionUID = -3603436687413320876L;
    final Runnable run;
    final C7861HISPj7KHQ7 tasks;
    volatile Thread thread;

    public ExecutorScheduler$ExecutorWorker$InterruptibleRunnable(Runnable runnable, C7861HISPj7KHQ7 hISPj7KHQ7) {
        this.run = runnable;
        this.tasks = hISPj7KHQ7;
    }

    public void cleanup() {
        C7861HISPj7KHQ7 hISPj7KHQ7 = this.tasks;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.eyd3OXAZgV(this);
        }
    }

    public void dispose() {
        while (true) {
            int i = get();
            if (i < 2) {
                if (i == 0) {
                    if (compareAndSet(0, 4)) {
                        cleanup();
                        return;
                    }
                } else if (compareAndSet(1, 3)) {
                    Thread thread2 = this.thread;
                    if (thread2 != null) {
                        thread2.interrupt();
                        this.thread = null;
                    }
                    set(4);
                    cleanup();
                    return;
                }
            } else {
                return;
            }
        }
    }

    public boolean isDisposed() {
        return get() >= 2;
    }

    public void run() {
        if (get() == 0) {
            this.thread = Thread.currentThread();
            if (compareAndSet(0, 1)) {
                try {
                    this.run.run();
                    this.thread = null;
                    if (compareAndSet(1, 2)) {
                        cleanup();
                        return;
                    }
                    while (get() == 3) {
                        Thread.yield();
                    }
                    Thread.interrupted();
                } catch (Throwable th) {
                    this.thread = null;
                    if (!compareAndSet(1, 2)) {
                        while (get() == 3) {
                            Thread.yield();
                        }
                        Thread.interrupted();
                    } else {
                        cleanup();
                    }
                    throw th;
                }
            } else {
                this.thread = null;
            }
        }
    }
}
