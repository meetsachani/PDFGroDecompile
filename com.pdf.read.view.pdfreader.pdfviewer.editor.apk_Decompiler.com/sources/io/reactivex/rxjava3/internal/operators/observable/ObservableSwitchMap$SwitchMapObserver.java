package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableSwitchMap$SwitchMapObserver<T, R> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62 {
    static final ObservableSwitchMap$SwitchMapInnerObserver<Object, Object> CANCELLED;
    private static final long serialVersionUID = -3491074160481096299L;
    final AtomicReference<ObservableSwitchMap$SwitchMapInnerObserver<T, R>> active = new AtomicReference<>();
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final C8081OooO0Oo downstream;
    final AtomicThrowable errors;
    final SJowARcXwM mapper;
    volatile long unique;
    C9997Wja3o2vx62 upstream;

    static {
        ObservableSwitchMap$SwitchMapInnerObserver<Object, Object> observableSwitchMap$SwitchMapInnerObserver = new ObservableSwitchMap$SwitchMapInnerObserver<>((ObservableSwitchMap$SwitchMapObserver) null, -1, 1);
        CANCELLED = observableSwitchMap$SwitchMapInnerObserver;
        observableSwitchMap$SwitchMapInnerObserver.cancel();
    }

    public ObservableSwitchMap$SwitchMapObserver(C8081OooO0Oo oooO0Oo, SJowARcXwM sJowARcXwM, int i, boolean z) {
        this.downstream = oooO0Oo;
        this.mapper = sJowARcXwM;
        this.bufferSize = i;
        this.delayErrors = z;
        this.errors = new AtomicThrowable();
    }

    public void dispose() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.dispose();
            disposeInner();
            this.errors.tryTerminateAndReport();
        }
    }

    public void disposeInner() {
        ObservableSwitchMap$SwitchMapInnerObserver andSet = this.active.getAndSet(CANCELLED);
        if (andSet != null) {
            andSet.cancel();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x008b A[LOOP:2: B:47:0x008b->B:50:0x0096, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00b3 A[LOOP:3: B:60:0x00b3->B:63:0x00be, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x000f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void drain() {
        /*
            r13 = this;
            int r0 = r13.getAndIncrement()
            if (r0 == 0) goto L_0x0007
            return
        L_0x0007:
            oOOO0O0O.oO0o000O.OooO0Oo r0 = r13.downstream
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.observable.ObservableSwitchMap$SwitchMapInnerObserver<T, R>> r1 = r13.active
            boolean r2 = r13.delayErrors
            r3 = 1
            r4 = r3
        L_0x000f:
            boolean r5 = r13.cancelled
            if (r5 == 0) goto L_0x0014
            return
        L_0x0014:
            boolean r5 = r13.done
            r6 = 0
            if (r5 == 0) goto L_0x004e
            java.lang.Object r5 = r1.get()
            if (r5 != 0) goto L_0x0021
            r5 = r3
            goto L_0x0022
        L_0x0021:
            r5 = r6
        L_0x0022:
            if (r2 == 0) goto L_0x0038
            if (r5 == 0) goto L_0x004e
            io.reactivex.rxjava3.internal.util.AtomicThrowable r1 = r13.errors
            java.lang.Object r1 = r1.get()
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            if (r1 == 0) goto L_0x0034
            r0.onError(r1)
            goto L_0x0037
        L_0x0034:
            r0.onComplete()
        L_0x0037:
            return
        L_0x0038:
            io.reactivex.rxjava3.internal.util.AtomicThrowable r7 = r13.errors
            java.lang.Object r7 = r7.get()
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            if (r7 == 0) goto L_0x0048
            io.reactivex.rxjava3.internal.util.AtomicThrowable r1 = r13.errors
            r1.tryTerminateConsumer((oOOO0O0O.oO0o000O.C8081OooO0Oo) r0)
            return
        L_0x0048:
            if (r5 == 0) goto L_0x004e
            r0.onComplete()
            return
        L_0x004e:
            java.lang.Object r5 = r1.get()
            io.reactivex.rxjava3.internal.operators.observable.ObservableSwitchMap$SwitchMapInnerObserver r5 = (io.reactivex.rxjava3.internal.operators.observable.ObservableSwitchMap$SwitchMapInnerObserver) r5
            if (r5 == 0) goto L_0x00cb
            oOOO0O0O.oO0o0o0.R7N8DF4OVS r7 = r5.queue
            if (r7 == 0) goto L_0x00cb
            r8 = r6
        L_0x005b:
            boolean r9 = r13.cancelled
            if (r9 == 0) goto L_0x0060
            return
        L_0x0060:
            java.lang.Object r9 = r1.get()
            if (r5 == r9) goto L_0x0068
        L_0x0066:
            r8 = r3
            goto L_0x00c3
        L_0x0068:
            if (r2 != 0) goto L_0x007a
            io.reactivex.rxjava3.internal.util.AtomicThrowable r9 = r13.errors
            java.lang.Object r9 = r9.get()
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            if (r9 == 0) goto L_0x007a
            io.reactivex.rxjava3.internal.util.AtomicThrowable r1 = r13.errors
            r1.tryTerminateConsumer((oOOO0O0O.oO0o000O.C8081OooO0Oo) r0)
            return
        L_0x007a:
            boolean r9 = r5.done
            r10 = 0
            java.lang.Object r11 = r7.poll()     // Catch:{ all -> 0x0082 }
            goto L_0x00aa
        L_0x0082:
            r8 = move-exception
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r8)
            io.reactivex.rxjava3.internal.util.AtomicThrowable r11 = r13.errors
            r11.tryAddThrowableOrReport(r8)
        L_0x008b:
            boolean r8 = r1.compareAndSet(r5, r10)
            if (r8 == 0) goto L_0x0092
            goto L_0x0098
        L_0x0092:
            java.lang.Object r8 = r1.get()
            if (r8 == r5) goto L_0x008b
        L_0x0098:
            if (r2 != 0) goto L_0x00a5
            r13.disposeInner()
            oOOO0O0O.ooOOoOoo.Wja3o2vx62 r8 = r13.upstream
            r8.dispose()
            r13.done = r3
            goto L_0x00a8
        L_0x00a5:
            r5.cancel()
        L_0x00a8:
            r8 = r3
            r11 = r10
        L_0x00aa:
            if (r11 != 0) goto L_0x00ae
            r12 = r3
            goto L_0x00af
        L_0x00ae:
            r12 = r6
        L_0x00af:
            if (r9 == 0) goto L_0x00c1
            if (r12 == 0) goto L_0x00c1
        L_0x00b3:
            boolean r6 = r1.compareAndSet(r5, r10)
            if (r6 == 0) goto L_0x00ba
            goto L_0x00c0
        L_0x00ba:
            java.lang.Object r6 = r1.get()
            if (r6 == r5) goto L_0x00b3
        L_0x00c0:
            goto L_0x0066
        L_0x00c1:
            if (r12 == 0) goto L_0x00c7
        L_0x00c3:
            if (r8 == 0) goto L_0x00cb
            goto L_0x000f
        L_0x00c7:
            r0.onNext(r11)
            goto L_0x005b
        L_0x00cb:
            int r4 = -r4
            int r4 = r13.addAndGet(r4)
            if (r4 != 0) goto L_0x000f
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.observable.ObservableSwitchMap$SwitchMapObserver.drain():void");
    }

    public void innerError(ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver, Throwable th) {
        if (observableSwitchMap$SwitchMapInnerObserver.index != this.unique || !this.errors.tryAddThrowable(th)) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        if (!this.delayErrors) {
            this.upstream.dispose();
            this.done = true;
        }
        observableSwitchMap$SwitchMapInnerObserver.done = true;
        drain();
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            drain();
        }
    }

    public void onError(Throwable th) {
        if (this.done || !this.errors.tryAddThrowable(th)) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        if (!this.delayErrors) {
            disposeInner();
        }
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        long j = this.unique + 1;
        this.unique = j;
        ObservableSwitchMap$SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver = this.active.get();
        if (observableSwitchMap$SwitchMapInnerObserver != null) {
            observableSwitchMap$SwitchMapInnerObserver.cancel();
        }
        try {
            Object apply = this.mapper.apply(t);
            Objects.requireNonNull(apply, "The ObservableSource returned is null");
            OooO0OO oooO0OO = (OooO0OO) apply;
            ObservableSwitchMap$SwitchMapInnerObserver observableSwitchMap$SwitchMapInnerObserver2 = new ObservableSwitchMap$SwitchMapInnerObserver(this, j, this.bufferSize);
            while (true) {
                ObservableSwitchMap$SwitchMapInnerObserver<T, R> observableSwitchMap$SwitchMapInnerObserver3 = this.active.get();
                if (observableSwitchMap$SwitchMapInnerObserver3 != CANCELLED) {
                    AtomicReference<ObservableSwitchMap$SwitchMapInnerObserver<T, R>> atomicReference = this.active;
                    while (true) {
                        if (atomicReference.compareAndSet(observableSwitchMap$SwitchMapInnerObserver3, observableSwitchMap$SwitchMapInnerObserver2)) {
                            oooO0OO.subscribe(observableSwitchMap$SwitchMapInnerObserver2);
                            return;
                        } else if (atomicReference.get() != observableSwitchMap$SwitchMapInnerObserver3) {
                        }
                    }
                } else {
                    return;
                }
            }
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            this.upstream.dispose();
            onError(th);
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.validate(this.upstream, wja3o2vx62)) {
            this.upstream = wja3o2vx62;
            this.downstream.onSubscribe(this);
        }
    }
}
