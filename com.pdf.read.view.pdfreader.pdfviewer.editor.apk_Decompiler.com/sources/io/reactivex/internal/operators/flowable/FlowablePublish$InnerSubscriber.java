package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowablePublish$InnerSubscriber<T> extends AtomicLong implements DxDJysLV5r {
    private static final long serialVersionUID = -4453897557930727610L;
    final eyd3OXAZgV child;
    long emitted;
    volatile FlowablePublish$PublishSubscriber<T> parent;

    public FlowablePublish$InnerSubscriber(eyd3OXAZgV eyd3oxazgv) {
        this.child = eyd3oxazgv;
    }

    public void cancel() {
        FlowablePublish$PublishSubscriber<T> flowablePublish$PublishSubscriber;
        if (get() != Long.MIN_VALUE && getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE && (flowablePublish$PublishSubscriber = this.parent) != null) {
            flowablePublish$PublishSubscriber.remove(this);
            flowablePublish$PublishSubscriber.dispatch();
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.OyIbF7L6XB(this, j);
            FlowablePublish$PublishSubscriber<T> flowablePublish$PublishSubscriber = this.parent;
            if (flowablePublish$PublishSubscriber != null) {
                flowablePublish$PublishSubscriber.dispatch();
            }
        }
    }
}
