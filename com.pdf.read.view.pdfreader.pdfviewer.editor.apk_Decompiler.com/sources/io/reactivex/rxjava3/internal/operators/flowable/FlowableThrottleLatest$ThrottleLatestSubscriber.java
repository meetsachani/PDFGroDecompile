package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableThrottleLatest$ThrottleLatestSubscriber<T> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r, Runnable {
    private static final long serialVersionUID = -8296689127439125014L;
    volatile boolean cancelled;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    final boolean emitLast;
    long emitted;
    Throwable error;
    final AtomicReference<T> latest = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();
    final long timeout;
    volatile boolean timerFired;
    boolean timerRunning;
    final TimeUnit unit;
    DxDJysLV5r upstream;
    final C8082OooO0o0 worker;

    public FlowableThrottleLatest$ThrottleLatestSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, C8082OooO0o0 oooO0o0, boolean z) {
        this.downstream = eyd3oxazgv;
        this.timeout = j;
        this.unit = timeUnit;
        this.emitLast = z;
    }

    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        throw null;
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            AtomicReference<T> atomicReference = this.latest;
            AtomicLong atomicLong = this.requested;
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            int i = 1;
            while (!this.cancelled) {
                boolean z = this.done;
                if (!z || this.error == null) {
                    boolean z2 = atomicReference.get() == null;
                    if (z) {
                        if (z2 || !this.emitLast) {
                            atomicReference.lazySet((Object) null);
                            eyd3oxazgv.onComplete();
                        } else {
                            T andSet = atomicReference.getAndSet((Object) null);
                            long j = this.emitted;
                            if (j != atomicLong.get()) {
                                this.emitted = j + 1;
                                eyd3oxazgv.onNext(andSet);
                                eyd3oxazgv.onComplete();
                            } else {
                                eyd3oxazgv.onError(new MissingBackpressureException("Could not emit final value due to lack of requests"));
                            }
                        }
                        throw null;
                    }
                    if (z2) {
                        if (this.timerFired) {
                            this.timerRunning = false;
                            this.timerFired = false;
                        }
                    } else if (!this.timerRunning || this.timerFired) {
                        T andSet2 = atomicReference.getAndSet((Object) null);
                        long j2 = this.emitted;
                        if (j2 != atomicLong.get()) {
                            eyd3oxazgv.onNext(andSet2);
                            this.emitted = j2 + 1;
                            this.timerFired = false;
                            this.timerRunning = true;
                            throw null;
                        }
                        this.upstream.cancel();
                        eyd3oxazgv.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
                        throw null;
                    }
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    atomicReference.lazySet((Object) null);
                    eyd3oxazgv.onError(this.error);
                    throw null;
                }
            }
            atomicReference.lazySet((Object) null);
        }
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

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
        }
    }

    public void run() {
        this.timerFired = true;
        drain();
    }
}
