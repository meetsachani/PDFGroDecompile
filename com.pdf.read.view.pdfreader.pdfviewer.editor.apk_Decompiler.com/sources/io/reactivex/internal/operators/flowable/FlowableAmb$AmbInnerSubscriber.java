package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0Oo0o0.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableAmb$AmbInnerSubscriber<T> extends AtomicReference<DxDJysLV5r> implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = -1185974347409665484L;
    final eyd3OXAZgV downstream;
    final int index;
    final AtomicLong missedRequested = new AtomicLong();
    final Wja3o2vx62 parent;
    boolean won;

    public FlowableAmb$AmbInnerSubscriber(Wja3o2vx62 wja3o2vx62, int i, eyd3OXAZgV eyd3oxazgv) {
        this.index = i;
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public void onComplete() {
        if (this.won) {
            this.downstream.onComplete();
            return;
        }
        throw null;
    }

    public void onError(Throwable th) {
        if (this.won) {
            this.downstream.onError(th);
            return;
        }
        throw null;
    }

    public void onNext(T t) {
        if (this.won) {
            this.downstream.onNext(t);
            return;
        }
        throw null;
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.deferredSetOnce(this, this.missedRequested, dxDJysLV5r);
    }

    public void request(long j) {
        SubscriptionHelper.deferredRequest(this, this.missedRequested, j);
    }
}
