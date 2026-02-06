package io.reactivex.rxjava3.internal.operators.flowable;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8082OooO0o0;
import oOOO0O0O.oO0o0O00.OooO00o;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableConcatMapScheduler$ConcatMapImmediate<T, R> extends FlowableConcatMapScheduler$BaseConcatMapSubscriber<T, R> {
    private static final long serialVersionUID = 7898995095634264146L;
    final eyd3OXAZgV downstream;
    final AtomicInteger wip = new AtomicInteger();

    public FlowableConcatMapScheduler$ConcatMapImmediate(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, int i, C8082OooO0o0 oooO0o0) {
        super(sJowARcXwM, i, oooO0o0);
        this.downstream = eyd3oxazgv;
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
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.errors.tryTerminateConsumer(this.downstream);
                throw null;
            }
        }
    }

    public void innerNext(R r) {
        if (tryEnter()) {
            this.downstream.onNext(r);
            if (!compareAndSet(1, 0)) {
                this.errors.tryTerminateConsumer(this.downstream);
                throw null;
            }
        }
    }

    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.inner.cancel();
            if (getAndIncrement() == 0) {
                this.errors.tryTerminateConsumer(this.downstream);
                throw null;
            }
        }
    }

    public void request(long j) {
        this.inner.request(j);
    }

    public void run() {
        while (!this.cancelled) {
            if (!this.active) {
                boolean z = this.done;
                try {
                    Object poll = this.queue.poll();
                    boolean z2 = poll == null;
                    if (z && z2) {
                        this.downstream.onComplete();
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
                                    Object obj = ((OooO00o) wja3o2vx62).get();
                                    if (obj != null && !this.cancelled) {
                                        if (!this.inner.isUnbounded()) {
                                            this.active = true;
                                            this.inner.setSubscription(new FlowableConcatMap$SimpleScalarSubscription(obj, this.inner));
                                        } else if (tryEnter()) {
                                            this.downstream.onNext(obj);
                                            if (!compareAndSet(1, 0)) {
                                                this.errors.tryTerminateConsumer(this.downstream);
                                                throw null;
                                            }
                                        } else {
                                            continue;
                                        }
                                    }
                                } catch (Throwable th) {
                                    throw null;
                                }
                            } else {
                                this.active = true;
                                wja3o2vx62.subscribe(this.inner);
                            }
                        } finally {
                            C3607eyd3OXAZgV.Oooo0OO(th);
                            this.upstream.cancel();
                            this.errors.tryAddThrowableOrReport(th);
                            this.errors.tryTerminateConsumer(this.downstream);
                        }
                    }
                } finally {
                    C3607eyd3OXAZgV.Oooo0OO(th);
                    this.upstream.cancel();
                    this.errors.tryAddThrowableOrReport(th);
                    this.errors.tryTerminateConsumer(this.downstream);
                }
            }
            if (this.wip.decrementAndGet() == 0) {
                return;
            }
        }
    }

    public void schedule() {
        if (this.wip.getAndIncrement() == 0) {
            throw null;
        }
    }

    public void subscribeActual() {
        this.downstream.onSubscribe(this);
    }

    public boolean tryEnter() {
        return get() == 0 && compareAndSet(0, 1);
    }
}
