package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableUnsubscribeOn$UnsubscribeSubscriber<T> extends AtomicBoolean implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = 1015244841293359600L;
    final eyd3OXAZgV downstream;
    final OooO0o scheduler;
    DxDJysLV5r upstream;

    public FlowableUnsubscribeOn$UnsubscribeSubscriber(eyd3OXAZgV eyd3oxazgv, OooO0o oooO0o) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        if (compareAndSet(false, true)) {
            throw null;
        }
    }

    public void onComplete() {
        if (!get()) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (get()) {
            C8252OooO0OO.OooOo00(th);
        } else {
            this.downstream.onError(th);
        }
    }

    public void onNext(T t) {
        if (!get()) {
            this.downstream.onNext(t);
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j) {
        this.upstream.request(j);
    }
}
