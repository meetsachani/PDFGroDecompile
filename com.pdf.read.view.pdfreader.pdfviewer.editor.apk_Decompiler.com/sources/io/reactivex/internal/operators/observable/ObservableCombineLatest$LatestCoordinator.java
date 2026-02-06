package io.reactivex.internal.operators.observable;

import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOO0.C7781OooO;
import oOOO0O0O.oO0OOO0.C7789OooO0oo;
import oOOO0O0O.oO0OOOO0.Wja3o2vx62;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;

final class ObservableCombineLatest$LatestCoordinator<T, R> extends AtomicInteger implements Wja3o2vx62 {
    private static final long serialVersionUID = 8567835998786448817L;
    int active;
    volatile boolean cancelled;
    final C7867SJowARcXwM combiner;
    int complete;
    final boolean delayError;
    volatile boolean done;
    final C7781OooO downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    Object[] latest;
    final ObservableCombineLatest$CombinerObserver<T, R>[] observers;
    final C7960HISPj7KHQ7 queue;

    public ObservableCombineLatest$LatestCoordinator(C7781OooO oooO, C7867SJowARcXwM sJowARcXwM, int i, int i2, boolean z) {
        this.downstream = oooO;
        this.combiner = sJowARcXwM;
        this.delayError = z;
        this.latest = new Object[i];
        ObservableCombineLatest$CombinerObserver<T, R>[] observableCombineLatest$CombinerObserverArr = new ObservableCombineLatest$CombinerObserver[i];
        for (int i3 = 0; i3 < i; i3++) {
            observableCombineLatest$CombinerObserverArr[i3] = new ObservableCombineLatest$CombinerObserver<>(this, i3);
        }
        this.observers = observableCombineLatest$CombinerObserverArr;
        this.queue = new C7960HISPj7KHQ7(i2);
    }

    public void cancelSources() {
        for (ObservableCombineLatest$CombinerObserver<T, R> dispose : this.observers) {
            dispose.dispose();
        }
    }

    public void clear(C7960HISPj7KHQ7 hISPj7KHQ7) {
        synchronized (this) {
            this.latest = null;
        }
        hISPj7KHQ7.clear();
    }

