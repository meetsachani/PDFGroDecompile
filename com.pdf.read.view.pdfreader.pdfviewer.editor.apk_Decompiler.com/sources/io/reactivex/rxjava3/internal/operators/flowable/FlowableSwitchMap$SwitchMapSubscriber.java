package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0o000O.R7N8DF4OVS;
import oOOO0O0O.oO0o0O00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class FlowableSwitchMap$SwitchMapSubscriber<T, R> extends AtomicInteger implements R7N8DF4OVS, DxDJysLV5r {
    static final FlowableSwitchMap$SwitchMapInnerSubscriber<Object, Object> CANCELLED;
    private static final long serialVersionUID = -3491074160481096299L;
    final AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> active = new AtomicReference<>();
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final eyd3OXAZgV downstream;
    final AtomicThrowable errors;
    final SJowARcXwM mapper;
    final AtomicLong requested = new AtomicLong();
    volatile long unique;
    DxDJysLV5r upstream;

    static {
        FlowableSwitchMap$SwitchMapInnerSubscriber<Object, Object> flowableSwitchMap$SwitchMapInnerSubscriber = new FlowableSwitchMap$SwitchMapInnerSubscriber<>((FlowableSwitchMap$SwitchMapSubscriber) null, -1, 1);
        CANCELLED = flowableSwitchMap$SwitchMapInnerSubscriber;
        flowableSwitchMap$SwitchMapInnerSubscriber.cancel();
    }

    public FlowableSwitchMap$SwitchMapSubscriber(eyd3OXAZgV eyd3oxazgv, SJowARcXwM sJowARcXwM, int i, boolean z) {
        this.downstream = eyd3oxazgv;
        this.mapper = sJowARcXwM;
        this.bufferSize = i;
        this.delayErrors = z;
        this.errors = new AtomicThrowable();
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            disposeInner();
            this.errors.tryTerminateAndReport();
        }
    }

    public void disposeInner() {
        AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference = this.active;
        FlowableSwitchMap$SwitchMapInnerSubscriber<Object, Object> flowableSwitchMap$SwitchMapInnerSubscriber = CANCELLED;
        FlowableSwitchMap$SwitchMapInnerSubscriber<Object, Object> andSet = atomicReference.getAndSet(flowableSwitchMap$SwitchMapInnerSubscriber);
        if (andSet != flowableSwitchMap$SwitchMapInnerSubscriber && andSet != null) {
            andSet.cancel();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:67:0x00db, code lost:
        r15 = false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00b1 A[LOOP:2: B:55:0x00b1->B:58:0x00bc, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x00c3 A[LOOP:3: B:61:0x00c3->B:64:0x00ce, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x0101 A[LOOP:4: B:80:0x0101->B:83:0x010d, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:87:0x0119 A[LOOP:5: B:87:0x0119->B:90:0x0125, LOOP_START] */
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
            r4 = 1
        L_0x000c:
            boolean r0 = r1.cancelled
            if (r0 == 0) goto L_0x0011
            return
        L_0x0011:
            boolean r0 = r1.done
            if (r0 == 0) goto L_0x0046
            boolean r0 = r1.delayErrors
            if (r0 == 0) goto L_0x0027
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L_0x0046
            io.reactivex.rxjava3.internal.util.AtomicThrowable r0 = r1.errors
            r0.tryTerminateConsumer((oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r2)
            return
        L_0x0027:
            io.reactivex.rxjava3.internal.util.AtomicThrowable r0 = r1.errors
            java.lang.Object r0 = r0.get()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            if (r0 == 0) goto L_0x003a
            r17.disposeInner()
            io.reactivex.rxjava3.internal.util.AtomicThrowable r0 = r1.errors
            r0.tryTerminateConsumer((oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r2)
            return
        L_0x003a:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
            java.lang.Object r0 = r0.get()
            if (r0 != 0) goto L_0x0046
            r2.onComplete()
            return
        L_0x0046:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
            java.lang.Object r0 = r0.get()
            r5 = r0
            io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber r5 = (io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber) r5
            r6 = 0
            if (r5 == 0) goto L_0x0056
            oOOO0O0O.oO0o0o0.R7N8DF4OVS r0 = r5.queue
            r7 = r0
            goto L_0x0057
        L_0x0056:
            r7 = r6
        L_0x0057:
            if (r7 == 0) goto L_0x0147
            java.util.concurrent.atomic.AtomicLong r0 = r1.requested
            long r8 = r0.get()
            r10 = 0
            r12 = r10
        L_0x0062:
            int r14 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r14 == 0) goto L_0x00db
            boolean r0 = r1.cancelled
            if (r0 == 0) goto L_0x006b
            return
        L_0x006b:
            boolean r0 = r5.done
            java.lang.Object r16 = r7.poll()     // Catch:{ all -> 0x0074 }
            r3 = r16
            goto L_0x0086
        L_0x0074:
            r0 = move-exception
            r16 = r0
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r16)
            r5.cancel()
            io.reactivex.rxjava3.internal.util.AtomicThrowable r0 = r1.errors
            r3 = r16
            r0.tryAddThrowableOrReport(r3)
            r3 = r6
            r0 = 1
        L_0x0086:
            if (r3 != 0) goto L_0x008b
            r16 = 1
            goto L_0x008d
        L_0x008b:
            r16 = 0
        L_0x008d:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r15 = r1.active
            java.lang.Object r15 = r15.get()
            if (r5 == r15) goto L_0x0097
        L_0x0095:
            r15 = 1
            goto L_0x00dc
        L_0x0097:
            if (r0 == 0) goto L_0x00d1
            boolean r0 = r1.delayErrors
            if (r0 != 0) goto L_0x00bf
            io.reactivex.rxjava3.internal.util.AtomicThrowable r0 = r1.errors
            java.lang.Object r0 = r0.get()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            if (r0 == 0) goto L_0x00ad
            io.reactivex.rxjava3.internal.util.AtomicThrowable r0 = r1.errors
            r0.tryTerminateConsumer((oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r2)
            return
        L_0x00ad:
            if (r16 == 0) goto L_0x00d1
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
        L_0x00b1:
            boolean r3 = r0.compareAndSet(r5, r6)
            if (r3 == 0) goto L_0x00b8
            goto L_0x00be
        L_0x00b8:
            java.lang.Object r3 = r0.get()
            if (r3 == r5) goto L_0x00b1
        L_0x00be:
            goto L_0x0095
        L_0x00bf:
            if (r16 == 0) goto L_0x00d1
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
        L_0x00c3:
            boolean r3 = r0.compareAndSet(r5, r6)
            if (r3 == 0) goto L_0x00ca
            goto L_0x00d0
        L_0x00ca:
            java.lang.Object r3 = r0.get()
            if (r3 == r5) goto L_0x00c3
        L_0x00d0:
            goto L_0x0095
        L_0x00d1:
            if (r16 == 0) goto L_0x00d4
            goto L_0x00db
        L_0x00d4:
            r2.onNext(r3)
            r14 = 1
            long r12 = r12 + r14
            goto L_0x0062
        L_0x00db:
            r15 = 0
        L_0x00dc:
            if (r14 != 0) goto L_0x0129
            boolean r0 = r5.done
            if (r0 == 0) goto L_0x0129
            boolean r0 = r1.delayErrors
            if (r0 != 0) goto L_0x0111
            io.reactivex.rxjava3.internal.util.AtomicThrowable r0 = r1.errors
            java.lang.Object r0 = r0.get()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            if (r0 == 0) goto L_0x00f9
            r17.disposeInner()
            io.reactivex.rxjava3.internal.util.AtomicThrowable r0 = r1.errors
            r0.tryTerminateConsumer((oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r2)
            return
        L_0x00f9:
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L_0x0129
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
        L_0x0101:
            boolean r3 = r0.compareAndSet(r5, r6)
            if (r3 == 0) goto L_0x0109
            goto L_0x000c
        L_0x0109:
            java.lang.Object r3 = r0.get()
            if (r3 == r5) goto L_0x0101
            goto L_0x000c
        L_0x0111:
            boolean r0 = r7.isEmpty()
            if (r0 == 0) goto L_0x0129
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> r0 = r1.active
        L_0x0119:
            boolean r3 = r0.compareAndSet(r5, r6)
            if (r3 == 0) goto L_0x0121
            goto L_0x000c
        L_0x0121:
            java.lang.Object r3 = r0.get()
            if (r3 == r5) goto L_0x0119
            goto L_0x000c
        L_0x0129:
            int r0 = (r12 > r10 ? 1 : (r12 == r10 ? 0 : -1))
            if (r0 == 0) goto L_0x0143
            boolean r0 = r1.cancelled
            if (r0 != 0) goto L_0x0143
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r0 == 0) goto L_0x0140
            java.util.concurrent.atomic.AtomicLong r0 = r1.requested
            long r6 = -r12
            r0.addAndGet(r6)
        L_0x0140:
            r5.request(r12)
        L_0x0143:
            if (r15 == 0) goto L_0x0147
            goto L_0x000c
        L_0x0147:
            int r0 = -r4
            int r4 = r1.addAndGet(r0)
            if (r4 != 0) goto L_0x000c
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.FlowableSwitchMap$SwitchMapSubscriber.drain():void");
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
        if (!this.done) {
            long j = this.unique + 1;
            this.unique = j;
            FlowableSwitchMap$SwitchMapInnerSubscriber flowableSwitchMap$SwitchMapInnerSubscriber = this.active.get();
            if (flowableSwitchMap$SwitchMapInnerSubscriber != null) {
                flowableSwitchMap$SwitchMapInnerSubscriber.cancel();
            }
            try {
                Object apply = this.mapper.apply(t);
                Objects.requireNonNull(apply, "The publisher returned is null");
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) apply;
                FlowableSwitchMap$SwitchMapInnerSubscriber flowableSwitchMap$SwitchMapInnerSubscriber2 = new FlowableSwitchMap$SwitchMapInnerSubscriber(this, j, this.bufferSize);
                while (true) {
                    FlowableSwitchMap$SwitchMapInnerSubscriber<T, R> flowableSwitchMap$SwitchMapInnerSubscriber3 = this.active.get();
                    if (flowableSwitchMap$SwitchMapInnerSubscriber3 != CANCELLED) {
                        AtomicReference<FlowableSwitchMap$SwitchMapInnerSubscriber<T, R>> atomicReference = this.active;
                        while (true) {
                            if (atomicReference.compareAndSet(flowableSwitchMap$SwitchMapInnerSubscriber3, flowableSwitchMap$SwitchMapInnerSubscriber2)) {
                                wja3o2vx62.subscribe(flowableSwitchMap$SwitchMapInnerSubscriber2);
                                return;
                            } else if (atomicReference.get() != flowableSwitchMap$SwitchMapInnerSubscriber3) {
                            }
                        }
                    } else {
                        return;
                    }
                }
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                this.upstream.cancel();
                onError(th);
            }
        }
    }

    public void onSubscribe(DxDJysLV5r dxDJysLV5r) {
        if (SubscriptionHelper.validate(this.upstream, dxDJysLV5r)) {
            this.upstream = dxDJysLV5r;
            this.downstream.onSubscribe(this);
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this.requested, j);
            if (this.unique == 0) {
                this.upstream.request(Long.MAX_VALUE);
            } else {
                drain();
            }
        }
    }
}
