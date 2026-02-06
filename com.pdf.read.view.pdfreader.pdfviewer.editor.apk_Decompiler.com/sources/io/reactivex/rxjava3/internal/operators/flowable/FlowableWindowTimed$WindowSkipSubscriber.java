package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.processors.HISPj7KHQ7;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o0OO0.C8107OooO0Oo;
import oOOO0O0O.oO0o0OO0.C8108OooO0o;
import oOOO0O0O.oO0o0o0.C8135BsUTWEAMAI;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableWindowTimed$WindowSkipSubscriber<T> extends FlowableWindowTimed$AbstractWindowSubscriber<T> implements Runnable {
    static final Object WINDOW_CLOSE = new Object();
    static final Object WINDOW_OPEN = new Object();
    private static final long serialVersionUID = -7852870764194095894L;
    final long timeskip;
    final List<HISPj7KHQ7> windows = new LinkedList();
    final C8082OooO0o0 worker;

    public FlowableWindowTimed$WindowSkipSubscriber(eyd3OXAZgV eyd3oxazgv, long j, long j2, TimeUnit timeUnit, C8082OooO0o0 oooO0o0, int i) {
        super(eyd3oxazgv, j, timeUnit, i);
        this.timeskip = j2;
    }

    public void boundary(boolean z) {
        this.queue.offer(z ? WINDOW_OPEN : WINDOW_CLOSE);
        drain();
    }

    public void cleanupResources() {
        throw null;
    }

    public void createFirstWindow() {
        if (this.downstreamCancelled.get()) {
            return;
        }
        if (this.requested.get() == 0) {
            this.upstream.cancel();
            this.downstream.onError(new MissingBackpressureException(C8108OooO0o.eyd3OXAZgV(this.emitted)));
            cleanupResources();
            this.upstreamCancelled = true;
            return;
        }
        this.emitted = 1;
        this.windowCount.getAndIncrement();
        HISPj7KHQ7 DxDJysLV5r = HISPj7KHQ7.DxDJysLV5r(this.bufferSize, this);
        this.windows.add(DxDJysLV5r);
        this.downstream.onNext(new C8107OooO0Oo(DxDJysLV5r));
        throw null;
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            List<HISPj7KHQ7> list = this.windows;
            int i = 1;
            while (true) {
                if (this.upstreamCancelled) {
                    bsUTWEAMAI.clear();
                    list.clear();
                } else {
                    boolean z = this.done;
                    Object poll = bsUTWEAMAI.poll();
                    boolean z2 = poll == null;
                    if (z && z2) {
                        Throwable th = this.error;
                        if (th != null) {
                            for (HISPj7KHQ7 onError : list) {
                                onError.onError(th);
                            }
                            eyd3oxazgv.onError(th);
                        } else {
                            for (HISPj7KHQ7 onComplete : list) {
                                onComplete.onComplete();
                            }
                            eyd3oxazgv.onComplete();
                        }
                        cleanupResources();
                        this.upstreamCancelled = true;
                    } else if (!z2) {
                        if (poll == WINDOW_OPEN) {
                            if (!this.downstreamCancelled.get()) {
                                long j = this.emitted;
                                if (this.requested.get() == j) {
                                    this.upstream.cancel();
                                    MissingBackpressureException missingBackpressureException = new MissingBackpressureException(C8108OooO0o.eyd3OXAZgV(j));
                                    for (HISPj7KHQ7 onError2 : list) {
                                        onError2.onError(missingBackpressureException);
                                    }
                                    eyd3oxazgv.onError(missingBackpressureException);
                                    cleanupResources();
                                    this.upstreamCancelled = true;
                                } else {
                                    this.emitted = j + 1;
                                    this.windowCount.getAndIncrement();
                                    HISPj7KHQ7 DxDJysLV5r = HISPj7KHQ7.DxDJysLV5r(this.bufferSize, this);
                                    list.add(DxDJysLV5r);
                                    eyd3oxazgv.onNext(new C8107OooO0Oo(DxDJysLV5r));
                                    throw null;
                                }
                            } else {
                                continue;
                            }
                        } else if (poll != WINDOW_CLOSE) {
                            for (HISPj7KHQ7 onNext : list) {
                                onNext.onNext(poll);
                            }
                        } else if (!list.isEmpty()) {
                            list.remove(0).onComplete();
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
