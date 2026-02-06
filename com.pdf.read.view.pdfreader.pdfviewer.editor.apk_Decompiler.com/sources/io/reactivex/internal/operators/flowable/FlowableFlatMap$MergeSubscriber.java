package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HISPj7KHQ7;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7897R7N8DF4OVS;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableFlatMap$MergeSubscriber<T, U> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r {
    static final FlowableFlatMap$InnerSubscriber<?, ?>[] CANCELLED = new FlowableFlatMap$InnerSubscriber[0];
    static final FlowableFlatMap$InnerSubscriber<?, ?>[] EMPTY = new FlowableFlatMap$InnerSubscriber[0];
    private static final long serialVersionUID = -2117620485640801370L;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    final AtomicThrowable errs = new AtomicThrowable();
    long lastId;
    int lastIndex;
    final C7867SJowARcXwM mapper;
    final int maxConcurrency;
    volatile C7897R7N8DF4OVS queue;
    final AtomicLong requested;
    int scalarEmitted;
    final int scalarLimit;
    final AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> subscribers;
    long uniqueId;
    DxDJysLV5r upstream;

    public FlowableFlatMap$MergeSubscriber(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, boolean z, int i, int i2) {
        AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> atomicReference = new AtomicReference<>();
        this.subscribers = atomicReference;
        this.requested = new AtomicLong();
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
        this.delayErrors = z;
        this.maxConcurrency = i;
        this.bufferSize = i2;
        this.scalarLimit = Math.max(1, i >> 1);
        atomicReference.lazySet(EMPTY);
    }

    public boolean addInner(FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber) {
        while (true) {
            FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr = (FlowableFlatMap$InnerSubscriber[]) this.subscribers.get();
            if (flowableFlatMap$InnerSubscriberArr == CANCELLED) {
                flowableFlatMap$InnerSubscriber.dispose();
                return false;
            }
            int length = flowableFlatMap$InnerSubscriberArr.length;
            FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr2 = new FlowableFlatMap$InnerSubscriber[(length + 1)];
            System.arraycopy(flowableFlatMap$InnerSubscriberArr, 0, flowableFlatMap$InnerSubscriberArr2, 0, length);
            flowableFlatMap$InnerSubscriberArr2[length] = flowableFlatMap$InnerSubscriber;
            AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> atomicReference = this.subscribers;
            while (true) {
                if (atomicReference.compareAndSet(flowableFlatMap$InnerSubscriberArr, flowableFlatMap$InnerSubscriberArr2)) {
                    return true;
                }
                if (atomicReference.get() != flowableFlatMap$InnerSubscriberArr) {
                }
            }
        }
    }

    public void cancel() {
        C7897R7N8DF4OVS r7n8df4ovs;
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            disposeAll();
            if (getAndIncrement() == 0 && (r7n8df4ovs = this.queue) != null) {
                r7n8df4ovs.clear();
            }
        }
    }

    public boolean checkTerminate() {
        if (this.cancelled) {
            clearScalarQueue();
            return true;
        } else if (this.delayErrors || this.errs.get() == null) {
            return false;
        } else {
            clearScalarQueue();
            Throwable terminate = this.errs.terminate();
            if (terminate != HISPj7KHQ7.HISPj7KHQ7) {
                this.downstream.onError(terminate);
            }
            return true;
        }
    }

    public void clearScalarQueue() {
        C7897R7N8DF4OVS r7n8df4ovs = this.queue;
        if (r7n8df4ovs != null) {
            r7n8df4ovs.clear();
        }
    }

    public void disposeAll() {
        FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr;
        FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr2 = (FlowableFlatMap$InnerSubscriber[]) this.subscribers.get();
        FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr3 = CANCELLED;
        if (flowableFlatMap$InnerSubscriberArr2 != flowableFlatMap$InnerSubscriberArr3 && (flowableFlatMap$InnerSubscriberArr = (FlowableFlatMap$InnerSubscriber[]) this.subscribers.getAndSet(flowableFlatMap$InnerSubscriberArr3)) != flowableFlatMap$InnerSubscriberArr3) {
            for (FlowableFlatMap$InnerSubscriber<?, ?> dispose : flowableFlatMap$InnerSubscriberArr) {
                dispose.dispose();
            }
            Throwable terminate = this.errs.terminate();
            if (terminate != null && terminate != HISPj7KHQ7.HISPj7KHQ7) {
                oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(terminate);
            }
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        long j;
        boolean z;
        long j2;
        long j3;
        int i;
        int i2;
        long j4;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        int i3 = 1;
        while (!checkTerminate()) {
            C7897R7N8DF4OVS r7n8df4ovs = this.queue;
            long j5 = this.requested.get();
            boolean z2 = j5 == Long.MAX_VALUE;
            long j6 = 0;
            long j7 = 0;
            if (r7n8df4ovs != null) {
                while (true) {
                    long j8 = 0;
                    Object obj = null;
                    while (true) {
                        if (j5 == 0) {
                            break;
                        }
                        Object poll = r7n8df4ovs.poll();
                        if (!checkTerminate()) {
                            if (poll == null) {
                                obj = poll;
                                break;
                            }
                            eyd3oxazgv.onNext(poll);
                            j7++;
                            j8++;
                            j5--;
                            obj = poll;
                        } else {
                            return;
                        }
                    }
                    if (j8 != 0) {
                        j5 = z2 ? Long.MAX_VALUE : this.requested.addAndGet(-j8);
                    }
                    if (j5 == 0 || obj == null) {
                        break;
                    }
                }
            }
            boolean z3 = this.done;
            C7897R7N8DF4OVS r7n8df4ovs2 = this.queue;
            FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr = (FlowableFlatMap$InnerSubscriber[]) this.subscribers.get();
            int length = flowableFlatMap$InnerSubscriberArr.length;
            if (!z3 || ((r7n8df4ovs2 != null && !r7n8df4ovs2.isEmpty()) || length != 0)) {
                int i4 = i3;
                if (length != 0) {
                    long j9 = this.lastId;
                    int i5 = this.lastIndex;
                    if (length <= i5 || flowableFlatMap$InnerSubscriberArr[i5].id != j9) {
                        if (length <= i5) {
                            i5 = 0;
                        }
                        for (int i6 = 0; i6 < length && flowableFlatMap$InnerSubscriberArr[i5].id != j9; i6++) {
                            i5++;
                            if (i5 == length) {
                                i5 = 0;
                            }
                        }
                        this.lastIndex = i5;
                        this.lastId = flowableFlatMap$InnerSubscriberArr[i5].id;
                    }
                    int i7 = i5;
                    boolean z4 = false;
                    int i8 = 0;
                    while (true) {
                        if (i8 >= length) {
                            z = z4;
                            break;
                        } else if (!checkTerminate()) {
                            FlowableFlatMap$InnerSubscriber flowableFlatMap$InnerSubscriber = flowableFlatMap$InnerSubscriberArr[i7];
                            Object obj2 = null;
                            while (!checkTerminate()) {
                                cWbN6pumKk cwbn6pumkk = flowableFlatMap$InnerSubscriber.queue;
                                if (cwbn6pumkk == null) {
                                    i = length;
                                } else {
                                    i = length;
                                    Object obj3 = obj2;
                                    long j10 = j6;
                                    while (true) {
                                        if (j == j6) {
                                            break;
                                        }
                                        try {
                                            Object poll2 = cwbn6pumkk.poll();
                                            if (poll2 == null) {
                                                obj3 = poll2;
                                                j6 = 0;
                                                break;
                                            }
                                            eyd3oxazgv.onNext(poll2);
                                            if (!checkTerminate()) {
                                                j--;
                                                j10++;
                                                obj3 = poll2;
                                                j6 = 0;
                                            } else {
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            Throwable th2 = th;
                                            oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th2);
                                            flowableFlatMap$InnerSubscriber.dispose();
                                            this.errs.addThrowable(th2);
                                            if (!this.delayErrors) {
                                                this.upstream.cancel();
                                            }
                                            if (!checkTerminate()) {
                                                removeInner(flowableFlatMap$InnerSubscriber);
                                                i8++;
                                                z4 = true;
                                                i2 = 1;
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                    if (j10 != j6) {
                                        j = !z2 ? this.requested.addAndGet(-j10) : Long.MAX_VALUE;
                                        flowableFlatMap$InnerSubscriber.requestMore(j10);
                                        j4 = 0;
                                    } else {
                                        j4 = j6;
                                    }
                                    if (!(j == j4 || obj3 == null)) {
                                        length = i;
                                        obj2 = obj3;
                                        j6 = 0;
                                    }
                                }
                                boolean z5 = flowableFlatMap$InnerSubscriber.done;
                                cWbN6pumKk cwbn6pumkk2 = flowableFlatMap$InnerSubscriber.queue;
                                if (z5 && (cwbn6pumkk2 == null || cwbn6pumkk2.isEmpty())) {
                                    removeInner(flowableFlatMap$InnerSubscriber);
                                    if (!checkTerminate()) {
                                        j7++;
                                        z4 = true;
                                    } else {
                                        return;
                                    }
                                }
                                if (j == 0) {
                                    z = z4;
                                    break;
                                }
                                i7++;
                                if (i7 == i) {
                                    i7 = 0;
                                }
                                i2 = 1;
                                i8 += i2;
                                length = i;
                                j6 = 0;
                            }
                            return;
                        } else {
                            return;
                        }
                    }
                    this.lastIndex = i7;
                    this.lastId = flowableFlatMap$InnerSubscriberArr[i7].id;
                    j3 = j7;
                    j2 = 0;
                } else {
                    j2 = 0;
                    j3 = j7;
                    z = false;
                }
                if (j3 != j2 && !this.cancelled) {
                    this.upstream.request(j3);
                }
                if (z) {
                    i3 = i4;
                } else {
                    i3 = addAndGet(-i4);
                    if (i3 == 0) {
                        return;
                    }
                }
            } else {
                Throwable terminate = this.errs.terminate();
                if (terminate == HISPj7KHQ7.HISPj7KHQ7) {
                    return;
                }
                if (terminate == null) {
                    eyd3oxazgv.onComplete();
                    return;
                } else {
                    eyd3oxazgv.onError(terminate);
                    return;
                }
            }
        }
    }

    public cWbN6pumKk getInnerQueue(FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber) {
        cWbN6pumKk cwbn6pumkk = flowableFlatMap$InnerSubscriber.queue;
        if (cwbn6pumkk != null) {
            return cwbn6pumkk;
        }
        SpscArrayQueue spscArrayQueue = new SpscArrayQueue(this.bufferSize);
        flowableFlatMap$InnerSubscriber.queue = spscArrayQueue;
        return spscArrayQueue;
    }

    public cWbN6pumKk getMainQueue() {
        C7897R7N8DF4OVS r7n8df4ovs = this.queue;
        if (r7n8df4ovs == null) {
            r7n8df4ovs = this.maxConcurrency == Integer.MAX_VALUE ? new C7960HISPj7KHQ7(this.bufferSize) : new SpscArrayQueue(this.maxConcurrency);
            this.queue = r7n8df4ovs;
        }
        return r7n8df4ovs;
    }

    public void innerError(FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber, Throwable th) {
        if (this.errs.addThrowable(th)) {
            flowableFlatMap$InnerSubscriber.done = true;
            if (!this.delayErrors) {
                this.upstream.cancel();
                for (FlowableFlatMap$InnerSubscriber dispose : (FlowableFlatMap$InnerSubscriber[]) this.subscribers.getAndSet(CANCELLED)) {
                    dispose.dispose();
                }
            }
            drain();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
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
        } else if (this.errs.addThrowable(th)) {
            this.done = true;
            if (!this.delayErrors) {
                for (FlowableFlatMap$InnerSubscriber dispose : (FlowableFlatMap$InnerSubscriber[]) this.subscribers.getAndSet(CANCELLED)) {
                    dispose.dispose();
                }
            }
            drain();
        } else {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
        }
    }

    public void onNext(T t) {
        if (!this.done) {
            try {
                Object apply = this.mapper.apply(t);
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null Publisher");
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) apply;
                if (wja3o2vx62 instanceof Callable) {
                    try {
                        Object call = ((Callable) wja3o2vx62).call();
                        if (call != null) {
                            tryEmitScalar(call);
                        } else if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled) {
                            int i = this.scalarEmitted + 1;
                            this.scalarEmitted = i;
                            int i2 = this.scalarLimit;
                            if (i == i2) {
                                this.scalarEmitted = 0;
                                this.upstream.request((long) i2);
                            }
                        }
                    } catch (Throwable th) {
                        oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                        this.errs.addThrowable(th);
                        drain();
                    }
                } else {
                    long j = this.uniqueId;
                    this.uniqueId = 1 + j;
                    FlowableFlatMap$InnerSubscriber flowableFlatMap$InnerSubscriber = new FlowableFlatMap$InnerSubscriber(this, j);
                    if (addInner(flowableFlatMap$InnerSubscriber)) {
                        wja3o2vx62.subscribe(flowableFlatMap$InnerSubscriber);
                    }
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
            if (!this.cancelled) {
                int i = this.maxConcurrency;
                if (i == Integer.MAX_VALUE) {
                    dxDJysLV5r.request(Long.MAX_VALUE);
                } else {
                    dxDJysLV5r.request((long) i);
                }
            }
        }
    }

    public void removeInner(FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber) {
        FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr;
        while (true) {
            FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr2 = (FlowableFlatMap$InnerSubscriber[]) this.subscribers.get();
            int length = flowableFlatMap$InnerSubscriberArr2.length;
            if (length != 0) {
                int i = 0;
                while (true) {
                    if (i >= length) {
                        i = -1;
                        break;
                    } else if (flowableFlatMap$InnerSubscriberArr2[i] == flowableFlatMap$InnerSubscriber) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0) {
                    if (length == 1) {
                        flowableFlatMap$InnerSubscriberArr = EMPTY;
                    } else {
                        FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr3 = new FlowableFlatMap$InnerSubscriber[(length - 1)];
                        System.arraycopy(flowableFlatMap$InnerSubscriberArr2, 0, flowableFlatMap$InnerSubscriberArr3, 0, i);
                        System.arraycopy(flowableFlatMap$InnerSubscriberArr2, i + 1, flowableFlatMap$InnerSubscriberArr3, i, (length - i) - 1);
                        flowableFlatMap$InnerSubscriberArr = flowableFlatMap$InnerSubscriberArr3;
                    }
                    AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> atomicReference = this.subscribers;
                    while (true) {
                        if (!atomicReference.compareAndSet(flowableFlatMap$InnerSubscriberArr2, flowableFlatMap$InnerSubscriberArr)) {
                            if (atomicReference.get() != flowableFlatMap$InnerSubscriberArr2) {
                            }
                        } else {
                            return;
                        }
                    }
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            drain();
        }
    }

    public void tryEmit(U u, FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber) {
        if (get() != 0 || !compareAndSet(0, 1)) {
            cWbN6pumKk cwbn6pumkk = flowableFlatMap$InnerSubscriber.queue;
            if (cwbn6pumkk == null) {
                cwbn6pumkk = new SpscArrayQueue(this.bufferSize);
                flowableFlatMap$InnerSubscriber.queue = cwbn6pumkk;
            }
            if (!cwbn6pumkk.offer(u)) {
                onError(new MissingBackpressureException("Inner queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
        } else {
            long j = this.requested.get();
            cWbN6pumKk cwbn6pumkk2 = flowableFlatMap$InnerSubscriber.queue;
            if (j == 0 || (cwbn6pumkk2 != null && !cwbn6pumkk2.isEmpty())) {
                if (cwbn6pumkk2 == null) {
                    cwbn6pumkk2 = getInnerQueue(flowableFlatMap$InnerSubscriber);
                }
                if (!cwbn6pumkk2.offer(u)) {
                    onError(new MissingBackpressureException("Inner queue full?!"));
                    return;
                }
            } else {
                this.downstream.onNext(u);
                if (j != Long.MAX_VALUE) {
                    this.requested.decrementAndGet();
                }
                flowableFlatMap$InnerSubscriber.requestMore(1);
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
        drainLoop();
    }

    public void tryEmitScalar(U u) {
        if (get() == 0 && compareAndSet(0, 1)) {
            long j = this.requested.get();
            cWbN6pumKk cwbn6pumkk = this.queue;
            if (j == 0 || (cwbn6pumkk != null && !cwbn6pumkk.isEmpty())) {
                if (cwbn6pumkk == null) {
                    cwbn6pumkk = getMainQueue();
                }
                if (!cwbn6pumkk.offer(u)) {
                    onError(new IllegalStateException("Scalar queue full?!"));
                    return;
                }
            } else {
                this.downstream.onNext(u);
                if (j != Long.MAX_VALUE) {
                    this.requested.decrementAndGet();
                }
                if (this.maxConcurrency != Integer.MAX_VALUE && !this.cancelled) {
                    int i = this.scalarEmitted + 1;
                    this.scalarEmitted = i;
                    int i2 = this.scalarLimit;
                    if (i == i2) {
                        this.scalarEmitted = 0;
                        this.upstream.request((long) i2);
                    }
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        } else if (!getMainQueue().offer(u)) {
            onError(new IllegalStateException("Scalar queue full?!"));
            return;
        } else if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }
}
