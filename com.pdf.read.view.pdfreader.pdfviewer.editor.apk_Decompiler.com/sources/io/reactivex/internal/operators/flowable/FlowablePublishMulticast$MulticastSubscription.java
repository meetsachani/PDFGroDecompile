package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0Oo0o0.C7929OooOO0o;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowablePublishMulticast$MulticastSubscription<T> extends AtomicLong implements DxDJysLV5r {
    private static final long serialVersionUID = 8664815189257569791L;
    final eyd3OXAZgV downstream;
    long emitted;
    final C7929OooOO0o parent;

    public FlowablePublishMulticast$MulticastSubscription(eyd3OXAZgV eyd3oxazgv, C7929OooOO0o oooOO0o) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            throw null;
        }
    }

    public boolean isCancelled() {
        return get() == Long.MIN_VALUE;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.OyIbF7L6XB(this, j);
            throw null;
        }
    }
}
