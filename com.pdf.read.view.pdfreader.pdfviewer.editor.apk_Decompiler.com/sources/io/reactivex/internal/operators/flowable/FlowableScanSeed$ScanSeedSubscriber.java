package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7870eyd3OXAZgV;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7897R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableScanSeed$ScanSeedSubscriber<T, R> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = -1776795561228106469L;
    final C7870eyd3OXAZgV accumulator;
    volatile boolean cancelled;
    int consumed;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    Throwable error;
    final int limit;
    final int prefetch;
    final C7897R7N8DF4OVS queue;
    final AtomicLong requested = new AtomicLong();
    DxDJysLV5r upstream;
    R value;

    public FlowableScanSeed$ScanSeedSubscriber(eyd3OXAZgV eyd3oxazgv, C7870eyd3OXAZgV eyd3oxazgv2, R r, int i) {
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
            C7897R7N8DF4OVS r7n8df4ovs = this.queue;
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
                        r7n8df4ovs.clear();
                        return;
                    } else {
                        boolean z = this.done;
                        if (!z || (th = this.error) == null) {
                            Object poll = r7n8df4ovs.poll();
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
                            r7n8df4ovs.clear();
                            eyd3oxazgv.onError(th);
                            return;
                        }
                    }
                }
                if (i == 0 && this.done) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        r7n8df4ovs.clear();
                        eyd3oxazgv.onError(th2);
                        return;
                    } else if (r7n8df4ovs.isEmpty()) {
                        eyd3oxazgv.onComplete();
                        return;
                    }
                }
                if (j2 != 0) {
                    C4651Wja3o2vx62.OoooO(this.requested, j2);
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
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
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
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The accumulator returned a null value");
                this.value = apply;
                this.queue.offer(apply);
                drain();
            } catch (Throwable th) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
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
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            drain();
        }
    }
}
