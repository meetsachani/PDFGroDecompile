package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8139Wja3o2vx62;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableConcatMap$SourceObserver<T, U> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = 8828587559905699186L;
    volatile boolean active;
    final int bufferSize;
    volatile boolean disposed;
    volatile boolean done;
    final C8081OooO0Oo downstream;
    int fusionMode;
    final InnerObserver<U> inner;
    final SJowARcXwM mapper;
    C8138R7N8DF4OVS queue;
    C9997Wja3o2vx62 upstream;

    public static final class InnerObserver<U> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo {
        private static final long serialVersionUID = -7449079488798789337L;
        final C8081OooO0Oo downstream;
        final ObservableConcatMap$SourceObserver<?, ?> parent;

        public InnerObserver(C8081OooO0Oo oooO0Oo, ObservableConcatMap$SourceObserver<?, ?> observableConcatMap$SourceObserver) {
            this.downstream = oooO0Oo;
            this.parent = observableConcatMap$SourceObserver;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public void onComplete() {
            this.parent.innerComplete();
        }

        public void onError(Throwable th) {
            this.parent.dispose();
            this.downstream.onError(th);
        }

        public void onNext(U u) {
            this.downstream.onNext(u);
        }

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.replace(this, wja3o2vx62);
        }
    }

    public ObservableConcatMap$SourceObserver(C8081OooO0Oo oooO0Oo, SJowARcXwM sJowARcXwM, int i) {
        this.downstream = oooO0Oo;
        this.mapper = sJowARcXwM;
        this.bufferSize = i;
        this.inner = new InnerObserver<>(oooO0Oo, this);
    }

    public void dispose() {
        this.disposed = true;
        this.inner.dispose();
        this.upstream.dispose();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            while (!this.disposed) {
                if (!this.active) {
                    boolean z = this.done;
                    try {
                        Object poll = this.queue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            this.disposed = true;
                            this.downstream.onComplete();
                            return;
                        } else if (!z2) {
                            try {
                                Object apply = this.mapper.apply(poll);
                                Objects.requireNonNull(apply, "The mapper returned a null ObservableSource");
                                OooO0OO oooO0OO = (OooO0OO) apply;
                                this.active = true;
                                oooO0OO.subscribe(this.inner);
                            } catch (Throwable th) {
                                C3607eyd3OXAZgV.Oooo0OO(th);
                                dispose();
                                this.queue.clear();
                                this.downstream.onError(th);
                                return;
                            }
                        }
                    } catch (Throwable th2) {
                        C3607eyd3OXAZgV.Oooo0OO(th2);
                        dispose();
                        this.queue.clear();
                        this.downstream.onError(th2);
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
            return;
        }
        this.done = true;
        dispose();
        this.downstream.onError(th);
    }

    public void onNext(T t) {
        if (!this.done) {
            if (this.fusionMode == 0) {
                this.queue.offer(t);
            }
            drain();
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            if (wja3o2vx62 instanceof C8139Wja3o2vx62) {
                C8139Wja3o2vx62 wja3o2vx622 = (C8139Wja3o2vx62) wja3o2vx62;
                int requestFusion = wja3o2vx622.requestFusion(3);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = wja3o2vx622;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    drain();
                    return;
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
                    this.queue = wja3o2vx622;
                    this.downstream.onSubscribe(this);
                    return;
                }
            }
            this.queue = new C8140cWbN6pumKk(this.bufferSize);
            this.downstream.onSubscribe(this);
        }
    }
}
