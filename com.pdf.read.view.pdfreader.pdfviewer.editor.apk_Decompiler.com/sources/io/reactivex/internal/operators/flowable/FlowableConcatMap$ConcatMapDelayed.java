package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableConcatMap$ConcatMapDelayed<T, R> extends FlowableConcatMap$BaseConcatMapSubscriber<T, R> {
    private static final long serialVersionUID = -2945777694260521066L;
    final eyd3OXAZgV downstream;
    final boolean veryEnd;

    public FlowableConcatMap$ConcatMapDelayed(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, int i, boolean z) {
        super(sJowARcXwM, i);
        this.downstream = eyd3oxazgv;
        this.veryEnd = z;
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.inner.cancel();
            this.upstream.cancel();
        }
    }

    public void drain() {
        Object obj;
        if (getAndIncrement() == 0) {
            while (!this.cancelled) {
                if (!this.active) {
                    boolean z = this.done;
                    if (!z || this.veryEnd || ((Throwable) this.errors.get()) == null) {
                        try {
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
                                try {
                                    Object apply = this.mapper.apply(poll);
                                    C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null Publisher");
                                    Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) apply;
                                    if (this.sourceMode != 1) {
                                        int i = this.consumed + 1;
                                        if (i == this.limit) {
                                            this.consumed = 0;
                                            this.upstream.request((long) i);
                                        } else {
                                            this.consumed = i;
                                        }
                                    }
                                    if (wja3o2vx62 instanceof Callable) {
                                        try {
                                            obj = ((Callable) wja3o2vx62).call();
                                        } catch (Throwable th) {
                                            DxDJysLV5r.OooOoo0(th);
                                            this.errors.addThrowable(th);
                                            if (!this.veryEnd) {
                                                this.upstream.cancel();
                                                this.downstream.onError(this.errors.terminate());
                                                return;
                                            }
                                            obj = null;
                                        }
                                        if (obj == null) {
                                            continue;
                                        } else if (this.inner.isUnbounded()) {
                                            this.downstream.onNext(obj);
                                        } else {
                                            this.active = true;
                                            this.inner.setSubscription(new FlowableConcatMap$SimpleScalarSubscription(obj, this.inner));
                                        }
                                    } else {
                                        this.active = true;
                                        wja3o2vx62.subscribe(this.inner);
                                    }
                                } catch (Throwable th2) {
                                    DxDJysLV5r.OooOoo0(th2);
                                    this.upstream.cancel();
                                    this.errors.addThrowable(th2);
                                    this.downstream.onError(this.errors.terminate());
                                    return;
                                }
                            }
                        } catch (Throwable th3) {
                            DxDJysLV5r.OooOoo0(th3);
                            this.upstream.cancel();
                            this.errors.addThrowable(th3);
                            this.downstream.onError(this.errors.terminate());
                            return;
                        }
                    } else {
                        this.downstream.onError(this.errors.terminate());
                        return;
                    }
                }
                if (decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    public void innerError(Throwable th) {
        if (this.errors.addThrowable(th)) {
            if (!this.veryEnd) {
                this.upstream.cancel();
                this.done = true;
            }
            this.active = false;
            drain();
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void innerNext(R r) {
        this.downstream.onNext(r);
    }

    public void onError(Throwable th) {
        if (this.errors.addThrowable(th)) {
            this.done = true;
            drain();
            return;
        }
        DxDJysLV5r.OooOOo(th);
    }

    public void request(long j) {
        this.inner.request(j);
    }

    public void subscribeActual() {
        this.downstream.onSubscribe(this);
    }
}
