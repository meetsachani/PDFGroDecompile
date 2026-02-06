package io.reactivex.rxjava3.internal.subscriptions;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

public final class BooleanSubscription extends AtomicBoolean implements DxDJysLV5r {
    private static final long serialVersionUID = -8127758972444290902L;

    public void cancel() {
        lazySet(true);
    }

    public boolean isCancelled() {
        return get();
    }

    public void request(long j) {
        SubscriptionHelper.validate(j);
    }

    public String toString() {
        return "BooleanSubscription(cancelled=" + get() + ")";
    }
}
