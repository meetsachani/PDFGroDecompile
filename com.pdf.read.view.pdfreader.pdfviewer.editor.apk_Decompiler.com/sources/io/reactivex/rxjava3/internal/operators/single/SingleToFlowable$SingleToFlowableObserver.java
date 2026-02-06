package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class SingleToFlowable$SingleToFlowableObserver<T> extends DeferredScalarSubscription<T> implements C8083OooO0oO {
    private static final long serialVersionUID = 187782011903685568L;
    C9997Wja3o2vx62 upstream;

    public SingleToFlowable$SingleToFlowableObserver(eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public void cancel() {
        super.cancel();
        this.upstream.dispose();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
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
