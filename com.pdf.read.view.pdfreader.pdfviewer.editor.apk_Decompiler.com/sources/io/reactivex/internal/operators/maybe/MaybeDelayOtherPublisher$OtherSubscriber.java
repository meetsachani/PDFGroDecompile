package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class MaybeDelayOtherPublisher$OtherSubscriber<T> extends AtomicReference<DxDJysLV5r> implements C7800SJowARcXwM {
    private static final long serialVersionUID = -1215060610805418006L;
    final C7783OooO0O0 downstream;
    Throwable error;
    T value;

    public MaybeDelayOtherPublisher$OtherSubscriber(C7783OooO0O0 oooO0O0) {
        this.downstream = oooO0O0;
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
