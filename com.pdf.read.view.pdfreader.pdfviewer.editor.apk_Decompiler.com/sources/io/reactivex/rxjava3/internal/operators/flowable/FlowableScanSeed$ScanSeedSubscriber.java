package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O00.C8096eyd3OXAZgV;
import oOOO0O0O.oO0o0o0.C8135BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableScanSeed$ScanSeedSubscriber<T, R> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -1776795561228106469L;
    final C8096eyd3OXAZgV accumulator;
    volatile boolean cancelled;
    int consumed;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    Throwable error;
    final int limit;
    final int prefetch;
    final C8135BsUTWEAMAI queue;
    final AtomicLong requested = new AtomicLong();
    DxDJysLV5r upstream;
    R value;

    public FlowableScanSeed$ScanSeedSubscriber(eyd3OXAZgV eyd3oxazgv, C8096eyd3OXAZgV eyd3oxazgv2, R r, int i) {
        this.downstream = eyd3oxazgv;
        this.accumulator = eyd3oxazgv2;
        this.value = r;
        this.prefetch = i;
        this.limit = i - (i >> 2);
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(i);
        this.queue = spscArrayQueue;
        spscArrayQueue.offer(r);
    }

    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        int i;
        Throwable th;
        if (getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
            int i2 = this.limit;
            int i3 = this.consumed;
            int i4 = 1;
            do {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    } else if (this.cancelled) {
                        bsUTWEAMAI.clear();
                        return;
                    } else {
                        boolean z = this.done;
                        if (!z || (th = this.error) == null) {
                            Object poll = bsUTWEAMAI.poll();
                            boolean z2 = poll == null;
                            if (z && z2) {
                                eyd3oxazgv.onComplete();
                                return;
                            } else if (z2) {
                                break;
                            } else {
                                eyd3oxazgv.onNext(poll);
                                j2++;
                                i3++;
                                if (i3 == i2) {
                                    this.upstream.request((long) i2);
                                    i3 = 0;
                                }
                            }
                        } else {
                            bsUTWEAMAI.clear();
                            eyd3oxazgv.onError(th);
                            return;
                        }
                    }
                }
                if (i == 0 && this.done) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        bsUTWEAMAI.clear();
                        eyd3oxazgv.onError(th2);
                        return;
                    } else if (bsUTWEAMAI.isEmpty()) {
                        eyd3oxazgv.onComplete();
                        return;
                    }
                }
                if (j2 != 0) {
                    C3595DxDJysLV5r.Oooo0o(this.requested, j2);
                }
                this.consumed = i3;
                i4 = addAndGet(-i4);
            } while (i4 != 0);
        }
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            drain();
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        this.error = th;
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        if (!this.done) {
            try {
                R apply = this.accumulator.apply(this.value, t);
                Objects.requireNonNull(apply, "The accumulator returned a null value");
                this.value = apply;
                this.queue.offer(apply);
                drain();
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                this.upstream.cancel();
                onError(th);
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request((long) (this.prefetch - 1));
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            drain();
        }
    }
}
