package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableFlatMapMaybe$FlatMapMaybeObserver<T, R> extends AtomicInteger implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = 8600231336733376951L;
    final AtomicInteger active = new AtomicInteger(1);
    volatile boolean cancelled;
    final boolean delayErrors;
    final C7781OooO downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final C7867SJowARcXwM mapper;
    final AtomicReference<C7960HISPj7KHQ7> queue = new AtomicReference<>();
    final HISPj7KHQ7 set = new Object();
    Wja3o2vx62 upstream;

    public final class InnerObserver extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0, Wja3o2vx62 {
        private static final long serialVersionUID = -502562646270949838L;

        public InnerObserver() {
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return DisposableHelper.isDisposed((Wja3o2vx62) get());
        }

        public void onComplete() {
            ObservableFlatMapMaybe$FlatMapMaybeObserver.this.innerComplete(this);
        }

        public void onError(Throwable th) {
            ObservableFlatMapMaybe$FlatMapMaybeObserver.this.innerError(this, th);
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }

        public void onSuccess(R r) {
            ObservableFlatMapMaybe$FlatMapMaybeObserver.this.innerSuccess(this, r);
        }
    }

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oO0OOOO0.HISPj7KHQ7, java.lang.Object] */
    public ObservableFlatMapMaybe$FlatMapMaybeObserver(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM, boolean z) {
        this.downstream = oooO;
        this.mapper = sJowARcXwM;
        this.delayErrors = z;
    }

    public void clear() {
        C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue.get();
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.clear();
        }
    }

    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.set.dispose();
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        C7781OooO oooO = this.downstream;
        AtomicInteger atomicInteger = this.active;
        AtomicReference<C7960HISPj7KHQ7> atomicReference = this.queue;
        int i = 1;
        while (!this.cancelled) {
            if (this.delayErrors || ((Throwable) this.errors.get()) == null) {
                boolean z = false;
                boolean z2 = atomicInteger.get() == 0;
                C7960HISPj7KHQ7 hISPj7KHQ7 = atomicReference.get();
                Object poll = hISPj7KHQ7 != null ? hISPj7KHQ7.poll() : null;
                if (poll == null) {
                    z = true;
                }
                if (z2 && z) {
                    Throwable terminate = this.errors.terminate();
                    if (terminate != null) {
                        oooO.onError(terminate);
                        return;
                    } else {
                        oooO.onComplete();
                        return;
                    }
                } else if (z) {
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    oooO.onNext(poll);
                }
            } else {
                Throwable terminate2 = this.errors.terminate();
                clear();
                oooO.onError(terminate2);
                return;
            }
        }
        clear();
    }

    public C7960HISPj7KHQ7 getOrCreateQueue() {
        while (true) {
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue.get();
            if (hISPj7KHQ7 != null) {
                return hISPj7KHQ7;
            }
            C7960HISPj7KHQ7 hISPj7KHQ72 = new C7960HISPj7KHQ7(C7778BsUTWEAMAI.o0000OO0);
            AtomicReference<C7960HISPj7KHQ7> atomicReference = this.queue;
            while (true) {
                if (atomicReference.compareAndSet((Object) null, hISPj7KHQ72)) {
                    return hISPj7KHQ72;
                }
                if (atomicReference.get() != null) {
                }
            }
        }
    }

    public void innerComplete(ObservableFlatMapMaybe$FlatMapMaybeObserver<T, R>.InnerObserver innerObserver) {
        this.set.eyd3OXAZgV(innerObserver);
        if (get() == 0) {
            boolean z = false;
            if (compareAndSet(0, 1)) {
                if (this.active.decrementAndGet() == 0) {
                    z = true;
                }
                C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue.get();
                if (z && (hISPj7KHQ7 == null || hISPj7KHQ7.isEmpty())) {
                    Throwable terminate = this.errors.terminate();
                    if (terminate != null) {
                        this.downstream.onError(terminate);
                        return;
                    } else {
                        this.downstream.onComplete();
                        return;
                    }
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
        this.set.eyd3OXAZgV(innerObserver);
        if (this.errors.addThrowable(th)) {
            if (!this.delayErrors) {
                this.upstream.dispose();
                this.set.dispose();
            }
            this.active.decrementAndGet();
            drain();
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void innerSuccess(ObservableFlatMapMaybe$FlatMapMaybeObserver<T, R>.InnerObserver innerObserver, R r) {
        this.set.eyd3OXAZgV(innerObserver);
        if (get() == 0) {
            boolean z = false;
            if (compareAndSet(0, 1)) {
                this.downstream.onNext(r);
                if (this.active.decrementAndGet() == 0) {
                    z = true;
                }
                C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue.get();
                if (!z || (hISPj7KHQ7 != null && !hISPj7KHQ7.isEmpty())) {
                    if (decrementAndGet() == 0) {
                        return;
                    }
                    drainLoop();
                }
                Throwable terminate = this.errors.terminate();
                if (terminate != null) {
                    this.downstream.onError(terminate);
                    return;
                } else {
                    this.downstream.onComplete();
                    return;
                }
            }
        }
        C7960HISPj7KHQ7 orCreateQueue = getOrCreateQueue();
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
        if (this.errors.addThrowable(th)) {
            if (!this.delayErrors) {
                this.set.dispose();
            }
            drain();
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        try {
            Object apply = this.mapper.apply(t);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null MaybeSource");
            C7784OooO0OO oooO0OO = (C7784OooO0OO) apply;
            this.active.getAndIncrement();
            InnerObserver innerObserver = new InnerObserver();
            if (!this.cancelled && this.set.Wja3o2vx62(innerObserver)) {
                ((C7798OyIbF7L6XB) oooO0OO).Wja3o2vx62(innerObserver);
            }
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            this.upstream.dispose();
            onError(th);
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
