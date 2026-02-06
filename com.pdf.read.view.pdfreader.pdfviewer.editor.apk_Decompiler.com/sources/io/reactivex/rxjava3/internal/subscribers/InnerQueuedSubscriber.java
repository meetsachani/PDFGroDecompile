package io.reactivex.rxjava3.internal.subscribers;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0Ooo.C8132HISPj7KHQ7;
import oOOO0O0O.oO0o0o0.C8136DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

public final class InnerQueuedSubscriber<T> extends AtomicReference<DxDJysLV5r> implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = 22876611072430776L;
    volatile boolean done;
    int fusionMode;
    final int limit;
    final C8132HISPj7KHQ7 parent;
    final int prefetch;
    long produced;
    volatile C8138R7N8DF4OVS queue;

    public InnerQueuedSubscriber(C8132HISPj7KHQ7 hISPj7KHQ7, int i) {
        this.parent = hISPj7KHQ7;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public boolean isDone() {
        return this.done;
    }

    public void onComplete() {
        this.parent.innerComplete(this);
    }

    public void onError(Throwable th) {
        this.parent.innerError(this, th);
    }

    public void onNext(T t) {
        if (this.fusionMode == 0) {
            this.parent.innerNext(this, t);
        } else {
            this.parent.drain();
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.setOnce(this, dxDJysLV5r)) {
            long j = Long.MAX_VALUE;
            if (dxDJysLV5r instanceof C8136DxDJysLV5r) {
                C8136DxDJysLV5r dxDJysLV5r2 = (C8136DxDJysLV5r) dxDJysLV5r;
                int requestFusion = dxDJysLV5r2.requestFusion(3);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    this.done = true;
                    this.parent.innerComplete(this);
                    return;
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    int i = this.prefetch;
                    if (i >= 0) {
                        j = (long) i;
                    }
                    dxDJysLV5r.request(j);
                    return;
                }
            }
            int i2 = this.prefetch;
            this.queue = i2 < 0 ? new C8140cWbN6pumKk(-i2) : new SpscArrayQueue(i2);
            int i3 = this.prefetch;
            if (i3 >= 0) {
                j = (long) i3;
            }
            dxDJysLV5r.request(j);
        }
    }

    public C8138R7N8DF4OVS queue() {
        return this.queue;
    }

    public void request(long j) {
        if (this.fusionMode != 1) {
            long j2 = this.produced + j;
            if (j2 >= ((long) this.limit)) {
                this.produced = 0;
                ((DxDJysLV5r) get()).request(j2);
                return;
            }
            this.produced = j2;
        }
    }

    public void setDone() {
        this.done = true;
    }
}
