package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7897R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableMergeWithMaybe$MergeWithObserver<T> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r {
    static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
    static final int OTHER_STATE_HAS_VALUE = 1;
    private static final long serialVersionUID = -4592979584110982903L;
    volatile boolean cancelled;
    int consumed;
    final eyd3OXAZgV downstream;
    long emitted;
    final AtomicThrowable error = new AtomicThrowable();
    final int limit;
    volatile boolean mainDone;
    final AtomicReference<DxDJysLV5r> mainSubscription = new AtomicReference<>();
    final OtherObserver<T> otherObserver = new OtherObserver<>(this);
    volatile int otherState;
    final int prefetch;
    volatile C7897R7N8DF4OVS queue;
    final AtomicLong requested = new AtomicLong();
    T singleItem;

    public static final class OtherObserver<T> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0 {
        private static final long serialVersionUID = -2935427570954647017L;
        final FlowableMergeWithMaybe$MergeWithObserver<T> parent;

        public OtherObserver(FlowableMergeWithMaybe$MergeWithObserver<T> flowableMergeWithMaybe$MergeWithObserver) {
            this.parent = flowableMergeWithMaybe$MergeWithObserver;
        }

        public void onComplete() {
            this.parent.otherComplete();
        }

        public void onError(Throwable th) {
            this.parent.otherError(th);
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }

        public void onSuccess(T t) {
            this.parent.otherSuccess(t);
        }
    }

    public FlowableMergeWithMaybe$MergeWithObserver(eyd3OXAZgV eyd3oxazgv) {
        this.downstream = eyd3oxazgv;
        int i = C7778BsUTWEAMAI.o0000OO0;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    public void cancel() {
        this.cancelled = true;
        SubscriptionHelper.cancel(this.mainSubscription);
        DisposableHelper.dispose(this.otherObserver);
        if (getAndIncrement() == 0) {
            this.queue = null;
            this.singleItem = null;
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        int i;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        long j = this.emitted;
        int i2 = this.consumed;
        int i3 = this.limit;
        int i4 = 1;
        int i5 = 1;
        while (true) {
            long j2 = this.requested.get();
            while (true) {
                i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                if (i == 0) {
                    break;
                } else if (this.cancelled) {
                    this.singleItem = null;
                    this.queue = null;
                    return;
                } else if (this.error.get() != null) {
                    this.singleItem = null;
                    this.queue = null;
                    eyd3oxazgv.onError(this.error.terminate());
                    return;
                } else {
                    int i6 = this.otherState;
                    if (i6 == i4) {
                        T t = this.singleItem;
                        this.singleItem = null;
                        this.otherState = 2;
                        eyd3oxazgv.onNext(t);
                        j++;
                    } else {
                        boolean z = this.mainDone;
                        C7897R7N8DF4OVS r7n8df4ovs = this.queue;
                        Object poll = r7n8df4ovs != null ? r7n8df4ovs.poll() : null;
                        boolean z2 = poll == null;
                        if (z && z2 && i6 == 2) {
                            this.queue = null;
                            eyd3oxazgv.onComplete();
                            return;
                        } else if (z2) {
                            break;
                        } else {
                            eyd3oxazgv.onNext(poll);
                            j++;
                            i2++;
                            if (i2 == i3) {
                                this.mainSubscription.get().request((long) i3);
                                i2 = 0;
                            }
                            i4 = 1;
                        }
                    }
                }
            }
            if (i == 0) {
                if (this.cancelled) {
                    this.singleItem = null;
                    this.queue = null;
                    return;
                } else if (this.error.get() != null) {
                    this.singleItem = null;
                    this.queue = null;
                    eyd3oxazgv.onError(this.error.terminate());
                    return;
                } else {
                    boolean z3 = this.mainDone;
                    C7897R7N8DF4OVS r7n8df4ovs2 = this.queue;
                    boolean z4 = r7n8df4ovs2 == null || r7n8df4ovs2.isEmpty();
                    if (z3 && z4 && this.otherState == 2) {
                        this.queue = null;
                        eyd3oxazgv.onComplete();
                        return;
                    }
                }
            }
            this.emitted = j;
            this.consumed = i2;
            i5 = addAndGet(-i5);
            if (i5 != 0) {
                i4 = 1;
            } else {
                return;
            }
        }
    }

    public C7897R7N8DF4OVS getOrCreateQueue() {
        C7897R7N8DF4OVS r7n8df4ovs = this.queue;
        if (r7n8df4ovs != null) {
            return r7n8df4ovs;
        }
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(C7778BsUTWEAMAI.o0000OO0);
        this.queue = spscArrayQueue;
        return spscArrayQueue;
    }

    public void onComplete() {
        this.mainDone = true;
        drain();
    }

    public void onError(Throwable th) {
        if (this.error.addThrowable(th)) {
            DisposableHelper.dispose(this.otherObserver);
            drain();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        if (compareAndSet(0, 1)) {
            long j = this.emitted;
            if (this.requested.get() != j) {
                C7897R7N8DF4OVS r7n8df4ovs = this.queue;
                if (r7n8df4ovs == null || r7n8df4ovs.isEmpty()) {
                    this.emitted = j + 1;
                    this.downstream.onNext(t);
                    int i = this.consumed + 1;
                    if (i == this.limit) {
                        this.consumed = 0;
                        this.mainSubscription.get().request((long) i);
                    } else {
                        this.consumed = i;
                    }
                } else {
                    r7n8df4ovs.offer(t);
                }
            } else {
                getOrCreateQueue().offer(t);
            }
            if (decrementAndGet() == 0) {
                return;
            }
        } else {
            getOrCreateQueue().offer(t);
            if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        SubscriptionHelper.setOnce(this.mainSubscription, dxDJysLV5r, (long) this.prefetch);
    }

    public void otherComplete() {
        this.otherState = 2;
        drain();
    }

    public void otherError(Throwable th) {
        if (this.error.addThrowable(th)) {
            SubscriptionHelper.cancel(this.mainSubscription);
            drain();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void otherSuccess(T t) {
        if (compareAndSet(0, 1)) {
            long j = this.emitted;
            if (this.requested.get() != j) {
                this.emitted = j + 1;
                this.downstream.onNext(t);
                this.otherState = 2;
            } else {
                this.singleItem = t;
                this.otherState = 1;
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        } else {
            this.singleItem = t;
            this.otherState = 1;
            if (getAndIncrement() != 0) {
                return;
            }
        }
        drainLoop();
    }

    public void request(long j) {
        C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
        drain();
    }
}
