package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableCombineLatest$CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {
    private static final long serialVersionUID = -5082275438355852221L;
    volatile boolean cancelled;
    final C7867SJowARcXwM combiner;
    int completedSources;
    final boolean delayErrors;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    final AtomicReference<Throwable> error;
    final Object[] latest;
    int nonEmptySources;
    boolean outputFused;
    final C7960HISPj7KHQ7 queue;
    final AtomicLong requested;
    final FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] subscribers;

    public FlowableCombineLatest$CombineLatestCoordinator(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, int i, int i2, boolean z) {
        this.downstream = eyd3oxazgv;
        this.combiner = sJowARcXwM;
        FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] flowableCombineLatest$CombineLatestInnerSubscriberArr = new FlowableCombineLatest$CombineLatestInnerSubscriber[i];
        for (int i3 = 0; i3 < i; i3++) {
            flowableCombineLatest$CombineLatestInnerSubscriberArr[i3] = new FlowableCombineLatest$CombineLatestInnerSubscriber<>(this, i3, i2);
        }
        this.subscribers = flowableCombineLatest$CombineLatestInnerSubscriberArr;
        this.latest = new Object[i];
        this.queue = new C7960HISPj7KHQ7(i2);
        this.requested = new AtomicLong();
        this.error = new AtomicReference<>();
        this.delayErrors = z;
    }

    public void cancel() {
        this.cancelled = true;
        cancelAll();
    }

    public void cancelAll() {
        for (FlowableCombineLatest$CombineLatestInnerSubscriber<T> cancel : this.subscribers) {
            cancel.cancel();
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv, C7960HISPj7KHQ7 hISPj7KHQ7) {
        if (this.cancelled) {
            cancelAll();
            hISPj7KHQ7.clear();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!this.delayErrors) {
                Throwable Wja3o2vx62 = HISPj7KHQ7.Wja3o2vx62(this.error);
                if (Wja3o2vx62 != null && Wja3o2vx62 != HISPj7KHQ7.HISPj7KHQ7) {
                    cancelAll();
                    hISPj7KHQ7.clear();
                    eyd3oxazgv.onError(Wja3o2vx62);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    cancelAll();
                    eyd3oxazgv.onComplete();
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                cancelAll();
                Throwable Wja3o2vx622 = HISPj7KHQ7.Wja3o2vx62(this.error);
                if (Wja3o2vx622 == null || Wja3o2vx622 == HISPj7KHQ7.HISPj7KHQ7) {
                    eyd3oxazgv.onComplete();
                } else {
                    eyd3oxazgv.onError(Wja3o2vx622);
                }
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
                drainOutput();
            } else {
                drainAsync();
            }
        }
    }

    public void drainAsync() {
        int i;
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
                Object poll = hISPj7KHQ7.poll();
                boolean z2 = poll == null;
                if (!checkTerminated(z, z2, eyd3oxazgv, hISPj7KHQ7)) {
                    if (z2) {
                        break;
                    }
                    try {
                        Object apply = this.combiner.apply((Object[]) hISPj7KHQ7.poll());
                        C7880Wja3o2vx62.Wja3o2vx62(apply, "The combiner returned a null value");
                        eyd3oxazgv.onNext(apply);
                        ((FlowableCombineLatest$CombineLatestInnerSubscriber) poll).requestOne();
                        j2++;
                    } catch (Throwable th) {
                        DxDJysLV5r.OooOoo0(th);
                        cancelAll();
                        HISPj7KHQ7.HISPj7KHQ7(this.error, th);
                        eyd3oxazgv.onError(HISPj7KHQ7.Wja3o2vx62(this.error));
                        return;
                    }
                } else {
                    return;
                }
            }
            if (i != 0 || !checkTerminated(this.done, hISPj7KHQ7.isEmpty(), eyd3oxazgv, hISPj7KHQ7)) {
                if (!(j2 == 0 || j == Long.MAX_VALUE)) {
                    this.requested.addAndGet(-j2);
                }
                i2 = addAndGet(-i2);
            } else {
                return;
            }
        } while (i2 != 0);
    }

    public void drainOutput() {
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
        int i = 1;
        while (!this.cancelled) {
            Throwable th = this.error.get();
            if (th != null) {
                hISPj7KHQ7.clear();
                eyd3oxazgv.onError(th);
                return;
            }
            boolean z = this.done;
            boolean isEmpty = hISPj7KHQ7.isEmpty();
            if (!isEmpty) {
                eyd3oxazgv.onNext((Object) null);
            }
            if (!z || !isEmpty) {
                i = addAndGet(-i);
                if (i == 0) {
                    return;
                }
            } else {
                eyd3oxazgv.onComplete();
                return;
            }
        }
        hISPj7KHQ7.clear();
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001a, code lost:
        drain();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void innerComplete(int r3) {
        /*
            r2 = this;
            monitor-enter(r2)
            java.lang.Object[] r0 = r2.latest     // Catch:{ all -> 0x0011 }
            r3 = r0[r3]     // Catch:{ all -> 0x0011 }
            r1 = 1
            if (r3 == 0) goto L_0x0017
            int r3 = r2.completedSources     // Catch:{ all -> 0x0011 }
            int r3 = r3 + r1
            int r0 = r0.length     // Catch:{ all -> 0x0011 }
            if (r3 != r0) goto L_0x0013
            r2.done = r1     // Catch:{ all -> 0x0011 }
            goto L_0x0019
        L_0x0011:
            r3 = move-exception
            goto L_0x001e
        L_0x0013:
            r2.completedSources = r3     // Catch:{ all -> 0x0011 }
            monitor-exit(r2)     // Catch:{ all -> 0x0011 }
            return
        L_0x0017:
            r2.done = r1     // Catch:{ all -> 0x0011 }
        L_0x0019:
            monitor-exit(r2)     // Catch:{ all -> 0x0011 }
            r2.drain()
            return
        L_0x001e:
            monitor-exit(r2)     // Catch:{ all -> 0x0011 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableCombineLatest$CombineLatestCoordinator.innerComplete(int):void");
    }

    public void innerError(int i, Throwable th) {
        if (!HISPj7KHQ7.HISPj7KHQ7(this.error, th)) {
            DxDJysLV5r.OooOOo(th);
        } else if (!this.delayErrors) {
            cancelAll();
            this.done = true;
            drain();
        } else {
            innerComplete(i);
        }
    }

    public void innerValue(int i, T t) {
        boolean z;
        synchronized (this) {
            try {
                Object[] objArr = this.latest;
                int i2 = this.nonEmptySources;
                if (objArr[i] == null) {
                    i2++;
                    this.nonEmptySources = i2;
                }
                objArr[i] = t;
                if (objArr.length == i2) {
                    this.queue.HISPj7KHQ7(this.subscribers[i], objArr.clone());
                    z = false;
                } else {
                    z = true;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        if (z) {
            this.subscribers[i].requestOne();
        } else {
            drain();
        }
    }

    public boolean isEmpty() {
        return this.queue.isEmpty();
    }

    public R poll() throws Exception {
        Object poll = this.queue.poll();
        if (poll == null) {
            return null;
        }
        R apply = this.combiner.apply((Object[]) this.queue.poll());
        C7880Wja3o2vx62.Wja3o2vx62(apply, "The combiner returned a null value");
        ((FlowableCombineLatest$CombineLatestInnerSubscriber) poll).requestOne();
        return apply;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            drain();
        }
    }

    public int requestFusion(int i) {
        boolean z = false;
        if ((i & 4) != 0) {
            return 0;
        }
        int i2 = i & 2;
        if (i2 != 0) {
            z = true;
        }
        this.outputFused = z;
        return i2;
    }

    public void subscribe(Wja3o2vx62[] wja3o2vx62Arr, int i) {
        FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] flowableCombineLatest$CombineLatestInnerSubscriberArr = this.subscribers;
        for (int i2 = 0; i2 < i && !this.done && !this.cancelled; i2++) {
            wja3o2vx62Arr[i2].subscribe(flowableCombineLatest$CombineLatestInnerSubscriberArr[i2]);
        }
    }
}
