package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.queue.HISPj7KHQ7;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8135BsUTWEAMAI;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

abstract class FlowableWindowTimed$AbstractWindowSubscriber<T> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = 5724293814035355511L;
    final int bufferSize;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    final AtomicBoolean downstreamCancelled;
    long emitted;
    Throwable error;
    final C8135BsUTWEAMAI queue = new HISPj7KHQ7();
    final AtomicLong requested;
    final long timespan;
    final TimeUnit unit;
    DxDJysLV5r upstream;
    volatile boolean upstreamCancelled;
    final AtomicInteger windowCount;

    public FlowableWindowTimed$AbstractWindowSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, int i) {
        this.downstream = eyd3oxazgv;
        this.timespan = j;
        this.unit = timeUnit;
        this.bufferSize = i;
        this.requested = new AtomicLong();
        this.downstreamCancelled = new AtomicBoolean();
        this.windowCount = new AtomicInteger(1);
    }

    public final void cancel() {
        if (this.downstreamCancelled.compareAndSet(false, true)) {
            windowDone();
        }
    }

    public abstract void cleanupResources();

    public abstract void createFirstWindow();

    public abstract void drain();

    public final void onComplete() {
        this.done = true;
        drain();
    }

    public final void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    public final void onNext(T t) {
        this.queue.offer(t);
        drain();
    }

    public final void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            createFirstWindow();
        }
    }

    public final void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
        }
    }

    public final void windowDone() {
        if (this.windowCount.decrementAndGet() == 0) {
            cleanupResources();
            this.upstream.cancel();
            this.upstreamCancelled = true;
            drain();
        }
    }
}
