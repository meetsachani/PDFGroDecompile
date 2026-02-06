package io.reactivex.internal.operators.mixed;

import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7795OooOOOO;
import oOOO0O0O.oO0OOO0.C7796OooOOOo;
import oOOO0O0O.oO0OOO0.C7797OooOOo0;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;

final class ObservableSwitchMapSingle$SwitchMapSingleMainObserver<T, R> extends AtomicInteger implements C7781OooO, Wja3o2vx62 {
    static final SwitchMapSingleObserver<Object> INNER_DISPOSED = new SwitchMapSingleObserver<>((ObservableSwitchMapSingle$SwitchMapSingleMainObserver) null);
    private static final long serialVersionUID = -5402190102429853762L;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final C7781OooO downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    final AtomicReference<SwitchMapSingleObserver<R>> inner = new AtomicReference<>();
    final C7867SJowARcXwM mapper;
    Wja3o2vx62 upstream;

    public static final class SwitchMapSingleObserver<R> extends AtomicReference<Wja3o2vx62> implements C7796OooOOOo {
        private static final long serialVersionUID = 8042919737683345351L;
        volatile R item;
        final ObservableSwitchMapSingle$SwitchMapSingleMainObserver<?, R> parent;

        public SwitchMapSingleObserver(ObservableSwitchMapSingle$SwitchMapSingleMainObserver<?, R> observableSwitchMapSingle$SwitchMapSingleMainObserver) {
            this.parent = observableSwitchMapSingle$SwitchMapSingleMainObserver;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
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

    public ObservableSwitchMapSingle$SwitchMapSingleMainObserver(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM, boolean z) {
        this.downstream = oooO;
        this.mapper = sJowARcXwM;
        this.delayErrors = z;
    }

    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        disposeInner();
    }

    public void disposeInner() {
        AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.inner;
        SwitchMapSingleObserver<Object> switchMapSingleObserver = INNER_DISPOSED;
        SwitchMapSingleObserver<Object> andSet = atomicReference.getAndSet(switchMapSingleObserver);
        if (andSet != null && andSet != switchMapSingleObserver) {
            andSet.dispose();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x004c A[LOOP:1: B:26:0x004c->B:29:0x0058, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void drain() {
        /*
            r8 = this;
            int r0 = r8.getAndIncrement()
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            oOOO0O0O.oO0OOO0.OooO r0 = r8.downstream
            io.reactivex.internal.util.AtomicThrowable r1 = r8.errors
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.mixed.ObservableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver<R>> r2 = r8.inner
            r3 = 1
            r4 = r3
        L_0x000f:
            boolean r5 = r8.cancelled
            if (r5 == 0) goto L_0x0014
            return
        L_0x0014:
            java.lang.Object r5 = r1.get()
            if (r5 == 0) goto L_0x0026
            boolean r5 = r8.delayErrors
            if (r5 != 0) goto L_0x0026
            java.lang.Throwable r1 = r1.terminate()
            r0.onError(r1)
            return
        L_0x0026:
            boolean r5 = r8.done
            java.lang.Object r6 = r2.get()
            io.reactivex.internal.operators.mixed.ObservableSwitchMapSingle$SwitchMapSingleMainObserver$SwitchMapSingleObserver r6 = (io.reactivex.internal.operators.mixed.ObservableSwitchMapSingle$SwitchMapSingleMainObserver.SwitchMapSingleObserver) r6
            if (r6 != 0) goto L_0x0032
            r7 = r3
            goto L_0x0033
        L_0x0032:
            r7 = 0
        L_0x0033:
            if (r5 == 0) goto L_0x0045
            if (r7 == 0) goto L_0x0045
            java.lang.Throwable r1 = r1.terminate()
            if (r1 == 0) goto L_0x0041
            r0.onError(r1)
            goto L_0x0044
        L_0x0041:
            r0.onComplete()
        L_0x0044:
            return
        L_0x0045:
            if (r7 != 0) goto L_0x0060
            R r5 = r6.item
            if (r5 != 0) goto L_0x004c
            goto L_0x0060
        L_0x004c:
            r5 = 0
            boolean r5 = r2.compareAndSet(r6, r5)
            if (r5 == 0) goto L_0x0054
            goto L_0x005a
        L_0x0054:
            java.lang.Object r5 = r2.get()
            if (r5 == r6) goto L_0x004c
        L_0x005a:
            R r5 = r6.item
            r0.onNext(r5)
            goto L_0x000f
        L_0x0060:
            int r4 = -r4
            int r4 = r8.addAndGet(r4)
            if (r4 != 0) goto L_0x000f
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.ObservableSwitchMapSingle$SwitchMapSingleMainObserver.drain():void");
    }

    public void innerError(SwitchMapSingleObserver<R> switchMapSingleObserver, Throwable th) {
        AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.inner;
        while (true) {
            if (!atomicReference.compareAndSet(switchMapSingleObserver, (Object) null)) {
                if (atomicReference.get() != switchMapSingleObserver) {
                    break;
                }
            } else if (this.errors.addThrowable(th)) {
                if (!this.delayErrors) {
                    this.upstream.dispose();
                    disposeInner();
                }
                drain();
                return;
            }
        }
        DxDJysLV5r.OooOOo(th);
    }

    public boolean isDisposed() {
        return this.cancelled;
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
        DxDJysLV5r.OooOOo(th);
    }

    public void onNext(T t) {
        SwitchMapSingleObserver switchMapSingleObserver = this.inner.get();
        if (switchMapSingleObserver != null) {
            switchMapSingleObserver.dispose();
        }
        try {
            Object apply = this.mapper.apply(t);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The mapper returned a null SingleSource");
            C7797OooOOo0 oooOOo0 = (C7797OooOOo0) apply;
            SwitchMapSingleObserver switchMapSingleObserver2 = new SwitchMapSingleObserver(this);
            while (true) {
                SwitchMapSingleObserver<R> switchMapSingleObserver3 = this.inner.get();
                if (switchMapSingleObserver3 != INNER_DISPOSED) {
                    AtomicReference<SwitchMapSingleObserver<R>> atomicReference = this.inner;
                    while (true) {
                        if (atomicReference.compareAndSet(switchMapSingleObserver3, switchMapSingleObserver2)) {
                            ((C7795OooOOOO) oooOOo0).HISPj7KHQ7(switchMapSingleObserver2);
                            return;
                        } else if (atomicReference.get() != switchMapSingleObserver3) {
                        }
                    }
                } else {
                    return;
                }
            }
        } catch (Throwable th) {
            DxDJysLV5r.OooOoo0(th);
            this.upstream.dispose();
            this.inner.getAndSet(INNER_DISPOSED);
            onError(th);
        }
    }

    public void onSubscribe(Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
