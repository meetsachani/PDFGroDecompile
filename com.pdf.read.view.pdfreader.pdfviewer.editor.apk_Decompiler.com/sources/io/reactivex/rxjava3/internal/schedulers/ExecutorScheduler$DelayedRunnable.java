package io.reactivex.rxjava3.internal.schedulers;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o0O0.C8089HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ExecutorScheduler$DelayedRunnable extends AtomicReference<Runnable> implements Runnable, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -4101336210206799084L;
    final SequentialDisposable direct = new SequentialDisposable();
    final SequentialDisposable timed = new SequentialDisposable();

    public ExecutorScheduler$DelayedRunnable(Runnable runnable) {
        super(runnable);
    }

    public void dispose() {
        if (getAndSet((Object) null) != null) {
            this.timed.dispose();
            this.direct.dispose();
        }
    }

    public Runnable getWrappedRunnable() {
        Runnable runnable = (Runnable) get();
        return runnable != null ? runnable : C8089HISPj7KHQ7.HISPj7KHQ7;
    }

    public boolean isDisposed() {
        return get() == null;
    }

    public void run() {
        Runnable runnable = (Runnable) get();
        if (runnable != null) {
            try {
                runnable.run();
                lazySet((Object) null);
                SequentialDisposable sequentialDisposable = this.timed;
                DisposableHelper disposableHelper = DisposableHelper.DISPOSED;
                sequentialDisposable.lazySet(disposableHelper);
                this.direct.lazySet(disposableHelper);
            } catch (Throwable th) {
                C8252OooO0OO.OooOo00(th);
                throw th;
            }
        }
    }
}
