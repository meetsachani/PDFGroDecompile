package io.reactivex.rxjava3.internal.operators.parallel;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

abstract class ParallelJoin$JoinSubscriptionBase<T> extends AtomicInteger implements DxDJysLV5r {
    private static final long serialVersionUID = 3100232009247827843L;
    volatile boolean cancelled;
    final AtomicInteger done = new AtomicInteger();
    final eyd3OXAZgV downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicLong requested = new AtomicLong();
    final ParallelJoin$JoinInnerSubscriber<T>[] subscribers;

    public ParallelJoin$JoinSubscriptionBase(eyd3OXAZgV eyd3oxazgv, int i, int i2) {
        this.downstream = eyd3oxazgv;
        ParallelJoin$JoinInnerSubscriber<T>[] parallelJoin$JoinInnerSubscriberArr = new ParallelJoin$JoinInnerSubscriber[i];
        for (int i3 = 0; i3 < i; i3++) {
            parallelJoin$JoinInnerSubscriberArr[i3] = new ParallelJoin$JoinInnerSubscriber<>(this, i2);
        }
        this.subscribers = parallelJoin$JoinInnerSubscriberArr;
        this.done.lazySet(i);
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            cancelAll();
            if (getAndIncrement() == 0) {
                cleanup();
            }
        }
    }

    public void cancelAll() {
        for (ParallelJoin$JoinInnerSubscriber<T> cancel : this.subscribers) {
            cancel.cancel();
        }
    }

    public void cleanup() {
        for (ParallelJoin$JoinInnerSubscriber<T> parallelJoin$JoinInnerSubscriber : this.subscribers) {
            parallelJoin$JoinInnerSubscriber.queue = null;
        }
    }

    public abstract void drain();

    public abstract void onComplete();

    public abstract void onError(Throwable th);

    public abstract void onNext(ParallelJoin$JoinInnerSubscriber<T> parallelJoin$JoinInnerSubscriber, T t);

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            drain();
        }
    }
}
