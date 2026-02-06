package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0OO0.C8112SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8136DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class FlowableSequenceEqual$EqualSubscriber<T> extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS {
    private static final long serialVersionUID = 4804128302091633067L;
    volatile boolean done;
    final int limit;
    final C8112SJowARcXwM parent;
    final int prefetch;
    long produced;
    volatile C8138R7N8DF4OVS queue;
    int sourceMode;

    public FlowableSequenceEqual$EqualSubscriber(C8112SJowARcXwM sJowARcXwM, int i) {
        this.parent = sJowARcXwM;
        this.limit = i - (i >> 2);
        this.prefetch = i;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public void clear() {
        C8138R7N8DF4OVS r7n8df4ovs = this.queue;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.clear();
        }
    }

    public void onComplete() {
        this.done = true;
        this.parent.drain();
    }

    public void onError(Throwable th) {
        this.parent.innerError(th);
    }

    public void onNext(T t) {
        if (this.sourceMode != 0 || this.queue.offer(t)) {
            this.parent.drain();
        } else {
            onError(new MissingBackpressureException());
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.setOnce(this, dxDJysLV5r)) {
            if (dxDJysLV5r instanceof C8136DxDJysLV5r) {
                C8136DxDJysLV5r dxDJysLV5r2 = (C8136DxDJysLV5r) dxDJysLV5r;
                int requestFusion = dxDJysLV5r2.requestFusion(3);
                if (requestFusion == 1) {
                    this.sourceMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    this.done = true;
                    this.parent.drain();
                    return;
                } else if (requestFusion == 2) {
                    this.sourceMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    dxDJysLV5r.request((long) this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            dxDJysLV5r.request((long) this.prefetch);
        }
    }

    public void request() {
        if (this.sourceMode != 1) {
            long j = this.produced + 1;
            if (j >= ((long) this.limit)) {
                this.produced = 0;
                ((DxDJysLV5r) get()).request(j);
                return;
            }
            this.produced = j;
        }
    }
}
