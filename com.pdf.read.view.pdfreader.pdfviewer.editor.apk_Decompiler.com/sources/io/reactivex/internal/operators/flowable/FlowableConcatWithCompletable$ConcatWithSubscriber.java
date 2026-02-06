package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableConcatWithCompletable$ConcatWithSubscriber<T> extends AtomicReference<Wja3o2vx62> implements C7800SJowARcXwM, C7801Wja3o2vx62, DxDJysLV5r {
    private static final long serialVersionUID = -7346385463600070225L;
    final eyd3OXAZgV downstream;
    boolean inCompletable;
    C7803eyd3OXAZgV other;
    DxDJysLV5r upstream;

    public FlowableConcatWithCompletable$ConcatWithSubscriber(eyd3OXAZgV eyd3oxazgv, C7803eyd3OXAZgV eyd3oxazgv2) {
        this.downstream = eyd3oxazgv;
        this.other = eyd3oxazgv2;
    }

    public void cancel() {
        this.upstream.cancel();
        DisposableHelper.dispose(this);
    }

    public void onComplete() {
        if (this.inCompletable) {
            this.downstream.onComplete();
            return;
        }
        this.inCompletable = true;
        this.upstream = SubscriptionHelper.CANCELLED;
        C7803eyd3OXAZgV eyd3oxazgv = this.other;
        this.other = null;
        ((C7780HISPj7KHQ7) eyd3oxazgv).eyd3OXAZgV(this);
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        this.downstream.onNext(t);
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

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.setOnce(this, wja3o2vx62);
    }
}
