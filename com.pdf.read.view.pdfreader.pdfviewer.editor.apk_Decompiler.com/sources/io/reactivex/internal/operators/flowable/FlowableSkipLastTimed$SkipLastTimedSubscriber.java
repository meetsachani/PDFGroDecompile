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

final class FlowableSkipLastTimed$SkipLastTimedSubscriber<T> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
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

    public FlowableSkipLastTimed$SkipLastTimedSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, C7793OooOOO oooOOO, int i, boolean z) {
        this.downstream = eyd3oxazgv;
        this.time = j;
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

    public boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv, boolean z3) {
        if (this.cancelled) {
            this.queue.clear();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable th = this.error;
                if (th != null) {
                    this.queue.clear();
                    eyd3oxazgv.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    eyd3oxazgv.onComplete();
                    return true;
                }
            } else if (!z2) {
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
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            boolean z = this.delayError;
            TimeUnit timeUnit = this.unit;
            C7793OooOOO oooOOO = this.scheduler;
            long j = this.time;
            int i = 1;
            do {
                long j2 = this.requested.get();
                long j3 = 0;
                while (j3 != j2) {
                    boolean z2 = this.done;
                    Long l = (Long) hISPj7KHQ7.peek();
                    boolean z3 = l == null;
                    oooOOO.getClass();
                    boolean z4 = (z3 || l.longValue() <= C7793OooOOO.HISPj7KHQ7(timeUnit) - j) ? z3 : true;
                    if (!checkTerminated(z2, z4, eyd3oxazgv, z)) {
                        if (z4) {
                            break;
                        }
                        hISPj7KHQ7.poll();
                        eyd3oxazgv.onNext(hISPj7KHQ7.poll());
                        j3++;
                    } else {
                        return;
                    }
                }
                if (j3 != 0) {
                    C4651Wja3o2vx62.OoooO(this.requested, j3);
                }
                i = addAndGet(-i);
            } while (i != 0);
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
        C7793OooOOO oooOOO = this.scheduler;
        TimeUnit timeUnit = this.unit;
        oooOOO.getClass();
        this.queue.HISPj7KHQ7(Long.valueOf(C7793OooOOO.HISPj7KHQ7(timeUnit)), t);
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
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            drain();
        }
    }
}
