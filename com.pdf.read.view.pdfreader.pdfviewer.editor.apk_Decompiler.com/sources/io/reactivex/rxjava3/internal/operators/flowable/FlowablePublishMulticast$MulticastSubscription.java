package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o0OO0.C8111R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowablePublishMulticast$MulticastSubscription<T> extends AtomicLong implements DxDJysLV5r {
    private static final long serialVersionUID = 8664815189257569791L;
    final eyd3OXAZgV downstream;
    long emitted;
    final C8111R7N8DF4OVS parent;

    public FlowablePublishMulticast$MulticastSubscription(eyd3OXAZgV eyd3oxazgv, C8111R7N8DF4OVS r7n8df4ovs) {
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
            C3595DxDJysLV5r.OooO0Oo(this, j);
            throw null;
        }
    }
}
