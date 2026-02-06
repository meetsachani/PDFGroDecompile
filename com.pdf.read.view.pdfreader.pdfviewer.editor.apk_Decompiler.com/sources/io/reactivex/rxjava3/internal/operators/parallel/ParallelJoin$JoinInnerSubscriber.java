package io.reactivex.rxjava3.internal.operators.parallel;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8135BsUTWEAMAI;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class ParallelJoin$JoinInnerSubscriber<T> extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS {
    private static final long serialVersionUID = 8410034718427740355L;
    final int limit;
    final ParallelJoin$JoinSubscriptionBase<T> parent;
    final int prefetch;
    long produced;
    volatile C8135BsUTWEAMAI queue;

    public ParallelJoin$JoinInnerSubscriber(ParallelJoin$JoinSubscriptionBase<T> parallelJoin$JoinSubscriptionBase, int i) {
        this.parent = parallelJoin$JoinSubscriptionBase;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    public boolean cancel() {
        return SubscriptionHelper.cancel(this);
    }

    public C8135BsUTWEAMAI getQueue() {
        C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI;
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
