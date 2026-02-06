package io.reactivex.rxjava3.internal.operators.mixed;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.internal.util.ErrorMode;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.cWbN6pumKk;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableConcatMapMaybe$ConcatMapMaybeSubscriber<T, R> extends ConcatMapXMainSubscriber<T> implements DxDJysLV5r {
    static final int STATE_ACTIVE = 1;
    static final int STATE_INACTIVE = 0;
    static final int STATE_RESULT_VALUE = 2;
    private static final long serialVersionUID = -9140123220065488293L;
    int consumed;
    final eyd3OXAZgV downstream;
    long emitted;
    final ConcatMapMaybeObserver<R> inner = new ConcatMapMaybeObserver<>(this);
    R item;
    final SJowARcXwM mapper;
    final AtomicLong requested = new AtomicLong();
    volatile int state;

    public static final class ConcatMapMaybeObserver<R> extends AtomicReference<C9997Wja3o2vx62> implements cWbN6pumKk {
        private static final long serialVersionUID = -3051469169682093892L;
        final FlowableConcatMapMaybe$ConcatMapMaybeSubscriber<?, R> parent;

        public ConcatMapMaybeObserver(FlowableConcatMapMaybe$ConcatMapMaybeSubscriber<?, R> flowableConcatMapMaybe$ConcatMapMaybeSubscriber) {
            this.parent = flowableConcatMapMaybe$ConcatMapMaybeSubscriber;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public void onComplete() {
            this.parent.innerComplete();
        }

        public void onError(Throwable th) {
            this.parent.innerError(th);
        }

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.replace(this, wja3o2vx62);
        }

        public void onSuccess(R r) {
            this.parent.innerSuccess(r);
        }
    }

    public FlowableConcatMapMaybe$ConcatMapMaybeSubscriber(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, int i, ErrorMode errorMode) {
        super(i, errorMode);
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
    }

    public void cancel() {
        stop();
    }

    public void clearValue() {
        this.item = null;
    }

    public void disposeInner() {
        this.inner.dispose();
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            ErrorMode errorMode = this.errorMode;
            C8138R7N8DF4OVS r7n8df4ovs = this.queue;
            AtomicThrowable atomicThrowable = this.errors;
            AtomicLong atomicLong = this.requested;
            int i = this.prefetch;
            int i2 = i - (i >> 1);
            boolean z = this.syncFused;
            int i3 = 1;
            while (true) {
                if (this.cancelled) {
                    r7n8df4ovs.clear();
                    this.item = null;
                } else {
                    int i4 = this.state;
                    if (atomicThrowable.get() == null || !(errorMode == ErrorMode.IMMEDIATE || (errorMode == ErrorMode.BOUNDARY && i4 == 0))) {
                        if (i4 == 0) {
                            boolean z2 = this.done;
                            try {
                                Object poll = r7n8df4ovs.poll();
                                boolean z3 = poll == null;
                                if (z2 && z3) {
                                    atomicThrowable.tryTerminateConsumer(eyd3oxazgv);
                                    return;
                                } else if (!z3) {
                                    if (!z) {
                                        int i5 = this.consumed + 1;
                                        if (i5 == i2) {
                                            this.consumed = 0;
                                            this.upstream.request((long) i2);
                                        } else {
                                            this.consumed = i5;
                                        }
                                    }
                                    try {
                                        Object apply = this.mapper.apply(poll);
                                        Objects.requireNonNull(apply, "The mapper returned a null MaybeSource");
                                        C8900eyd3OXAZgV.OooO0O0(apply);
                                        this.state = 1;
                                        throw null;
                                    } catch (Throwable th) {
                                        C3607eyd3OXAZgV.Oooo0OO(th);
                                        this.upstream.cancel();
                                        r7n8df4ovs.clear();
                                        atomicThrowable.tryAddThrowableOrReport(th);
                                        atomicThrowable.tryTerminateConsumer(eyd3oxazgv);
                                        return;
                                    }
                                }
                            } catch (Throwable th2) {
                                Throwable th3 = th2;
                                C3607eyd3OXAZgV.Oooo0OO(th3);
                                this.upstream.cancel();
                                atomicThrowable.tryAddThrowableOrReport(th3);
                                atomicThrowable.tryTerminateConsumer(eyd3oxazgv);
                                return;
                            }
                        } else if (i4 == 2) {
                            long j = this.emitted;
                            if (j != atomicLong.get()) {
                                R r = this.item;
                                this.item = null;
                                eyd3oxazgv.onNext(r);
                                this.emitted = j + 1;
                                this.state = 0;
                            }
                        }
                    }
                }
                i3 = addAndGet(-i3);
                if (i3 == 0) {
                    return;
                }
            }
            r7n8df4ovs.clear();
            this.item = null;
            atomicThrowable.tryTerminateConsumer(eyd3oxazgv);
        }
    }

    public void innerComplete() {
        this.state = 0;
        drain();
    }

    public void innerError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (this.errorMode != ErrorMode.END) {
                this.upstream.cancel();
            }
            this.state = 0;
            drain();
        }
    }

    public void innerSuccess(R r) {
        this.item = r;
        this.state = 2;
        drain();
    }

    public void onSubscribeDownstream() {
        this.downstream.onSubscribe(this);
    }

    public void request(long j) {
        C3595DxDJysLV5r.OooO0OO(this.requested, j);
        drain();
    }
}
