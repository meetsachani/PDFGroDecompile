package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.queue.HISPj7KHQ7;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o0o0.C8135BsUTWEAMAI;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

abstract class ObservableWindowTimed$AbstractWindowObserver<T> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 5724293814035355511L;
    final int bufferSize;
    volatile boolean done;
    final C8081OooO0Oo downstream;
    final AtomicBoolean downstreamCancelled;
    long emitted;
    Throwable error;
    final C8135BsUTWEAMAI queue = new HISPj7KHQ7();
    final long timespan;
    final TimeUnit unit;
    C9997Wja3o2vx62 upstream;
    volatile boolean upstreamCancelled;
    final AtomicInteger windowCount;

    public ObservableWindowTimed$AbstractWindowObserver(C8081OooO0Oo oooO0Oo, long j, TimeUnit timeUnit, int i) {
        this.downstream = oooO0Oo;
        this.timespan = j;
        this.unit = timeUnit;
        this.bufferSize = i;
        this.downstreamCancelled = new AtomicBoolean();
        this.windowCount = new AtomicInteger(1);
    }

    public abstract void cleanupResources();

    public abstract void createFirstWindow();

    public final void dispose() {
        if (this.downstreamCancelled.compareAndSet(false, true)) {
            windowDone();
        }
    }

    public abstract void drain();

    public final boolean isDisposed() {
        return this.downstreamCancelled.get();
    }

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

    public final void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
            createFirstWindow();
        }
    }

    public final void windowDone() {
        if (this.windowCount.decrementAndGet() == 0) {
            cleanupResources();
            this.upstream.dispose();
            this.upstreamCancelled = true;
            drain();
        }
    }
}
