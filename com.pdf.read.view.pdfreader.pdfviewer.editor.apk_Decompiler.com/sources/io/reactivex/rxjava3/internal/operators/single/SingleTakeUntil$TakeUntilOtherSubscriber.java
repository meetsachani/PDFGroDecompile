package io.reactivex.rxjava3.internal.operators.single;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class SingleTakeUntil$TakeUntilOtherSubscriber extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS {
    private static final long serialVersionUID = 5170026210238877381L;
    final SingleTakeUntil$TakeUntilMainObserver<?> parent;

    public SingleTakeUntil$TakeUntilOtherSubscriber(SingleTakeUntil$TakeUntilMainObserver<?> singleTakeUntil$TakeUntilMainObserver) {
        this.parent = singleTakeUntil$TakeUntilMainObserver;
    }

    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    public void onComplete() {
        Object obj = get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (obj != subscriptionHelper) {
            lazySet(subscriptionHelper);
            this.parent.otherError(new CancellationException());
        }
    }

    public void onError(Throwable th) {
        this.parent.otherError(th);
    }

    public void onNext(Object obj) {
        if (SubscriptionHelper.cancel(this)) {
            this.parent.otherError(new CancellationException());
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.setOnce(this, dxDJysLV5r, Long.MAX_VALUE);
    }
}
