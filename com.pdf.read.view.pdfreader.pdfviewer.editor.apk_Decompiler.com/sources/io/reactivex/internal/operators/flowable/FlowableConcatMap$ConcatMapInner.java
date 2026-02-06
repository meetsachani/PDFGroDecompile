package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0Oo0o0.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class FlowableConcatMap$ConcatMapInner<R> extends SubscriptionArbiter implements C7800SJowARcXwM {
    private static final long serialVersionUID = 897683679971470653L;
    final R7N8DF4OVS parent;
    long produced;

    public FlowableConcatMap$ConcatMapInner(R7N8DF4OVS r7n8df4ovs) {
        super(false);
        this.parent = r7n8df4ovs;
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
