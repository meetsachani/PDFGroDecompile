package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableCount$CountSubscriber extends DeferredScalarSubscription<Long> implements R7N8DF4OVS {
    private static final long serialVersionUID = 4973004223787171406L;
    long count;
    DxDJysLV5r upstream;

    public FlowableCount$CountSubscriber(eyd3OXAZgV eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    public void onComplete() {
        complete(Long.valueOf(this.count));
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(Object obj) {
        this.count++;
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }
}
