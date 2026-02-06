package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableFlatMapMaybe$FlatMapMaybeSubscriber<T, R> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = 8600231336733376951L;
    final AtomicInteger active = new AtomicInteger(1);
    volatile boolean cancelled;
    final boolean delayErrors;
    final eyd3OXAZgV downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final SJowARcXwM mapper;
    final int maxConcurrency;
    final AtomicReference<C8140cWbN6pumKk> queue = new AtomicReference<>();
    final AtomicLong requested = new AtomicLong();
    final C9996HISPj7KHQ7 set = new Object();
    DxDJysLV5r upstream;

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
            FlowableFlatMapMaybe$FlatMapMaybeSubscriber.this.innerComplete(this);
        }

        public void onError(Throwable th) {
            FlowableFlatMapMaybe$FlatMapMaybeSubscriber.this.innerError(this, th);
        }

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }

        public void onSuccess(R r) {
            FlowableFlatMapMaybe$FlatMapMaybeSubscriber.this.innerSuccess(this, r);
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, oOOO0O0O.ooOOoOoo.HISPj7KHQ7] */
    public FlowableFlatMapMaybe$FlatMapMaybeSubscriber(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, boolean z, int i) {
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
        this.delayErrors = z;
        this.maxConcurrency = i;
    }

    public static boolean checkTerminate(boolean z, C8140cWbN6pumKk cwbn6pumkk) {
        return z && (cwbn6pumkk == null || cwbn6pumkk.isEmpty());
    }

    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        this.set.dispose();
        this.errors.tryTerminateAndReport();
    }

    public void clear() {
        C8140cWbN6pumKk cwbn6pumkk = this.queue.get();
        if (cwbn6pumkk != null) {
            cwbn6pumkk.clear();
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
        AtomicReference<C8140cWbN6pumKk> atomicReference = this.queue;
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
                    C8140cWbN6pumKk cwbn6pumkk = atomicReference.get();
                    Object poll = cwbn6pumkk != null ? cwbn6pumkk.poll() : null;
                    boolean z3 = poll == null;
                    if (z2 && z3) {
                        this.errors.tryTerminateConsumer(eyd3oxazgv);
                        return;
                    } else if (z3) {
                        break;
                    } else {
                        eyd3oxazgv.onNext(poll);
                        j2++;
                    }
                } else {
                    clear();
                    this.errors.tryTerminateConsumer(eyd3oxazgv);
                    return;
                }
            }
            if (i == 0) {
                if (this.cancelled) {
                    clear();
                    return;
                } else if (this.delayErrors || ((Throwable) this.errors.get()) == null) {
                    boolean z4 = atomicInteger.get() == 0;
                    C8140cWbN6pumKk cwbn6pumkk2 = atomicReference.get();
                    if (cwbn6pumkk2 == null || cwbn6pumkk2.isEmpty()) {
                        z = true;
                    }
                    if (z4 && z) {
                        this.errors.tryTerminateConsumer(eyd3oxazgv);
                        return;
                    }
                } else {
                    clear();
                    this.errors.tryTerminateConsumer(eyd3oxazgv);
                    return;
                }
            }
            if (j2 != 0) {
                C3595DxDJysLV5r.Oooo0o(this.requested, j2);
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.upstream.request(j2);
                }
            }
            i2 = addAndGet(-i2);
        } while (i2 != 0);
    }

    public C8140cWbN6pumKk getOrCreateQueue() {
        C8140cWbN6pumKk cwbn6pumkk = this.queue.get();
        if (cwbn6pumkk != null) {
            return cwbn6pumkk;
        }
        C8140cWbN6pumKk cwbn6pumkk2 = new C8140cWbN6pumKk(oOOO0O0O.oO0o000O.DxDJysLV5r.o0000OO0);
        AtomicReference<C8140cWbN6pumKk> atomicReference = this.queue;
        while (!atomicReference.compareAndSet((Object) null, cwbn6pumkk2)) {
            if (atomicReference.get() != null) {
                return this.queue.get();
            }
        }
        return cwbn6pumkk2;
    }

    public void innerComplete(FlowableFlatMapMaybe$FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver) {
        this.set.Wja3o2vx62(innerObserver);
        if (get() == 0) {
            boolean z = false;
            if (compareAndSet(0, 1)) {
                if (this.active.decrementAndGet() == 0) {
                    z = true;
                }
                if (checkTerminate(z, this.queue.get())) {
                    this.errors.tryTerminateConsumer(this.downstream);
                    return;
                }
                if (this.maxConcurrency != Integer.MAX_VALUE) {
                    this.upstream.request(1);
                }
                if (decrementAndGet() != 0) {
                    drainLoop();
                    return;
                }
                return;
            }
        }
        this.active.decrementAndGet();
        if (this.maxConcurrency != Integer.MAX_VALUE) {
            this.upstream.request(1);
        }
        drain();
    }

    public void innerError(FlowableFlatMapMaybe$FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver, Throwable th) {
        this.set.Wja3o2vx62(innerObserver);
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (!this.delayErrors) {
                this.upstream.cancel();
                this.set.dispose();
            } else if (this.maxConcurrency != Integer.MAX_VALUE) {
                this.upstream.request(1);
            }
            this.active.decrementAndGet();
            drain();
        }
    }

    public void innerSuccess(FlowableFlatMapMaybe$FlatMapMaybeSubscriber<T, R>.InnerObserver innerObserver, R r) {
        this.set.Wja3o2vx62(innerObserver);
        if (get() == 0) {
            boolean z = false;
            if (compareAndSet(0, 1)) {
                if (this.active.decrementAndGet() == 0) {
                    z = true;
                }
                if (this.requested.get() != 0) {
                    this.downstream.onNext(r);
                    if (checkTerminate(z, this.queue.get())) {
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                    C3595DxDJysLV5r.Oooo0o(this.requested, 1);
                    if (this.maxConcurrency != Integer.MAX_VALUE) {
                        this.upstream.request(1);
                    }
                } else {
                    C8140cWbN6pumKk orCreateQueue = getOrCreateQueue();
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
        C8140cWbN6pumKk orCreateQueue2 = getOrCreateQueue();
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
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            drain();
        }
    }
}
