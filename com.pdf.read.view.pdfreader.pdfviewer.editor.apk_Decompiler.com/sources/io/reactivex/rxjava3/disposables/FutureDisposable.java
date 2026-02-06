package io.reactivex.rxjava3.disposables;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FutureDisposable extends AtomicReference<Future<?>> implements C9997Wja3o2vx62 {
    private static final long serialVersionUID = 6545242830671168775L;
    private final boolean allowInterrupt;

    public FutureDisposable(Future<?> future, boolean z) {
        super(future);
        this.allowInterrupt = z;
    }

    public void dispose() {
        Future future = (Future) getAndSet((Object) null);
        if (future != null) {
            future.cancel(this.allowInterrupt);
        }
    }

    public boolean isDisposed() {
        Future future = (Future) get();
        return future == null || future.isDone();
    }
}
