package io.reactivex.internal.operators.mixed;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class CompletableAndThenPublisher$AndThenPublisherSubscriber<R> extends AtomicReference<DxDJysLV5r> implements C7800SJowARcXwM, C7801Wja3o2vx62, DxDJysLV5r {
    private static final long serialVersionUID = -8948264376121066672L;
    final eyd3OXAZgV downstream;
    Wja3o2vx62 other;
    final AtomicLong requested = new AtomicLong();
    oOOO0O0O.oO0OOOO0.Wja3o2vx62 upstream;

    public CompletableAndThenPublisher$AndThenPublisherSubscriber(eyd3OXAZgV eyd3oxazgv, Wja3o2vx62 wja3o2vx62) {
        this.downstream = eyd3oxazgv;
        this.other = wja3o2vx62;
    }

    public void cancel() {
        this.upstream.dispose();
        SubscriptionHelper.cancel(this);
    }

    public void onComplete() {
        Wja3o2vx62 wja3o2vx62 = this.other;
        if (wja3o2vx62 == null) {
            this.downstream.onComplete();
            return;
        }
        this.other = null;
        wja3o2vx62.subscribe(this);
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(R r) {
        this.downstream.onNext(r);
    }

    public void onSubscribe(oOOO0O0O.oO0OOOO0.Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j) {
        SubscriptionHelper.deferredRequest(this, this.requested, j);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.deferredSetOnce(this, this.requested, dxDJysLV5r);
    }
}
