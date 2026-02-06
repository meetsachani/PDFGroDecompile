package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableCache$CacheSubscription<T> extends AtomicInteger implements DxDJysLV5r {
    private static final long serialVersionUID = 6770240836423125754L;
    final eyd3OXAZgV downstream;
    long index;
    oOOO0O0O.oO0Oo0o0.eyd3OXAZgV node;
    int offset;
    final oOOO0O0O.oO0Oo0o0.DxDJysLV5r parent;
    final AtomicLong requested;

    public FlowableCache$CacheSubscription(eyd3OXAZgV eyd3oxazgv, oOOO0O0O.oO0Oo0o0.DxDJysLV5r dxDJysLV5r) {
        this.downstream = eyd3oxazgv;
        throw null;
    }

    public void cancel() {
        if (this.requested.getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            throw null;
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.OyIbF7L6XB(this.requested, j);
            throw null;
        }
    }
}
