package io.reactivex.internal.schedulers;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ExecutorScheduler$ExecutorWorker$BooleanRunnable extends AtomicBoolean implements Runnable, Wja3o2vx62 {
    private static final long serialVersionUID = -2421395018820541164L;
    final Runnable actual;

    public ExecutorScheduler$ExecutorWorker$BooleanRunnable(Runnable runnable) {
        this.actual = runnable;
    }

    public void dispose() {
        lazySet(true);
    }

    public boolean isDisposed() {
        return get();
    }

    public void run() {
        if (!get()) {
            try {
                this.actual.run();
            } finally {
                lazySet(true);
            }
        }
    }
}
