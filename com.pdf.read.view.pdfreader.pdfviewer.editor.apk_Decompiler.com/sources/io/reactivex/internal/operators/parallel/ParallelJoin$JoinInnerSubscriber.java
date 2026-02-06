package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0Oo00.C7897R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class ParallelJoin$JoinInnerSubscriber<T> extends AtomicReference<DxDJysLV5r> implements C7800SJowARcXwM {
    private static final long serialVersionUID = 8410034718427740355L;
    final int limit;
    final ParallelJoin$JoinSubscriptionBase<T> parent;
    final int prefetch;
    long produced;
    volatile C7897R7N8DF4OVS queue;

    public ParallelJoin$JoinInnerSubscriber(ParallelJoin$JoinSubscriptionBase<T> parallelJoin$JoinSubscriptionBase, int i) {
        this.parent = parallelJoin$JoinSubscriptionBase;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    public boolean cancel() {
        return SubscriptionHelper.cancel(this);
    }

    public C7897R7N8DF4OVS getQueue() {
        C7897R7N8DF4OVS r7n8df4ovs = this.queue;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs;
        }
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.prefetch);
        this.queue = spscArrayQueue;
        return spscArrayQueue;
    }

    public void onComplete() {
        this.parent.onComplete();
    }

    public void onError(Throwable th) {
        this.parent.onError(th);
    }

    public void onNext(T t) {
        this.parent.onNext(this, t);
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.setOnce(this, dxDJysLV5r, (long) this.prefetch);
    }

    public void request(long j) {
        long j2 = this.produced + j;
        if (j2 >= ((long) this.limit)) {
            this.produced = 0;
            ((DxDJysLV5r) get()).request(j2);
            return;
        }
        this.produced = j2;
    }

    public void requestOne() {
        long j = this.produced + 1;
        if (j == ((long) this.limit)) {
            this.produced = 0;
            ((DxDJysLV5r) get()).request(j);
            return;
        }
        this.produced = j;
    }
}
