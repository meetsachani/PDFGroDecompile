package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0OO0.C8102DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class FlowableConcatMap$ConcatMapInner<R> extends SubscriptionArbiter implements R7N8DF4OVS {
    private static final long serialVersionUID = 897683679971470653L;
    final C8102DxDJysLV5r parent;
    long produced;

    public FlowableConcatMap$ConcatMapInner(C8102DxDJysLV5r dxDJysLV5r) {
        super(false);
        this.parent = dxDJysLV5r;
    }

    public void onComplete() {
        long j = this.produced;
        if (j != 0) {
            this.produced = 0;
            produced(j);
        }
        this.parent.innerComplete();
    }

    public void onError(Throwable th) {
        long j = this.produced;
        if (j != 0) {
            this.produced = 0;
            produced(j);
        }
        this.parent.innerError(th);
    }

    public void onNext(R r) {
        this.produced++;
        this.parent.innerNext(r);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        setSubscription(dxDJysLV5r);
    }
}
