package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class MaybeObserveOn$ObserveOnMaybeObserver<T> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0, Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 8571289934935992137L;
    final C7783OooO0O0 downstream;
    Throwable error;
    final C7793OooOOO scheduler;
    T value;

    public MaybeObserveOn$ObserveOnMaybeObserver(C7783OooO0O0 oooO0O0, C7793OooOOO oooOOO) {
        this.downstream = oooO0O0;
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

    public void onSuccess(T t) {
        this.value = t;
        DisposableHelper.replace(this, this.scheduler.eyd3OXAZgV(this));
    }

    public void run() {
        Throwable th = this.error;
        if (th != null) {
            this.error = null;
            this.downstream.onError(th);
            return;
        }
        T t = this.value;
        if (t != null) {
            this.value = null;
            this.downstream.onSuccess(t);
            return;
        }
        this.downstream.onComplete();
    }
}
