package io.reactivex.internal.subscribers;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0Oo00.C7895DxDJysLV5r;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oO0Ooo.C7986eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

public final class InnerQueuedSubscriber<T> extends AtomicReference<DxDJysLV5r> implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = 22876611072430776L;
    volatile boolean done;
    int fusionMode;
    final int limit;
    final C7986eyd3OXAZgV parent;
    final int prefetch;
    long produced;
    volatile cWbN6pumKk queue;

    public InnerQueuedSubscriber(C7986eyd3OXAZgV eyd3oxazgv, int i) {
        this.parent = eyd3oxazgv;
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
            if (dxDJysLV5r instanceof C7895DxDJysLV5r) {
                C7895DxDJysLV5r dxDJysLV5r2 = (C7895DxDJysLV5r) dxDJysLV5r;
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
            this.queue = i2 < 0 ? new C7960HISPj7KHQ7(-i2) : new SpscArrayQueue(i2);
            int i3 = this.prefetch;
            if (i3 >= 0) {
                j = (long) i3;
            }
            dxDJysLV5r.request(j);
        }
    }

    public cWbN6pumKk queue() {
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

    public void requestOne() {
        if (this.fusionMode != 1) {
            long j = this.produced + 1;
            if (j == ((long) this.limit)) {
                this.produced = 0;
                ((DxDJysLV5r) get()).request(j);
                return;
            }
            this.produced = j;
        }
    }

    public void setDone() {
        this.done = true;
    }
}
