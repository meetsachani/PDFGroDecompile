package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscribers.InnerQueuedSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oO0Ooo.C7986eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableConcatMapEager$ConcatMapEagerDelayErrorSubscriber<T, R> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r, C7986eyd3OXAZgV {
    private static final long serialVersionUID = -4255299542215038287L;
    volatile boolean cancelled;
    volatile InnerQueuedSubscriber<R> current;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    final ErrorMode errorMode;
    final AtomicThrowable errors = new AtomicThrowable();
    final C7867SJowARcXwM mapper;
    final int maxConcurrency;
    final int prefetch;
    final AtomicLong requested = new AtomicLong();
    final C7960HISPj7KHQ7 subscribers;
    DxDJysLV5r upstream;

    public FlowableConcatMapEager$ConcatMapEagerDelayErrorSubscriber(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, int i, int i2, ErrorMode errorMode2) {
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
        this.maxConcurrency = i;
        this.prefetch = i2;
        this.errorMode = errorMode2;
        this.subscribers = new C7960HISPj7KHQ7(Math.min(i2, i));
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            drainAndCancel();
        }
    }

    public void cancelAll() {
        InnerQueuedSubscriber<R> innerQueuedSubscriber = this.current;
        this.current = null;
        if (innerQueuedSubscriber != null) {
            innerQueuedSubscriber.cancel();
        }
        while (true) {
            InnerQueuedSubscriber innerQueuedSubscriber2 = (InnerQueuedSubscriber) this.subscribers.poll();
            if (innerQueuedSubscriber2 != null) {
                innerQueuedSubscriber2.cancel();
            } else {
                return;
            }
        }
    }

    public void drain() {
        InnerQueuedSubscriber<R> innerQueuedSubscriber;
        int i;
        long j;
        long j2;
        boolean z;
        cWbN6pumKk queue;
        int i2;
        if (getAndIncrement() == 0) {
            InnerQueuedSubscriber<R> innerQueuedSubscriber2 = this.current;
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            ErrorMode errorMode2 = this.errorMode;
            int i3 = 1;
            while (true) {
                long j3 = this.requested.get();
                if (innerQueuedSubscriber2 != null) {
                    innerQueuedSubscriber = innerQueuedSubscriber2;
                } else if (errorMode2 == ErrorMode.END || ((Throwable) this.errors.get()) == null) {
                    boolean z2 = this.done;
                    innerQueuedSubscriber = (InnerQueuedSubscriber) this.subscribers.poll();
                    if (z2 && innerQueuedSubscriber == null) {
                        Throwable terminate = this.errors.terminate();
                        if (terminate != null) {
                            eyd3oxazgv.onError(terminate);
                            return;
                        } else {
                            eyd3oxazgv.onComplete();
                            return;
                        }
                    } else if (innerQueuedSubscriber != null) {
                        this.current = innerQueuedSubscriber;
                    }
                } else {
                    cancelAll();
                    eyd3oxazgv.onError(this.errors.terminate());
                    return;
                }
                if (innerQueuedSubscriber == null || (queue = innerQueuedSubscriber.queue()) == null) {
                    i = i3;
                    z = false;
                    j2 = 0;
                    j = 0;
                } else {
                    j = 0;
                    while (true) {
                        i2 = (j > j3 ? 1 : (j == j3 ? 0 : -1));
                        i = i3;
                        if (i2 == 0) {
                            break;
                        } else if (this.cancelled) {
                            cancelAll();
                            return;
                        } else if (errorMode2 != ErrorMode.IMMEDIATE || ((Throwable) this.errors.get()) == null) {
                            boolean isDone = innerQueuedSubscriber.isDone();
                            try {
                                Object poll = queue.poll();
                                boolean z3 = poll == null;
                                if (isDone && z3) {
                                    this.current = null;
                                    this.upstream.request(1);
                                    innerQueuedSubscriber = null;
                                    z = true;
                                    break;
                                } else if (z3) {
                                    break;
                                } else {
                                    eyd3oxazgv.onNext(poll);
                                    j++;
                                    innerQueuedSubscriber.requestOne();
                                    i3 = i;
                                }
                            } catch (Throwable th) {
                                Throwable th2 = th;
                                oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th2);
                                this.current = null;
                                innerQueuedSubscriber.cancel();
                                cancelAll();
                                eyd3oxazgv.onError(th2);
                                return;
                            }
                        } else {
                            this.current = null;
                            innerQueuedSubscriber.cancel();
                            cancelAll();
                            eyd3oxazgv.onError(this.errors.terminate());
                            return;
                        }
                    }
                    z = false;
                    if (i2 == 0) {
                        if (this.cancelled) {
                            cancelAll();
                            return;
                        } else if (errorMode2 != ErrorMode.IMMEDIATE || ((Throwable) this.errors.get()) == null) {
                            boolean isDone2 = innerQueuedSubscriber.isDone();
                            boolean isEmpty = queue.isEmpty();
                            if (isDone2 && isEmpty) {
                                this.current = null;
                                this.upstream.request(1);
                                innerQueuedSubscriber = null;
                                z = true;
                            }
                        } else {
                            this.current = null;
                            innerQueuedSubscriber.cancel();
                            cancelAll();
                            eyd3oxazgv.onError(this.errors.terminate());
                            return;
                        }
                    }
                    j2 = 0;
                }
                if (!(j == j2 || j3 == Long.MAX_VALUE)) {
                    this.requested.addAndGet(-j);
                }
                if (z) {
                    innerQueuedSubscriber2 = innerQueuedSubscriber;
                    i3 = i;
                } else {
                    i3 = addAndGet(-i);
                    if (i3 != 0) {
                        innerQueuedSubscriber2 = innerQueuedSubscriber;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public void drainAndCancel() {
        if (getAndIncrement() == 0) {
            do {
                cancelAll();
            } while (decrementAndGet() != 0);
        }
    }

    public void innerComplete(InnerQueuedSubscriber<R> innerQueuedSubscriber) {
        innerQueuedSubscriber.setDone();
        drain();
    }

    public void innerError(InnerQueuedSubscriber<R> innerQueuedSubscriber, Throwable th) {
        if (this.errors.addThrowable(th)) {
            innerQueuedSubscriber.setDone();
            if (this.errorMode != ErrorMode.END) {
                this.upstream.cancel();
            }
            drain();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void innerNext(InnerQueuedSubscriber<R> innerQueuedSubscriber, R r) {
        if (innerQueuedSubscriber.queue().offer(r)) {
            drain();
            return;
        }
        innerQueuedSubscriber.cancel();
        innerError(innerQueuedSubscriber, new MissingBackpressureException());
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        if (this.errors.addThrowable(th)) {
            this.done = true;
            drain();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        try {
            Object apply = this.mapper.apply(t);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null Publisher");
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) apply;
            InnerQueuedSubscriber innerQueuedSubscriber = new InnerQueuedSubscriber(this, this.prefetch);
            if (!this.cancelled) {
                this.subscribers.offer(innerQueuedSubscriber);
                wja3o2vx62.subscribe(innerQueuedSubscriber);
                if (this.cancelled) {
                    innerQueuedSubscriber.cancel();
                    drainAndCancel();
                }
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
            dxDJysLV5r.request(i == Integer.MAX_VALUE ? Long.MAX_VALUE : (long) i);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            drain();
        }
    }
}
