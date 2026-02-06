package io.reactivex.rxjava3.internal.operators.mixed;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8083OooO0oO;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class FlowableSwitchMapSingle$SwitchMapSingleSubscriber<T, R> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    static final SwitchMapSingleObserver<Object> INNER_DISPOSED = new SwitchMapSingleObserver<>((FlowableSwitchMapSingle$SwitchMapSingleSubscriber) null);
    private static final long serialVersionUID = -5402190102429853762L;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    long emitted;
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicReference<SwitchMapSingleObserver<R>> inner = new AtomicReference<>();
    final SJowARcXwM mapper;
    final AtomicLong requested = new AtomicLong();
    DxDJysLV5r upstream;

    public static final class SwitchMapSingleObserver<R> extends AtomicReference<C9997Wja3o2vx62> implements C8083OooO0oO {
        private static final long serialVersionUID = 8042919737683345351L;
        volatile R item;
        final FlowableSwitchMapSingle$SwitchMapSingleSubscriber<?, R> parent;

        public SwitchMapSingleObserver(FlowableSwitchMapSingle$SwitchMapSingleSubscriber<?, R> flowableSwitchMapSingle$SwitchMapSingleSubscriber) {
            this.parent = flowableSwitchMapSingle$SwitchMapSingleSubscriber;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public void onError(Throwable th) {
            this.parent.innerError(this, th);
        }

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }

        public void onSuccess(R r) {
            this.item = r;
            this.parent.drain();
        }
    }

    public FlowableSwitchMapSingle$SwitchMapSingleSubscriber(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, boolean z) {
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
        this.delayErrors = z;
    }

    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        disposeInner();
        this.errors.tryTerminateAndReport();
    }

    public void disposeInner() {
        AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.inner;
        SwitchMapSingleObserver<Object> switchMapSingleObserver = INNER_DISPOSED;
        SwitchMapSingleObserver<Object> andSet = atomicReference.getAndSet(switchMapSingleObserver);
        if (andSet != null && andSet != switchMapSingleObserver) {
            andSet.dispose();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x004a A[LOOP:1: B:26:0x004a->B:29:0x0056, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void drain() {
        /*
            r12 = this;
            int r0 = r12.getAndIncrement()
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r0 = r12.downstream
            io.reactivex.rxjava3.internal.util.AtomicThrowable r1 = r12.errors
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.mixed.FlowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver<R>> r2 = r12.inner
            java.util.concurrent.atomic.AtomicLong r3 = r12.requested
            long r4 = r12.emitted
            r6 = 1
            r7 = r6
        L_0x0013:
            boolean r8 = r12.cancelled
            if (r8 == 0) goto L_0x0018
            return
        L_0x0018:
            java.lang.Object r8 = r1.get()
            if (r8 == 0) goto L_0x0026
            boolean r8 = r12.delayErrors
            if (r8 != 0) goto L_0x0026
            r1.tryTerminateConsumer((oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r0)
            return
        L_0x0026:
            boolean r8 = r12.done
            java.lang.Object r9 = r2.get()
            io.reactivex.rxjava3.internal.operators.mixed.FlowableSwitchMapSingle$SwitchMapSingleSubscriber$SwitchMapSingleObserver r9 = (io.reactivex.rxjava3.internal.operators.mixed.FlowableSwitchMapSingle$SwitchMapSingleSubscriber.SwitchMapSingleObserver) r9
            if (r9 != 0) goto L_0x0032
            r10 = r6
            goto L_0x0033
        L_0x0032:
            r10 = 0
        L_0x0033:
            if (r8 == 0) goto L_0x003b
            if (r10 == 0) goto L_0x003b
            r1.tryTerminateConsumer((oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r0)
            return
        L_0x003b:
            if (r10 != 0) goto L_0x0061
            R r8 = r9.item
            if (r8 == 0) goto L_0x0061
            long r10 = r3.get()
            int r8 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r8 != 0) goto L_0x004a
            goto L_0x0061
        L_0x004a:
            r8 = 0
            boolean r8 = r2.compareAndSet(r9, r8)
            if (r8 == 0) goto L_0x0052
            goto L_0x0058
        L_0x0052:
            java.lang.Object r8 = r2.get()
            if (r8 == r9) goto L_0x004a
        L_0x0058:
            R r8 = r9.item
            r0.onNext(r8)
            r8 = 1
            long r4 = r4 + r8
            goto L_0x0013
        L_0x0061:
            r12.emitted = r4
            int r7 = -r7
            int r7 = r12.addAndGet(r7)
            if (r7 != 0) goto L_0x0013
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.mixed.FlowableSwitchMapSingle$SwitchMapSingleSubscriber.drain():void");
    }

    public void innerError(SwitchMapSingleObserver<R> switchMapSingleObserver, Throwable th) {
        AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.inner;
        while (!atomicReference.compareAndSet(switchMapSingleObserver, (Object) null)) {
            if (atomicReference.get() != switchMapSingleObserver) {
                C8252OooO0OO.OooOo00(th);
                return;
            }
        }
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (!this.delayErrors) {
                this.upstream.cancel();
                disposeInner();
            }
            drain();
        }
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            if (!this.delayErrors) {
                disposeInner();
            }
            this.done = true;
            drain();
        }
    }

    public void onNext(T t) {
        SwitchMapSingleObserver switchMapSingleObserver = this.inner.get();
        if (switchMapSingleObserver != null) {
            switchMapSingleObserver.dispose();
        }
        try {
            Object apply = this.mapper.apply(t);
            Objects.requireNonNull(apply, "The mapper returned a null SingleSource");
            C8900eyd3OXAZgV.OooO0O0(apply);
            SwitchMapSingleObserver switchMapSingleObserver2 = new SwitchMapSingleObserver(this);
            while (true) {
                SwitchMapSingleObserver<R> switchMapSingleObserver3 = this.inner.get();
                if (switchMapSingleObserver3 != INNER_DISPOSED) {
                    AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.inner;
                    while (true) {
                        if (atomicReference.compareAndSet(switchMapSingleObserver3, switchMapSingleObserver2)) {
                            throw null;
                        } else if (atomicReference.get() != switchMapSingleObserver3) {
                        }
                    }
                } else {
                    return;
                }
            }
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            this.upstream.cancel();
            this.inner.getAndSet(INNER_DISPOSED);
            onError(th);
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }

    public void request(long j) {
        C3595DxDJysLV5r.OooO0OO(this.requested, j);
        drain();
    }
}
