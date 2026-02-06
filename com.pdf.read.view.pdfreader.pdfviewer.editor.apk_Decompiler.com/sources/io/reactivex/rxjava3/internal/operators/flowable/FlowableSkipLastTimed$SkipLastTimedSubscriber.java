package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.OooO0o;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableSkipLastTimed$SkipLastTimedSubscriber<T> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    Throwable error;
    final C8140cWbN6pumKk queue;
    final AtomicLong requested = new AtomicLong();
    final OooO0o scheduler;
    final long time;
    final TimeUnit unit;
    DxDJysLV5r upstream;

    public FlowableSkipLastTimed$SkipLastTimedSubscriber(eyd3OXAZgV eyd3oxazgv, long j, TimeUnit timeUnit, OooO0o oooO0o, int i, boolean z) {
        this.downstream = eyd3oxazgv;
        this.time = j;
        this.unit = timeUnit;
        this.queue = new C8140cWbN6pumKk(i);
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
            C8140cWbN6pumKk cwbn6pumkk = this.queue;
            int i = 1;
            while (0 == this.requested.get()) {
                if (0 != 0) {
                    C3595DxDJysLV5r.Oooo0o(this.requested, 0);
                }
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            }
            Long l = (Long) cwbn6pumkk.peek();
            throw null;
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
        throw null;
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
            drain();
        }
    }
}
