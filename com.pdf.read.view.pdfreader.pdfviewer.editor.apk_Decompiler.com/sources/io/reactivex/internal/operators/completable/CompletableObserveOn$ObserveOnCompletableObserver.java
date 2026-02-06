package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class CompletableObserveOn$ObserveOnCompletableObserver extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62, Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 8571289934935992137L;
    final C7801Wja3o2vx62 downstream;
    Throwable error;
    final C7793OooOOO scheduler;

    public CompletableObserveOn$ObserveOnCompletableObserver(C7801Wja3o2vx62 wja3o2vx62, C7793OooOOO oooOOO) {
        this.downstream = wja3o2vx62;
        this.scheduler = oooOOO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((Wja3o2vx62) get());
    }

    public void onComplete() {
        DisposableHelper.replace(this, this.scheduler.eyd3OXAZgV(this));
    }

    public void onError(Throwable th) {
        this.error = th;
        DisposableHelper.replace(this, this.scheduler.eyd3OXAZgV(this));
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void run() {
        Throwable th = this.error;
        if (th != null) {
            this.error = null;
            this.downstream.onError(th);
            return;
        }
        this.downstream.onComplete();
    }
}
