package io.reactivex.processors;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0o000.C8077R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class ReplayProcessor$ReplaySubscription<T> extends AtomicInteger implements DxDJysLV5r {
    private static final long serialVersionUID = 466549804534799122L;
    volatile boolean cancelled;
    final eyd3OXAZgV downstream;
    long emitted;
    Object index;
    final AtomicLong requested = new AtomicLong();
    final C8077R7N8DF4OVS state;

    public ReplayProcessor$ReplaySubscription(eyd3OXAZgV eyd3oxazgv, C8077R7N8DF4OVS r7n8df4ovs) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            throw null;
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            throw null;
        }
    }
}
