package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O0.C8089HISPj7KHQ7;
import oOOO0O0O.oO0o0O00.C8091DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableRetryBiPredicate$RetryBiSubscriber<T> extends AtomicInteger implements R7N8DF4OVS {
    private static final long serialVersionUID = -7098360935104053232L;
    final eyd3OXAZgV downstream;
    final C8091DxDJysLV5r predicate;
    long produced;
    int retries;
    final SubscriptionArbiter sa;
    final Wja3o2vx62 source;

    public FlowableRetryBiPredicate$RetryBiSubscriber(eyd3OXAZgV eyd3oxazgv, C8091DxDJysLV5r dxDJysLV5r, SubscriptionArbiter subscriptionArbiter, Wja3o2vx62 wja3o2vx62) {
        this.downstream = eyd3oxazgv;
        this.sa = subscriptionArbiter;
        this.source = wja3o2vx62;
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        try {
            C8091DxDJysLV5r dxDJysLV5r = this.predicate;
            int i = this.retries + 1;
            this.retries = i;
            Integer valueOf = Integer.valueOf(i);
            ((C8089HISPj7KHQ7) dxDJysLV5r).getClass();
            if (!valueOf.equals(th)) {
                this.downstream.onError(th);
            } else {
                subscribeNext();
            }
        } catch (Throwable th2) {
            C3607eyd3OXAZgV.Oooo0OO(th2);
            this.downstream.onError(new CompositeException(th, th2));
        }
    }

    public void onNext(T t) {
        this.produced++;
        this.downstream.onNext(t);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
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
