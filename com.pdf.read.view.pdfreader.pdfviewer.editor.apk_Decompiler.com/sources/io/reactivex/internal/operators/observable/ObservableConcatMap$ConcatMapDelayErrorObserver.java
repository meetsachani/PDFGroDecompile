package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.C7898Wja3o2vx62;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableConcatMap$ConcatMapDelayErrorObserver<T, R> extends AtomicInteger implements C7781OooO, Wja3o2vx62 {
    private static final long serialVersionUID = -6951100001833242599L;
    volatile boolean active;
    final int bufferSize;
    volatile boolean cancelled;
    volatile boolean done;
    final C7781OooO downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final C7867SJowARcXwM mapper;
    final DelayErrorInnerObserver<R> observer;
    cWbN6pumKk queue;
    int sourceMode;
    final boolean tillTheEnd;
    Wja3o2vx62 upstream;

    public static final class DelayErrorInnerObserver<R> extends AtomicReference<Wja3o2vx62> implements C7781OooO {
        private static final long serialVersionUID = 2620149119579502636L;
        final C7781OooO downstream;
        final ObservableConcatMap$ConcatMapDelayErrorObserver<?, R> parent;

        public DelayErrorInnerObserver(C7781OooO oooO, ObservableConcatMap$ConcatMapDelayErrorObserver<?, R> observableConcatMap$ConcatMapDelayErrorObserver) {
            this.downstream = oooO;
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
            if (observableConcatMap$ConcatMapDelayErrorObserver.error.addThrowable(th)) {
                if (!observableConcatMap$ConcatMapDelayErrorObserver.tillTheEnd) {
                    observableConcatMap$ConcatMapDelayErrorObserver.upstream.dispose();
                }
                observableConcatMap$ConcatMapDelayErrorObserver.active = false;
                observableConcatMap$ConcatMapDelayErrorObserver.drain();
                return;
            }
            DxDJysLV5r.OooOOo(th);
        }

        public void onNext(R r) {
            this.downstream.onNext(r);
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.replace(this, wja3o2vx62);
        }
    }

    public ObservableConcatMap$ConcatMapDelayErrorObserver(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM, int i, boolean z) {
        this.downstream = oooO;
        this.mapper = sJowARcXwM;
        this.bufferSize = i;
        this.tillTheEnd = z;
        this.observer = new DelayErrorInnerObserver<>(oooO, this);
    }

    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.observer.dispose();
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C7781OooO oooO = this.downstream;
            cWbN6pumKk cwbn6pumkk = this.queue;
            AtomicThrowable atomicThrowable = this.error;
            while (true) {
                if (!this.active) {
                    if (this.cancelled) {
                        cwbn6pumkk.clear();
                        return;
                    } else if (this.tillTheEnd || ((Throwable) atomicThrowable.get()) == null) {
                        boolean z = this.done;
                        try {
                            Object poll = cwbn6pumkk.poll();
                            boolean z2 = poll == null;
                            if (z && z2) {
                                this.cancelled = true;
                                Throwable terminate = atomicThrowable.terminate();
                                if (terminate != null) {
                                    oooO.onError(terminate);
                                    return;
                                } else {
                                    oooO.onComplete();
                                    return;
                                }
                            } else if (!z2) {
                                try {
                                    Object apply = this.mapper.apply(poll);
                                    C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null ObservableSource");
                                    C7789OooO0oo oooO0oo = (C7789OooO0oo) apply;
                                    if (oooO0oo instanceof Callable) {
                                        try {
                                            Object call = ((Callable) oooO0oo).call();
                                            if (call != null && !this.cancelled) {
                                                oooO.onNext(call);
                                            }
                                        } catch (Throwable th) {
                                            DxDJysLV5r.OooOoo0(th);
                                            atomicThrowable.addThrowable(th);
                                        }
                                    } else {
                                        this.active = true;
                                        oooO0oo.subscribe(this.observer);
                                    }
                                } catch (Throwable th2) {
                                    DxDJysLV5r.OooOoo0(th2);
                                    this.cancelled = true;
                                    this.upstream.dispose();
                                    cwbn6pumkk.clear();
                                    atomicThrowable.addThrowable(th2);
                                    oooO.onError(atomicThrowable.terminate());
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            DxDJysLV5r.OooOoo0(th3);
                            this.cancelled = true;
                            this.upstream.dispose();
                            atomicThrowable.addThrowable(th3);
                            oooO.onError(atomicThrowable.terminate());
                            return;
                        }
                    } else {
                        cwbn6pumkk.clear();
                        this.cancelled = true;
                        oooO.onError(atomicThrowable.terminate());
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
        if (this.error.addThrowable(th)) {
            this.done = true;
            drain();
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        if (this.sourceMode == 0) {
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
            this.queue = new C7960HISPj7KHQ7(this.bufferSize);
            this.downstream.onSubscribe(this);
        }
    }
}
