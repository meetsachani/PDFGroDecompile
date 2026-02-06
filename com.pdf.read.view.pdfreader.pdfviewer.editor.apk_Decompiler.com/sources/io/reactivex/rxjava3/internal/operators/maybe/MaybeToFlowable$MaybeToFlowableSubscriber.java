package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class MaybeToFlowable$MaybeToFlowableSubscriber<T> extends DeferredScalarSubscription<T> implements cWbN6pumKk {
    private static final long serialVersionUID = 7603343402964826922L;
    C9997Wja3o2vx62 upstream;

    public MaybeToFlowable$MaybeToFlowableSubscriber(eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public void cancel() {
        super.cancel();
        this.upstream.dispose();
    }

    public void onComplete() {
        this.downstream.onComplete();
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
