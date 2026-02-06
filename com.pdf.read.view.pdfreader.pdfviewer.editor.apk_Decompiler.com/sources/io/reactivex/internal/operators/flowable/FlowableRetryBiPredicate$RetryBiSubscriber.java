package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7863DxDJysLV5r;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableRetryBiPredicate$RetryBiSubscriber<T> extends AtomicInteger implements C7800SJowARcXwM {
    private static final long serialVersionUID = -7098360935104053232L;
    final eyd3OXAZgV downstream;
    final C7863DxDJysLV5r predicate;
    long produced;
    int retries;
    final SubscriptionArbiter sa;
    final Wja3o2vx62 source;

    public FlowableRetryBiPredicate$RetryBiSubscriber(eyd3OXAZgV eyd3oxazgv, C7863DxDJysLV5r dxDJysLV5r, SubscriptionArbiter subscriptionArbiter, Wja3o2vx62 wja3o2vx62) {
        this.downstream = eyd3oxazgv;
        this.sa = subscriptionArbiter;
        this.source = wja3o2vx62;
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        try {
            C7863DxDJysLV5r dxDJysLV5r = this.predicate;
            int i = this.retries + 1;
            this.retries = i;
            Integer valueOf = Integer.valueOf(i);
            ((C7880Wja3o2vx62) dxDJysLV5r).getClass();
            if (!C7880Wja3o2vx62.HISPj7KHQ7(valueOf, th)) {
                this.downstream.onError(th);
            } else {
                subscribeNext();
            }
        } catch (Throwable th2) {
            DxDJysLV5r.OooOoo0(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    public void onNext(T t) {
        this.produced++;
        this.downstream.onNext(t);
    }

    public void onSubscribe(oOOO0O0O.oOOOOOoo.DxDJysLV5r dxDJysLV5r) {
        this.sa.setSubscription(dxDJysLV5r);
    }

    public void subscribeNext() {
        if (getAndIncrement() == 0) {
            int i = 1;
            while (!this.sa.isCancelled()) {
                long j = this.produced;
                if (j != 0) {
                    this.produced = 0;
                    this.sa.produced(j);
                }
                this.source.subscribe(this);
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
        }
    }
}
