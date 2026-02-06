package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.BasicQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Iterator;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

abstract class FlowableFromIterable$BaseRangeSubscription<T> extends BasicQueueSubscription<T> {
    private static final long serialVersionUID = -2252972430506210021L;
    volatile boolean cancelled;

    /* renamed from: it  reason: collision with root package name */
    Iterator<? extends T> f6911it;
    boolean once;

    public FlowableFromIterable$BaseRangeSubscription(Iterator<? extends T> it2) {
        this.f6911it = it2;
    }

    public final void cancel() {
        this.cancelled = true;
    }

    public final void clear() {
        this.f6911it = null;
    }

    public abstract void fastPath();

    public final boolean isEmpty() {
        Iterator<? extends T> it2 = this.f6911it;
        return it2 == null || !it2.hasNext();
    }

    public final T poll() {
        Iterator<? extends T> it2 = this.f6911it;
        if (it2 == null) {
            return null;
        }
        if (!this.once) {
            this.once = true;
        } else if (!it2.hasNext()) {
            return null;
        }
        T next = this.f6911it.next();
        C7880Wja3o2vx62.Wja3o2vx62(next, "Iterator.next() returned a null value");
        return next;
    }

    public final void request(long j) {
        if (SubscriptionHelper.validate(j) && C4651Wja3o2vx62.SJowARcXwM(this, j) == 0) {
            if (j == Long.MAX_VALUE) {
                fastPath();
            } else {
                slowPath(j);
            }
        }
    }

    public final int requestFusion(int i) {
        return i & 1;
    }

    public abstract void slowPath(long j);
}
