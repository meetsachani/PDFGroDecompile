package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableReplay$InnerSubscription<T> extends AtomicLong implements DxDJysLV5r, C9997Wja3o2vx62 {
    static final long CANCELLED = Long.MIN_VALUE;
    private static final long serialVersionUID = -4453897557930727610L;
    final eyd3OXAZgV child;
    boolean emitting;
    Object index;
    boolean missed;
    final FlowableReplay$ReplaySubscriber<T> parent;
    final AtomicLong totalRequested = new AtomicLong();

    public FlowableReplay$InnerSubscription(FlowableReplay$ReplaySubscriber<T> flowableReplay$ReplaySubscriber, eyd3OXAZgV eyd3oxazgv) {
        this.parent = flowableReplay$ReplaySubscriber;
        this.child = eyd3oxazgv;
    }

    public void cancel() {
        dispose();
    }

    public void dispose() {
        if (getAndSet(Long.MIN_VALUE) != Long.MIN_VALUE) {
            this.parent.remove(this);
            this.parent.manageRequests();
            this.index = null;
        }
    }

    public <U> U index() {
        return this.index;
    }

    public boolean isDisposed() {
        return get() == Long.MIN_VALUE;
    }

    public long produced(long j) {
        return C3595DxDJysLV5r.Oooo0oO(this, j);
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j) && C3595DxDJysLV5r.OooO0Oo(this, j) != Long.MIN_VALUE) {
            C3595DxDJysLV5r.OooO0OO(this.totalRequested, j);
            this.parent.manageRequests();
            this.parent.buffer.replay(this);
        }
    }
}
