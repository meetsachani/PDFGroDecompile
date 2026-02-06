package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class ObservableTimer$TimerObserver extends AtomicReference<Wja3o2vx62> implements Wja3o2vx62, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;
    final C7781OooO downstream;

    public ObservableTimer$TimerObserver(C7781OooO oooO) {
        this.downstream = oooO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return get() == DisposableHelper.DISPOSED;
    }

    public void run() {
        if (!isDisposed()) {
            this.downstream.onNext(0L);
            lazySet(EmptyDisposable.INSTANCE);
            this.downstream.onComplete();
        }
    }

    public void setResource(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.trySet(this, wja3o2vx62);
    }
}
