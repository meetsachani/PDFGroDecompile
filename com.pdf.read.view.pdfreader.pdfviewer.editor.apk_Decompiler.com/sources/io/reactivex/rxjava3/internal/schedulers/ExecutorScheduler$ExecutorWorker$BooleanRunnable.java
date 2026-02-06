package io.reactivex.rxjava3.internal.schedulers;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ExecutorScheduler$ExecutorWorker$BooleanRunnable extends AtomicBoolean implements Runnable, C9997Wja3o2vx62 {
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
                lazySet(true);
            } catch (Throwable th) {
                lazySet(true);
                throw th;
            }
        }
    }
}
