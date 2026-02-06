package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowablePublishAlt$InnerSubscription<T> extends AtomicLong implements DxDJysLV5r {
    private static final long serialVersionUID = 2845000326761540265L;
    final eyd3OXAZgV downstream;
    long emitted;
    final FlowablePublishAlt$PublishConnection<T> parent;

    public FlowablePublishAlt$InnerSubscription(eyd3OXAZgV eyd3oxazgv, FlowablePublishAlt$PublishConnection<T> flowablePublishAlt$PublishConnection) {
        this.downstream = eyd3oxazgv;
        this.parent = flowablePublishAlt$PublishConnection;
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
        C4651Wja3o2vx62.OyIbF7L6XB(this, j);
        this.parent.drain();
    }
}
