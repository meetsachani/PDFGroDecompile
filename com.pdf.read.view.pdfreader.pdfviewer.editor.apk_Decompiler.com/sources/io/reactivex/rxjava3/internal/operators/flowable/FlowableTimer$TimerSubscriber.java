package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.disposables.EmptyDisposable;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableTimer$TimerSubscriber extends AtomicReference<C9997Wja3o2vx62> implements DxDJysLV5r, Runnable {
    private static final long serialVersionUID = -2809475196591179431L;
    final eyd3OXAZgV downstream;
    volatile boolean requested;

    public FlowableTimer$TimerSubscriber(eyd3OXAZgV eyd3oxazgv) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        DisposableHelper.dispose(this);
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            this.requested = true;
        }
    }

    public void run() {
        if (get() == DisposableHelper.DISPOSED) {
            return;
        }
        if (this.requested) {
            this.downstream.onNext(0L);
            lazySet(EmptyDisposable.INSTANCE);
            this.downstream.onComplete();
            return;
        }
        lazySet(EmptyDisposable.INSTANCE);
        this.downstream.onError(new MissingBackpressureException("Can't deliver value due to lack of requests"));
    }

    public void setResource(C9997Wja3o2vx62 wja3o2vx62) {
        DisposableHelper.trySet(this, wja3o2vx62);
    }
}
