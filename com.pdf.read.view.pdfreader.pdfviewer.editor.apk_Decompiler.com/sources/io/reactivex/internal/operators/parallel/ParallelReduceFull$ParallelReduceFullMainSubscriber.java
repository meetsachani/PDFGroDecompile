package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0OOo0.C7870eyd3OXAZgV;
import oOOO0O0O.oO0OOoO.C7880Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class ParallelReduceFull$ParallelReduceFullMainSubscriber<T> extends DeferredScalarSubscription<T> {
    private static final long serialVersionUID = -5370107872170712765L;
    final AtomicReference<ParallelReduceFull$SlotPair<T>> current = new AtomicReference<>();
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final C7870eyd3OXAZgV reducer;
    final AtomicInteger remaining = new AtomicInteger();
    final ParallelReduceFull$ParallelReduceFullInnerSubscriber<T>[] subscribers;

    public ParallelReduceFull$ParallelReduceFullMainSubscriber(eyd3OXAZgV eyd3oxazgv, int i, C7870eyd3OXAZgV eyd3oxazgv2) {
        super(eyd3oxazgv);
        ParallelReduceFull$ParallelReduceFullInnerSubscriber<T>[] parallelReduceFull$ParallelReduceFullInnerSubscriberArr = new ParallelReduceFull$ParallelReduceFullInnerSubscriber[i];
        for (int i2 = 0; i2 < i; i2++) {
            parallelReduceFull$ParallelReduceFullInnerSubscriberArr[i2] = new ParallelReduceFull$ParallelReduceFullInnerSubscriber<>(this, eyd3oxazgv2);
        }
        this.subscribers = parallelReduceFull$ParallelReduceFullInnerSubscriberArr;
        this.reducer = eyd3oxazgv2;
        this.remaining.lazySet(i);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0029 A[LOOP:2: B:11:0x0029->B:14:0x0034, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0046 A[LOOP:3: B:21:0x0046->B:24:0x0051, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.reactivex.internal.operators.parallel.ParallelReduceFull$SlotPair<T> addValue(T r5) {
        /*
            r4 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.parallel.ParallelReduceFull$SlotPair<T>> r0 = r4.current
            java.lang.Object r0 = r0.get()
            io.reactivex.internal.operators.parallel.ParallelReduceFull$SlotPair r0 = (io.reactivex.internal.operators.parallel.ParallelReduceFull$SlotPair) r0
            r1 = 0
            if (r0 != 0) goto L_0x0021
            io.reactivex.internal.operators.parallel.ParallelReduceFull$SlotPair r2 = new io.reactivex.internal.operators.parallel.ParallelReduceFull$SlotPair
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.parallel.ParallelReduceFull$SlotPair<T>> r3 = r4.current
        L_0x0012:
            boolean r0 = r3.compareAndSet(r1, r2)
            if (r0 == 0) goto L_0x001a
            r0 = r2
            goto L_0x0021
        L_0x001a:
            java.lang.Object r0 = r3.get()
            if (r0 == 0) goto L_0x0012
            goto L_0x0000
        L_0x0021:
            int r2 = r0.tryAcquireSlot()
            if (r2 >= 0) goto L_0x0037
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.parallel.ParallelReduceFull$SlotPair<T>> r3 = r4.current
        L_0x0029:
            boolean r2 = r3.compareAndSet(r0, r1)
            if (r2 == 0) goto L_0x0030
            goto L_0x0000
        L_0x0030:
            java.lang.Object r2 = r3.get()
            if (r2 == r0) goto L_0x0029
            goto L_0x0000
        L_0x0037:
            if (r2 != 0) goto L_0x003c
            r0.first = r5
            goto L_0x003e
        L_0x003c:
            r0.second = r5
        L_0x003e:
            boolean r5 = r0.releaseSlot()
            if (r5 == 0) goto L_0x0054
            java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.parallel.ParallelReduceFull$SlotPair<T>> r5 = r4.current
        L_0x0046:
            boolean r2 = r5.compareAndSet(r0, r1)
            if (r2 == 0) goto L_0x004d
            goto L_0x0053
        L_0x004d:
            java.lang.Object r2 = r5.get()
            if (r2 == r0) goto L_0x0046
        L_0x0053:
            return r0
        L_0x0054:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelReduceFull$ParallelReduceFullMainSubscriber.addValue(java.lang.Object):io.reactivex.internal.operators.parallel.ParallelReduceFull$SlotPair");
    }

    public void cancel() {
        for (ParallelReduceFull$ParallelReduceFullInnerSubscriber<T> cancel : this.subscribers) {
            cancel.cancel();
        }
    }

    public void innerComplete(T t) {
        if (t != null) {
            while (true) {
                ParallelReduceFull$SlotPair addValue = addValue(t);
                if (addValue == null) {
                    break;
                }
                try {
                    t = this.reducer.apply(addValue.first, addValue.second);
                    C7880Wja3o2vx62.Wja3o2vx62(t, "The reducer returned a null value");
                } catch (Throwable th) {
                    DxDJysLV5r.OooOoo0(th);
                    innerError(th);
                    return;
                }
            }
        }
        if (this.remaining.decrementAndGet() == 0) {
            ParallelReduceFull$SlotPair parallelReduceFull$SlotPair = this.current.get();
            this.current.lazySet((Object) null);
            if (parallelReduceFull$SlotPair != null) {
                complete(parallelReduceFull$SlotPair.first);
            } else {
                this.downstream.onComplete();
            }
        }
    }

    public void innerError(Throwable th) {
        AtomicReference<Throwable> atomicReference = this.error;
        while (!atomicReference.compareAndSet((Object) null, th)) {
            if (atomicReference.get() != null) {
                if (th != this.error.get()) {
                    DxDJysLV5r.OooOOo(th);
                    return;
                }
                return;
            }
        }
        cancel();
        this.downstream.onError(th);
    }
}
