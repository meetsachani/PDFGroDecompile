package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableTakeLast$TakeLastSubscriber<T> extends ArrayDeque<T> implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = 7240042530241604978L;
    volatile boolean cancelled;
    final int count;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    final AtomicLong requested = new AtomicLong();
    DxDJysLV5r upstream;
    final AtomicInteger wip = new AtomicInteger();

    public FlowableTakeLast$TakeLastSubscriber(eyd3OXAZgV eyd3oxazgv, int i) {
        this.downstream = eyd3oxazgv;
        this.count = i;
    }

    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
    }

    public void drain() {
        if (this.wip.getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            long j = this.requested.get();
            while (!this.cancelled) {
                if (this.done) {
                    long j2 = 0;
                    while (j2 != j) {
                        if (!this.cancelled) {
                            Object poll = poll();
                            if (poll == null) {
                                eyd3oxazgv.onComplete();
                                return;
                            } else {
                                eyd3oxazgv.onNext(poll);
                                j2++;
                            }
                        } else {
                            return;
                        }
                    }
                    if (isEmpty()) {
                        eyd3oxazgv.onComplete();
                        return;
                    } else if (j2 != 0) {
                        j = C3595DxDJysLV5r.Oooo0o(this.requested, j2);
                    }
                }
                if (this.wip.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (this.count == size()) {
            poll();
        }
        offer(t);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            drain();
        }
    }
}
