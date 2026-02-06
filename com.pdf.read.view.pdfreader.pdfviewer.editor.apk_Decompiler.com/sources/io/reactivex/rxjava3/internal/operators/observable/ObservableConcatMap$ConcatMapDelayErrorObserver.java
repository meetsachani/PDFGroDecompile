package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O00.OooO00o;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0o0o0.C8139Wja3o2vx62;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableConcatMap$ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -6951100001833242599L;
    volatile boolean active;
    final int bufferSize;
    volatile boolean cancelled;
    volatile boolean done;
    final C8081OooO0Oo downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final SJowARcXwM mapper;
    final DelayErrorInnerObserver<R> observer;
    C8138R7N8DF4OVS queue;
    int sourceMode;
    final boolean tillTheEnd;
    C9997Wja3o2vx62 upstream;

    public static final class DelayErrorInnerObserver<R> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo {
        private static final long serialVersionUID = 2620149119579502636L;
        final C8081OooO0Oo downstream;
        final ObservableConcatMap$ConcatMapDelayErrorObserver<?, R> parent;

        public DelayErrorInnerObserver(C8081OooO0Oo oooO0Oo, ObservableConcatMap$ConcatMapDelayErrorObserver<?, R> observableConcatMap$ConcatMapDelayErrorObserver) {
            this.downstream = oooO0Oo;
            this.parent = observableConcatMap$ConcatMapDelayErrorObserver;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public void onComplete() {
            ObservableConcatMap$ConcatMapDelayErrorObserver<?, R> observableConcatMap$ConcatMapDelayErrorObserver = this.parent;
            observableConcatMap$ConcatMapDelayErrorObserver.active = false;
            observableConcatMap$ConcatMapDelayErrorObserver.drain();
        }

        public void onError(Throwable th) {
            ObservableConcatMap$ConcatMapDelayErrorObserver<?, R> observableConcatMap$ConcatMapDelayErrorObserver = this.parent;
            if (observableConcatMap$ConcatMapDelayErrorObserver.errors.tryAddThrowableOrReport(th)) {
                if (!observableConcatMap$ConcatMapDelayErrorObserver.tillTheEnd) {
                    observableConcatMap$ConcatMapDelayErrorObserver.upstream.dispose();
                }
                observableConcatMap$ConcatMapDelayErrorObserver.active = false;
                observableConcatMap$ConcatMapDelayErrorObserver.drain();
            }
        }

        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.replace(this, wja3o2vx62);
        }
    }

    public ObservableConcatMap$ConcatMapDelayErrorObserver(C8081OooO0Oo oooO0Oo, SJowARcXwM sJowARcXwM, int i, boolean z) {
        this.downstream = oooO0Oo;
        this.mapper = sJowARcXwM;
        this.bufferSize = i;
        this.tillTheEnd = z;
        this.observer = new DelayErrorInnerObserver<>(oooO0Oo, this);
    }

    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.observer.dispose();
        this.errors.tryTerminateAndReport();
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C8081OooO0Oo oooO0Oo = this.downstream;
            C8138R7N8DF4OVS r7n8df4ovs = this.queue;
            AtomicThrowable atomicThrowable = this.errors;
            while (true) {
                if (!this.active) {
                    if (this.cancelled) {
                        r7n8df4ovs.clear();
                        return;
                    } else if (this.tillTheEnd || ((Throwable) atomicThrowable.get()) == null) {
                        boolean z = this.done;
                        try {
                            Object poll = r7n8df4ovs.poll();
                            boolean z2 = poll == null;
                            if (z && z2) {
                                this.cancelled = true;
                                atomicThrowable.tryTerminateConsumer(oooO0Oo);
                                return;
                            } else if (!z2) {
                                try {
                                    Object apply = this.mapper.apply(poll);
                                    Objects.requireNonNull(apply, "The mapper returned a null ObservableSource");
                                    OooO0OO oooO0OO = (OooO0OO) apply;
                                    if (oooO0OO instanceof OooO00o) {
                                        try {
                                            Object obj = ((OooO00o) oooO0OO).get();
                                            if (obj != null && !this.cancelled) {
                                                oooO0Oo.onNext(obj);
                                            }
                                        } catch (Throwable th) {
                                            C3607eyd3OXAZgV.Oooo0OO(th);
                                            atomicThrowable.tryAddThrowableOrReport(th);
                                        }
                                    } else {
                                        this.active = true;
                                        oooO0OO.subscribe(this.observer);
                                    }
                                } catch (Throwable th2) {
                                    C3607eyd3OXAZgV.Oooo0OO(th2);
                                    this.cancelled = true;
                                    this.upstream.dispose();
                                    r7n8df4ovs.clear();
                                    atomicThrowable.tryAddThrowableOrReport(th2);
                                    atomicThrowable.tryTerminateConsumer(oooO0Oo);
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            C3607eyd3OXAZgV.Oooo0OO(th3);
                            this.cancelled = true;
                            this.upstream.dispose();
                            atomicThrowable.tryAddThrowableOrReport(th3);
                            atomicThrowable.tryTerminateConsumer(oooO0Oo);
                            return;
                        }
                    } else {
                        r7n8df4ovs.clear();
                        this.cancelled = true;
                        atomicThrowable.tryTerminateConsumer(oooO0Oo);
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.done = true;
            drain();
        }
    }

    public void onNext(T t) {
        if (this.sourceMode == 0) {
            this.queue.offer(t);
        }
        drain();
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            if (wja3o2vx62 instanceof C8139Wja3o2vx62) {
                C8139Wja3o2vx62 wja3o2vx622 = (C8139Wja3o2vx62) wja3o2vx62;
                int requestFusion = wja3o2vx622.requestFusion(3);
                if (requestFusion == 1) {
                    this.sourceMode = requestFusion;
                    this.queue = wja3o2vx622;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    drain();
                    return;
                } else if (requestFusion == 2) {
                    this.sourceMode = requestFusion;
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
