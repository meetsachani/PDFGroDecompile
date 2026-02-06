package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O00.OooO00o;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8135BsUTWEAMAI;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableFlatMap$MergeSubscriber<T, U> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    static final FlowableFlatMap$InnerSubscriber<?, ?>[] CANCELLED = new FlowableFlatMap$InnerSubscriber[0];
    static final FlowableFlatMap$InnerSubscriber<?, ?>[] EMPTY = new FlowableFlatMap$InnerSubscriber[0];
    private static final long serialVersionUID = -2117620485640801370L;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    long lastId;
    int lastIndex;
    final SJowARcXwM mapper;
    final int maxConcurrency;
    volatile C8135BsUTWEAMAI queue;
    final AtomicLong requested;
    int scalarEmitted;
    final int scalarLimit;
    final AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> subscribers;
    long uniqueId;
    DxDJysLV5r upstream;

    public FlowableFlatMap$MergeSubscriber(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, boolean z, int i, int i2) {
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
        C8135BsUTWEAMAI bsUTWEAMAI;
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            disposeAll();
            if (getAndIncrement() == 0 && (bsUTWEAMAI = this.queue) != null) {
                bsUTWEAMAI.clear();
            }
        }
    }

    public boolean checkTerminate() {
        if (this.cancelled) {
            clearScalarQueue();
            return true;
        } else if (this.delayErrors || this.errors.get() == null) {
            return false;
        } else {
            clearScalarQueue();
            this.errors.tryTerminateConsumer(this.downstream);
            return true;
        }
    }

    public void clearScalarQueue() {
        C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
        if (bsUTWEAMAI != null) {
            bsUTWEAMAI.clear();
        }
    }

    public void disposeAll() {
        AtomicReference<FlowableFlatMap$InnerSubscriber<?, ?>[]> atomicReference = this.subscribers;
        FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr = CANCELLED;
        FlowableFlatMap$InnerSubscriber<?, ?>[] flowableFlatMap$InnerSubscriberArr2 = (FlowableFlatMap$InnerSubscriber[]) atomicReference.getAndSet(flowableFlatMap$InnerSubscriberArr);
        if (flowableFlatMap$InnerSubscriberArr2 != flowableFlatMap$InnerSubscriberArr) {
            for (FlowableFlatMap$InnerSubscriber<?, ?> dispose : flowableFlatMap$InnerSubscriberArr2) {
                dispose.dispose();
            }
            this.errors.tryTerminateAndReport();
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        long j;
        long j2;
        boolean z;
        long j3;
        long j4;
        int i;
        int i2;
        long j5;
        long j6;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        int i3 = 1;
        while (!checkTerminate()) {
            C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
            long j7 = this.requested.get();
            boolean z2 = j7 == Long.MAX_VALUE;
            long j8 = 0;
            if (bsUTWEAMAI != null) {
                long j9 = 0;
                j = 0;
                while (j7 != 0) {
                    Object poll = bsUTWEAMAI.poll();
                    if (!checkTerminate()) {
                        if (poll == null) {
                            break;
                        }
                        eyd3oxazgv.onNext(poll);
                        j++;
                        j9++;
                        j7--;
                    } else {
                        return;
                    }
                }
                if (j9 != 0) {
                    j7 = z2 ? Long.MAX_VALUE : this.requested.addAndGet(-j9);
                }
            } else {
                j = 0;
            }
            boolean z3 = this.done;
            C8135BsUTWEAMAI bsUTWEAMAI2 = this.queue;
            FlowableFlatMap$InnerSubscriber[] flowableFlatMap$InnerSubscriberArr = (FlowableFlatMap$InnerSubscriber[]) this.subscribers.get();
            int length = flowableFlatMap$InnerSubscriberArr.length;
            if (!z3 || ((bsUTWEAMAI2 != null && !bsUTWEAMAI2.isEmpty()) || length != 0)) {
                int i4 = i3;
                if (length != 0) {
                    long j10 = this.lastId;
                    int i5 = this.lastIndex;
                    if (length <= i5 || flowableFlatMap$InnerSubscriberArr[i5].id != j10) {
                        if (length <= i5) {
                            i5 = 0;
                        }
                        for (int i6 = 0; i6 < length && flowableFlatMap$InnerSubscriberArr[i5].id != j10; i6++) {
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
                            Object obj = null;
                            while (true) {
                                C8138R7N8DF4OVS r7n8df4ovs = flowableFlatMap$InnerSubscriber.queue;
                                if (r7n8df4ovs != null) {
                                    i = length;
                                    Object obj2 = obj;
                                    long j11 = j8;
                                    while (true) {
                                        if (j2 == j8) {
                                            j5 = j8;
                                            break;
                                        } else if (!checkTerminate()) {
                                            try {
                                                Object poll2 = r7n8df4ovs.poll();
                                                if (poll2 == null) {
                                                    obj2 = poll2;
                                                    j5 = 0;
                                                    break;
                                                }
                                                eyd3oxazgv.onNext(poll2);
                                                j2--;
                                                j11++;
                                                obj2 = poll2;
                                                j8 = 0;
                                            } catch (Throwable th) {
                                                Throwable th2 = th;
                                                C3607eyd3OXAZgV.Oooo0OO(th2);
                                                flowableFlatMap$InnerSubscriber.dispose();
                                                this.errors.tryAddThrowableOrReport(th2);
                                                if (!this.delayErrors) {
                                                    this.upstream.cancel();
                                                }
                                                if (!checkTerminate()) {
                                                    removeInner(flowableFlatMap$InnerSubscriber);
                                                    i8++;
                                                    i2 = i;
                                                    z4 = true;
                                                } else {
                                                    return;
                                                }
                                            }
                                        } else {
                                            return;
                                        }
                                    }
                                    if (j11 != j5) {
                                        j2 = !z2 ? this.requested.addAndGet(-j11) : Long.MAX_VALUE;
                                        flowableFlatMap$InnerSubscriber.requestMore(j11);
                                        j6 = 0;
                                    } else {
                                        j6 = j5;
                                    }
                                    if (j2 == j6 || obj2 == null) {
                                        break;
                                    }
                                    length = i;
                                    obj = obj2;
                                    j8 = 0;
                                } else {
                                    i = length;
                                    break;
                                }
                                i8++;
                                length = i2;
                                j8 = 0;
                            }
                            boolean z5 = flowableFlatMap$InnerSubscriber.done;
                            C8138R7N8DF4OVS r7n8df4ovs2 = flowableFlatMap$InnerSubscriber.queue;
                            if (z5 && (r7n8df4ovs2 == null || r7n8df4ovs2.isEmpty())) {
                                removeInner(flowableFlatMap$InnerSubscriber);
                                if (!checkTerminate()) {
                                    j++;
                                    z4 = true;
                                } else {
                                    return;
                                }
                            }
                            if (j2 == 0) {
                                z = z4;
                                break;
                            }
                            i7++;
                            i2 = i;
                            if (i7 == i2) {
                                i7 = 0;
                            }
                            i8++;
                            length = i2;
                            j8 = 0;
                        } else {
                            return;
                        }
                    }
                    this.lastIndex = i7;
                    this.lastId = flowableFlatMap$InnerSubscriberArr[i7].id;
                    j4 = j;
                    j3 = 0;
                } else {
                    j3 = 0;
                    j4 = j;
                    z = false;
                }
                if (j4 != j3 && !this.cancelled) {
                    this.upstream.request(j4);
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
                this.errors.tryTerminateConsumer(this.downstream);
                return;
            }
        }
    }

    public C8138R7N8DF4OVS getMainQueue() {
        C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
        if (bsUTWEAMAI == null) {
            bsUTWEAMAI = this.maxConcurrency == Integer.MAX_VALUE ? new C8140cWbN6pumKk(this.bufferSize) : new SpscArrayQueue(this.maxConcurrency);
            this.queue = bsUTWEAMAI;
        }
        return bsUTWEAMAI;
    }

    public void innerError(FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber, Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            flowableFlatMap$InnerSubscriber.done = true;
            if (!this.delayErrors) {
                this.upstream.cancel();
                for (FlowableFlatMap$InnerSubscriber dispose : (FlowableFlatMap$InnerSubscriber[]) this.subscribers.getAndSet(CANCELLED)) {
                    dispose.dispose();
                }
            }
            drain();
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
        } else if (this.errors.tryAddThrowableOrReport(th)) {
            this.done = true;
            if (!this.delayErrors) {
                for (FlowableFlatMap$InnerSubscriber dispose : (FlowableFlatMap$InnerSubscriber[]) this.subscribers.getAndSet(CANCELLED)) {
                    dispose.dispose();
                }
            }
            drain();
        }
    }

    public void onNext(T t) {
        if (!this.done) {
            try {
                Object apply = this.mapper.apply(t);
                Objects.requireNonNull(apply, "The mapper returned a null Publisher");
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) apply;
                if (wja3o2vx62 instanceof OooO00o) {
                    try {
                        Object obj = ((OooO00o) wja3o2vx62).get();
                        if (obj != null) {
                            tryEmitScalar(obj);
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
                        C3607eyd3OXAZgV.Oooo0OO(th);
                        this.errors.tryAddThrowableOrReport(th);
                        drain();
                    }
                } else {
                    int i3 = this.bufferSize;
                    long j = this.uniqueId;
                    this.uniqueId = 1 + j;
                    FlowableFlatMap$InnerSubscriber flowableFlatMap$InnerSubscriber = new FlowableFlatMap$InnerSubscriber(this, i3, j);
                    if (addInner(flowableFlatMap$InnerSubscriber)) {
                        wja3o2vx62.subscribe(flowableFlatMap$InnerSubscriber);
                    }
                }
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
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
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            drain();
        }
    }

    public void tryEmit(U u, FlowableFlatMap$InnerSubscriber<T, U> flowableFlatMap$InnerSubscriber) {
        if (get() != 0 || !compareAndSet(0, 1)) {
            C8138R7N8DF4OVS r7n8df4ovs = flowableFlatMap$InnerSubscriber.queue;
            if (r7n8df4ovs == null) {
                r7n8df4ovs = new SpscArrayQueue(this.bufferSize);
                flowableFlatMap$InnerSubscriber.queue = r7n8df4ovs;
            }
            if (!r7n8df4ovs.offer(u)) {
                onError(new MissingBackpressureException("Inner queue full?!"));
                return;
            } else if (getAndIncrement() != 0) {
                return;
            }
        } else {
            long j = this.requested.get();
            C8138R7N8DF4OVS r7n8df4ovs2 = flowableFlatMap$InnerSubscriber.queue;
            if (j == 0 || (r7n8df4ovs2 != null && !r7n8df4ovs2.isEmpty())) {
                if (r7n8df4ovs2 == null) {
                    r7n8df4ovs2 = new SpscArrayQueue(this.bufferSize);
                    flowableFlatMap$InnerSubscriber.queue = r7n8df4ovs2;
                }
                if (!r7n8df4ovs2.offer(u)) {
                    onError(new MissingBackpressureException("Inner queue full?!"));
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
            C8138R7N8DF4OVS r7n8df4ovs = this.queue;
            if (j == 0 || (r7n8df4ovs != null && !r7n8df4ovs.isEmpty())) {
                if (r7n8df4ovs == null) {
                    r7n8df4ovs = getMainQueue();
                }
                if (!r7n8df4ovs.offer(u)) {
                    onError(new MissingBackpressureException("Scalar queue full?!"));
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
            onError(new MissingBackpressureException("Scalar queue full?!"));
            return;
        } else if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }
}
