package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7865OyIbF7L6XB;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableRetryPredicate$RetrySubscriber<T> extends AtomicInteger implements C7800SJowARcXwM {
    private static final long serialVersionUID = -7098360935104053232L;
    final eyd3OXAZgV downstream;
    final C7865OyIbF7L6XB predicate;
    long produced;
    long remaining;
    final SubscriptionArbiter sa;
    final Wja3o2vx62 source;

    public FlowableRetryPredicate$RetrySubscriber(eyd3OXAZgV eyd3oxazgv, long j, C7865OyIbF7L6XB oyIbF7L6XB, SubscriptionArbiter subscriptionArbiter, Wja3o2vx62 wja3o2vx62) {
        this.downstream = eyd3oxazgv;
        this.sa = subscriptionArbiter;
        this.source = wja3o2vx62;
        this.predicate = oyIbF7L6XB;
        this.remaining = j;
    }

    public void onComplete() {
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        long j = this.remaining;
        if (j != Long.MAX_VALUE) {
            this.remaining = j - 1;
        }
        if (j == 0) {
            this.downstream.onError(th);
            return;
        }
        try {
            if (!this.predicate.test(th)) {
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
