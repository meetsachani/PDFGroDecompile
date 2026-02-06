package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.HISPj7KHQ7;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableWindow$WindowOverlapSubscriber<T> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r, Runnable {
    private static final long serialVersionUID = 2428527070996323976L;
    final int bufferSize;
    volatile boolean cancelled;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    Throwable error;
    final AtomicBoolean firstRequest = new AtomicBoolean();
    long index;
    final AtomicBoolean once = new AtomicBoolean();
    long produced;
    final C7960HISPj7KHQ7 queue;
    final AtomicLong requested = new AtomicLong();
    final long size;
    final long skip;
    DxDJysLV5r upstream;
    final ArrayDeque<HISPj7KHQ7> windows = new ArrayDeque<>();
    final AtomicInteger wip = new AtomicInteger();

    public FlowableWindow$WindowOverlapSubscriber(eyd3OXAZgV eyd3oxazgv, long j, long j2, int i) {
        super(1);
        this.downstream = eyd3oxazgv;
        this.size = j;
        this.skip = j2;
        this.queue = new C7960HISPj7KHQ7(i);
        this.bufferSize = i;
    }

    public void cancel() {
        this.cancelled = true;
        if (this.once.compareAndSet(false, true)) {
            run();
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv, C7960HISPj7KHQ7 hISPj7KHQ7) {
        if (this.cancelled) {
            hISPj7KHQ7.clear();
            return true;
        } else if (!z) {
            return false;
        } else {
            Throwable th = this.error;
            if (th != null) {
                hISPj7KHQ7.clear();
                eyd3oxazgv.onError(th);
                return true;
            } else if (!z2) {
                return false;
            } else {
                eyd3oxazgv.onComplete();
                return true;
            }
        }
    }

    public void drain() {
        int i;
        if (this.wip.getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            int i2 = 1;
            do {
                long j = this.requested.get();
                long j2 = 0;
                while (true) {
                    i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                    if (i == 0) {
                        break;
                    }
                    boolean z = this.done;
                    HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) hISPj7KHQ7.poll();
                    boolean z2 = hISPj7KHQ72 == null;
                    if (!checkTerminated(z, z2, eyd3oxazgv, hISPj7KHQ7)) {
                        if (z2) {
                            break;
                        }
                        eyd3oxazgv.onNext(hISPj7KHQ72);
                        j2++;
                    } else {
                        return;
                    }
                }
                if (i != 0 || !checkTerminated(this.done, hISPj7KHQ7.isEmpty(), eyd3oxazgv, hISPj7KHQ7)) {
                    if (!(j2 == 0 || j == Long.MAX_VALUE)) {
                        this.requested.addAndGet(-j2);
                    }
                    i2 = this.wip.addAndGet(-i2);
                } else {
                    return;
                }
            } while (i2 != 0);
        }
    }

    public void onComplete() {
        if (!this.done) {
            Iterator<HISPj7KHQ7> it2 = this.windows.iterator();
            while (it2.hasNext()) {
                it2.next().onComplete();
            }
            this.windows.clear();
            this.done = true;
            drain();
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            return;
        }
        Iterator<HISPj7KHQ7> it2 = this.windows.iterator();
        while (it2.hasNext()) {
            it2.next().onError(th);
        }
        this.windows.clear();
        this.error = th;
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        if (!this.done) {
            long j = this.index;
            if (j == 0 && !this.cancelled) {
                getAndIncrement();
                HISPj7KHQ7 R7N8DF4OVS = HISPj7KHQ7.R7N8DF4OVS(this.bufferSize, this);
                this.windows.offer(R7N8DF4OVS);
                this.queue.offer(R7N8DF4OVS);
                drain();
            }
            long j2 = j + 1;
            Iterator<HISPj7KHQ7> it2 = this.windows.iterator();
            while (it2.hasNext()) {
                it2.next().onNext(t);
            }
            long j3 = this.produced + 1;
            if (j3 == this.size) {
                this.produced = j3 - this.skip;
                oOOO0O0O.oOOOOOoo.HISPj7KHQ7 poll = this.windows.poll();
                if (poll != null) {
                    poll.onComplete();
                }
            } else {
                this.produced = j3;
            }
            if (j2 == this.skip) {
                this.index = 0;
            } else {
                this.index = j2;
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            if (this.firstRequest.get() || !this.firstRequest.compareAndSet(false, true)) {
                this.upstream.request(C4651Wja3o2vx62.Oooo0oO(this.skip, j));
            } else {
                this.upstream.request(C4651Wja3o2vx62.OooO00o(this.size, C4651Wja3o2vx62.Oooo0oO(this.skip, j - 1)));
            }
            drain();
        }
    }

    public void run() {
        if (decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}
