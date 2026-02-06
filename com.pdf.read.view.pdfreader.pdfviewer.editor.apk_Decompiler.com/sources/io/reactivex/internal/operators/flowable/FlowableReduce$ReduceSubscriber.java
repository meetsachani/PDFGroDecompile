package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7870eyd3OXAZgV;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableReduce$ReduceSubscriber<T> extends DeferredScalarSubscription<T> implements C7800SJowARcXwM {
    private static final long serialVersionUID = -4663883003264602070L;
    final C7870eyd3OXAZgV reducer;
    DxDJysLV5r upstream;

    public FlowableReduce$ReduceSubscriber(eyd3OXAZgV eyd3oxazgv, C7870eyd3OXAZgV eyd3oxazgv2) {
        super(eyd3oxazgv);
        this.reducer = eyd3oxazgv2;
    }

    public void cancel() {
        super.cancel();
        this.upstream.cancel();
        this.upstream = SubscriptionHelper.CANCELLED;
    }

    public void onComplete() {
        DxDJysLV5r dxDJysLV5r = this.upstream;
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (dxDJysLV5r != subscriptionHelper) {
            this.upstream = subscriptionHelper;
            T t = this.value;
            if (t != null) {
                complete(t);
            } else {
                this.downstream.onComplete();
            }
        }
    }

    public void onError(Throwable th) {
        DxDJysLV5r dxDJysLV5r = this.upstream;
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (dxDJysLV5r == subscriptionHelper) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            return;
        }
        this.upstream = subscriptionHelper;
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (this.upstream != SubscriptionHelper.CANCELLED) {
            T t2 = this.value;
            if (t2 == null) {
                this.value = t;
                return;
            }
            try {
                T apply = this.reducer.apply(t2, t);
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The reducer returned a null value");
                this.value = apply;
            } catch (Throwable th) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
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
