package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableDelaySubscriptionOther$MainSubscriber<T> extends AtomicLong implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = 2259811067697317255L;
    final eyd3OXAZgV downstream;
    final Wja3o2vx62 main;
    final FlowableDelaySubscriptionOther$MainSubscriber<T>.OtherSubscriber other = new OtherSubscriber();
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();

    public final class OtherSubscriber extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS {
        private static final long serialVersionUID = -3892798459447644106L;

        public OtherSubscriber() {
        }

        public void onComplete() {
            if (((DxDJysLV5r) get()) != SubscriptionHelper.CANCELLED) {
                FlowableDelaySubscriptionOther$MainSubscriber.this.next();
            }
        }

        public void onError(Throwable th) {
            if (((DxDJysLV5r) get()) != SubscriptionHelper.CANCELLED) {
                FlowableDelaySubscriptionOther$MainSubscriber.this.downstream.onError(th);
            } else {
                C8252OooO0OO.OooOo00(th);
            }
        }

        public void onNext(Object obj) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) get();
            SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
            if (dxDJysLV5r != subscriptionHelper) {
                lazySet(subscriptionHelper);
                dxDJysLV5r.cancel();
                FlowableDelaySubscriptionOther$MainSubscriber.this.next();
            }
        }

        public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
            if (SubscriptionHelper.setOnce(this, dxDJysLV5r)) {
                dxDJysLV5r.request(Long.MAX_VALUE);
            }
        }
    }

    public FlowableDelaySubscriptionOther$MainSubscriber(eyd3OXAZgV eyd3oxazgv, Wja3o2vx62 wja3o2vx62) {
        this.downstream = eyd3oxazgv;
        this.main = wja3o2vx62;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this.other);
        SubscriptionHelper.cancel(this.upstream);
    }

    public void next() {
        this.main.subscribe(this);
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this, dxDJysLV5r);
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            SubscriptionHelper.deferredRequest(this.upstream, this, j);
        }
    }
}
