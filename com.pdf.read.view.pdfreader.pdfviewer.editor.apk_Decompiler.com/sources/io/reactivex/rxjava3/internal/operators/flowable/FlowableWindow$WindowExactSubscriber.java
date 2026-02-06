package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.processors.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0OO0.C8107OooO0Oo;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableWindow$WindowExactSubscriber<T> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r, Runnable {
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
        C8107OooO0Oo oooO0Oo;
        long j = this.index;
        HISPj7KHQ7 hISPj7KHQ7 = this.window;
        if (j == 0) {
            getAndIncrement();
            hISPj7KHQ7 = HISPj7KHQ7.DxDJysLV5r(this.bufferSize, this);
            this.window = hISPj7KHQ7;
            oooO0Oo = new C8107OooO0Oo(hISPj7KHQ7);
            this.downstream.onNext(oooO0Oo);
        } else {
            oooO0Oo = null;
        }
        long j2 = j + 1;
        hISPj7KHQ7.onNext(t);
        if (j2 == this.size) {
            this.index = 0;
            this.window = null;
            hISPj7KHQ7.onComplete();
        } else {
            this.index = j2;
        }
        if (oooO0Oo != null && oooO0Oo.eyd3OXAZgV()) {
            ((HISPj7KHQ7) oooO0Oo.o0000OO).onComplete();
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            this.upstream.request(C3595DxDJysLV5r.Oooo0OO(this.size, j));
        }
    }

    public void run() {
        if (decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}
