package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.HISPj7KHQ7;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableWindowBoundary$WindowBoundaryMainSubscriber<T, B> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r, Runnable {
    static final Object NEXT_WINDOW = new Object();
    private static final long serialVersionUID = 2233020065421370272L;
    final OooOO0 boundarySubscriber = new OooOO0(this);
    final int capacityHint;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    long emitted;
    final AtomicThrowable errors = new AtomicThrowable();
    final HISPj7KHQ7 queue = new HISPj7KHQ7();
    final AtomicLong requested = new AtomicLong();
    final AtomicBoolean stopWindows = new AtomicBoolean();
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();
    io.reactivex.processors.HISPj7KHQ7 window;
    final AtomicInteger windows = new AtomicInteger(1);

    public FlowableWindowBoundary$WindowBoundaryMainSubscriber(eyd3OXAZgV eyd3oxazgv, int i) {
        this.downstream = eyd3oxazgv;
        this.capacityHint = i;
    }

    public void cancel() {
        if (this.stopWindows.compareAndSet(false, true)) {
            this.boundarySubscriber.dispose();
            if (this.windows.decrementAndGet() == 0) {
                SubscriptionHelper.cancel(this.upstream);
            }
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            AtomicThrowable atomicThrowable = this.errors;
            long j = this.emitted;
            int i = 1;
            while (this.windows.get() != 0) {
                io.reactivex.processors.HISPj7KHQ7 hISPj7KHQ72 = this.window;
                boolean z = this.done;
                if (!z || atomicThrowable.get() == null) {
                    Object poll = hISPj7KHQ7.poll();
                    boolean z2 = poll == null;
                    if (z && z2) {
                        Throwable terminate = atomicThrowable.terminate();
                        if (terminate == null) {
                            if (hISPj7KHQ72 != null) {
                                this.window = null;
                                hISPj7KHQ72.onComplete();
                            }
                            eyd3oxazgv.onComplete();
                            return;
                        }
                        if (hISPj7KHQ72 != null) {
                            this.window = null;
                            hISPj7KHQ72.onError(terminate);
                        }
                        eyd3oxazgv.onError(terminate);
                        return;
                    } else if (z2) {
                        this.emitted = j;
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else if (poll != NEXT_WINDOW) {
                        hISPj7KHQ72.onNext(poll);
                    } else {
                        if (hISPj7KHQ72 != null) {
                            this.window = null;
                            hISPj7KHQ72.onComplete();
                        }
                        if (!this.stopWindows.get()) {
                            io.reactivex.processors.HISPj7KHQ7 R7N8DF4OVS = io.reactivex.processors.HISPj7KHQ7.R7N8DF4OVS(this.capacityHint, this);
                            this.window = R7N8DF4OVS;
                            this.windows.getAndIncrement();
                            if (j != this.requested.get()) {
                                j++;
                                eyd3oxazgv.onNext(R7N8DF4OVS);
                            } else {
                                SubscriptionHelper.cancel(this.upstream);
                                this.boundarySubscriber.dispose();
                                atomicThrowable.addThrowable(new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                                this.done = true;
                            }
                        }
                    }
                } else {
                    hISPj7KHQ7.clear();
                    Throwable terminate2 = atomicThrowable.terminate();
                    if (hISPj7KHQ72 != null) {
                        this.window = null;
                        hISPj7KHQ72.onError(terminate2);
                    }
                    eyd3oxazgv.onError(terminate2);
                    return;
                }
            }
            hISPj7KHQ7.clear();
            this.window = null;
        }
    }

    public void innerComplete() {
        SubscriptionHelper.cancel(this.upstream);
        this.done = true;
        drain();
    }

    public void innerError(Throwable th) {
        SubscriptionHelper.cancel(this.upstream);
        if (this.errors.addThrowable(th)) {
            this.done = true;
            drain();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void innerNext() {
        this.queue.offer(NEXT_WINDOW);
        drain();
    }

    public void onComplete() {
        this.boundarySubscriber.dispose();
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        this.boundarySubscriber.dispose();
        if (this.errors.addThrowable(th)) {
            this.done = true;
            drain();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        this.queue.offer(t);
        drain();
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.setOnce(this.upstream, dxDJysLV5r, Long.MAX_VALUE);
    }

    public void request(long j) {
        C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
    }

    public void run() {
        if (this.windows.decrementAndGet() == 0) {
            SubscriptionHelper.cancel(this.upstream);
        }
    }
}
