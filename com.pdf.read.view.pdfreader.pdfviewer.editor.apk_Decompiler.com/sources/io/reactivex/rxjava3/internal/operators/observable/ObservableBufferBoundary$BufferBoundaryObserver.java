package io.reactivex.rxjava3.internal.operators.observable;

import io.reactivex.rxjava3.internal.disposables.DisposableHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.C8081OooO0Oo;
import oOOO0O0O.oO0o000O.DxDJysLV5r;
import oOOO0O0O.oO0o000O.OooO0OO;
import oOOO0O0O.oO0o0O00.OooO00o;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8140cWbN6pumKk;
import oOOO0O0O.ooOOoOoo.C9996HISPj7KHQ7;
import oOOO0O0O.ooOOoOoo.C9997Wja3o2vx62;

final class ObservableBufferBoundary$BufferBoundaryObserver<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements C8081OooO0Oo, C9997Wja3o2vx62 {
    private static final long serialVersionUID = -8466418554264089604L;
    final SJowARcXwM bufferClose;
    final OooO0OO bufferOpen;
    final OooO00o bufferSupplier;
    Map<Long, C> buffers = new LinkedHashMap();
    volatile boolean cancelled;
    volatile boolean done;
    final C8081OooO0Oo downstream;
    final AtomicThrowable errors = new AtomicThrowable();
    long index;
    final C9996HISPj7KHQ7 observers = new Object();
    final C8140cWbN6pumKk queue = new C8140cWbN6pumKk(DxDJysLV5r.o0000OO0);
    final AtomicReference<C9997Wja3o2vx62> upstream = new AtomicReference<>();

    public static final class BufferOpenObserver<Open> extends AtomicReference<C9997Wja3o2vx62> implements C8081OooO0Oo, C9997Wja3o2vx62 {
        private static final long serialVersionUID = -8498650778633225126L;
        final ObservableBufferBoundary$BufferBoundaryObserver<?, ?, Open, ?> parent;

