package io.reactivex.rxjava3.internal.operators.maybe;

import io.reactivex.rxjava3.exceptions.CompositeException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class MaybeDelayOtherPublisher$OtherSubscriber<T> extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS {
    private static final long serialVersionUID = -1215060610805418006L;
    final cWbN6pumKk downstream;
    Throwable error;
    T value;

    public MaybeDelayOtherPublisher$OtherSubscriber(cWbN6pumKk cwbn6pumkk) {
        this.downstream = cwbn6pumkk;
    }

    public void onComplete() {
        Throwable th = this.error;
        if (th != null) {
            this.downstream.onError(th);
            return;
        }
        T t = this.value;
        if (t != null) {
            this.downstream.onSuccess(t);
        } else {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable th) {
        Throwable th2 = this.error;
        if (th2 == null) {
            this.downstream.onError(th);
        } else {
            this.downstream.onError(new CompositeException(th2, th));
        }
    }

    public void onNext(Object obj) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) get();
        SubscriptionHelper subscriptionHelper = SubscriptionHelper.CANCELLED;
        if (dxDJysLV5r != subscriptionHelper) {
            lazySet(subscriptionHelper);
            dxDJysLV5r.cancel();
            onComplete();
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.setOnce(this, dxDJysLV5r, Long.MAX_VALUE);
    }
}
