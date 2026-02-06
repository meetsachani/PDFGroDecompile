package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeTimeoutPublisher$TimeoutFallbackMaybeObserver<T> extends AtomicReference<C9997Wja3o2vx62> implements cWbN6pumKk {
    private static final long serialVersionUID = 8663801314800248617L;
    final cWbN6pumKk downstream;

    public MaybeTimeoutPublisher$TimeoutFallbackMaybeObserver(cWbN6pumKk cwbn6pumkk) {
        this.downstream = cwbn6pumkk;
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }

    public void onSuccess(T t) {
        this.downstream.onSuccess(t);
    }
}
