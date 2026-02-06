package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOo0.C7868Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class ParallelCollect$ParallelCollectSubscriber<T, C> extends DeferredScalarSubscriber<T, C> {
    private static final long serialVersionUID = -4767392946044436228L;
    C collection;
    final C7868Wja3o2vx62 collector;
    boolean done;

    public ParallelCollect$ParallelCollectSubscriber(eyd3OXAZgV eyd3oxazgv, C c, C7868Wja3o2vx62 wja3o2vx62) {
        super(eyd3oxazgv);
        this.collection = c;
    }

    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            C c = this.collection;
            this.collection = null;
            complete(c);
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            DxDJysLV5r.OooOOo(th);
            return;
        }
        this.done = true;
        this.collection = null;
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (!this.done) {
            try {
                throw null;
            } catch (Throwable th) {
                DxDJysLV5r.OooOoo0(th);
                cancel();
                onError(th);
            }
        }
    }

    public void onSubscribe(oOOO0O0O.oOOOOOoo.DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }
}
