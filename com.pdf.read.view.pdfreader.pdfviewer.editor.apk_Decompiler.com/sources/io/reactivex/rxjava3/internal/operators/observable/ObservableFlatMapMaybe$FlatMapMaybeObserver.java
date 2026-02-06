package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.DxDJysLV5r;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableFlatMapMaybe$FlatMapMaybeObserver<T, R> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 8600231336733376951L;
    final AtomicInteger active = new AtomicInteger(1);
    volatile boolean cancelled;
    final boolean delayErrors;
    final C8081OooO0Oo downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final SJowARcXwM mapper;
    final AtomicReference<C8140cWbN6pumKk> queue = new AtomicReference<>();
    final C9996HISPj7KHQ7 set = new Object();
    C9997Wja3o2vx62 upstream;

    public final class InnerObserver extends AtomicReference<C9997Wja3o2vx62> implements cWbN6pumKk, C9997Wja3o2vx62 {
        private static final long serialVersionUID = -502562646270949838L;

        public InnerObserver() {
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((C9997Wja3o2vx62) get());
        }

        public void onComplete() {
            ObservableFlatMapMaybe$FlatMapMaybeObserver.this.innerComplete(this);
        }

        public void onError(Throwable th) {
            ObservableFlatMapMaybe$FlatMapMaybeObserver.this.innerError(this, th);
        }

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }

        public void onSuccess(R r) {
            ObservableFlatMapMaybe$FlatMapMaybeObserver.this.innerSuccess(this, r);
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [java.lang.Object, oOOO0O0O.ooOOoOoo.HISPj7KHQ7] */
    public ObservableFlatMapMaybe$FlatMapMaybeObserver(C8081OooO0Oo oooO0Oo, SJowARcXwM sJowARcXwM, boolean z) {
        this.downstream = oooO0Oo;
        this.mapper = sJowARcXwM;
        this.delayErrors = z;
    }

    public void clear() {
        C8140cWbN6pumKk cwbn6pumkk = this.queue.get();
        if (cwbn6pumkk != null) {
            cwbn6pumkk.clear();
        }
    }

    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.set.dispose();
        this.errors.tryTerminateAndReport();
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        C8081OooO0Oo oooO0Oo = this.downstream;
        AtomicInteger atomicInteger = this.active;
        AtomicReference<C8140cWbN6pumKk> atomicReference = this.queue;
        int i = 1;
        while (!this.cancelled) {
            if (this.delayErrors || ((Throwable) this.errors.get()) == null) {
                boolean z = false;
                boolean z2 = atomicInteger.get() == 0;
                C8140cWbN6pumKk cwbn6pumkk = atomicReference.get();
                Object poll = cwbn6pumkk != null ? cwbn6pumkk.poll() : null;
                if (poll == null) {
                    z = true;
                }
                if (z2 && z) {
                    this.errors.tryTerminateConsumer(oooO0Oo);
                    return;
                } else if (z) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    oooO0Oo.onNext(poll);
                }
            } else {
                clear();
                this.errors.tryTerminateConsumer(oooO0Oo);
                return;
            }
        }
        clear();
    }

    public C8140cWbN6pumKk getOrCreateQueue() {
        C8140cWbN6pumKk cwbn6pumkk = this.queue.get();
        if (cwbn6pumkk != null) {
            return cwbn6pumkk;
        }
        C8140cWbN6pumKk cwbn6pumkk2 = new C8140cWbN6pumKk(DxDJysLV5r.o0000OO0);
        AtomicReference<C8140cWbN6pumKk> atomicReference = this.queue;
        while (!atomicReference.compareAndSet((Object) null, cwbn6pumkk2)) {
            if (atomicReference.get() != null) {
                return this.queue.get();
            }
        }
        return cwbn6pumkk2;
    }

    public void innerComplete(ObservableFlatMapMaybe$FlatMapMaybeObserver<T, R>.InnerObserver innerObserver) {
        this.set.Wja3o2vx62(innerObserver);
        if (get() == 0) {
            boolean z = false;
            if (compareAndSet(0, 1)) {
                if (this.active.decrementAndGet() == 0) {
                    z = true;
                }
                C8140cWbN6pumKk cwbn6pumkk = this.queue.get();
                if (z && (cwbn6pumkk == null || cwbn6pumkk.isEmpty())) {
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                } else if (decrementAndGet() != 0) {
                    drainLoop();
                    return;
                } else {
                    return;
                }
            }
        }
        this.active.decrementAndGet();
        drain();
    }

    public void innerError(ObservableFlatMapMaybe$FlatMapMaybeObserver<T, R>.InnerObserver innerObserver, Throwable th) {
        this.set.Wja3o2vx62(innerObserver);
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (!this.delayErrors) {
                this.upstream.dispose();
                this.set.dispose();
            }
            this.active.decrementAndGet();
            drain();
        }
    }

    public void innerSuccess(ObservableFlatMapMaybe$FlatMapMaybeObserver<T, R>.InnerObserver innerObserver, R r) {
        this.set.Wja3o2vx62(innerObserver);
        if (get() == 0) {
            boolean z = false;
            if (compareAndSet(0, 1)) {
                this.downstream.onNext(r);
                if (this.active.decrementAndGet() == 0) {
                    z = true;
                }
                C8140cWbN6pumKk cwbn6pumkk = this.queue.get();
                if (!z || (cwbn6pumkk != null && !cwbn6pumkk.isEmpty())) {
                    if (decrementAndGet() == 0) {
                        return;
                    }
                    drainLoop();
                }
                this.errors.tryTerminateConsumer(this.downstream);
                return;
            }
        }
        C8140cWbN6pumKk orCreateQueue = getOrCreateQueue();
        synchronized (orCreateQueue) {
            orCreateQueue.offer(r);
        }
        this.active.decrementAndGet();
        if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public void onComplete() {
        this.active.decrementAndGet();
        drain();
    }

    public void onError(Throwable th) {
        this.active.decrementAndGet();
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (!this.delayErrors) {
                this.set.dispose();
            }
            drain();
        }
    }

    public void onNext(T t) {
        try {
            Object apply = this.mapper.apply(t);
            Objects.requireNonNull(apply, "The mapper returned a null MaybeSource");
            C8900eyd3OXAZgV.OooO0O0(apply);
            this.active.getAndIncrement();
            InnerObserver innerObserver = new InnerObserver();
            if (!this.cancelled && this.set.HISPj7KHQ7(innerObserver)) {
                throw null;
            }
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            this.upstream.dispose();
            onError(th);
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
