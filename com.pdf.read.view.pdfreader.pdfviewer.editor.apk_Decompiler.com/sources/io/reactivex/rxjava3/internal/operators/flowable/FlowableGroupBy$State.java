package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.EmptySubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableGroupBy$State<T, K> extends BasicIntQueueSubscription<T> implements Wja3o2vx62 {
    static final int ABANDONED = 2;
    static final int ABANDONED_HAS_SUBSCRIBER = 3;
    static final int FRESH = 0;
    static final int HAS_SUBSCRIBER = 1;
    private static final long serialVersionUID = -3852313036005250360L;
    final AtomicReference<eyd3OXAZgV> actual = new AtomicReference<>();
    final AtomicBoolean cancelled = new AtomicBoolean();
    final boolean delayError;
    volatile boolean done;
    Throwable error;
    final AtomicBoolean evictOnce = new AtomicBoolean();
    final K key;
    final AtomicInteger once = new AtomicInteger();
    boolean outputFused;
    final FlowableGroupBy$GroupBySubscriber<?, K, T> parent;
    int produced;
    final C8140cWbN6pumKk queue;
    final AtomicLong requested = new AtomicLong();

    public FlowableGroupBy$State(int i, FlowableGroupBy$GroupBySubscriber<?, K, T> flowableGroupBy$GroupBySubscriber, K k, boolean z) {
        this.queue = new C8140cWbN6pumKk(i);
        this.parent = flowableGroupBy$GroupBySubscriber;
        this.key = k;
        this.delayError = z;
    }

    public void cancel() {
        if (this.cancelled.compareAndSet(false, true)) {
            cancelParent();
            drain();
        }
    }

    public void cancelParent() {
        if ((this.once.get() & 2) == 0 && this.evictOnce.compareAndSet(false, true)) {
            this.parent.cancel(this.key);
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv, boolean z3, long j, boolean z4) {
        if (this.cancelled.get()) {
            cleanupQueue(j, z4);
            return true;
        } else if (!z) {
            return false;
        } else {
            if (!z3) {
                Throwable th = this.error;
                if (th != null) {
                    this.queue.clear();
                    this.cancelled.lazySet(true);
                    eyd3oxazgv.onError(th);
                    return true;
                } else if (!z2) {
                    return false;
                } else {
                    this.cancelled.lazySet(true);
                    eyd3oxazgv.onComplete();
                    replenishParent(j, z4);
                    return true;
                }
            } else if (!z2) {
                return false;
            } else {
                this.cancelled.lazySet(true);
                Throwable th2 = this.error;
                if (th2 != null) {
                    eyd3oxazgv.onError(th2);
                } else {
                    eyd3oxazgv.onComplete();
                    replenishParent(j, z4);
                }
                return true;
            }
        }
    }

    public void cleanupQueue(long j, boolean z) {
        while (this.queue.poll() != null) {
            j++;
        }
        replenishParent(j, z);
    }

    public void clear() {
        C8140cWbN6pumKk cwbn6pumkk = this.queue;
        while (cwbn6pumkk.poll() != null) {
            this.produced++;
        }
        tryReplenish();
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
        C8140cWbN6pumKk cwbn6pumkk = this.queue;
        eyd3OXAZgV eyd3oxazgv = this.actual.get();
        int i = 1;
        while (true) {
            if (eyd3oxazgv != null) {
                if (!this.cancelled.get()) {
                    boolean z = this.done;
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
                        }
                    } else {
                        cwbn6pumkk.clear();
                        eyd3oxazgv.onError(th);
                        return;
                    }
                } else {
                    return;
                }
            }
            i = addAndGet(-i);
            if (i != 0) {
                if (eyd3oxazgv == null) {
                    eyd3oxazgv = this.actual.get();
                }
            } else {
                return;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0066, code lost:
        if (r18 != 0) goto L_0x007f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0068, code lost:
        r21 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0079, code lost:
        if (checkTerminated(r8.done, r9.isEmpty(), r13, r10, r5, false) == false) goto L_0x007c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x007c, code lost:
        r3 = r21;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007f, code lost:
        r3 = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0082, code lost:
        if (r3 == r23) goto L_0x008c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0084, code lost:
        oOOO0O0O.o0O000oo.C3595DxDJysLV5r.Oooo0o(r8.requested, r3);
        requestParent(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0012, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void drainNormal() {
        /*
            r25 = this;
            r8 = r25
            oOOO0O0O.oO0o0o0.cWbN6pumKk r9 = r8.queue
            boolean r10 = r8.delayError
            java.util.concurrent.atomic.AtomicReference<oOOO0O0O.oOOOOOoo.eyd3OXAZgV> r0 = r8.actual
            java.lang.Object r0 = r0.get()
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r0 = (oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r0
            java.util.concurrent.atomic.AtomicBoolean r11 = r8.cancelled
            r13 = r0
            r14 = 1
        L_0x0012:
            boolean r0 = r11.get()
            r15 = 0
            r5 = 0
            if (r0 == 0) goto L_0x0020
            r8.cleanupQueue(r5, r15)
            goto L_0x008c
        L_0x0020:
            if (r13 == 0) goto L_0x008c
            java.util.concurrent.atomic.AtomicLong r0 = r8.requested
            long r16 = r0.get()
            r3 = r5
        L_0x0029:
            int r18 = (r3 > r16 ? 1 : (r3 == r16 ? 0 : -1))
            if (r18 == 0) goto L_0x0063
            boolean r1 = r8.done
            java.lang.Object r7 = r9.poll()
            if (r7 != 0) goto L_0x0038
            r19 = 1
            goto L_0x003a
        L_0x0038:
            r19 = r15
        L_0x003a:
            r20 = r19 ^ 1
            r0 = r25
            r2 = r19
            r21 = r3
            r3 = r13
            r4 = r10
            r23 = r5
            r5 = r21
            r12 = r7
            r7 = r20
            boolean r0 = r0.checkTerminated(r1, r2, r3, r4, r5, r7)
            if (r0 == 0) goto L_0x0052
            goto L_0x0012
        L_0x0052:
            if (r19 == 0) goto L_0x0057
            r5 = r21
            goto L_0x0066
        L_0x0057:
            r13.onNext(r12)
            r0 = 1
            r5 = r21
            long r3 = r5 + r0
            r5 = r23
            goto L_0x0029
        L_0x0063:
            r23 = r5
            r5 = r3
        L_0x0066:
            if (r18 != 0) goto L_0x007f
            boolean r1 = r8.done
            boolean r2 = r9.isEmpty()
            r7 = 0
            r0 = r25
            r3 = r13
            r4 = r10
            r21 = r5
            boolean r0 = r0.checkTerminated(r1, r2, r3, r4, r5, r7)
            if (r0 == 0) goto L_0x007c
            goto L_0x0012
        L_0x007c:
            r3 = r21
            goto L_0x0080
        L_0x007f:
            r3 = r5
        L_0x0080:
            int r0 = (r3 > r23 ? 1 : (r3 == r23 ? 0 : -1))
            if (r0 == 0) goto L_0x008c
            java.util.concurrent.atomic.AtomicLong r0 = r8.requested
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.Oooo0o(r0, r3)
            r8.requestParent(r3)
        L_0x008c:
            int r0 = -r14
            int r14 = r8.addAndGet(r0)
            if (r14 != 0) goto L_0x0094
            return
        L_0x0094:
            if (r13 != 0) goto L_0x0012
            java.util.concurrent.atomic.AtomicReference<oOOO0O0O.oOOOOOoo.eyd3OXAZgV> r0 = r8.actual
            java.lang.Object r0 = r0.get()
            r13 = r0
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r13 = (oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r13
            goto L_0x0012
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.FlowableGroupBy$State.drainNormal():void");
    }

    public boolean isEmpty() {
        if (this.queue.isEmpty()) {
            tryReplenish();
            return true;
        }
        tryReplenish();
        return false;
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
        this.queue.offer(t);
        drain();
    }

    public T poll() {
        T poll = this.queue.poll();
        if (poll != null) {
            this.produced++;
            return poll;
        }
        tryReplenish();
        return null;
    }

    public void replenishParent(long j, boolean z) {
        if (z) {
            j++;
        }
        if (j != 0) {
            requestParent(j);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            drain();
        }
    }

    public int requestFusion(int i) {
        return 0;
    }

    public void requestParent(long j) {
        if ((this.once.get() & 2) == 0) {
            this.parent.requestGroup(j);
        }
    }

    public void subscribe(eyd3OXAZgV eyd3oxazgv) {
        int i;
        do {
            i = this.once.get();
            if ((i & 1) != 0) {
                EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), eyd3oxazgv);
                return;
            }
        } while (!this.once.compareAndSet(i, i | 1));
        eyd3oxazgv.onSubscribe(this);
        this.actual.lazySet(eyd3oxazgv);
        if (this.cancelled.get()) {
            this.actual.lazySet((Object) null);
        } else {
            drain();
        }
    }

    public boolean tryAbandon() {
        return this.once.get() == 0 && this.once.compareAndSet(0, 2);
    }

    public boolean tryComplete() {
        boolean compareAndSet = this.evictOnce.compareAndSet(false, true);
        this.done = true;
        drain();
        return compareAndSet;
    }

    public void tryReplenish() {
        int i = this.produced;
        if (i != 0) {
            this.produced = 0;
            requestParent((long) i);
        }
    }
}
