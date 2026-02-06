package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableCombineLatest$CombineLatestCoordinator<T, R> extends BasicIntQueueSubscription<R> {
    private static final long serialVersionUID = -5082275438355852221L;
    volatile boolean cancelled;
    final SJowARcXwM combiner;
    int completedSources;
    final boolean delayErrors;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    final AtomicThrowable error;
    final Object[] latest;
    int nonEmptySources;
    boolean outputFused;
    final C8140cWbN6pumKk queue;
    final AtomicLong requested;
    final FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] subscribers;

    public FlowableCombineLatest$CombineLatestCoordinator(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, int i, int i2, boolean z) {
        this.downstream = eyd3oxazgv;
        this.combiner = sJowARcXwM;
        FlowableCombineLatest$CombineLatestInnerSubscriber<T>[] flowableCombineLatest$CombineLatestInnerSubscriberArr = new FlowableCombineLatest$CombineLatestInnerSubscriber[i];
        for (int i3 = 0; i3 < i; i3++) {
            flowableCombineLatest$CombineLatestInnerSubscriberArr[i3] = new FlowableCombineLatest$CombineLatestInnerSubscriber<>(this, i3, i2);
        }
        this.subscribers = flowableCombineLatest$CombineLatestInnerSubscriberArr;
        this.latest = new Object[i];
        this.queue = new C8140cWbN6pumKk(i2);
        this.requested = new AtomicLong();
        this.error = new AtomicThrowable();
        this.delayErrors = z;
    }

    public void cancel() {
        this.cancelled = true;
        cancelAll();
        drain();
    }

    public void cancelAll() {
        for (FlowableCombineLatest$CombineLatestInnerSubscriber<T> cancel : this.subscribers) {
            cancel.cancel();
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv, C8140cWbN6pumKk cwbn6pumkk) {
        if (this.cancelled) {
            cancelAll();
            cwbn6pumkk.clear();
            this.error.tryTerminateAndReport();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!this.delayErrors) {
                Throwable eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(this.error);
                if (eyd3OXAZgV != null && eyd3OXAZgV != HISPj7KHQ7.HISPj7KHQ7) {
                    cancelAll();
                    cwbn6pumkk.clear();
                    eyd3oxazgv.onError(eyd3OXAZgV);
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
                this.error.tryTerminateConsumer(eyd3oxazgv);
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
        C8140cWbN6pumKk cwbn6pumkk = this.queue;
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
                Object poll = cwbn6pumkk.poll();
                boolean z2 = poll == null;
                if (!checkTerminated(z, z2, eyd3oxazgv, cwbn6pumkk)) {
                    if (z2) {
                        break;
                    }
                    try {
                        Object apply = this.combiner.apply((Object[]) cwbn6pumkk.poll());
                        Objects.requireNonNull(apply, "The combiner returned a null value");
                        eyd3oxazgv.onNext(apply);
                        ((FlowableCombineLatest$CombineLatestInnerSubscriber) poll).requestOne();
                        j2++;
                    } catch (Throwable th) {
                        C3607eyd3OXAZgV.Oooo0OO(th);
                        cancelAll();
                        HISPj7KHQ7.HISPj7KHQ7(this.error, th);
                        eyd3oxazgv.onError(HISPj7KHQ7.eyd3OXAZgV(this.error));
                        return;
                    }
                } else {
                    return;
                }
            }
            if (i != 0 || !checkTerminated(this.done, cwbn6pumkk.isEmpty(), eyd3oxazgv, cwbn6pumkk)) {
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
        C8140cWbN6pumKk cwbn6pumkk = this.queue;
        int i = 1;
        while (!this.cancelled) {
            Throwable th = (Throwable) this.error.get();
            if (th != null) {
                cwbn6pumkk.clear();
                eyd3oxazgv.onError(th);
                return;
            }
            boolean z = this.done;
            boolean isEmpty = cwbn6pumkk.isEmpty();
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
        cwbn6pumkk.clear();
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
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.FlowableCombineLatest$CombineLatestCoordinator.innerComplete(int):void");
    }

    public void innerError(int i, Throwable th) {
        if (!HISPj7KHQ7.HISPj7KHQ7(this.error, th)) {
            C8252OooO0OO.OooOo00(th);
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

    public R poll() throws Throwable {
        Object poll = this.queue.poll();
        if (poll == null) {
            return null;
        }
        R apply = this.combiner.apply((Object[]) this.queue.poll());
        Objects.requireNonNull(apply, "The combiner returned a null value");
        ((FlowableCombineLatest$CombineLatestInnerSubscriber) poll).requestOne();
        return apply;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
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
