package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.Objects;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o0O00.OooO00o;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableConcatMapScheduler$ConcatMapDelayed<T, R> extends FlowableConcatMapScheduler$BaseConcatMapSubscriber<T, R> {
    private static final long serialVersionUID = -2945777694260521066L;
    final eyd3OXAZgV downstream;
    final boolean veryEnd;

    public FlowableConcatMapScheduler$ConcatMapDelayed(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, int i, boolean z, C8082OooO0o0 oooO0o0) {
        super(sJowARcXwM, i, oooO0o0);
        this.downstream = eyd3oxazgv;
        this.veryEnd = z;
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.inner.cancel();
            this.upstream.cancel();
            throw null;
        }
    }

    public void innerError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (!this.veryEnd) {
                this.upstream.cancel();
                this.done = true;
            }
            this.active = false;
            schedule();
        }
    }

    public void innerNext(R r) {
        this.downstream.onNext(r);
    }

    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.done = true;
            schedule();
        }
    }

    public void request(long j) {
        this.inner.request(j);
    }

    public void run() {
        while (!this.cancelled) {
            if (!this.active) {
                boolean z = this.done;
                Object obj = null;
                if (!z || this.veryEnd || ((Throwable) this.errors.get()) == null) {
                    try {
                        Object poll = this.queue.poll();
                        boolean z2 = poll == null;
                        if (z && z2) {
                            this.errors.tryTerminateConsumer(this.downstream);
                            throw null;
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
                                        obj = ((OooO00o) wja3o2vx62).get();
                                    } catch (Throwable th) {
                                        C3607eyd3OXAZgV.Oooo0OO(th);
                                        this.errors.tryAddThrowableOrReport(th);
                                        if (!this.veryEnd) {
                                            this.upstream.cancel();
                                            this.errors.tryTerminateConsumer(this.downstream);
                                            throw null;
                                        }
                                    }
                                    if (obj != null && !this.cancelled) {
                                        if (this.inner.isUnbounded()) {
                                            this.downstream.onNext(obj);
                                        } else {
                                            this.active = true;
                                            this.inner.setSubscription(new FlowableConcatMap$SimpleScalarSubscription(obj, this.inner));
                                        }
                                    }
                                } else {
                                    this.active = true;
                                    wja3o2vx62.subscribe(this.inner);
                                }
                            } catch (Throwable th2) {
                                throw null;
                            }
                        }
                    } finally {
                        C3607eyd3OXAZgV.Oooo0OO(th2);
                        this.upstream.cancel();
                        this.errors.tryAddThrowableOrReport(th2);
                        this.errors.tryTerminateConsumer(this.downstream);
                    }
                } else {
                    this.errors.tryTerminateConsumer(this.downstream);
                    throw null;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
    }

    public void schedule() {
        if (getAndIncrement() == 0) {
            throw null;
        }
    }

    public void subscribeActual() {
        this.downstream.onSubscribe(this);
    }
}
