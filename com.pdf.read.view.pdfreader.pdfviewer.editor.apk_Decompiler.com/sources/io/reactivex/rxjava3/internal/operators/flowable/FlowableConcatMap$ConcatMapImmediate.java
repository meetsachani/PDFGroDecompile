package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0o0O00.OooO00o;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableConcatMap$ConcatMapImmediate<T, R> extends FlowableConcatMap$BaseConcatMapSubscriber<T, R> {
    private static final long serialVersionUID = 7898995095634264146L;
    final eyd3OXAZgV downstream;
    final AtomicInteger wip = new AtomicInteger();

    public FlowableConcatMap$ConcatMapImmediate(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, int i) {
        super(sJowARcXwM, i);
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.inner.cancel();
            this.upstream.cancel();
            this.errors.tryTerminateAndReport();
        }
    }

    public void drain() {
        if (this.wip.getAndIncrement() == 0) {
            while (!this.cancelled) {
                if (!this.active) {
                    boolean z = this.done;
                    try {
                        Object poll = this.queue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            this.downstream.onComplete();
                            return;
                        } else if (!z2) {
                            try {
                                Object apply = this.mapper.apply(poll);
                                Objects.requireNonNull(apply, "The mapper returned a null Publisher");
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
                                if (wja3o2vx62 instanceof OooO00o) {
                                    try {
                                        Object obj = ((OooO00o) wja3o2vx62).get();
                                        if (obj == null) {
                                            continue;
                                        } else if (!this.inner.isUnbounded()) {
                                            this.active = true;
                                            this.inner.setSubscription(new FlowableConcatMap$SimpleScalarSubscription(obj, this.inner));
                                        } else if (!C5505OooOOO0.o00000(this.downstream, obj, this, this.errors)) {
                                            return;
                                        }
                                    } catch (Throwable th) {
                                        C3607eyd3OXAZgV.Oooo0OO(th);
                                        this.upstream.cancel();
                                        this.errors.tryAddThrowableOrReport(th);
                                        this.errors.tryTerminateConsumer(this.downstream);
                                        return;
                                    }
                                } else {
                                    this.active = true;
                                    wja3o2vx62.subscribe(this.inner);
                                }
                            } catch (Throwable th2) {
                                C3607eyd3OXAZgV.Oooo0OO(th2);
                                this.upstream.cancel();
                                this.errors.tryAddThrowableOrReport(th2);
                                this.errors.tryTerminateConsumer(this.downstream);
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        C3607eyd3OXAZgV.Oooo0OO(th3);
                        this.upstream.cancel();
                        this.errors.tryAddThrowableOrReport(th3);
                        this.errors.tryTerminateConsumer(this.downstream);
                        return;
                    }
                }
                if (this.wip.decrementAndGet() == 0) {
                    return;
                }
            }
        }
    }

    public void innerError(Throwable th) {
        this.upstream.cancel();
        C5505OooOOO0.o000000O(this.downstream, th, this, this.errors);
    }

    public void innerNext(R r) {
        C5505OooOOO0.o00000(this.downstream, r, this, this.errors);
    }

    public void onError(Throwable th) {
        this.inner.cancel();
        C5505OooOOO0.o000000O(this.downstream, th, this, this.errors);
    }

    public void request(long j) {
        this.inner.request(j);
    }

    public void subscribeActual() {
        this.downstream.onSubscribe(this);
    }
}
