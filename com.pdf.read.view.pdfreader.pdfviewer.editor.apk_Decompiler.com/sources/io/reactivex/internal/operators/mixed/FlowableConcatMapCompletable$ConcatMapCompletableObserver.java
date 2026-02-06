package io.reactivex.internal.operators.mixed;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7897R7N8DF4OVS;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;

final class FlowableConcatMapCompletable$ConcatMapCompletableObserver<T> extends AtomicInteger implements C7800SJowARcXwM, Wja3o2vx62 {
    private static final long serialVersionUID = 3610901111000061034L;
    volatile boolean active;
    int consumed;
    volatile boolean disposed;
    volatile boolean done;
    final C7801Wja3o2vx62 downstream;
    final ErrorMode errorMode;
    final AtomicThrowable errors = new AtomicThrowable();
    final ConcatMapInnerObserver inner = new ConcatMapInnerObserver(this);
    final C7867SJowARcXwM mapper;
    final int prefetch;
    final C7897R7N8DF4OVS queue;
    DxDJysLV5r upstream;

    public static final class ConcatMapInnerObserver extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62 {
        private static final long serialVersionUID = 5638352172918776687L;
        final FlowableConcatMapCompletable$ConcatMapCompletableObserver<?> parent;

        public ConcatMapInnerObserver(FlowableConcatMapCompletable$ConcatMapCompletableObserver<?> flowableConcatMapCompletable$ConcatMapCompletableObserver) {
            this.parent = flowableConcatMapCompletable$ConcatMapCompletableObserver;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public void onComplete() {
            this.parent.innerComplete();
        }

        public void onError(Throwable th) {
            this.parent.innerError(th);
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.replace(this, wja3o2vx62);
        }
    }

    public FlowableConcatMapCompletable$ConcatMapCompletableObserver(C7801Wja3o2vx62 wja3o2vx62, C7867SJowARcXwM sJowARcXwM, ErrorMode errorMode2, int i) {
        this.downstream = wja3o2vx62;
        this.mapper = sJowARcXwM;
        this.errorMode = errorMode2;
        this.prefetch = i;
        this.queue = new SpscArrayQueue(i);
    }

    public void dispose() {
        this.disposed = true;
        this.upstream.cancel();
        this.inner.dispose();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            while (!this.disposed) {
                if (!this.active) {
                    if (this.errorMode != ErrorMode.BOUNDARY || this.errors.get() == null) {
                        boolean z = this.done;
                        Object poll = this.queue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            Throwable terminate = this.errors.terminate();
                            if (terminate != null) {
                                this.downstream.onError(terminate);
                                return;
                            } else {
                                this.downstream.onComplete();
                                return;
                            }
                        } else if (!z2) {
                            int i = this.prefetch;
                            int i2 = i - (i >> 1);
                            int i3 = this.consumed + 1;
                            if (i3 == i2) {
                                this.consumed = 0;
                                this.upstream.request((long) i2);
                            } else {
                                this.consumed = i3;
                            }
                            try {
                                Object apply = this.mapper.apply(poll);
                                C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null CompletableSource");
                                C7803eyd3OXAZgV eyd3oxazgv = (C7803eyd3OXAZgV) apply;
                                this.active = true;
                                ((C7780HISPj7KHQ7) eyd3oxazgv).eyd3OXAZgV(this.inner);
                            } catch (Throwable th) {
                                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
                                this.queue.clear();
                                this.upstream.cancel();
                                this.errors.addThrowable(th);
                                this.downstream.onError(this.errors.terminate());
                                return;
                            }
                        }
                    } else {
                        this.queue.clear();
                        this.downstream.onError(this.errors.terminate());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
            this.queue.clear();
        }
    }

    public void innerComplete() {
        this.active = false;
        drain();
    }

    public void innerError(Throwable th) {
        if (!this.errors.addThrowable(th)) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
        } else if (this.errorMode == ErrorMode.IMMEDIATE) {
            this.upstream.cancel();
            Throwable terminate = this.errors.terminate();
            if (terminate != HISPj7KHQ7.HISPj7KHQ7) {
                this.downstream.onError(terminate);
            }
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        } else {
            this.active = false;
            drain();
        }
    }

    public boolean isDisposed() {
        return this.disposed;
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        if (!this.errors.addThrowable(th)) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
        } else if (this.errorMode == ErrorMode.IMMEDIATE) {
            this.inner.dispose();
            Throwable terminate = this.errors.terminate();
            if (terminate != HISPj7KHQ7.HISPj7KHQ7) {
                this.downstream.onError(terminate);
            }
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        } else {
            this.done = true;
            drain();
        }
    }

    public void onNext(T t) {
        if (this.queue.offer(t)) {
            drain();
            return;
        }
        this.upstream.cancel();
        onError(new MissingBackpressureException("Queue full?!"));
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request((long) this.prefetch);
        }
    }
}
