package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOo.C7813Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

public final class FlowableGroupBy$GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<C7813Wja3o2vx62> implements C7800SJowARcXwM {
    static final Object NULL_KEY = new Object();
    private static final long serialVersionUID = -3688291656102519502L;
    final int bufferSize;
    final AtomicBoolean cancelled = new AtomicBoolean();
    final boolean delayError;
    boolean done;
    final eyd3OXAZgV downstream;
    Throwable error;
    final Queue<OyIbF7L6XB> evictedGroups;
    volatile boolean finished;
    final AtomicInteger groupCount = new AtomicInteger(1);
    final Map<Object, OyIbF7L6XB> groups;
    final C7867SJowARcXwM keySelector;
    boolean outputFused;
    final C7960HISPj7KHQ7 queue;
    final AtomicLong requested = new AtomicLong();
    DxDJysLV5r upstream;
    final C7867SJowARcXwM valueSelector;

    public FlowableGroupBy$GroupBySubscriber(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, C7867SJowARcXwM sJowARcXwM2, int i, boolean z, Map<Object, OyIbF7L6XB> map, Queue<OyIbF7L6XB> queue2) {
        this.downstream = eyd3oxazgv;
        this.keySelector = sJowARcXwM;
        this.valueSelector = sJowARcXwM2;
        this.bufferSize = i;
        this.delayError = z;
        this.groups = map;
        this.evictedGroups = queue2;
        this.queue = new C7960HISPj7KHQ7(i);
    }

    private void completeEvictions() {
        if (this.evictedGroups != null) {
            int i = 0;
            while (true) {
                OyIbF7L6XB poll = this.evictedGroups.poll();
                if (poll == null) {
                    break;
                }
                poll.o0000OOO.onComplete();
                i++;
            }
            if (i != 0) {
                this.groupCount.addAndGet(-i);
            }
        }
    }

    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            completeEvictions();
            if (this.groupCount.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv, C7960HISPj7KHQ7 hISPj7KHQ7) {
        if (this.cancelled.get()) {
            hISPj7KHQ7.clear();
            return true;
        } else if (this.delayError) {
            if (!z || !z2) {
                return false;
            }
            Throwable th = this.error;
            if (th != null) {
                eyd3oxazgv.onError(th);
            } else {
                eyd3oxazgv.onComplete();
            }
            return true;
        } else if (!z) {
            return false;
        } else {
            Throwable th2 = this.error;
            if (th2 != null) {
                hISPj7KHQ7.clear();
                eyd3oxazgv.onError(th2);
                return true;
            } else if (!z2) {
                return false;
            } else {
                eyd3oxazgv.onComplete();
                return true;
            }
        }
    }

    public void clear() {
        this.queue.clear();
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }
    }

    public void drainFused() {
        Throwable th;
        C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        int i = 1;
        while (!this.cancelled.get()) {
            boolean z = this.finished;
            if (!z || this.delayError || (th = this.error) == null) {
                eyd3oxazgv.onNext((Object) null);
                if (z) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        eyd3oxazgv.onError(th2);
                        return;
                    } else {
                        eyd3oxazgv.onComplete();
                        return;
                    }
                } else {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                }
            } else {
                hISPj7KHQ7.clear();
                eyd3oxazgv.onError(th);
                return;
            }
        }
    }

    public void drainNormal() {
        int i;
        C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        int i2 = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (true) {
                i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                if (i == 0) {
                    break;
                }
                boolean z = this.finished;
                C7813Wja3o2vx62 wja3o2vx62 = (C7813Wja3o2vx62) hISPj7KHQ7.poll();
                boolean z2 = wja3o2vx62 == null;
                if (!checkTerminated(z, z2, eyd3oxazgv, hISPj7KHQ7)) {
                    if (z2) {
                        break;
                    }
                    eyd3oxazgv.onNext(wja3o2vx62);
                    j2++;
                } else {
                    return;
                }
            }
            if (i != 0 || !checkTerminated(this.finished, hISPj7KHQ7.isEmpty(), eyd3oxazgv, hISPj7KHQ7)) {
                if (j2 != 0) {
                    if (j != Long.MAX_VALUE) {
                        this.requested.addAndGet(-j2);
                    }
                    this.upstream.request(j2);
                }
                i2 = addAndGet(-i2);
            } else {
                return;
            }
        } while (i2 != 0);
    }

    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    public void onComplete() {
        if (!this.done) {
            for (OyIbF7L6XB oyIbF7L6XB : this.groups.values()) {
                oyIbF7L6XB.o0000OOO.onComplete();
            }
            this.groups.clear();
            Queue<OyIbF7L6XB> queue2 = this.evictedGroups;
            if (queue2 != null) {
                queue2.clear();
            }
            this.done = true;
            this.finished = true;
            drain();
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
            return;
        }
        this.done = true;
        for (OyIbF7L6XB oyIbF7L6XB : this.groups.values()) {
            oyIbF7L6XB.o0000OOO.onError(th);
        }
        this.groups.clear();
        Queue<OyIbF7L6XB> queue2 = this.evictedGroups;
        if (queue2 != null) {
            queue2.clear();
        }
        this.error = th;
        this.finished = true;
        drain();
    }

    public void onNext(T t) {
        boolean z;
        if (!this.done) {
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            try {
                Object apply = this.keySelector.apply(t);
                Object obj = apply != null ? apply : NULL_KEY;
                OyIbF7L6XB oyIbF7L6XB = this.groups.get(obj);
                if (oyIbF7L6XB != null) {
                    z = false;
                } else if (!this.cancelled.get()) {
                    int i = this.bufferSize;
                    boolean z2 = this.delayError;
                    int i2 = OyIbF7L6XB.o0000OOo;
                    oyIbF7L6XB = new OyIbF7L6XB(apply, new FlowableGroupBy$State(i, this, apply, z2));
                    this.groups.put(obj, oyIbF7L6XB);
                    this.groupCount.getAndIncrement();
                    z = true;
                } else {
                    return;
                }
                try {
                    Object apply2 = this.valueSelector.apply(t);
                    C7880Wja3o2vx62.Wja3o2vx62(apply2, "The valueSelector returned null");
                    oyIbF7L6XB.o0000OOO.onNext(apply2);
                    completeEvictions();
                    if (z) {
                        hISPj7KHQ7.offer(oyIbF7L6XB);
                        drain();
                    }
                } catch (Throwable th) {
                    oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                    this.upstream.cancel();
                    onError(th);
                }
            } catch (Throwable th2) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th2);
                this.upstream.cancel();
                onError(th2);
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request((long) this.bufferSize);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            drain();
        }
    }

    public int requestFusion(int i) {
        if ((i & 2) == 0) {
            return 0;
        }
        this.outputFused = true;
        return 2;
    }

    public C7813Wja3o2vx62 poll() {
        return (C7813Wja3o2vx62) this.queue.poll();
    }

    public void cancel(K k) {
        if (k == null) {
            k = NULL_KEY;
        }
        this.groups.remove(k);
        if (this.groupCount.decrementAndGet() == 0) {
            this.upstream.cancel();
            if (!this.outputFused && getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }
}
