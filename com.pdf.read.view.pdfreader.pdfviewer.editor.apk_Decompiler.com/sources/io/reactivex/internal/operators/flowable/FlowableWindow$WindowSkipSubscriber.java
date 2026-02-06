package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableWindow$WindowSkipSubscriber<T> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r, Runnable {
    private static final long serialVersionUID = -8792836352386833856L;
    final int bufferSize;
    final eyd3OXAZgV downstream;
    final AtomicBoolean firstRequest = new AtomicBoolean();
    long index;
    final AtomicBoolean once = new AtomicBoolean();
    final long size;
    final long skip;
    DxDJysLV5r upstream;
    HISPj7KHQ7 window;

    public FlowableWindow$WindowSkipSubscriber(eyd3OXAZgV eyd3oxazgv, long j, long j2, int i) {
        super(1);
        this.downstream = eyd3oxazgv;
        this.size = j;
        this.skip = j2;
        this.bufferSize = i;
    }

    public void cancel() {
        if (this.once.compareAndSet(false, true)) {
            run();
        }
    }

    public void onComplete() {
        HISPj7KHQ7 hISPj7KHQ7 = this.window;
        if (hISPj7KHQ7 != null) {
            this.window = null;
            hISPj7KHQ7.onComplete();
        }
        this.downstream.onComplete();
    }

    public void onError(Throwable th) {
        HISPj7KHQ7 hISPj7KHQ7 = this.window;
        if (hISPj7KHQ7 != null) {
            this.window = null;
            hISPj7KHQ7.onError(th);
        }
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        long j = this.index;
        HISPj7KHQ7 hISPj7KHQ7 = this.window;
        if (j == 0) {
            getAndIncrement();
            hISPj7KHQ7 = HISPj7KHQ7.R7N8DF4OVS(this.bufferSize, this);
            this.window = hISPj7KHQ7;
            this.downstream.onNext(hISPj7KHQ7);
        }
        long j2 = j + 1;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.onNext(t);
        }
        if (j2 == this.size) {
            this.window = null;
            hISPj7KHQ7.onComplete();
        }
        if (j2 == this.skip) {
            this.index = 0;
        } else {
            this.index = j2;
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j) {
        if (!SubscriptionHelper.validate(j)) {
            return;
        }
        if (this.firstRequest.get() || !this.firstRequest.compareAndSet(false, true)) {
            this.upstream.request(C4651Wja3o2vx62.Oooo0oO(this.skip, j));
            return;
        }
        this.upstream.request(C4651Wja3o2vx62.OooO00o(C4651Wja3o2vx62.Oooo0oO(this.size, j), C4651Wja3o2vx62.Oooo0oO(this.skip - this.size, j - 1)));
    }

    public void run() {
        if (decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}