    public void dispose() {
        if (!this.cancelled) {
            this.cancelled = true;
            cancelSources();
            if (getAndIncrement() == 0) {
                clear(this.queue);
            }
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            C7781OooO oooO = this.downstream;
            boolean z = this.delayError;
            int i = 1;
            while (!this.cancelled) {
                if (z || this.errors.get() == null) {
                    boolean z2 = this.done;
                    Object[] objArr = (Object[]) hISPj7KHQ7.poll();
                    boolean z3 = objArr == null;
                    if (z2 && z3) {
                        clear(hISPj7KHQ7);
                        Throwable terminate = this.errors.terminate();
                        if (terminate == null) {
                            oooO.onComplete();
                            return;
                        } else {
                            oooO.onError(terminate);
                            return;
                        }
                    } else if (z3) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        try {
                            Object apply = this.combiner.apply(objArr);
                            C7880Wja3o2vx62.Wja3o2vx62(apply, "The combiner returned a null value");
                            oooO.onNext(apply);
                        } catch (Throwable th) {
                            DxDJysLV5r.OooOoo0(th);
                            this.errors.addThrowable(th);
                            cancelSources();
                            clear(hISPj7KHQ7);
                            oooO.onError(this.errors.terminate());
                            return;
                        }
                    }
                } else {
                    cancelSources();
                    clear(hISPj7KHQ7);
                    oooO.onError(this.errors.terminate());
                    return;
                }
            }
            clear(hISPj7KHQ7);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0019, code lost:
        if (r2 == r0.length) goto L_0x001b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x001e, code lost:
        if (r4 == false) goto L_0x0023;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0020, code lost:
        cancelSources();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0023, code lost:
        drain();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0026, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void innerComplete(int r4) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.Object[] r0 = r3.latest     // Catch:{ all -> 0x0007 }
            if (r0 != 0) goto L_0x0009
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            return
        L_0x0007:
            r4 = move-exception
            goto L_0x0027
        L_0x0009:
            r4 = r0[r4]     // Catch:{ all -> 0x0007 }
            r1 = 1
            if (r4 != 0) goto L_0x0010
            r4 = r1
            goto L_0x0011
        L_0x0010:
            r4 = 0
        L_0x0011:
            if (r4 != 0) goto L_0x001b
            int r2 = r3.complete     // Catch:{ all -> 0x0007 }
            int r2 = r2 + r1
            r3.complete = r2     // Catch:{ all -> 0x0007 }
            int r0 = r0.length     // Catch:{ all -> 0x0007 }
            if (r2 != r0) goto L_0x001d
        L_0x001b:
            r3.done = r1     // Catch:{ all -> 0x0007 }
        L_0x001d:
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            if (r4 == 0) goto L_0x0023
            r3.cancelSources()
        L_0x0023:
            r3.drain()
            return
        L_0x0027:
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest$LatestCoordinator.innerComplete(int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0025, code lost:
        if (r1 == r4.length) goto L_0x0027;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x002a, code lost:
        r0 = r3;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void innerError(int r3, java.lang.Throwable r4) {
        /*
            r2 = this;
            io.reactivex.internal.util.AtomicThrowable r0 = r2.errors
            boolean r0 = r0.addThrowable(r4)
            if (r0 == 0) goto L_0x0037
            boolean r4 = r2.delayError
            r0 = 1
            if (r4 == 0) goto L_0x002e
            monitor-enter(r2)
            java.lang.Object[] r4 = r2.latest     // Catch:{ all -> 0x0014 }
            if (r4 != 0) goto L_0x0016
            monitor-exit(r2)     // Catch:{ all -> 0x0014 }
            return
        L_0x0014:
            r3 = move-exception
            goto L_0x002c
        L_0x0016:
            r3 = r4[r3]     // Catch:{ all -> 0x0014 }
            if (r3 != 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = 0
        L_0x001d:
            if (r3 != 0) goto L_0x0027
            int r1 = r2.complete     // Catch:{ all -> 0x0014 }
            int r1 = r1 + r0
            r2.complete = r1     // Catch:{ all -> 0x0014 }
            int r4 = r4.length     // Catch:{ all -> 0x0014 }
            if (r1 != r4) goto L_0x0029
        L_0x0027:
            r2.done = r0     // Catch:{ all -> 0x0014 }
        L_0x0029:
            monitor-exit(r2)     // Catch:{ all -> 0x0014 }
            r0 = r3
            goto L_0x002e
        L_0x002c:
            monitor-exit(r2)     // Catch:{ all -> 0x0014 }
            throw r3
        L_0x002e:
            if (r0 == 0) goto L_0x0033
            r2.cancelSources()
        L_0x0033:
            r2.drain()
            goto L_0x003a
        L_0x0037:
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(r4)
        L_0x003a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest$LatestCoordinator.innerError(int, java.lang.Throwable):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0025, code lost:
        if (r4 == false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0027, code lost:
        drain();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void innerNext(int r4, T r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            java.lang.Object[] r0 = r3.latest     // Catch:{ all -> 0x0007 }
            if (r0 != 0) goto L_0x0009
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            return
        L_0x0007:
            r4 = move-exception
            goto L_0x002b
        L_0x0009:
            r1 = r0[r4]     // Catch:{ all -> 0x0007 }
            int r2 = r3.active     // Catch:{ all -> 0x0007 }
            if (r1 != 0) goto L_0x0013
            int r2 = r2 + 1
            r3.active = r2     // Catch:{ all -> 0x0007 }
        L_0x0013:
            r0[r4] = r5     // Catch:{ all -> 0x0007 }
            int r4 = r0.length     // Catch:{ all -> 0x0007 }
            if (r2 != r4) goto L_0x0023
            oOOO0O0O.oO0OoOO.HISPj7KHQ7 r4 = r3.queue     // Catch:{ all -> 0x0007 }
            java.lang.Object r5 = r0.clone()     // Catch:{ all -> 0x0007 }
            r4.offer(r5)     // Catch:{ all -> 0x0007 }
            r4 = 1
            goto L_0x0024
        L_0x0023:
            r4 = 0
        L_0x0024:
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            if (r4 == 0) goto L_0x002a
            r3.drain()
        L_0x002a:
            return
        L_0x002b:
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableCombineLatest$LatestCoordinator.innerNext(int, java.lang.Object):void");
    }

    public boolean isDisposed() {
        return this.cancelled;
    }

    public void subscribe(C7789OooO0oo[] oooO0ooArr) {
        ObservableCombineLatest$CombinerObserver<T, R>[] observableCombineLatest$CombinerObserverArr = this.observers;
        int length = observableCombineLatest$CombinerObserverArr.length;
        this.downstream.onSubscribe(this);
        for (int i = 0; i < length && !this.done && !this.cancelled; i++) {
            oooO0ooArr[i].subscribe(observableCombineLatest$CombinerObserverArr[i]);
        }
    }
}
