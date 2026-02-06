package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7862BsUTWEAMAI;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableRepeatUntil$RepeatSubscriber<T> extends AtomicInteger implements C7800SJowARcXwM {
    private static final long serialVersionUID = -7098360935104053232L;
    final eyd3OXAZgV downstream;
    long produced;
    final SubscriptionArbiter sa;
    final Wja3o2vx62 source;
    final C7862BsUTWEAMAI stop;

    public FlowableRepeatUntil$RepeatSubscriber(eyd3OXAZgV eyd3oxazgv, C7862BsUTWEAMAI bsUTWEAMAI, SubscriptionArbiter subscriptionArbiter, Wja3o2vx62 wja3o2vx62) {
        this.downstream = eyd3oxazgv;
        this.sa = subscriptionArbiter;
        this.source = wja3o2vx62;
        this.stop = bsUTWEAMAI;
    }

    public void onComplete() {
        try {
            if (this.stop.getAsBoolean()) {
                this.downstream.onComplete();
            } else {
                subscribeNext();
            }
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            this.downstream.onError(th);
        }
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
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
