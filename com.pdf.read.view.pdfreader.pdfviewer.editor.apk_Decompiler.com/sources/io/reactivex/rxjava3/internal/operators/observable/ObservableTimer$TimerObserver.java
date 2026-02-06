package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableTimer$TimerObserver extends AtomicReference<C9997Wja3o2vx62> implements C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;
    final C8081OooO0Oo downstream;

    public ObservableTimer$TimerObserver(C8081OooO0Oo oooO0Oo) {
        this.downstream = oooO0Oo;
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

    public void setResource(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.trySet(this, wja3o2vx62);
    }
}
