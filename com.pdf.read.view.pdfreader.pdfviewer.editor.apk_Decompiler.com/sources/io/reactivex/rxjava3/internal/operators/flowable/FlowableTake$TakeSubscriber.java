package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableTake$TakeSubscriber<T> extends AtomicLong implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = 2288246011222124525L;
    final eyd3OXAZgV downstream;
    long remaining;
    DxDJysLV5r upstream;

    public FlowableTake$TakeSubscriber(eyd3OXAZgV eyd3oxazgv, long j) {
        this.downstream = eyd3oxazgv;
        this.remaining = j;
        lazySet(j);
    }

    public void cancel() {
        this.upstream.cancel();
    }

    public void onComplete() {
        if (this.remaining > 0) {
            this.remaining = 0;
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (this.remaining > 0) {
            this.remaining = 0;
            this.downstream.onError(th);
            return;
        }
        C8252OooO0OO.OooOo00(th);
    }

    public void onNext(T t) {
        long j = this.remaining;
        if (j > 0) {
            long j2 = j - 1;
            this.remaining = j2;
            this.downstream.onNext(t);
            if (j2 == 0) {
                this.upstream.cancel();
                this.downstream.onComplete();
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (!SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            return;
        }
        if (this.remaining == 0) {
            dxDJysLV5r.cancel();
            EmptySubscription.complete(this.downstream);
            return;
        }
        this.upstream = dxDJysLV5r;
        this.downstream.onSubscribe(this);
    }

    public void request(long j) {
        long j2;
        long min;
        if (SubscriptionHelper.validate(j)) {
            do {
                j2 = get();
                if (j2 != 0) {
                    min = Math.min(j2, j);
                } else {
                    return;
                }
            } while (!compareAndSet(j2, j2 - min));
            this.upstream.request(min);
        }
    }
}
