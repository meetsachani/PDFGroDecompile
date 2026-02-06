package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.disposables.SequentialDisposable;
import io.reactivex.rxjava3.processors.HISPj7KHQ7;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.oO0o0OO0.C8107OooO0Oo;
import oOOO0O0O.oO0o0OO0.C8108OooO0o;
import oOOO0O0O.oO0o0OO0.C8109OooO0o0;
import oOOO0O0O.oO0o0o0.C8135BsUTWEAMAI;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableWindowTimed$WindowExactBoundedSubscriber<T> extends FlowableWindowTimed$AbstractWindowSubscriber<T> implements Runnable {
    private static final long serialVersionUID = -6130475889925953722L;
    long count;
    final long maxSize;
    final boolean restartTimerOnMaxSize;
    final OooO0o scheduler;
    final SequentialDisposable timer;
    HISPj7KHQ7 window;
    final C8082OooO0o0 worker;

    public FlowableWindowTimed$WindowExactBoundedSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, OooO0o oooO0o, int i, long j2, boolean z) {
        super(eyd3oxazgv, j, timeUnit, i);
        this.maxSize = j2;
        this.restartTimerOnMaxSize = z;
        if (!z) {
            this.timer = new SequentialDisposable();
            return;
        }
        throw null;
    }

    public void boundary(C8109OooO0o0 oooO0o0) {
        this.queue.offer(oooO0o0);
        drain();
    }

    public void cleanupResources() {
        this.timer.dispose();
    }

    public void createFirstWindow() {
        if (this.downstreamCancelled.get()) {
            return;
        }
        if (this.requested.get() != 0) {
            this.emitted = 1;
            this.windowCount.getAndIncrement();
            this.window = HISPj7KHQ7.DxDJysLV5r(this.bufferSize, this);
            this.downstream.onNext(new C8107OooO0Oo(this.window));
            if (this.restartTimerOnMaxSize) {
                throw null;
            }
            throw null;
        }
        this.upstream.cancel();
        this.downstream.onError(new MissingBackpressureException(C8108OooO0o.eyd3OXAZgV(this.emitted)));
        cleanupResources();
        this.upstreamCancelled = true;
    }

    public HISPj7KHQ7 createNewWindow(HISPj7KHQ7 hISPj7KHQ7) {
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.onComplete();
            hISPj7KHQ7 = null;
        }
        if (this.downstreamCancelled.get()) {
            cleanupResources();
        } else {
            long j = this.emitted;
            if (this.requested.get() == j) {
                this.upstream.cancel();
                cleanupResources();
                this.upstreamCancelled = true;
                this.downstream.onError(new MissingBackpressureException(C8108OooO0o.eyd3OXAZgV(j)));
            } else {
                this.emitted = j + 1;
                this.windowCount.getAndIncrement();
                hISPj7KHQ7 = HISPj7KHQ7.DxDJysLV5r(this.bufferSize, this);
                this.window = hISPj7KHQ7;
                C8107OooO0Oo oooO0Oo = new C8107OooO0Oo(hISPj7KHQ7);
                this.downstream.onNext(oooO0Oo);
                if (this.restartTimerOnMaxSize) {
                    throw null;
                } else if (oooO0Oo.eyd3OXAZgV()) {
                    hISPj7KHQ7.onComplete();
                }
            }
        }
        return hISPj7KHQ7;
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            HISPj7KHQ7 hISPj7KHQ7 = this.window;
            int i = 1;
            while (true) {
                if (this.upstreamCancelled) {
                    bsUTWEAMAI.clear();
                    hISPj7KHQ7 = null;
                    this.window = null;
                } else {
                    boolean z = this.done;
                    Object poll = bsUTWEAMAI.poll();
                    boolean z2 = poll == null;
                    if (z && z2) {
                        Throwable th = this.error;
                        if (th != null) {
                            if (hISPj7KHQ7 != null) {
                                hISPj7KHQ7.onError(th);
                            }
                            eyd3oxazgv.onError(th);
                        } else {
                            if (hISPj7KHQ7 != null) {
                                hISPj7KHQ7.onComplete();
                            }
                            eyd3oxazgv.onComplete();
                        }
                        cleanupResources();
                        this.upstreamCancelled = true;
                    } else if (!z2) {
                        if (poll instanceof C8109OooO0o0) {
                            C8109OooO0o0 oooO0o0 = (C8109OooO0o0) poll;
                            throw null;
                        } else if (hISPj7KHQ7 != null) {
                            hISPj7KHQ7.onNext(poll);
                            long j = this.count + 1;
                            if (j == this.maxSize) {
                                this.count = 0;
                                hISPj7KHQ7 = createNewWindow(hISPj7KHQ7);
                            } else {
                                this.count = j;
                            }
                        }
                    }
                }
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
        }
    }

    public void run() {
        windowDone();
    }
}
