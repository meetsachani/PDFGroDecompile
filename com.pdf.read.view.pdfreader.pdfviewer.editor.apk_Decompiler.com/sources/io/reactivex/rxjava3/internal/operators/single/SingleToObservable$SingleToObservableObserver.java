package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleToObservable$SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements C8083OooO0oO {
    private static final long serialVersionUID = 3786543492451018833L;
    C9997Wja3o2vx62 upstream;

    public SingleToObservable$SingleToObservableObserver(C8081OooO0Oo oooO0Oo) {
        super(oooO0Oo);
    }

    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    public void onError(Throwable th) {
        error(th);
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        complete(t);
    }
}
