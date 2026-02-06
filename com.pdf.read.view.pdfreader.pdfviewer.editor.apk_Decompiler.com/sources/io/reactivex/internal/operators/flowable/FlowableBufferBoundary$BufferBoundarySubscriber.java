package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OOO0.C7778BsUTWEAMAI;
import oOOO0O0O.oO0OOO0.C7800SJowARcXwM;
import oOOO0O0O.oO0OOOO0.HISPj7KHQ7;
import oOOO0O0O.oO0OOo0.C7867SJowARcXwM;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oO0OoOO.C7960HISPj7KHQ7;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableBufferBoundary$BufferBoundarySubscriber<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements C7800SJowARcXwM, DxDJysLV5r {
    private static final long serialVersionUID = -8466418554264089604L;
    final C7867SJowARcXwM bufferClose;
    final Wja3o2vx62 bufferOpen;
    final Callable<C> bufferSupplier;
    Map<Long, C> buffers = new LinkedHashMap();
    volatile boolean cancelled;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    long emitted;
    final AtomicThrowable errors = new AtomicThrowable();
    long index;
    final C7960HISPj7KHQ7 queue = new C7960HISPj7KHQ7(C7778BsUTWEAMAI.o0000OO0);
    final AtomicLong requested = new AtomicLong();
    final HISPj7KHQ7 subscribers = new Object();
    final AtomicReference<DxDJysLV5r> upstream = new AtomicReference<>();

    public static final class BufferOpenSubscriber<Open> extends AtomicReference<DxDJysLV5r> implements C7800SJowARcXwM, oOOO0O0O.oO0OOOO0.Wja3o2vx62 {
        private static final long serialVersionUID = -8498650778633225126L;
        final FlowableBufferBoundary$BufferBoundarySubscriber<?, ?, Open, ?> parent;

        public BufferOpenSubscriber(FlowableBufferBoundary$BufferBoundarySubscriber<?, ?, Open, ?> flowableBufferBoundary$BufferBoundarySubscriber) {
            this.parent = flowableBufferBoundary$BufferBoundarySubscriber;
        }

        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        public boolean isDisposed() {
            return get() == SubscriptionHelper.CANCELLED;
        }

        public void onComplete() {
            lazySet(SubscriptionHelper.CANCELLED);
            this.parent.openComplete(this);
        }

        public void onError(Throwable th) {
            lazySet(SubscriptionHelper.CANCELLED);
            this.parent.boundaryError(this, th);
        }

        public void onNext(Open open) {
            this.parent.open(open);
        }

        public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
            SubscriptionHelper.setOnce(this, dxDJysLV5r, Long.MAX_VALUE);
        }
    }

    /* JADX WARNING: type inference failed for: r1v2, types: [oOOO0O0O.oO0OOOO0.HISPj7KHQ7, java.lang.Object] */
    public FlowableBufferBoundary$BufferBoundarySubscriber(eyd3OXAZgV eyd3oxazgv, Wja3o2vx62 wja3o2vx62, C7867SJowARcXwM sJowARcXwM, Callable<C> callable) {
        this.downstream = eyd3oxazgv;
        this.bufferSupplier = callable;
        this.bufferOpen = wja3o2vx62;
        this.bufferClose = sJowARcXwM;
    }

    public void boundaryError(oOOO0O0O.oO0OOOO0.Wja3o2vx62 wja3o2vx62, Throwable th) {
        SubscriptionHelper.cancel(this.upstream);
        this.subscribers.eyd3OXAZgV(wja3o2vx62);
        onError(th);
    }

    public void cancel() {
        if (SubscriptionHelper.cancel(this.upstream)) {
            this.cancelled = true;
            this.subscribers.dispose();
            synchronized (this) {
                this.buffers = null;
            }
            if (getAndIncrement() != 0) {
                this.queue.clear();
            }
        }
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
    public void close(io.reactivex.internal.operators.flowable.FlowableBufferBoundary$BufferCloseSubscriber<T, C> r4, long r5) {
        /*
            r3 = this;
            oOOO0O0O.oO0OOOO0.HISPj7KHQ7 r0 = r3.subscribers
            r0.eyd3OXAZgV(r4)
            oOOO0O0O.oO0OOOO0.HISPj7KHQ7 r4 = r3.subscribers
            int r4 = r4.DxDJysLV5r()
            r0 = 1
            if (r4 != 0) goto L_0x0015
            java.util.concurrent.atomic.AtomicReference<oOOO0O0O.oOOOOOoo.DxDJysLV5r> r4 = r3.upstream
            io.reactivex.internal.subscriptions.SubscriptionHelper.cancel(r4)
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
            oOOO0O0O.oO0OoOO.HISPj7KHQ7 r2 = r3.queue     // Catch:{ all -> 0x001d }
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
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableBufferBoundary$BufferBoundarySubscriber.close(io.reactivex.internal.operators.flowable.FlowableBufferBoundary$BufferCloseSubscriber, long):void");
    }

    public void drain() {
        int i;
        if (getAndIncrement() == 0) {
            long j = this.emitted;
            eyd3OXAZgV eyd3oxazgv = this.downstream;
            C7960HISPj7KHQ7 hISPj7KHQ7 = this.queue;
            int i2 = 1;
            do {
                long j2 = this.requested.get();
                while (true) {
                    i = (j > j2 ? 1 : (j == j2 ? 0 : -1));
                    if (i == 0) {
                        break;
                    } else if (this.cancelled) {
                        hISPj7KHQ7.clear();
                        return;
                    } else {
                        boolean z = this.done;
                        if (!z || this.errors.get() == null) {
                            Collection collection = (Collection) hISPj7KHQ7.poll();
                            boolean z2 = collection == null;
                            if (z && z2) {
                                eyd3oxazgv.onComplete();
                                return;
                            } else if (z2) {
                                break;
                            } else {
                                eyd3oxazgv.onNext(collection);
                                j++;
                            }
                        } else {
                            hISPj7KHQ7.clear();
                            eyd3oxazgv.onError(this.errors.terminate());
                            return;
                        }
                    }
                }
                if (i == 0) {
                    if (this.cancelled) {
                        hISPj7KHQ7.clear();
                        return;
                    } else if (this.done) {
                        if (this.errors.get() != null) {
                            hISPj7KHQ7.clear();
                            eyd3oxazgv.onError(this.errors.terminate());
                            return;
                        } else if (hISPj7KHQ7.isEmpty()) {
                            eyd3oxazgv.onComplete();
                            return;
                        }
                    }
                }
                this.emitted = j;
                i2 = addAndGet(-i2);
            } while (i2 != 0);
        }
    }

    public void onComplete() {
        this.subscribers.dispose();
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
        if (this.errors.addThrowable(th)) {
            this.subscribers.dispose();
            synchronized (this) {
                this.buffers = null;
            }
            this.done = true;
            drain();
            return;
        }
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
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

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.setOnce(this.upstream, dxDJysLV5r)) {
            BufferOpenSubscriber bufferOpenSubscriber = new BufferOpenSubscriber(this);
            this.subscribers.Wja3o2vx62(bufferOpenSubscriber);
            this.bufferOpen.subscribe(bufferOpenSubscriber);
            dxDJysLV5r.request(Long.MAX_VALUE);
        }
    }

    public void open(Open open) {
        try {
            C call = this.bufferSupplier.call();
            C7880Wja3o2vx62.Wja3o2vx62(call, "The bufferSupplier returned a null Collection");
            Collection collection = (Collection) call;
            Object apply = this.bufferClose.apply(open);
            C7880Wja3o2vx62.Wja3o2vx62(apply, "The bufferClose returned a null Publisher");
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) apply;
            long j = this.index;
            this.index = 1 + j;
            synchronized (this) {
                try {
                    Map<Long, C> map = this.buffers;
                    if (map != null) {
                        map.put(Long.valueOf(j), collection);
                        FlowableBufferBoundary$BufferCloseSubscriber flowableBufferBoundary$BufferCloseSubscriber = new FlowableBufferBoundary$BufferCloseSubscriber(this, j);
                        this.subscribers.Wja3o2vx62(flowableBufferBoundary$BufferCloseSubscriber);
                        wja3o2vx62.subscribe(flowableBufferBoundary$BufferCloseSubscriber);
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        } catch (Throwable th2) {
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(th2);
            SubscriptionHelper.cancel(this.upstream);
            onError(th2);
        }
    }

    public void openComplete(BufferOpenSubscriber<Open> bufferOpenSubscriber) {
        this.subscribers.eyd3OXAZgV(bufferOpenSubscriber);
        if (this.subscribers.DxDJysLV5r() == 0) {
            SubscriptionHelper.cancel(this.upstream);
            this.done = true;
            drain();
        }
    }

    public void request(long j) {
        C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
        drain();
    }
}
