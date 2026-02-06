package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableUnsubscribeOn$UnsubscribeSubscriber<T> extends AtomicBoolean implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = 1015244841293359600L;
    final eyd3OXAZgV downstream;
    final C7793OooOOO scheduler;
    DxDJysLV5r upstream;

    public FlowableUnsubscribeOn$UnsubscribeSubscriber(eyd3OXAZgV eyd3oxazgv, C7793OooOOO oooOOO) {
        this.downstream = eyd3oxazgv;
        this.scheduler = oooOOO;
    }

    public void cancel() {
        if (compareAndSet(false, true)) {
            this.scheduler.eyd3OXAZgV(new OooO(this));
        }
    }

    public void onComplete() {
        if (!get()) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        if (get()) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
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
