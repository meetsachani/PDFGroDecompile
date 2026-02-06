package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.DeferredScalarDisposable;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;

final class SingleToObservable$SingleToObservableObserver<T> extends DeferredScalarDisposable<T> implements C7796OooOOOo {
    private static final long serialVersionUID = 3786543492451018833L;
    Wja3o2vx62 upstream;

    public SingleToObservable$SingleToObservableObserver(C7781OooO oooO) {
        super(oooO);
    }

    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    public void onError(Throwable th) {
        error(th);
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void onSuccess(T t) {
        complete(t);
    }
}
