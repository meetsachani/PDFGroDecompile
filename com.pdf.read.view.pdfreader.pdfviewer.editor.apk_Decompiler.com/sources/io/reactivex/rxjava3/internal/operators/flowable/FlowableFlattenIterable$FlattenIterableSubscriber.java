package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.HISPj7KHQ7;
import io.reactivex.rxjava3.operators.SpscArrayQueue;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0o0o0.C8136DxDJysLV5r;
import oOOO0O0O.oO0o0o0.C8138R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableFlattenIterable$FlattenIterableSubscriber<T, R> extends BasicIntQueueSubscription<R> implements R7N8DF4OVS {
    private static final long serialVersionUID = -3096000382929934955L;
    volatile boolean cancelled;
    int consumed;
    Iterator<? extends R> current;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    final AtomicReference<Throwable> error = new AtomicReference<>();
    int fusionMode;
    final int limit;
    final SJowARcXwM mapper;
    final int prefetch;
    C8138R7N8DF4OVS queue;
    final AtomicLong requested = new AtomicLong();
    DxDJysLV5r upstream;

    public FlowableFlattenIterable$FlattenIterableSubscriber(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, int i) {
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
        this.prefetch = i;
        this.limit = i - (i >> 2);
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            if (getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public boolean checkTerminated(boolean z, boolean z2, eyd3OXAZgV eyd3oxazgv, C8138R7N8DF4OVS r7n8df4ovs) {
        if (this.cancelled) {
            this.current = null;
            r7n8df4ovs.clear();
            return true;
        } else if (!z) {
            return false;
        } else {
            if (this.error.get() != null) {
                Throwable eyd3OXAZgV = HISPj7KHQ7.eyd3OXAZgV(this.error);
                this.current = null;
                r7n8df4ovs.clear();
                eyd3oxazgv.onError(eyd3OXAZgV);
                return true;
            } else if (!z2) {
                return false;
            } else {
                eyd3oxazgv.onComplete();
                return true;
            }
        }
    }

    public void clear() {
        this.current = null;
        this.queue.clear();
    }

    public void consumedOne(boolean z) {
        if (z) {
            int i = this.consumed + 1;
            if (i == this.limit) {
                this.consumed = 0;
                this.upstream.request((long) i);
                return;
            }
            this.consumed = i;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:70:0x0120, code lost:
        if (r6 == null) goto L_0x0122;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void drain() {
        /*
            r18 = this;
            r1 = r18
            int r0 = r18.getAndIncrement()
            if (r0 == 0) goto L_0x0009
            return
        L_0x0009:
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r2 = r1.downstream
            oOOO0O0O.oO0o0o0.R7N8DF4OVS r3 = r1.queue
            int r0 = r1.fusionMode
            r4 = 0
            r5 = 1
            if (r0 == r5) goto L_0x0015
            r0 = r5
            goto L_0x0016
        L_0x0015:
            r0 = r4
        L_0x0016:
            java.util.Iterator<? extends R> r6 = r1.current
            r7 = r5
        L_0x0019:
            r8 = 0
            if (r6 != 0) goto L_0x0080
            boolean r9 = r1.done
            java.lang.Object r10 = r3.poll()     // Catch:{ all -> 0x0062 }
            if (r10 != 0) goto L_0x0026
            r11 = r5
            goto L_0x0027
        L_0x0026:
            r11 = r4
        L_0x0027:
            boolean r9 = r1.checkTerminated(r9, r11, r2, r3)
            if (r9 == 0) goto L_0x002e
            return
        L_0x002e:
            if (r10 == 0) goto L_0x0080
            oOOO0O0O.oO0o0O00.SJowARcXwM r6 = r1.mapper     // Catch:{ all -> 0x004a }
            java.lang.Object r6 = r6.apply(r10)     // Catch:{ all -> 0x004a }
            java.lang.Iterable r6 = (java.lang.Iterable) r6     // Catch:{ all -> 0x004a }
            java.util.Iterator r6 = r6.iterator()     // Catch:{ all -> 0x004a }
            boolean r9 = r6.hasNext()     // Catch:{ all -> 0x004a }
            if (r9 != 0) goto L_0x0047
            r1.consumedOne(r0)
            r6 = r8
            goto L_0x0019
        L_0x0047:
            r1.current = r6
            goto L_0x0080
        L_0x004a:
            r0 = move-exception
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r0)
            oOOO0O0O.oOOOOOoo.DxDJysLV5r r3 = r1.upstream
            r3.cancel()
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r3 = r1.error
            io.reactivex.rxjava3.internal.util.HISPj7KHQ7.HISPj7KHQ7(r3, r0)
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
            java.lang.Throwable r0 = io.reactivex.rxjava3.internal.util.HISPj7KHQ7.eyd3OXAZgV(r0)
            r2.onError(r0)
            return
        L_0x0062:
            r0 = move-exception
            r4 = r0
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r4)
            oOOO0O0O.oOOOOOoo.DxDJysLV5r r0 = r1.upstream
            r0.cancel()
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
            io.reactivex.rxjava3.internal.util.HISPj7KHQ7.HISPj7KHQ7(r0, r4)
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
            java.lang.Throwable r0 = io.reactivex.rxjava3.internal.util.HISPj7KHQ7.eyd3OXAZgV(r0)
            r1.current = r8
            r3.clear()
            r2.onError(r0)
            return
        L_0x0080:
            if (r6 == 0) goto L_0x0125
            java.util.concurrent.atomic.AtomicLong r9 = r1.requested
            long r9 = r9.get()
            r11 = 0
            r13 = r11
        L_0x008b:
            int r15 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r15 == 0) goto L_0x00f5
            boolean r15 = r1.done
            boolean r15 = r1.checkTerminated(r15, r4, r2, r3)
            if (r15 == 0) goto L_0x0098
            return
        L_0x0098:
            java.lang.Object r15 = r6.next()     // Catch:{ all -> 0x00db }
            java.lang.String r5 = "The iterator returned a null value"
            java.util.Objects.requireNonNull(r15, r5)     // Catch:{ all -> 0x00db }
            r2.onNext(r15)
            boolean r5 = r1.done
            boolean r5 = r1.checkTerminated(r5, r4, r2, r3)
            if (r5 == 0) goto L_0x00ad
            return
        L_0x00ad:
            r16 = 1
            long r13 = r13 + r16
            boolean r5 = r6.hasNext()     // Catch:{ all -> 0x00c0 }
            if (r5 != 0) goto L_0x00be
            r1.consumedOne(r0)
            r1.current = r8
            r6 = r8
            goto L_0x00f5
        L_0x00be:
            r5 = 1
            goto L_0x008b
        L_0x00c0:
            r0 = move-exception
            r3 = r0
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r3)
            r1.current = r8
            oOOO0O0O.oOOOOOoo.DxDJysLV5r r0 = r1.upstream
            r0.cancel()
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
            io.reactivex.rxjava3.internal.util.HISPj7KHQ7.HISPj7KHQ7(r0, r3)
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
            java.lang.Throwable r0 = io.reactivex.rxjava3.internal.util.HISPj7KHQ7.eyd3OXAZgV(r0)
            r2.onError(r0)
            return
        L_0x00db:
            r0 = move-exception
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r0)
            r1.current = r8
            oOOO0O0O.oOOOOOoo.DxDJysLV5r r3 = r1.upstream
            r3.cancel()
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r3 = r1.error
            io.reactivex.rxjava3.internal.util.HISPj7KHQ7.HISPj7KHQ7(r3, r0)
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
            java.lang.Throwable r0 = io.reactivex.rxjava3.internal.util.HISPj7KHQ7.eyd3OXAZgV(r0)
            r2.onError(r0)
            return
        L_0x00f5:
            int r5 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r5 != 0) goto L_0x010d
            boolean r5 = r1.done
            boolean r8 = r3.isEmpty()
            if (r8 == 0) goto L_0x0105
            if (r6 != 0) goto L_0x0105
            r8 = 1
            goto L_0x0106
        L_0x0105:
            r8 = r4
        L_0x0106:
            boolean r5 = r1.checkTerminated(r5, r8, r2, r3)
            if (r5 == 0) goto L_0x010d
            return
        L_0x010d:
            int r5 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r5 == 0) goto L_0x0120
            r11 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r5 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r5 == 0) goto L_0x0120
            java.util.concurrent.atomic.AtomicLong r5 = r1.requested
            long r8 = -r13
            r5.addAndGet(r8)
        L_0x0120:
            if (r6 != 0) goto L_0x0125
        L_0x0122:
            r5 = 1
            goto L_0x0019
        L_0x0125:
            int r5 = -r7
            int r7 = r1.addAndGet(r5)
            if (r7 != 0) goto L_0x0122
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.FlowableFlattenIterable$FlattenIterableSubscriber.drain():void");
    }

    public boolean isEmpty() {
        return this.current == null && this.queue.isEmpty();
    }

    public void onComplete() {
        if (!this.done) {
            this.done = true;
            drain();
        }
    }

    public void onError(Throwable th) {
        if (this.done || !HISPj7KHQ7.HISPj7KHQ7(this.error, th)) {
            C8252OooO0OO.OooOo00(th);
            return;
        }
        this.done = true;
        drain();
    }

    public void onNext(T t) {
        if (!this.done) {
            if (this.fusionMode != 0 || this.queue.offer(t)) {
                drain();
            } else {
                onError(new MissingBackpressureException("Queue is full?!"));
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            if (dxDJysLV5r instanceof C8136DxDJysLV5r) {
                C8136DxDJysLV5r dxDJysLV5r2 = (C8136DxDJysLV5r) dxDJysLV5r;
                int requestFusion = dxDJysLV5r2.requestFusion(3);
                if (requestFusion == 1) {
                    this.fusionMode = requestFusion;
                    this.queue = dxDJysLV5r2;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    return;
                } else if (requestFusion == 2) {
                    this.fusionMode = requestFusion;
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

    public R poll() throws Throwable {
        Iterator<? extends R> it2 = this.current;
        while (true) {
            if (it2 == null) {
                Object poll = this.queue.poll();
                if (poll != null) {
                    it2 = ((Iterable) this.mapper.apply(poll)).iterator();
                    if (it2.hasNext()) {
                        this.current = it2;
                        break;
                    }
                    it2 = null;
                } else {
                    return null;
                }
            } else {
                break;
            }
        }
        R next = it2.next();
        Objects.requireNonNull(next, "The iterator returned a null value");
        if (!it2.hasNext()) {
            this.current = null;
        }
        return next;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            drain();
        }
    }

    public int requestFusion(int i) {
        return ((i & 1) == 0 || this.fusionMode != 1) ? 0 : 1;
    }
}
