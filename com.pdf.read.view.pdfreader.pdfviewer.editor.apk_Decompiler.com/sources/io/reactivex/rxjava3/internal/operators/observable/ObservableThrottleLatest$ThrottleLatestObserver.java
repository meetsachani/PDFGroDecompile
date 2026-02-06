package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableThrottleLatest$ThrottleLatestObserver<T> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62, Runnable {
    private static final long serialVersionUID = -8296689127439125014L;
    volatile boolean cancelled;
    volatile boolean done;
    final C8081OooO0Oo downstream;
    final boolean emitLast;
    Throwable error;
    final AtomicReference<T> latest = new AtomicReference<>();
    final long timeout;
    volatile boolean timerFired;
    boolean timerRunning;
    final TimeUnit unit;
    C9997Wja3o2vx62 upstream;
    final C8082OooO0o0 worker;

    public ObservableThrottleLatest$ThrottleLatestObserver(C8081OooO0Oo oooO0Oo, long j, TimeUnit timeUnit, C8082OooO0o0 oooO0o0, boolean z) {
        this.downstream = oooO0Oo;
        this.timeout = j;
        this.unit = timeUnit;
        this.emitLast = z;
    }

    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        throw null;
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            AtomicReference<T> atomicReference = this.latest;
            C8081OooO0Oo oooO0Oo = this.downstream;
            int i = 1;
            while (!this.cancelled) {
                boolean z = this.done;
                if (!z || this.error == null) {
                    boolean z2 = atomicReference.get() == null;
                    if (z) {
                        T andSet = atomicReference.getAndSet((Object) null);
                        if (!z2 && this.emitLast) {
                            oooO0Oo.onNext(andSet);
                        }
                        oooO0Oo.onComplete();
                        throw null;
                    }
                    if (z2) {
                        if (this.timerFired) {
                            this.timerRunning = false;
                            this.timerFired = false;
                        }
                    } else if (!this.timerRunning || this.timerFired) {
                        oooO0Oo.onNext(atomicReference.getAndSet((Object) null));
                        this.timerFired = false;
                        this.timerRunning = true;
                        throw null;
                    }
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    atomicReference.lazySet((Object) null);
                    oooO0Oo.onError(this.error);
                    throw null;
                }
            }
            atomicReference.lazySet((Object) null);
        }
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        this.error = th;
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        this.latest.set(t);
        drain();
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void run() {
        this.timerFired = true;
        drain();
    }
}
