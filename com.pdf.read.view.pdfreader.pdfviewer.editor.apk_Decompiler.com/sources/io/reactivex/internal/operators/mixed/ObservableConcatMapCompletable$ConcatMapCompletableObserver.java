package io.reactivex.internal.operators.mixed;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.HISPj7KHQ7;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7780HISPj7KHQ7;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7801Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7803eyd3OXAZgV;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7898Wja3o2vx62;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableConcatMapCompletable$ConcatMapCompletableObserver<T> extends AtomicInteger implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = 3610901111000061034L;
    volatile boolean active;
    volatile boolean disposed;
    volatile boolean done;
    final C7801Wja3o2vx62 downstream;
    final ErrorMode errorMode;
    final AtomicThrowable errors = new AtomicThrowable();
    final ConcatMapInnerObserver inner = new ConcatMapInnerObserver(this);
    final C7867SJowARcXwM mapper;
    final int prefetch;
    cWbN6pumKk queue;
    Wja3o2vx62 upstream;

    public static final class ConcatMapInnerObserver extends AtomicReference<Wja3o2vx62> implements C7801Wja3o2vx62 {
        private static final long serialVersionUID = 5638352172918776687L;
        final ObservableConcatMapCompletable$ConcatMapCompletableObserver<?> parent;

        public ConcatMapInnerObserver(ObservableConcatMapCompletable$ConcatMapCompletableObserver<?> observableConcatMapCompletable$ConcatMapCompletableObserver) {
            this.parent = observableConcatMapCompletable$ConcatMapCompletableObserver;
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

    public ObservableConcatMapCompletable$ConcatMapCompletableObserver(C7801Wja3o2vx62 wja3o2vx62, C7867SJowARcXwM sJowARcXwM, ErrorMode errorMode2, int i) {
        this.downstream = wja3o2vx62;
        this.mapper = sJowARcXwM;
        this.errorMode = errorMode2;
        this.prefetch = i;
    }

    public void dispose() {
        this.disposed = true;
        this.upstream.dispose();
        this.inner.dispose();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        boolean z;
        C7803eyd3OXAZgV eyd3oxazgv;
        if (getAndIncrement() == 0) {
            AtomicThrowable atomicThrowable = this.errors;
            ErrorMode errorMode2 = this.errorMode;
            while (!this.disposed) {
                if (!this.active) {
                    if (errorMode2 != ErrorMode.BOUNDARY || atomicThrowable.get() == null) {
                        boolean z2 = this.done;
                        try {
                            Object poll = this.queue.poll();
                            if (poll != null) {
                                Object apply = this.mapper.apply(poll);
                                C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null CompletableSource");
                                eyd3oxazgv = (C7803eyd3OXAZgV) apply;
                                z = false;
                            } else {
                                eyd3oxazgv = null;
                                z = true;
                            }
                            if (z2 && z) {
                                this.disposed = true;
                                Throwable terminate = atomicThrowable.terminate();
                                if (terminate != null) {
                                    this.downstream.onError(terminate);
                                    return;
                                } else {
                                    this.downstream.onComplete();
                                    return;
                                }
                            } else if (!z) {
                                this.active = true;
                                ((C7780HISPj7KHQ7) eyd3oxazgv).eyd3OXAZgV(this.inner);
                            }
                        } catch (Throwable th) {
                            DxDJysLV5r.OooOoo0(th);
                            this.disposed = true;
                            this.queue.clear();
                            this.upstream.dispose();
                            atomicThrowable.addThrowable(th);
                            this.downstream.onError(atomicThrowable.terminate());
                            return;
                        }
                    } else {
                        this.disposed = true;
                        this.queue.clear();
                        this.downstream.onError(atomicThrowable.terminate());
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
            DxDJysLV5r.OooOOo(th);
        } else if (this.errorMode == ErrorMode.IMMEDIATE) {
            this.disposed = true;
            this.upstream.dispose();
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
            DxDJysLV5r.OooOOo(th);
        } else if (this.errorMode == ErrorMode.IMMEDIATE) {
            this.disposed = true;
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
        if (t != null) {
            this.queue.offer(t);
        }
        drain();
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            if (wja3o2vx62 instanceof C7898Wja3o2vx62) {
                C7898Wja3o2vx62 wja3o2vx622 = (C7898Wja3o2vx62) wja3o2vx62;
                int requestFusion = wja3o2vx622.requestFusion(3);
                if (requestFusion == 1) {
                    this.queue = wja3o2vx622;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    drain();
                    return;
                } else if (requestFusion == 2) {
                    this.queue = wja3o2vx622;
                    this.downstream.onSubscribe(this);
                    return;
                }
            }
            this.queue = new C7960HISPj7KHQ7(this.prefetch);
            this.downstream.onSubscribe(this);
        }
    }
}
