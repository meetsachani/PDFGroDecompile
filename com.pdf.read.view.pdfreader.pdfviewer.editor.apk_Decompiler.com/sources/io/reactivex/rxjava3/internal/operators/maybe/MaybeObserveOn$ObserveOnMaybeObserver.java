package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeObserveOn$ObserveOnMaybeObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements cWbN6pumKk, C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 8571289934935992137L;
    final cWbN6pumKk downstream;
    Throwable error;
    final OooO0o scheduler;
    T value;

    public MaybeObserveOn$ObserveOnMaybeObserver(cWbN6pumKk cwbn6pumkk, OooO0o oooO0o) {
        this.downstream = cwbn6pumkk;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
    }

    public void onComplete() {
        throw null;
    }

    public void onError(Throwable th) {
        this.error = th;
        throw null;
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this, wja3o2vx62)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        this.value = t;
        throw null;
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
