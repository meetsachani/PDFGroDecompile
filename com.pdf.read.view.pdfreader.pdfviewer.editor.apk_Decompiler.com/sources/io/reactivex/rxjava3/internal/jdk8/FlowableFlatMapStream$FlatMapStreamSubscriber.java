package io.reactivex.rxjava3.internal.jdk8;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8136DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableFlatMapStream$FlatMapStreamSubscriber<T, R> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    private static final long serialVersionUID = -5127032662980523968L;
    volatile boolean cancelled;
    int consumed;
    AutoCloseable currentCloseable;
    Iterator<? extends R> currentIterator;
    final eyd3OXAZgV downstream;
    long emitted;
    final AtomicThrowable error = new AtomicThrowable();
    final SJowARcXwM mapper;
    final int prefetch;
    C8138R7N8DF4OVS queue;
    final AtomicLong requested = new AtomicLong();
    int sourceMode;
    DxDJysLV5r upstream;
    volatile boolean upstreamDone;

    public FlowableFlatMapStream$FlatMapStreamSubscriber(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, int i) {
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
        this.prefetch = i;
    }

    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        drain();
    }

    public void clearCurrentRethrowCloseError() throws Throwable {
        this.currentIterator = null;
        AutoCloseable autoCloseable = this.currentCloseable;
        this.currentCloseable = null;
        if (autoCloseable != null) {
            autoCloseable.close();
        }
    }

    public void clearCurrentSuppressCloseError() {
        try {
            clearCurrentRethrowCloseError();
        } catch (Throwable th) {
            C3607eyd3OXAZgV.Oooo0OO(th);
            C8252OooO0OO.OooOo00(th);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:61:0x00eb  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00ea A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void drain() {
        /*
            r17 = this;
            r1 = r17
            int r0 = r17.getAndIncrement()
            if (r0 == 0) goto L_0x0009
            return
        L_0x0009:
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r2 = r1.downstream
            oOOO0O0O.oO0o0o0.R7N8DF4OVS r3 = r1.queue
            io.reactivex.rxjava3.internal.util.AtomicThrowable r4 = r1.error
            java.util.Iterator<? extends R> r0 = r1.currentIterator
            java.util.concurrent.atomic.AtomicLong r5 = r1.requested
            long r5 = r5.get()
            long r7 = r1.emitted
            int r9 = r1.prefetch
            int r10 = r9 >> 2
            int r9 = r9 - r10
            int r10 = r1.sourceMode
            r11 = 0
            r12 = 1
            if (r10 == r12) goto L_0x0026
            r10 = r12
            goto L_0x0027
        L_0x0026:
            r10 = r11
        L_0x0027:
            r13 = r7
            r8 = r12
            r6 = r5
            r5 = r0
        L_0x002b:
            boolean r0 = r1.cancelled
            if (r0 == 0) goto L_0x0037
            r3.clear()
            r17.clearCurrentSuppressCloseError()
            goto L_0x00e1
        L_0x0037:
            boolean r0 = r1.upstreamDone
            java.lang.Object r15 = r4.get()
            if (r15 == 0) goto L_0x004b
            java.lang.Object r0 = r4.get()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            r2.onError(r0)
            r1.cancelled = r12
            goto L_0x0094
        L_0x004b:
            if (r5 != 0) goto L_0x00a7
            java.lang.Object r15 = r3.poll()     // Catch:{ all -> 0x009e }
            if (r15 != 0) goto L_0x0056
            r16 = r12
            goto L_0x0058
        L_0x0056:
            r16 = r11
        L_0x0058:
            if (r0 == 0) goto L_0x0062
            if (r16 == 0) goto L_0x0062
            r2.onComplete()
            r1.cancelled = r12
            goto L_0x00a7
        L_0x0062:
            if (r16 != 0) goto L_0x00a7
            if (r10 == 0) goto L_0x0075
            int r0 = r1.consumed
            int r0 = r0 + r12
            r1.consumed = r0
            if (r0 != r9) goto L_0x0075
            r1.consumed = r11
            oOOO0O0O.oOOOOOoo.DxDJysLV5r r0 = r1.upstream
            long r11 = (long) r9
            r0.request(r11)
        L_0x0075:
            oOOO0O0O.oO0o0O00.SJowARcXwM r0 = r1.mapper     // Catch:{ all -> 0x0091 }
            java.lang.Object r0 = r0.apply(r15)     // Catch:{ all -> 0x0091 }
            java.lang.String r11 = "The mapper returned a null Stream"
            java.util.Objects.requireNonNull(r0, r11)     // Catch:{ all -> 0x0091 }
            java.util.stream.Stream r0 = (java.util.stream.Stream) r0     // Catch:{ all -> 0x0091 }
            java.util.Iterator r5 = r0.iterator()     // Catch:{ all -> 0x0091 }
            boolean r11 = r5.hasNext()     // Catch:{ all -> 0x0091 }
            if (r11 == 0) goto L_0x0093
            r1.currentIterator = r5     // Catch:{ all -> 0x0091 }
            r1.currentCloseable = r0     // Catch:{ all -> 0x0091 }
            goto L_0x0094
        L_0x0091:
            r0 = move-exception
            goto L_0x0097
        L_0x0093:
            r5 = 0
        L_0x0094:
            r11 = 0
            r12 = 1
            goto L_0x002b
        L_0x0097:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r0)
            r1.trySignalError(r2, r0)
            goto L_0x0094
        L_0x009e:
            r0 = move-exception
            r11 = r0
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r11)
            r1.trySignalError(r2, r11)
            goto L_0x0094
        L_0x00a7:
            if (r5 == 0) goto L_0x00e1
            int r0 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r0 == 0) goto L_0x00e1
            java.lang.Object r0 = r5.next()     // Catch:{ all -> 0x00d9 }
            java.lang.String r11 = "The Stream.Iterator returned a null value"
            java.util.Objects.requireNonNull(r0, r11)     // Catch:{ all -> 0x00d9 }
            boolean r11 = r1.cancelled
            if (r11 != 0) goto L_0x0094
            r2.onNext(r0)
            r11 = 1
            long r13 = r13 + r11
            boolean r0 = r1.cancelled
            if (r0 != 0) goto L_0x0094
            boolean r0 = r5.hasNext()     // Catch:{ all -> 0x00d1 }
            if (r0 != 0) goto L_0x0094
            r17.clearCurrentRethrowCloseError()     // Catch:{ all -> 0x00ce }
            goto L_0x0093
        L_0x00ce:
            r0 = move-exception
            r5 = 0
            goto L_0x00d2
        L_0x00d1:
            r0 = move-exception
        L_0x00d2:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r0)
            r1.trySignalError(r2, r0)
            goto L_0x0094
        L_0x00d9:
            r0 = move-exception
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r0)
            r1.trySignalError(r2, r0)
            goto L_0x0094
        L_0x00e1:
            r1.emitted = r13
            int r0 = -r8
            int r8 = r1.addAndGet(r0)
            if (r8 != 0) goto L_0x00eb
            return
        L_0x00eb:
            java.util.concurrent.atomic.AtomicLong r0 = r1.requested
            long r6 = r0.get()
            goto L_0x0094
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.jdk8.FlowableFlatMapStream$FlatMapStreamSubscriber.drain():void");
    }

    public void onComplete() {
        this.upstreamDone = true;
        drain();
    }

    public void onError(Throwable th) {
        if (this.error.compareAndSet((Object) null, th)) {
            this.upstreamDone = true;
            drain();
            return;
        }
        C8252OooO0OO.OooOo00(th);
    }

    public void onNext(T t) {
        if (this.sourceMode == 2 || this.queue.offer(t)) {
            drain();
            return;
        }
        this.upstream.cancel();
        onError(new MissingBackpressureException("Queue full?!"));
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            if (dxDJysLV5r instanceof C8136DxDJysLV5r) {
                C8136DxDJysLV5r dxDJysLV5r2 = (C8136DxDJysLV5r) dxDJysLV5r;
                int requestFusion = dxDJysLV5r2.requestFusion(7);
                if (requestFusion == 1) {
                    this.sourceMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    this.upstreamDone = true;
                    this.downstream.onSubscribe(this);
                    return;
                } else if (requestFusion == 2) {
                    this.sourceMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    this.downstream.onSubscribe(this);
                    dxDJysLV5r.request((long) this.prefetch);
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            this.downstream.onSubscribe(this);
            dxDJysLV5r.request((long) this.prefetch);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            drain();
        }
    }

    public void trySignalError(eyd3OXAZgV eyd3oxazgv, Throwable th) {
        if (this.error.compareAndSet((Object) null, th)) {
            this.upstream.cancel();
            this.cancelled = true;
            eyd3oxazgv.onError(th);
            return;
        }
        C8252OooO0OO.OooOo00(th);
    }
}
