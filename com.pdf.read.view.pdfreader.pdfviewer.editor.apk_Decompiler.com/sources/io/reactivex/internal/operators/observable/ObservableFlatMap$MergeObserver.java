package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.HISPj7KHQ7;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7897R7N8DF4OVS;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableFlatMap$MergeObserver<T, U> extends AtomicInteger implements Wja3o2vx62, C7781OooO {
    static final ObservableFlatMap$InnerObserver<?, ?>[] CANCELLED = new ObservableFlatMap$InnerObserver[0];
    static final ObservableFlatMap$InnerObserver<?, ?>[] EMPTY = new ObservableFlatMap$InnerObserver[0];
    private static final long serialVersionUID = -2117620485640801370L;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final C7781OooO downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    long lastId;
    int lastIndex;
    final C7867SJowARcXwM mapper;
    final int maxConcurrency;
    final AtomicReference<ObservableFlatMap$InnerObserver<?, ?>[]> observers;
    volatile C7897R7N8DF4OVS queue;
    Queue<C7789OooO0oo> sources;
    long uniqueId;
    Wja3o2vx62 upstream;
    int wip;

    public ObservableFlatMap$MergeObserver(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM, boolean z, int i, int i2) {
        this.downstream = oooO;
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
        if (this.cancelled) {
            return true;
        }
        Throwable th = (Throwable) this.errors.get();
        if (this.delayErrors || th == null) {
            return false;
        }
        disposeAll();
        Throwable terminate = this.errors.terminate();
        if (terminate != HISPj7KHQ7.HISPj7KHQ7) {
            this.downstream.onError(terminate);
        }
        return true;
    }

    public void dispose() {
        Throwable terminate;
        if (!this.cancelled) {
            this.cancelled = true;
            if (disposeAll() && (terminate = this.errors.terminate()) != null && terminate != HISPj7KHQ7.HISPj7KHQ7) {
                DxDJysLV5r.OooOOo(terminate);
            }
        }
    }

    public boolean disposeAll() {
        ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr;
        this.upstream.dispose();
        ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr2 = (ObservableFlatMap$InnerObserver[]) this.observers.get();
        ObservableFlatMap$InnerObserver<?, ?>[] observableFlatMap$InnerObserverArr3 = CANCELLED;
        if (observableFlatMap$InnerObserverArr2 == observableFlatMap$InnerObserverArr3 || (observableFlatMap$InnerObserverArr = (ObservableFlatMap$InnerObserver[]) this.observers.getAndSet(observableFlatMap$InnerObserverArr3)) == observableFlatMap$InnerObserverArr3) {
            return false;
        }
        for (ObservableFlatMap$InnerObserver<?, ?> dispose : observableFlatMap$InnerObserverArr) {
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
        int i2;
        C7781OooO oooO = this.downstream;
        int i3 = 1;
        while (!checkTerminate()) {
            C7897R7N8DF4OVS r7n8df4ovs = this.queue;
            int i4 = 0;
            if (r7n8df4ovs != null) {
                while (!checkTerminate()) {
                    Object poll = r7n8df4ovs.poll();
                    if (poll != null) {
                        oooO.onNext(poll);
                        i4++;
                    }
                }
                return;
            }
            if (i4 == 0) {
                boolean z = this.done;
                C7897R7N8DF4OVS r7n8df4ovs2 = this.queue;
                ObservableFlatMap$InnerObserver[] observableFlatMap$InnerObserverArr = (ObservableFlatMap$InnerObserver[]) this.observers.get();
                int length = observableFlatMap$InnerObserverArr.length;
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        i = this.sources.size();
                    }
                } else {
                    i = 0;
                }
                if (!z || !((r7n8df4ovs2 == null || r7n8df4ovs2.isEmpty()) && length == 0 && i == 0)) {
                    if (length != 0) {
                        long j = this.lastId;
                        int i5 = this.lastIndex;
                        if (length <= i5 || observableFlatMap$InnerObserverArr[i5].id != j) {
                            if (length <= i5) {
                                i5 = 0;
                            }
                            for (int i6 = 0; i6 < length && observableFlatMap$InnerObserverArr[i5].id != j; i6++) {
                                i5++;
                                if (i5 == length) {
                                    i5 = 0;
                                }
                            }
                            this.lastIndex = i5;
                            this.lastId = observableFlatMap$InnerObserverArr[i5].id;
                        }
                        int i7 = 0;
                        while (i7 < length) {
                            if (!checkTerminate()) {
                                ObservableFlatMap$InnerObserver observableFlatMap$InnerObserver = observableFlatMap$InnerObserverArr[i5];
                                cWbN6pumKk cwbn6pumkk = observableFlatMap$InnerObserver.queue;
                                if (cwbn6pumkk != null) {
                                    while (true) {
                                        try {
                                            Object poll2 = cwbn6pumkk.poll();
                                            if (poll2 == null) {
                                                break;
                                            }
                                            oooO.onNext(poll2);
                                            if (checkTerminate()) {
                                                return;
                                            }
                                        } catch (Throwable th) {
                                            DxDJysLV5r.OooOoo0(th);
                                            observableFlatMap$InnerObserver.dispose();
                                            this.errors.addThrowable(th);
                                            if (!checkTerminate()) {
                                                removeInner(observableFlatMap$InnerObserver);
                                                i4++;
                                                i2 = i5 + 1;
                                                if (i2 != length) {
                                                }
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }
                                boolean z2 = observableFlatMap$InnerObserver.done;
                                cWbN6pumKk cwbn6pumkk2 = observableFlatMap$InnerObserver.queue;
                                if (z2 && (cwbn6pumkk2 == null || cwbn6pumkk2.isEmpty())) {
                                    removeInner(observableFlatMap$InnerObserver);
                                    if (!checkTerminate()) {
                                        i4++;
                                    } else {
                                        return;
                                    }
                                }
                                i2 = i5 + 1;
                                if (i2 != length) {
                                    i7++;
                                }
                                i2 = 0;
                                i7++;
                            } else {
                                return;
                            }
                        }
                        this.lastIndex = i5;
                        this.lastId = observableFlatMap$InnerObserverArr[i5].id;
                    }
                    if (i4 == 0) {
                        i3 = addAndGet(-i3);
                        if (i3 == 0) {
                            return;
                        }
                    } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                        subscribeMore(i4);
                    }
                } else {
                    Throwable terminate = this.errors.terminate();
                    if (terminate == HISPj7KHQ7.HISPj7KHQ7) {
                        return;
                    }
                    if (terminate == null) {
                        oooO.onComplete();
                        return;
                    } else {
                        oooO.onError(terminate);
                        return;
                    }
                }
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                subscribeMore(i4);
            }
        }
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            drain();
        }
    }

    public void onError(Throwable th) {
        if (this.done) {
            DxDJysLV5r.OooOOo(th);
        } else if (this.errors.addThrowable(th)) {
            this.done = true;
            drain();
        } else {
            DxDJysLV5r.OooOOo(th);
        }
    }

    public void onNext(T t) {
        if (!this.done) {
            try {
                Object apply = this.mapper.apply(t);
                C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null ObservableSource");
                C7789OooO0oo oooO0oo = (C7789OooO0oo) apply;
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    synchronized (this) {
                        try {
                            int i = this.wip;
                            if (i == this.maxConcurrency) {
                                this.sources.offer(oooO0oo);
                                return;
                            }
                            this.wip = i + 1;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                subscribeInner(oooO0oo);
            } catch (Throwable th2) {
                DxDJysLV5r.OooOoo0(th2);
                this.upstream.dispose();
                onError(th2);
            }
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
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
            if (length != 0) {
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
            } else {
                return;
            }
        }
    }

    public void subscribeInner(C7789OooO0oo oooO0oo) {
        boolean z;
        while (oooO0oo instanceof Callable) {
            if (tryEmitScalar((Callable) oooO0oo) && this.maxConcurrency != Integer.MAX_VALUE) {
                synchronized (this) {
                    try {
                        oooO0oo = this.sources.poll();
                        if (oooO0oo == null) {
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
            oooO0oo.subscribe(observableFlatMap$InnerObserver);
        }
    }

    public void subscribeMore(int i) {
        while (true) {
            int i2 = i - 1;
            if (i != 0) {
                synchronized (this) {
                    try {
                        C7789OooO0oo poll = this.sources.poll();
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
            cWbN6pumKk cwbn6pumkk = observableFlatMap$InnerObserver.queue;
            if (cwbn6pumkk == null) {
                cwbn6pumkk = new C7960HISPj7KHQ7(this.bufferSize);
                observableFlatMap$InnerObserver.queue = cwbn6pumkk;
            }
            cwbn6pumkk.offer(u);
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

    public boolean tryEmitScalar(Callable<? extends U> callable) {
        try {
            Object call = callable.call();
            if (call == null) {
                return true;
            }
            if (get() != 0 || !compareAndSet(0, 1)) {
                C7897R7N8DF4OVS r7n8df4ovs = this.queue;
                if (r7n8df4ovs == null) {
                    r7n8df4ovs = this.maxConcurrency == Integer.MAX_VALUE ? new C7960HISPj7KHQ7(this.bufferSize) : new SpscArrayQueue(this.maxConcurrency);
                    this.queue = r7n8df4ovs;
                }
                if (!r7n8df4ovs.offer(call)) {
                    onError(new IllegalStateException("Scalar queue full?!"));
                    return true;
                } else if (getAndIncrement() != 0) {
                    return false;
                }
            } else {
                this.downstream.onNext(call);
                if (decrementAndGet() == 0) {
                    return true;
                }
            }
            drainLoop();
            return true;
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            this.errors.addThrowable(th);
            drain();
            return true;
        }
    }
}
