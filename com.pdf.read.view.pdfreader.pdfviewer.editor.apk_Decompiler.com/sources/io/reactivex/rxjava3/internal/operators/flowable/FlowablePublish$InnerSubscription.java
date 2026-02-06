package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowablePublish$InnerSubscription<T> extends AtomicLong implements DxDJysLV5r {
    private static final long serialVersionUID = 2845000326761540265L;
    final eyd3OXAZgV downstream;
    long emitted;
    final FlowablePublish$PublishConnection<T> parent;

    public FlowablePublish$InnerSubscription(eyd3OXAZgV eyd3oxazgv, FlowablePublish$PublishConnection<T> flowablePublish$PublishConnection) {
        this.downstream = eyd3oxazgv;
        this.parent = flowablePublish$PublishConnection;
    }

    public void cancel() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.parent.remove(this);
            this.parent.drain();
        }
    }

    public boolean isCancelled() {
        return get() == Long.MIN_VALUE;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0Oo(this, j);
            this.parent.drain();
        }
    }
}
