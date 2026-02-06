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

final class FlowableTakeLastTimed$TakeLastTimedSubscriber<T> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -5677354903406201275L;
    volatile boolean cancelled;
    final long count;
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

    public FlowableTakeLastTimed$TakeLastTimedSubscriber(eyd3OXAZgV eyd3oxazgv, long j, long j2, TimeUnit timeUnit, OooO0o oooO0o, int i, boolean z) {
        this.downstream = eyd3oxazgv;
        this.count = j;
        this.time = j2;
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
            C8140cWbN6pumKk cwbn6pumkk = this.queue;
            boolean z = this.delayError;
            int i = 1;
            do {
                if (this.done) {
                    if (!checkTerminated(cwbn6pumkk.isEmpty(), eyd3oxazgv, z)) {
                        long j = this.requested.get();
                        long j2 = 0;
                        while (true) {
                            if (!checkTerminated(cwbn6pumkk.peek() == null, eyd3oxazgv, z)) {
                                if (j != j2) {
                                    cwbn6pumkk.poll();
                                    eyd3oxazgv.onNext(cwbn6pumkk.poll());
                                    j2++;
                                } else if (j2 != 0) {
                                    C3595DxDJysLV5r.Oooo0o(this.requested, j2);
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
        throw null;
    }

    public void onError(Throwable th) {
        if (!this.delayError) {
            this.error = th;
            this.done = true;
            drain();
            return;
        }
        throw null;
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

    public void trim(long j, C8140cWbN6pumKk cwbn6pumkk) {
        long j2;
        long j3;
        C8140cWbN6pumKk cwbn6pumkk2 = cwbn6pumkk;
        long j4 = this.time;
        long j5 = this.count;
        boolean z = j5 == Long.MAX_VALUE;
        while (!cwbn6pumkk.isEmpty()) {
            if (((Long) cwbn6pumkk.peek()).longValue() >= j - j4) {
                if (!z) {
                    AtomicLong atomicLong = cwbn6pumkk2.o0000o0;
                    long j6 = atomicLong.get();
                    while (true) {
                        j2 = cwbn6pumkk2.o0000OO0.get();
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
            cwbn6pumkk.poll();
            cwbn6pumkk.poll();
        }
    }
}
