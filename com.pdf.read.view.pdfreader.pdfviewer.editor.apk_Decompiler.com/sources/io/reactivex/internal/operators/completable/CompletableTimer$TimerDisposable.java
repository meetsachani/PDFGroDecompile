package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class CompletableTimer$TimerDisposable extends AtomicReference<Wja3o2vx62> implements Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 3167244060586201109L;
    final C7801Wja3o2vx62 downstream;

    public CompletableTimer$TimerDisposable(C7801Wja3o2vx62 wja3o2vx62) {
        this.downstream = wja3o2vx62;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void run() {
        this.downstream.onComplete();
    }

    public void setFuture(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.replace(this, wja3o2vx62);
    }
}
