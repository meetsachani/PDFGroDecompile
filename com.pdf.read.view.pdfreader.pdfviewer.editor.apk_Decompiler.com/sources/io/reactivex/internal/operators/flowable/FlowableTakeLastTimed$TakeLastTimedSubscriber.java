package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7793OooOOO;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableTakeLastTimed$TakeLastTimedSubscriber<T> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final long count;
    final boolean delayError;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    Throwable error;
    final C7960HISPj7KHQ7 queue;
    final AtomicLong requested = new AtomicLong();
    final C7793OooOOO scheduler;
    final long time;
    final TimeUnit unit;
    DxDJysLV5r upstream;

    public FlowableTakeLastTimed$TakeLastTimedSubscriber(eyd3OXAZgV eyd3oxazgv, long j, long j2, TimeUnit timeUnit, C7793OooOOO oooOOO, int i, boolean z) {
        this.downstream = eyd3oxazgv;
        this.count = j;
        this.time = j2;
        this.unit = timeUnit;
        this.scheduler = oooOOO;
        this.queue = new C7960HISPj7KHQ7(i);
        this.delayError = z;
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public boolean checkTerminated(boolean z, eyd3OXAZgV eyd3oxazgv, boolean z2) {
        if (this.cancelled) {
            this.queue.clear();
            return true;
        } else if (!z2) {
            Throwable th = this.error;
            if (th != null) {
                this.queue.clear();
                eyd3oxazgv.onError(th);
                return true;
            } else if (!z) {
                return false;
            } else {
                eyd3oxazgv.onComplete();
                return true;
            }
        } else if (!z) {
            return false;
        } else {
            Throwable th2 = this.error;
            if (th2 != null) {
                eyd3oxazgv.onError(th2);
            } else {
                eyd3oxazgv.onComplete();
            }
            return true;
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            boolean z = this.delayError;
            int i = 1;
            do {
                if (this.done) {
                    if (!checkTerminated(hISPj7KHQ7.isEmpty(), eyd3oxazgv, z)) {
                        long j = this.requested.get();
                        long j2 = 0;
                        while (true) {
                            if (!checkTerminated(hISPj7KHQ7.peek() == null, eyd3oxazgv, z)) {
                                if (j != j2) {
                                    hISPj7KHQ7.poll();
                                    eyd3oxazgv.onNext(hISPj7KHQ7.poll());
                                    j2++;
                                } else if (j2 != 0) {
                                    C4651Wja3o2vx62.OoooO(this.requested, j2);
                                }
                            } else {
                                return;
                            }
                        }
                    } else {
                        return;
                    }
                }
                i = addAndGet(-i);
            } while (i != 0);
        }
    }

    public void onComplete() {
        C7793OooOOO oooOOO = this.scheduler;
        TimeUnit timeUnit = this.unit;
        oooOOO.getClass();
        trim(C7793OooOOO.HISPj7KHQ7(timeUnit), this.queue);
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        if (this.delayError) {
            C7793OooOOO oooOOO = this.scheduler;
            TimeUnit timeUnit = this.unit;
            oooOOO.getClass();
            trim(C7793OooOOO.HISPj7KHQ7(timeUnit), this.queue);
        }
        this.error = th;
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
        C7793OooOOO oooOOO = this.scheduler;
        TimeUnit timeUnit = this.unit;
        oooOOO.getClass();
        long HISPj7KHQ7 = C7793OooOOO.HISPj7KHQ7(timeUnit);
        hISPj7KHQ7.HISPj7KHQ7(Long.valueOf(HISPj7KHQ7), t);
        trim(HISPj7KHQ7, hISPj7KHQ7);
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
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            drain();
        }
    }

    public void trim(long j, C7960HISPj7KHQ7 hISPj7KHQ7) {
        long j2;
        long j3;
        C7960HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        long j4 = this.time;
        long j5 = this.count;
        boolean z = j5 == Long.MAX_VALUE;
        while (!hISPj7KHQ7.isEmpty()) {
            if (((Long) hISPj7KHQ7.peek()).longValue() >= j - j4) {
                if (!z) {
                    AtomicLong atomicLong = hISPj7KHQ72.o0000o0;
                    long j6 = atomicLong.get();
                    while (true) {
                        j2 = hISPj7KHQ72.o0000OO0.get();
                        j3 = atomicLong.get();
                        if (j6 == j3) {
                            break;
                        }
                        j6 = j3;
                    }
                    if (((long) (((int) (j2 - j3)) >> 1)) <= j5) {
                        return;
                    }
                } else {
                    return;
                }
            }
            hISPj7KHQ7.poll();
            hISPj7KHQ7.poll();
        }
    }
}
