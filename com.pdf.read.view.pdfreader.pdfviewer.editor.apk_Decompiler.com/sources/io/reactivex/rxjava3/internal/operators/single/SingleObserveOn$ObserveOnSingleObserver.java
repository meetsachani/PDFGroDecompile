package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleObserveOn$ObserveOnSingleObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements C8083OooO0oO, C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = 3528003840217436037L;
    final C8083OooO0oO downstream;
    Throwable error;
    final OooO0o scheduler;
    T value;

    public SingleObserveOn$ObserveOnSingleObserver(C8083OooO0oO oooO0oO, OooO0o oooO0o) {
        this.downstream = oooO0oO;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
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
            this.downstream.onError(th);
        } else {
            this.downstream.onSuccess(this.value);
        }
    }
}
