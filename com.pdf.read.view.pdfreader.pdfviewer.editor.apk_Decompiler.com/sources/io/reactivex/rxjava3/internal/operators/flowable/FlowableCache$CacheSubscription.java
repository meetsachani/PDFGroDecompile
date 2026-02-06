package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o0OO0.C8113Wja3o2vx62;
import oOOO0O0O.oO0o0OO0.C8115eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableCache$CacheSubscription<T> extends AtomicInteger implements DxDJysLV5r {
    private static final long serialVersionUID = 6770240836423125754L;
    final eyd3OXAZgV downstream;
    long index;
    C8113Wja3o2vx62 node;
    int offset;
    final C8115eyd3OXAZgV parent;
    final AtomicLong requested;

    public FlowableCache$CacheSubscription(eyd3OXAZgV eyd3oxazgv, C8115eyd3OXAZgV eyd3oxazgv2) {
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
            C3595DxDJysLV5r.OooO0Oo(this.requested, j);
            throw null;
        }
    }
}
