package io.reactivex.internal.operators.mixed;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7783OooO0O0;
import oOOO0O0O.oO0OOO0.C7784OooO0OO;
import oOOO0O0O.oO0OOO0.C7798OyIbF7L6XB;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableSwitchMapMaybe$SwitchMapMaybeSubscriber<T, R> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r {
    static final SwitchMapMaybeObserver<Object> INNER_DISPOSED = new SwitchMapMaybeObserver<>((FlowableSwitchMapMaybe$SwitchMapMaybeSubscriber) null);
    private static final long serialVersionUID = -5402190102429853762L;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    long emitted;
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicReference<SwitchMapMaybeObserver<R>> inner = new AtomicReference<>();
    final C7867SJowARcXwM mapper;
    final AtomicLong requested = new AtomicLong();
    DxDJysLV5r upstream;

    public static final class SwitchMapMaybeObserver<R> extends AtomicReference<Wja3o2vx62> implements C7783OooO0O0 {
        private static final long serialVersionUID = 8042919737683345351L;
        volatile R item;
        final FlowableSwitchMapMaybe$SwitchMapMaybeSubscriber<?, R> parent;

        public SwitchMapMaybeObserver(FlowableSwitchMapMaybe$SwitchMapMaybeSubscriber<?, R> flowableSwitchMapMaybe$SwitchMapMaybeSubscriber) {
            this.parent = flowableSwitchMapMaybe$SwitchMapMaybeSubscriber;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public void onComplete() {
            this.parent.innerComplete(this);
        }

        public void onError(Throwable th) {
            this.parent.innerError(this, th);
        }

        public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }

        public void onSuccess(R r) {
            this.item = r;
            this.parent.drain();
        }
    }

    public FlowableSwitchMapMaybe$SwitchMapMaybeSubscriber(eyd3OXAZgV eyd3oxazgv, C7867SJowARcXwM sJowARcXwM, boolean z) {
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
        this.delayErrors = z;
    }

    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        disposeInner();
    }

    public void disposeInner() {
        AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.inner;
        SwitchMapMaybeObserver<Object> switchMapMaybeObserver = INNER_DISPOSED;
        SwitchMapMaybeObserver<Object> andSet = atomicReference.getAndSet(switchMapMaybeObserver);
        if (andSet != null && andSet != switchMapMaybeObserver) {
            andSet.dispose();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0058 A[LOOP:1: B:28:0x0058->B:31:0x0064, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void drain() {
        /*
            r12 = this;
            int r0 = r12.getAndIncrement()
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r0 = r12.downstream
            io.reactivex.internal.util.AtomicThrowable r1 = r12.errors
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.mixed.FlowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver<R>> r2 = r12.inner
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
            if (r8 == 0) goto L_0x002a
            boolean r8 = r12.delayErrors
            if (r8 != 0) goto L_0x002a
            java.lang.Throwable r1 = r1.terminate()
            r0.onError(r1)
            return
        L_0x002a:
            boolean r8 = r12.done
            java.lang.Object r9 = r2.get()
            io.reactivex.internal.operators.mixed.FlowableSwitchMapMaybe$SwitchMapMaybeSubscriber$SwitchMapMaybeObserver r9 = (io.reactivex.internal.operators.mixed.FlowableSwitchMapMaybe$SwitchMapMaybeSubscriber.SwitchMapMaybeObserver) r9
            if (r9 != 0) goto L_0x0036
            r10 = r6
            goto L_0x0037
        L_0x0036:
            r10 = 0
        L_0x0037:
            if (r8 == 0) goto L_0x0049
            if (r10 == 0) goto L_0x0049
            java.lang.Throwable r1 = r1.terminate()
            if (r1 == 0) goto L_0x0045
            r0.onError(r1)
            goto L_0x0048
        L_0x0045:
            r0.onComplete()
        L_0x0048:
            return
        L_0x0049:
            if (r10 != 0) goto L_0x006f
            R r8 = r9.item
            if (r8 == 0) goto L_0x006f
            long r10 = r3.get()
            int r8 = (r4 > r10 ? 1 : (r4 == r10 ? 0 : -1))
            if (r8 != 0) goto L_0x0058
            goto L_0x006f
        L_0x0058:
            r8 = 0
            boolean r8 = r2.compareAndSet(r9, r8)
            if (r8 == 0) goto L_0x0060
            goto L_0x0066
        L_0x0060:
            java.lang.Object r8 = r2.get()
            if (r8 == r9) goto L_0x0058
        L_0x0066:
            R r8 = r9.item
            r0.onNext(r8)
            r8 = 1
            long r4 = r4 + r8
            goto L_0x0013
        L_0x006f:
            r12.emitted = r4
            int r7 = -r7
            int r7 = r12.addAndGet(r7)
            if (r7 != 0) goto L_0x0013
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.FlowableSwitchMapMaybe$SwitchMapMaybeSubscriber.drain():void");
    }

    public void innerComplete(SwitchMapMaybeObserver<R> switchMapMaybeObserver) {
        AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.inner;
        while (!atomicReference.compareAndSet(switchMapMaybeObserver, (Object) null)) {
            if (atomicReference.get() != switchMapMaybeObserver) {
                return;
            }
        }
        drain();
    }

    public void innerError(SwitchMapMaybeObserver<R> switchMapMaybeObserver, Throwable th) {
        AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.inner;
        while (true) {
            if (!atomicReference.compareAndSet(switchMapMaybeObserver, (Object) null)) {
                if (atomicReference.get() != switchMapMaybeObserver) {
                    break;
                }
            } else if (this.errors.addThrowable(th)) {
                if (!this.delayErrors) {
                    this.upstream.cancel();
                    disposeInner();
                }
                drain();
                return;
            }
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void onComplete() {
        this.done = true;
        drain();
    }

    public void onError(Throwable th) {
        if (this.errors.addThrowable(th)) {
            if (!this.delayErrors) {
                disposeInner();
            }
            this.done = true;
            drain();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        SwitchMapMaybeObserver switchMapMaybeObserver = this.inner.get();
        if (switchMapMaybeObserver != null) {
            switchMapMaybeObserver.dispose();
        }
        try {
            Object apply = this.mapper.apply(t);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null MaybeSource");
            C7784OooO0OO oooO0OO = (C7784OooO0OO) apply;
            SwitchMapMaybeObserver switchMapMaybeObserver2 = new SwitchMapMaybeObserver(this);
            while (true) {
                SwitchMapMaybeObserver<R> switchMapMaybeObserver3 = this.inner.get();
                if (switchMapMaybeObserver3 != INNER_DISPOSED) {
                    AtomicReference<SwitchMapMaybeObserver<R>> atomicReference = this.inner;
                    while (true) {
                        if (atomicReference.compareAndSet(switchMapMaybeObserver3, switchMapMaybeObserver2)) {
                            ((C7798OyIbF7L6XB) oooO0OO).Wja3o2vx62(switchMapMaybeObserver2);
                            return;
                        } else if (atomicReference.get() != switchMapMaybeObserver3) {
                        }
                    }
                } else {
                    return;
                }
            }
        } catch (Throwable th) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th);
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
        C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
        drain();
    }
}
