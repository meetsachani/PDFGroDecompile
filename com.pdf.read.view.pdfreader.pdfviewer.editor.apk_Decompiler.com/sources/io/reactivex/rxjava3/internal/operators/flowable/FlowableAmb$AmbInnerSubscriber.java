package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0OO0.C8103HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableAmb$AmbInnerSubscriber<T> extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -1185974347409665484L;
    final eyd3OXAZgV downstream;
    final int index;
    final AtomicLong missedRequested = new AtomicLong();
    final C8103HISPj7KHQ7 parent;
    boolean won;

    public FlowableAmb$AmbInnerSubscriber(C8103HISPj7KHQ7 hISPj7KHQ7, int i, eyd3OXAZgV eyd3oxazgv) {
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
