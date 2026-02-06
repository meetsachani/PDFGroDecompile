package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o0o0o.C8147R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class ReplayProcessor$ReplaySubscription<T> extends AtomicInteger implements DxDJysLV5r {
    private static final long serialVersionUID = 466549804534799122L;
    volatile boolean cancelled;
    final eyd3OXAZgV downstream;
    long emitted;
    Object index;
    final AtomicLong requested = new AtomicLong();
    final C8147R7N8DF4OVS state;

    public ReplayProcessor$ReplaySubscription(eyd3OXAZgV eyd3oxazgv, C8147R7N8DF4OVS r7n8df4ovs) {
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
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            throw null;
        }
    }
}
