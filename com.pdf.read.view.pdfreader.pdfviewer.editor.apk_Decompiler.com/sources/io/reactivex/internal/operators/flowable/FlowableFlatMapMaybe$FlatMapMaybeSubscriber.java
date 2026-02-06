package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableFlatMapMaybe$FlatMapMaybeSubscriber<T, R> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = 8600231336733376951L;
    final AtomicInteger active = new AtomicInteger(1);
    volatile boolean cancelled;
    final boolean delayErrors;
    final eyd3OXAZgV downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final C7867SJowARcXwM mapper;
    final int maxConcurrency;
    final AtomicReference<C7960HISPj7KHQ7> queue = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();
    final HISPj7KHQ7 set = new Object();
    DxDJysLV5r upstream;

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
            FlowableFlatMapMaybe$FlatMapMaybeSubscriber.this.innerComplete(this);
        }

        public void onError(Throwable th) {
            FlowableFlatMapMaybe$FlatMapMaybeSubscriber.this.innerError(this, th);
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }

        public void onSuccess(R r) {
            FlowableFlatMapMaybe$FlatMapMaybeSubscriber.this.innerSuccess(this, r);
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.oO0OOOO0.HISPj7KHQ7, java.lang.Object] */
    public FlowableFlatMapMaybe$FlatMapMaybeSubscriber(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, boolean z, int i) {
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
        this.delayErrors = z;
        this.maxConcurrency = i;
    }

    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        this.set.dispose();
    }

    public void clear() {
        C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue.get();
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.clear();
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            drainLoop();
        }
    }

    public void drainLoop() {
        int i;
        boolean z;
        eyd3OXAZgV eyd3oxazgv = this.downstream;
        AtomicInteger atomicInteger = this.active;
        AtomicReference<C7960HISPj7KHQ7> atomicReference = this.queue;
        int i2 = 1;
        do {
            long j = this.requested.get();
            long j2 = 0;
            while (true) {
                i = (j2 > j ? 1 : (j2 == j ? 0 : -1));
                z = false;
                if (i == 0) {
                    break;
                } else if (this.cancelled) {
                    clear();
                    return;
                } else if (this.delayErrors || ((Throwable) this.errors.get()) == null) {
                    boolean z2 = atomicInteger.get() == 0;
                    C7960HISPj7KHQ7 hISPj7KHQ7 = atomicReference.get();
                    Object poll = hISPj7KHQ7 != null ? hISPj7KHQ7.poll() : null;
                    boolean z3 = poll == null;
                    if (z2 && z3) {
                        Throwable terminate = this.errors.terminate();
                        if (terminate != null) {
                            eyd3oxazgv.onError(terminate);
                            return;
                        } else {
                            eyd3oxazgv.onComplete();
                            return;
                        }
                    } else if (z3) {
                        break;
                    } else {
                        eyd3oxazgv.onNext(poll);
                        j2++;
                    }
                } else {
                    Throwable terminate2 = this.errors.terminate();
                    clear();
                    eyd3oxazgv.onError(terminate2);
                    return;
                }
            }
            if (i == 0) {
                if (this.cancelled) {
                    clear();
                    return;
                } else if (this.delayErrors || ((Throwable) this.errors.get()) == null) {
                    boolean z4 = atomicInteger.get() == 0;
                    C7960HISPj7KHQ7 hISPj7KHQ72 = atomicReference.get();
                    if (hISPj7KHQ72 == null || hISPj7KHQ72.isEmpty()) {
                        z = true;
                    }
                    if (z4 && z) {
                        Throwable terminate3 = this.errors.terminate();
                        if (terminate3 != null) {
                            eyd3oxazgv.onError(terminate3);
                            return;
                        } else {
                            eyd3oxazgv.onComplete();
                            return;
                        }
                    }
                } else {
                    Throwable terminate4 = this.errors.terminate();
                    clear();
                    eyd3oxazgv.onError(terminate4);
                    return;
                }
            }
            if (j2 != 0) {
                C4651Wja3o2vx62.OoooO(this.requested, j2);
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.upstream.request(j2);
                }
            }
            i2 = addAndGet(-i2);
        } while (i2 != 0);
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

    public void innerComplete(FlowableFlatMapMaybe$FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver) {
        this.set.eyd3OXAZgV(innerObserver);
        if (get() == 0) {
            boolean z = false;
            if (compareAndSet(0, 1)) {
                if (this.active.decrementAndGet() == 0) {
                    z = true;
                }
                C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue.get();
                if (!z || (hISPj7KHQ7 != null && !hISPj7KHQ7.isEmpty())) {
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(1);
                    }
                    if (decrementAndGet() != 0) {
                        drainLoop();
                        return;
                    }
                    return;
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
        this.active.decrementAndGet();
        if (this.maxConcurrency != Integer.MAX_VALUE) {
            this.upstream.request(1);
        }
        drain();
    }

    public void innerError(FlowableFlatMapMaybe$FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver, Throwable th) {
        this.set.eyd3OXAZgV(innerObserver);
        if (this.errors.addThrowable(th)) {
            if (!this.delayErrors) {
                this.upstream.cancel();
                this.set.dispose();
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.upstream.request(1);
            }
            this.active.decrementAndGet();
            drain();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void innerSuccess(FlowableFlatMapMaybe$FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver, R r) {
        this.set.eyd3OXAZgV(innerObserver);
        if (get() == 0) {
            boolean z = false;
            if (compareAndSet(0, 1)) {
                if (this.active.decrementAndGet() == 0) {
                    z = true;
                }
                if (this.requested.get() != 0) {
                    this.downstream.onNext(r);
                    C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue.get();
                    if (!z || (hISPj7KHQ7 != null && !hISPj7KHQ7.isEmpty())) {
                        C4651Wja3o2vx62.OoooO(this.requested, 1);
                        if (this.maxConcurrency != Integer.MAX_VALUE) {
                            this.upstream.request(1);
                        }
                    } else {
                        Throwable terminate = this.errors.terminate();
                        if (terminate != null) {
                            this.downstream.onError(terminate);
                            return;
                        } else {
                            this.downstream.onComplete();
                            return;
                        }
                    }
                } else {
                    C7960HISPj7KHQ7 orCreateQueue = getOrCreateQueue();
                    synchronized (orCreateQueue) {
                        orCreateQueue.offer(r);
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
                drainLoop();
            }
        }
        C7960HISPj7KHQ7 orCreateQueue2 = getOrCreateQueue();
        synchronized (orCreateQueue2) {
            orCreateQueue2.offer(r);
        }
        this.active.decrementAndGet();
        if (getAndIncrement() != 0) {
            return;
        }
        drainLoop();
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
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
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
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
            this.upstream.cancel();
            onError(th);
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            int i = this.maxConcurrency;
            if (i == Integer.MAX_VALUE) {
                dxDJysLV5r.request(Long.MAX_VALUE);
            } else {
                dxDJysLV5r.request((long) i);
            }
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            drain();
        }
    }
}
