package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.ArrayDeque;
import java.util.Objects;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O00.OooO00o;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8135BsUTWEAMAI;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableFlatMap$MergeObserver<T, U> extends AtomicInteger implements C9997Wja3o2vx62, C8081OooO0Oo {
    static final ObservableFlatMap$InnerObserver<?, ?>[] CANCELLED = new ObservableFlatMap$InnerObserver[0];
    static final ObservableFlatMap$InnerObserver<?, ?>[] EMPTY = new ObservableFlatMap$InnerObserver[0];
    private static final long serialVersionUID = -2117620485640801370L;
    final int bufferSize;
    final boolean delayErrors;
    volatile boolean disposed;
    volatile boolean done;
    final C8081OooO0Oo downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    int lastIndex;
    final SJowARcXwM mapper;
    final int maxConcurrency;
    final AtomicReference<ObservableFlatMap$InnerObserver<?, ?>[]> observers;
    volatile C8135BsUTWEAMAI queue;
    Queue<OooO0OO> sources;
    long uniqueId;
    C9997Wja3o2vx62 upstream;
    int wip;

    public ObservableFlatMap$MergeObserver(C8081OooO0Oo oooO0Oo, SJowARcXwM sJowARcXwM, boolean z, int i, int i2) {
        this.downstream = oooO0Oo;
        this.mapper = sJowARcXwM;
        this.delayErrors = z;
        this.maxConcurrency = i;
        this.bufferSize = i2;
        if (i != Integer.MAX_VALUE) {
            this.sources = new ArrayDeque(i);
        }
        this.observers = new AtomicReference<>(EMPTY);
    }

    public boolean addInner(ObservableFlatMap$InnerObserver<T, U> observableFlatMap$InnerObserver) {
        while (true) {
            ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr = (ObservableFlatMap$InnerObserver[]) this.observers.get();
            if (observableFlatMap$InnerObserverArr == CANCELLED) {
                observableFlatMap$InnerObserver.dispose();
                return false;
            }
            int length = observableFlatMap$InnerObserverArr.length;
            ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr2 = new ObservableFlatMap$InnerObserver[(length + 1)];
            System.arraycopy(observableFlatMap$InnerObserverArr, 0, observableFlatMap$InnerObserverArr2, 0, length);
            observableFlatMap$InnerObserverArr2[length] = observableFlatMap$InnerObserver;
            AtomicReference<ObservableFlatMap$InnerObserver<?, ?>[]> atomicReference = this.observers;
            while (true) {
                if (atomicReference.compareAndSet(observableFlatMap$InnerObserverArr, observableFlatMap$InnerObserverArr2)) {
                    return true;
                }
                if (atomicReference.get() != observableFlatMap$InnerObserverArr) {
                }
            }
        }
    }

    public boolean checkTerminate() {
        if (this.disposed) {
            return true;
        }
        Throwable th = (Throwable) this.errors.get();
        if (this.delayErrors || th == null) {
            return false;
        }
        disposeAll();
        this.errors.tryTerminateConsumer(this.downstream);
        return true;
    }

    public void dispose() {
        this.disposed = true;
        if (disposeAll()) {
            this.errors.tryTerminateAndReport();
        }
    }

    public boolean disposeAll() {
        this.upstream.dispose();
        AtomicReference<ObservableFlatMap$InnerObserver<?, ?>[]> atomicReference = this.observers;
        ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr = CANCELLED;
        ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr2 = (ObservableFlatMap$InnerObserver[]) atomicReference.getAndSet(observableFlatMap$InnerObserverArr);
        if (observableFlatMap$InnerObserverArr2 == observableFlatMap$InnerObserverArr) {
            return false;
        }
        for (ObservableFlatMap$InnerObserver<?, ?> dispose : observableFlatMap$InnerObserverArr2) {
            dispose.dispose();
        }
        return true;
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        int i;
        C8081OooO0Oo oooO0Oo = this.downstream;
        int i2 = 1;
        while (!checkTerminate()) {
            C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
            int i3 = 0;
            if (bsUTWEAMAI != null) {
                while (!checkTerminate()) {
                    Object poll = bsUTWEAMAI.poll();
                    if (poll != null) {
                        oooO0Oo.onNext(poll);
                        i3++;
                    }
                }
                return;
            }
            if (i3 == 0) {
                boolean z = this.done;
                C8135BsUTWEAMAI bsUTWEAMAI2 = this.queue;
                ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr = (ObservableFlatMap$InnerObserver[]) this.observers.get();
                int length = observableFlatMap$InnerObserverArr.length;
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        i = this.sources.size();
                    }
                } else {
                    i = 0;
                }
                if (!z || !((bsUTWEAMAI2 == null || bsUTWEAMAI2.isEmpty()) && length == 0 && i == 0)) {
                    if (length != 0) {
                        int min = Math.min(length - 1, this.lastIndex);
                        int i4 = 0;
                        while (i4 < length) {
                            if (!checkTerminate()) {
                                ObservableFlatMap$InnerObserver observableFlatMap$InnerObserver = observableFlatMap$InnerObserverArr[min];
                                C8138R7N8DF4OVS r7n8df4ovs = observableFlatMap$InnerObserver.queue;
                                if (r7n8df4ovs != null) {
                                    while (true) {
                                        try {
                                            Object poll2 = r7n8df4ovs.poll();
                                            if (poll2 == null) {
                                                break;
                                            }
                                            oooO0Oo.onNext(poll2);
                                            if (checkTerminate()) {
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            C3607eyd3OXAZgV.Oooo0OO(th);
                                            observableFlatMap$InnerObserver.dispose();
                                            this.errors.tryAddThrowableOrReport(th);
                                            if (!checkTerminate()) {
                                                removeInner(observableFlatMap$InnerObserver);
                                                i3++;
                                                min++;
                                                if (min != length) {
                                                }
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }
                                boolean z2 = observableFlatMap$InnerObserver.done;
                                C8138R7N8DF4OVS r7n8df4ovs2 = observableFlatMap$InnerObserver.queue;
                                if (z2 && (r7n8df4ovs2 == null || r7n8df4ovs2.isEmpty())) {
                                    removeInner(observableFlatMap$InnerObserver);
                                    i3++;
                                }
                                min++;
                                if (min != length) {
                                    i4++;
                                }
                                min = 0;
                                i4++;
                            } else {
                                return;
                            }
                        }
                        this.lastIndex = min;
                    }
                    if (i3 == 0) {
                        i2 = addAndGet(-i2);
                        if (i2 == 0) {
                            return;
                        }
                    } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                        subscribeMore(i3);
                    }
                } else {
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                subscribeMore(i3);
            }
        }
    }

    public boolean isDisposed() {
        return this.disposed;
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
            drain();
        }
    }

    public void onNext(T t) {
        if (!this.done) {
            try {
                Object apply = this.mapper.apply(t);
                Objects.requireNonNull(apply, "The mapper returned a null ObservableSource");
                OooO0OO oooO0OO = (OooO0OO) apply;
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i = this.wip;
                            if (i == this.maxConcurrency) {
                                this.sources.offer(oooO0OO);
                                return;
                            }
                            this.wip = i + 1;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                subscribeInner(oooO0OO);
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
                this.upstream.dispose();
                onError(th2);
            }
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }

    public void removeInner(ObservableFlatMap$InnerObserver<T, U> observableFlatMap$InnerObserver) {
        ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr;
        while (true) {
            ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr2 = (ObservableFlatMap$InnerObserver[]) this.observers.get();
            int length = observableFlatMap$InnerObserverArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    i = -1;
                    break;
                } else if (observableFlatMap$InnerObserverArr2[i] == observableFlatMap$InnerObserver) {
                    break;
                } else {
                    i++;
                }
            }
            if (i >= 0) {
                if (length == 1) {
                    observableFlatMap$InnerObserverArr = EMPTY;
                } else {
                    ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr3 = new ObservableFlatMap$InnerObserver[(length - 1)];
                    System.arraycopy(observableFlatMap$InnerObserverArr2, 0, observableFlatMap$InnerObserverArr3, 0, i);
                    System.arraycopy(observableFlatMap$InnerObserverArr2, i + 1, observableFlatMap$InnerObserverArr3, i, (length - i) - 1);
                    observableFlatMap$InnerObserverArr = observableFlatMap$InnerObserverArr3;
                }
                AtomicReference<ObservableFlatMap$InnerObserver<?, ?>[]> atomicReference = this.observers;
                while (true) {
                    if (!atomicReference.compareAndSet(observableFlatMap$InnerObserverArr2, observableFlatMap$InnerObserverArr)) {
                        if (atomicReference.get() != observableFlatMap$InnerObserverArr2) {
                        }
                    } else {
                        return;
                    }
                }
            } else {
                return;
            }
        }
    }

    public void subscribeInner(OooO0OO oooO0OO) {
        boolean z;
        while (oooO0OO instanceof OooO00o) {
            if (tryEmitScalar((OooO00o) oooO0OO) && this.maxConcurrency != Integer.MAX_VALUE) {
                synchronized (this) {
                    try {
                        oooO0OO = this.sources.poll();
                        if (oooO0OO == null) {
                            z = true;
                            this.wip--;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                if (z) {
                    drain();
                    return;
                }
            } else {
                return;
            }
        }
        long j = this.uniqueId;
        this.uniqueId = 1 + j;
        ObservableFlatMap$InnerObserver observableFlatMap$InnerObserver = new ObservableFlatMap$InnerObserver(this, j);
        if (addInner(observableFlatMap$InnerObserver)) {
            oooO0OO.subscribe(observableFlatMap$InnerObserver);
        }
    }

    public void subscribeMore(int i) {
        while (true) {
            int i2 = i - 1;
            if (i != 0) {
                synchronized (this) {
                    try {
                        OooO0OO poll = this.sources.poll();
                        if (poll == null) {
                            this.wip--;
                        } else {
                            subscribeInner(poll);
                        }
                    } finally {
                        while (true) {
                        }
                    }
                }
                i = i2;
            } else {
                return;
            }
        }
    }

    public void tryEmit(U u, ObservableFlatMap$InnerObserver<T, U> observableFlatMap$InnerObserver) {
        if (get() != 0 || !compareAndSet(0, 1)) {
            C8138R7N8DF4OVS r7n8df4ovs = observableFlatMap$InnerObserver.queue;
            if (r7n8df4ovs == null) {
                r7n8df4ovs = new C8140cWbN6pumKk(this.bufferSize);
                observableFlatMap$InnerObserver.queue = r7n8df4ovs;
            }
            r7n8df4ovs.offer(u);
            if (getAndIncrement() != 0) {
                return;
            }
        } else {
            this.downstream.onNext(u);
            if (decrementAndGet() == 0) {
                return;
            }
        }
        drainLoop();
    }

    public boolean tryEmitScalar(OooO00o oooO00o) {
        try {
            Object obj = oooO00o.get();
            if (obj == null) {
                return true;
            }
            if (get() != 0 || !compareAndSet(0, 1)) {
                C8135BsUTWEAMAI bsUTWEAMAI = this.queue;
                if (bsUTWEAMAI == null) {
                    bsUTWEAMAI = this.maxConcurrency == Integer.MAX_VALUE ? new C8140cWbN6pumKk(this.bufferSize) : new SpscArrayQueue(this.maxConcurrency);
                    this.queue = bsUTWEAMAI;
                }
                bsUTWEAMAI.offer(obj);
                if (getAndIncrement() != 0) {
                    return false;
                }
            } else {
                this.downstream.onNext(obj);
                if (decrementAndGet() == 0) {
                    return true;
                }
            }
            drainLoop();
            return true;
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            this.errors.tryAddThrowableOrReport(th);
            drain();
            return true;
        }
    }
}