        public BufferOpenObserver(ObservableBufferBoundary$BufferBoundaryObserver<?, ?, Open, ?> observableBufferBoundary$BufferBoundaryObserver) {
            this.parent = observableBufferBoundary$BufferBoundaryObserver;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        public boolean isDisposed() {
            return get() == DisposableHelper.DISPOSED;
        }

        public void onComplete() {
            lazySet(DisposableHelper.DISPOSED);
            this.parent.openComplete(this);
        }

        public void onError(Throwable th) {
            lazySet(DisposableHelper.DISPOSED);
            this.parent.boundaryError(this, th);
        }

        public void onNext(Open open) {
            this.parent.open(open);
        }

        public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
            DisposableHelper.setOnce(this, wja3o2vx62);
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [java.lang.Object, oOOO0O0O.ooOOoOoo.HISPj7KHQ7] */
    public ObservableBufferBoundary$BufferBoundaryObserver(C8081OooO0Oo oooO0Oo, OooO0OO oooO0OO, SJowARcXwM sJowARcXwM, OooO00o oooO00o) {
        this.downstream = oooO0Oo;
        this.bufferSupplier = oooO00o;
        this.bufferOpen = oooO0OO;
        this.bufferClose = sJowARcXwM;
    }

    public void boundaryError(C9997Wja3o2vx62 wja3o2vx62, Throwable th) {
        DisposableHelper.dispose(this.upstream);
        this.observers.Wja3o2vx62(wja3o2vx62);
        onError(th);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002d, code lost:
        if (r4 == false) goto L_0x0031;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002f, code lost:
        r3.done = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0031, code lost:
        drain();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0034, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void close(io.reactivex.rxjava3.internal.operators.observable.ObservableBufferBoundary$BufferCloseObserver<T, C> r4, long r5) {
        /*
            r3 = this;
            oOOO0O0O.ooOOoOoo.HISPj7KHQ7 r0 = r3.observers
            r0.Wja3o2vx62(r4)
            oOOO0O0O.ooOOoOoo.HISPj7KHQ7 r4 = r3.observers
            int r4 = r4.DxDJysLV5r()
            r0 = 1
            if (r4 != 0) goto L_0x0015
            java.util.concurrent.atomic.AtomicReference<oOOO0O0O.ooOOoOoo.Wja3o2vx62> r4 = r3.upstream
            io.reactivex.rxjava3.internal.disposables.DisposableHelper.dispose(r4)
            r4 = r0
            goto L_0x0016
        L_0x0015:
            r4 = 0
        L_0x0016:
            monitor-enter(r3)
            java.util.Map<java.lang.Long, C> r1 = r3.buffers     // Catch:{ all -> 0x001d }
            if (r1 != 0) goto L_0x001f
            monitor-exit(r3)     // Catch:{ all -> 0x001d }
            return
        L_0x001d:
            r4 = move-exception
            goto L_0x0035
        L_0x001f:
            oOOO0O0O.oO0o0o0.cWbN6pumKk r2 = r3.queue     // Catch:{ all -> 0x001d }
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch:{ all -> 0x001d }
            java.lang.Object r5 = r1.remove(r5)     // Catch:{ all -> 0x001d }
            r2.offer(r5)     // Catch:{ all -> 0x001d }
            monitor-exit(r3)     // Catch:{ all -> 0x001d }
            if (r4 == 0) goto L_0x0031
            r3.done = r0
        L_0x0031:
            r3.drain()
            return
        L_0x0035:
            monitor-exit(r3)     // Catch:{ all -> 0x001d }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.observable.ObservableBufferBoundary$BufferBoundaryObserver.close(io.reactivex.rxjava3.internal.operators.observable.ObservableBufferBoundary$BufferCloseObserver, long):void");
    }

    public void dispose() {
        if (DisposableHelper.dispose(this.upstream)) {
            this.cancelled = true;
            this.observers.dispose();
            synchronized (this) {
                this.buffers = null;
            }
            if (getAndIncrement() != 0) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        if (getAndIncrement() == 0) {
            C8081OooO0Oo oooO0Oo = this.downstream;
            C8140cWbN6pumKk cwbn6pumkk = this.queue;
            int i = 1;
            while (!this.cancelled) {
                boolean z = this.done;
                if (!z || this.errors.get() == null) {
                    Collection collection = (Collection) cwbn6pumkk.poll();
                    boolean z2 = collection == null;
                    if (z && z2) {
                        oooO0Oo.onComplete();
                        return;
                    } else if (z2) {
                        i = addAndGet(-i);
                        if (i == 0) {
                            return;
                        }
                    } else {
                        oooO0Oo.onNext(collection);
                    }
                } else {
                    cwbn6pumkk.clear();
                    this.errors.tryTerminateConsumer(oooO0Oo);
                    return;
                }
            }
            cwbn6pumkk.clear();
        }
    }

    public boolean isDisposed() {
        return DisposableHelper.isDisposed(this.upstream.get());
    }

    public void onComplete() {
        this.observers.dispose();
        synchronized (this) {
            try {
                Map<Long, C> map = this.buffers;
                if (map != null) {
                    for (C offer : map.values()) {
                        this.queue.offer(offer);
                    }
                    this.buffers = null;
                    this.done = true;
                    drain();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public void onError(Throwable th) {
        if (this.errors.tryAddThrowableOrReport(th)) {
            this.observers.dispose();
            synchronized (this) {
                this.buffers = null;
            }
            this.done = true;
            drain();
        }
    }

    public void onNext(T t) {
        synchronized (this) {
            try {
                Map<Long, C> map = this.buffers;
                if (map != null) {
                    for (C add : map.values()) {
                        add.add(t);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void onSubscribe(C9997Wja3o2vx62 wja3o2vx62) {
        if (DisposableHelper.setOnce(this.upstream, wja3o2vx62)) {
            BufferOpenObserver bufferOpenObserver = new BufferOpenObserver(this);
            this.observers.HISPj7KHQ7(bufferOpenObserver);
            this.bufferOpen.subscribe(bufferOpenObserver);
        }
    }

    public void open(Open open) {
        try {
            Object obj = this.bufferSupplier.get();
            Objects.requireNonNull(obj, "The bufferSupplier returned a null Collection");
            Collection collection = (Collection) obj;
            Object apply = this.bufferClose.apply(open);
            Objects.requireNonNull(apply, "The bufferClose returned a null ObservableSource");
            OooO0OO oooO0OO = (OooO0OO) apply;
            long j = this.index;
            this.index = 1 + j;
            synchronized (this) {
                try {
                    Map<Long, C> map = this.buffers;
                    if (map != null) {
                        map.put(Long.valueOf(j), collection);
                        ObservableBufferBoundary$BufferCloseObserver observableBufferBoundary$BufferCloseObserver = new ObservableBufferBoundary$BufferCloseObserver(this, j);
                        this.observers.HISPj7KHQ7(observableBufferBoundary$BufferCloseObserver);
                        oooO0OO.subscribe(observableBufferBoundary$BufferCloseObserver);
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            C3607eyd3OXAZgV.Oooo0OO(th2);
            DisposableHelper.dispose(this.upstream);
            onError(th2);
        }
    }

    public void openComplete(BufferOpenObserver<Open> bufferOpenObserver) {
        this.observers.Wja3o2vx62(bufferOpenObserver);
        if (this.observers.DxDJysLV5r() == 0) {
            DisposableHelper.dispose(this.upstream);
            this.done = true;
            drain();
        }
    }
}
