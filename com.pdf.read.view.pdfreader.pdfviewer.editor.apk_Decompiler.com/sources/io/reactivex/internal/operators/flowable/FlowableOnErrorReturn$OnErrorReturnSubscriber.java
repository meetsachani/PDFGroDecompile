package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableOnErrorReturn$OnErrorReturnSubscriber<T> extends SinglePostCompleteSubscriber<T, T> {
    private static final long serialVersionUID = -3740826063558713822L;
    final C7867SJowARcXwM valueSupplier;

    public FlowableOnErrorReturn$OnErrorReturnSubscriber(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM) {
        super(eyd3oxazgv);
        this.valueSupplier = sJowARcXwM;
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        try {
            Object apply = this.valueSupplier.apply(th);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The valueSupplier returned a null value");
            complete(apply);
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    public void onNext(T t) {
        this.produced++;
        this.downstream.onNext(t);
    }
}
