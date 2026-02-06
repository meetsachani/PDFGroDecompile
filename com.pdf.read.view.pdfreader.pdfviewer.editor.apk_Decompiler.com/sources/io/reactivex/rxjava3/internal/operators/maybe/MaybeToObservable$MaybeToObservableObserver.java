package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.observers.DeferredScalarDisposable;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeToObservable$MaybeToObservableObserver<T> extends DeferredScalarDisposable<T> implements cWbN6pumKk {
    private static final long serialVersionUID = 7603343402964826922L;
    C9997Wja3o2vx62 upstream;

    public MaybeToObservable$MaybeToObservableObserver(C8081OooO0Oo oooO0Oo) {
        super(oooO0Oo);
    }

    public void dispose() {
        super.dispose();
        this.upstream.dispose();
    }

    public void onComplete() {
        complete();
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
