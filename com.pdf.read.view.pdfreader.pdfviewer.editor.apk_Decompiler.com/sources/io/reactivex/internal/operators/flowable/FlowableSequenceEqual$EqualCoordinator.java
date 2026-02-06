package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOo0.C7863DxDJysLV5r;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0Oo00.cWbN6pumKk;
import oOOO0O0O.oO0Oo0o0.OooOOOO;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableSequenceEqual$EqualCoordinator<T> extends DeferredScalarSubscription<Boolean> implements OooOOOO {
    private static final long serialVersionUID = -6178010334400373240L;
    final C7863DxDJysLV5r comparer;
    final AtomicThrowable error;
    final FlowableSequenceEqual$EqualSubscriber<T> first;
    final FlowableSequenceEqual$EqualSubscriber<T> second;
    T v1;
    T v2;
    final AtomicInteger wip = new AtomicInteger();

    public FlowableSequenceEqual$EqualCoordinator(eyd3OXAZgV eyd3oxazgv, int i, C7863DxDJysLV5r dxDJysLV5r) {
        super(eyd3oxazgv);
        this.first = new FlowableSequenceEqual$EqualSubscriber<>(this, i);
        this.second = new FlowableSequenceEqual$EqualSubscriber<>(this, i);
        this.error = new AtomicThrowable();
    }

    public void cancel() {
        super.cancel();
        this.first.cancel();
        this.second.cancel();
        if (this.wip.getAndIncrement() == 0) {
            this.first.clear();
            this.second.clear();
        }
    }

    public void cancelAndClear() {
        this.first.cancel();
        this.first.clear();
        this.second.cancel();
        this.second.clear();
    }

    public void drain() {
        if (this.wip.getAndIncrement() == 0) {
            int i = 1;
            do {
                cWbN6pumKk cwbn6pumkk = this.first.queue;
                cWbN6pumKk cwbn6pumkk2 = this.second.queue;
                if (cwbn6pumkk != null && cwbn6pumkk2 != null) {
                    while (!isCancelled()) {
                        if (((Throwable) this.error.get()) != null) {
                            cancelAndClear();
                            this.downstream.onError(this.error.terminate());
                            return;
                        }
                        boolean z = this.first.done;
                        T t = this.v1;
                        if (t == null) {
                            try {
                                t = cwbn6pumkk.poll();
                                this.v1 = t;
                            } catch (Throwable th) {
                                DxDJysLV5r.OooOoo0(th);
                                cancelAndClear();
                                this.error.addThrowable(th);
                                this.downstream.onError(this.error.terminate());
                                return;
                            }
                        }
                        boolean z2 = false;
                        boolean z3 = t == null;
                        boolean z4 = this.second.done;
                        T t2 = this.v2;
                        if (t2 == null) {
                            try {
                                t2 = cwbn6pumkk2.poll();
                                this.v2 = t2;
                            } catch (Throwable th2) {
                                DxDJysLV5r.OooOoo0(th2);
                                cancelAndClear();
                                this.error.addThrowable(th2);
                                this.downstream.onError(this.error.terminate());
                                return;
                            }
                        }
                        if (t2 == null) {
                            z2 = true;
                        }
                        if (z && z4 && z3 && z2) {
                            complete(Boolean.TRUE);
                            return;
                        } else if (z && z4 && z3 != z2) {
                            cancelAndClear();
                            complete(Boolean.FALSE);
                            return;
                        } else if (!z3 && !z2) {
                            try {
                                ((C7880Wja3o2vx62) this.comparer).getClass();
                                if (!C7880Wja3o2vx62.HISPj7KHQ7(t, t2)) {
                                    cancelAndClear();
                                    complete(Boolean.FALSE);
                                    return;
                                }
                                this.v1 = null;
                                this.v2 = null;
                                this.first.request();
                                this.second.request();
                            } catch (Throwable th3) {
                                DxDJysLV5r.OooOoo0(th3);
                                cancelAndClear();
                                this.error.addThrowable(th3);
                                this.downstream.onError(this.error.terminate());
                                return;
                            }
                        }
                    }
                    this.first.clear();
                    this.second.clear();
                    return;
                } else if (isCancelled()) {
                    this.first.clear();
                    this.second.clear();
                    return;
                } else if (((Throwable) this.error.get()) != null) {
                    cancelAndClear();
                    this.downstream.onError(this.error.terminate());
                    return;
                }
                i = this.wip.addAndGet(-i);
            } while (i != 0);
        }
    }

    public void innerError(Throwable th) {
        if (this.error.addThrowable(th)) {
            drain();
        } else {
            DxDJysLV5r.OooOOo(th);
        }
    }

    public void subscribe(Wja3o2vx62 wja3o2vx62, Wja3o2vx62 wja3o2vx622) {
        wja3o2vx62.subscribe(this.first);
        wja3o2vx622.subscribe(this.second);
    }
}
