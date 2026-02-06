package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableSkipLast$SkipLastSubscriber<T> extends ArrayDeque<T> implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -3807491841935125653L;
    final eyd3OXAZgV downstream;
    final int skip;
    DxDJysLV5r upstream;

    public FlowableSkipLast$SkipLastSubscriber(eyd3OXAZgV eyd3oxazgv, int i) {
        super(i);
        this.downstream = eyd3oxazgv;
        this.skip = i;
    }

    public void cancel() {
        this.upstream.cancel();
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (this.skip == size()) {
            this.downstream.onNext(poll());
        } else {
            this.upstream.request(1);
        }
        offer(t);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j) {
        this.upstream.request(j);
    }
}
