package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.Collection;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class FlowableToList$ToListSubscriber<T, U extends Collection<? super T>> extends DeferredScalarSubscription<U> implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -8134157938864266736L;
    DxDJysLV5r upstream;

    /* JADX WARNING: type inference failed for: r2v0, types: [T, U] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public FlowableToList$ToListSubscriber(oOOO0O0O.oOOOOOoo.eyd3OXAZgV r1, U r2) {
        /*
            r0 = this;
            r0.<init>(r1)
            r0.value = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.FlowableToList$ToListSubscriber.<init>(oOOO0O0O.oOOOOOoo.eyd3OXAZgV, java.util.Collection):void");
    }

    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    public void onComplete() {
        complete(this.value);
    }

    public void onError(Throwable th) {
        this.value = null;
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        Collection collection = (Collection) this.value;
        if (collection != null) {
            collection.add(t);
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
