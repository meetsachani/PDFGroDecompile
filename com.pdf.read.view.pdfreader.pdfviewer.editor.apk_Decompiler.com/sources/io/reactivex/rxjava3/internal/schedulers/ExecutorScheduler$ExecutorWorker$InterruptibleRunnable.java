package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;
import oOOO0O0O.ooOOoOoo.C9998eyd3OXAZgV;

final class ExecutorScheduler$ExecutorWorker$InterruptibleRunnable extends AtomicInteger implements Runnable, C9997Wja3o2vx62 {
    static final int FINISHED = 2;
    static final int INTERRUPTED = 4;
    static final int INTERRUPTING = 3;
    static final int READY = 0;
    static final int RUNNING = 1;
    private static final long serialVersionUID = -3603436687413320876L;
    final Runnable run;
    final C9998eyd3OXAZgV tasks;
    volatile Thread thread;

    public ExecutorScheduler$ExecutorWorker$InterruptibleRunnable(Runnable runnable, C9998eyd3OXAZgV eyd3oxazgv) {
        this.run = runnable;
        this.tasks = eyd3oxazgv;
    }

    public void cleanup() {
        C9998eyd3OXAZgV eyd3oxazgv = this.tasks;
        if (eyd3oxazgv != null) {
            ((C9996HISPj7KHQ7) eyd3oxazgv).Wja3o2vx62(this);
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
