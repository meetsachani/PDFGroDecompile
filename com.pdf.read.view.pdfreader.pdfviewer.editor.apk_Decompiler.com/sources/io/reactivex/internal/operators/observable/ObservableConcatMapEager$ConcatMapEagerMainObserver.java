package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.InnerQueuedObserver;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo0.HISPj7KHQ7;
import oOOO0O0O.oO0Oo00.C7898Wja3o2vx62;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableConcatMapEager$ConcatMapEagerMainObserver<T, R> extends AtomicInteger implements C7781OooO, Wja3o2vx62, HISPj7KHQ7 {
    private static final long serialVersionUID = 8080567949447303262L;
    int activeCount;
    volatile boolean cancelled;
    InnerQueuedObserver<R> current;
    volatile boolean done;
    final C7781OooO downstream;
    final AtomicThrowable error = new AtomicThrowable();
    final ErrorMode errorMode;
    final C7867SJowARcXwM mapper;
    final int maxConcurrency;
    final ArrayDeque<InnerQueuedObserver<R>> observers = new ArrayDeque<>();
    final int prefetch;
    cWbN6pumKk queue;
    int sourceMode;
    Wja3o2vx62 upstream;

    public ObservableConcatMapEager$ConcatMapEagerMainObserver(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM, int i, int i2, ErrorMode errorMode2) {
        this.downstream = oooO;
        this.mapper = sJowARcXwM;
        this.maxConcurrency = i;
        this.prefetch = i2;
        this.errorMode = errorMode2;
    }

    public void dispose() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
            drainAndDispose();
        }
    }

    public void disposeAll() {
        InnerQueuedObserver<R> innerQueuedObserver = this.current;
        if (innerQueuedObserver != null) {
            innerQueuedObserver.dispose();
        }
        while (true) {
            InnerQueuedObserver poll = this.observers.poll();
            if (poll != null) {
                poll.dispose();
            } else {
                return;
            }
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            cWbN6pumKk cwbn6pumkk = this.queue;
            ArrayDeque<InnerQueuedObserver<R>> arrayDeque = this.observers;
            C7781OooO oooO = this.downstream;
            ErrorMode errorMode2 = this.errorMode;
            int i = 1;
            while (true) {
                int i2 = this.activeCount;
                while (true) {
                    if (i2 == this.maxConcurrency) {
                        break;
                    } else if (this.cancelled) {
                        cwbn6pumkk.clear();
                        disposeAll();
                        return;
                    } else if (errorMode2 != ErrorMode.IMMEDIATE || ((Throwable) this.error.get()) == null) {
                        try {
                            Object poll = cwbn6pumkk.poll();
                            if (poll == null) {
                                break;
                            }
                            Object apply = this.mapper.apply(poll);
                            C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null ObservableSource");
                            C7789OooO0oo oooO0oo = (C7789OooO0oo) apply;
                            InnerQueuedObserver innerQueuedObserver = new InnerQueuedObserver(this, this.prefetch);
                            arrayDeque.offer(innerQueuedObserver);
                            oooO0oo.subscribe(innerQueuedObserver);
                            i2++;
                        } catch (Throwable th) {
                            DxDJysLV5r.OooOoo0(th);
                            this.upstream.dispose();
                            cwbn6pumkk.clear();
                            disposeAll();
                            this.error.addThrowable(th);
                            oooO.onError(this.error.terminate());
                            return;
                        }
                    } else {
                        cwbn6pumkk.clear();
                        disposeAll();
                        oooO.onError(this.error.terminate());
                        return;
                    }
                }
                this.activeCount = i2;
                if (this.cancelled) {
                    cwbn6pumkk.clear();
                    disposeAll();
                    return;
                } else if (errorMode2 != ErrorMode.IMMEDIATE || ((Throwable) this.error.get()) == null) {
                    InnerQueuedObserver<R> innerQueuedObserver2 = this.current;
                    if (innerQueuedObserver2 == null) {
                        if (errorMode2 != ErrorMode.BOUNDARY || ((Throwable) this.error.get()) == null) {
                            boolean z = this.done;
                            InnerQueuedObserver<R> poll2 = arrayDeque.poll();
                            boolean z2 = poll2 == null;
                            if (!z || !z2) {
                                if (!z2) {
                                    this.current = poll2;
                                }
                                innerQueuedObserver2 = poll2;
                            } else if (((Throwable) this.error.get()) != null) {
                                cwbn6pumkk.clear();
                                disposeAll();
                                oooO.onError(this.error.terminate());
                                return;
                            } else {
                                oooO.onComplete();
                                return;
                            }
                        } else {
                            cwbn6pumkk.clear();
                            disposeAll();
                            oooO.onError(this.error.terminate());
                            return;
                        }
                    }
                    if (innerQueuedObserver2 != null) {
                        cWbN6pumKk queue2 = innerQueuedObserver2.queue();
                        while (!this.cancelled) {
                            boolean isDone = innerQueuedObserver2.isDone();
                            if (errorMode2 != ErrorMode.IMMEDIATE || ((Throwable) this.error.get()) == null) {
                                try {
                                    Object poll3 = queue2.poll();
                                    boolean z3 = poll3 == null;
                                    if (isDone && z3) {
                                        this.current = null;
                                        this.activeCount--;
                                    } else if (!z3) {
                                        oooO.onNext(poll3);
                                    }
                                } catch (Throwable th2) {
                                    DxDJysLV5r.OooOoo0(th2);
                                    this.error.addThrowable(th2);
                                    this.current = null;
                                    this.activeCount--;
                                }
                            } else {
                                cwbn6pumkk.clear();
                                disposeAll();
                                oooO.onError(this.error.terminate());
                                return;
                            }
                        }
                        cwbn6pumkk.clear();
                        disposeAll();
                        return;
                    }
                    i = addAndGet(-i);
                    if (i == 0) {
                        return;
                    }
                } else {
                    cwbn6pumkk.clear();
                    disposeAll();
                    oooO.onError(this.error.terminate());
                    return;
                }
            }
        }
    }

    public void drainAndDispose() {
        if (getAndIncrement() == 0) {
            do {
                this.queue.clear();
                disposeAll();
            } while (decrementAndGet() != 0);
        }
    }

    public void innerComplete(InnerQueuedObserver<R> innerQueuedObserver) {
        innerQueuedObserver.setDone();
        drain();
    }

    public void innerError(InnerQueuedObserver<R> innerQueuedObserver, Throwable th) {
        if (this.error.addThrowable(th)) {
            if (this.errorMode == ErrorMode.IMMEDIATE) {
                this.upstream.dispose();
            }
            innerQueuedObserver.setDone();
            drain();
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void innerNext(InnerQueuedObserver<R> innerQueuedObserver, R r) {
        innerQueuedObserver.queue().offer(r);
        drain();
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
            this.queue = new C7960HISPj7KHQ7(this.prefetch);
            this.downstream.onSubscribe(this);
        }
    }
}
