package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableWindow$WindowExactSubscriber<T> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r, Runnable {
    private static final long serialVersionUID = -2365647875069161133L;
    final int bufferSize;
    final eyd3OXAZgV downstream;
    long index;
    final AtomicBoolean once = new AtomicBoolean();
    final long size;
    DxDJysLV5r upstream;
    HISPj7KHQ7 window;

    public FlowableWindow$WindowExactSubscriber(eyd3OXAZgV eyd3oxazgv, long j, int i) {
        super(1);
        this.downstream = eyd3oxazgv;
        this.size = j;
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
        hISPj7KHQ7.onNext(t);
        if (j2 == this.size) {
            this.index = 0;
            this.window = null;
            hISPj7KHQ7.onComplete();
            return;
        }
        this.index = j2;
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            this.upstream.request(C4651Wja3o2vx62.Oooo0oO(this.size, j));
        }
    }

    public void run() {
        if (decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}
