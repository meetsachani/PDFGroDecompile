package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O00.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableAll$AllSubscriber<T> extends DeferredScalarSubscription<Boolean> implements R7N8DF4OVS {
    private static final long serialVersionUID = -3521127104134758517L;
    boolean done;
    final OyIbF7L6XB predicate;
    DxDJysLV5r upstream;

    public FlowableAll$AllSubscriber(eyd3OXAZgV eyd3oxazgv, OyIbF7L6XB oyIbF7L6XB) {
        super(eyd3oxazgv);
        this.predicate = oyIbF7L6XB;
    }

    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            complete(Boolean.TRUE);
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        this.done = true;
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (!this.done) {
            try {
                if (!this.predicate.test(t)) {
                    this.done = true;
                    this.upstream.cancel();
                    complete(Boolean.FALSE);
                }
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                this.upstream.cancel();
                onError(th);
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }
}
