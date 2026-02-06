package io.reactivex.rxjava3.internal.jdk8;

import io.reactivex.rxjava3.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.rxjava3.internal.util.AtomicThrowable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collector;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class ParallelCollector$ParallelCollectorSubscriber<T, A, R> extends DeferredScalarSubscription<R> {
    private static final long serialVersionUID = -5370107872170712765L;
    final AtomicReference<ParallelCollector$SlotPair<A>> current = new AtomicReference<>();
    final AtomicThrowable error = new AtomicThrowable();
    final Function<A, R> finisher;
    final AtomicInteger remaining = new AtomicInteger();
    final ParallelCollector$ParallelCollectorInnerSubscriber<T, A, R>[] subscribers;

    public ParallelCollector$ParallelCollectorSubscriber(eyd3OXAZgV eyd3oxazgv, int i, Collector<T, A, R> collector) {
        super(eyd3oxazgv);
        this.finisher = collector.finisher();
        ParallelCollector$ParallelCollectorInnerSubscriber<T, A, R>[] parallelCollector$ParallelCollectorInnerSubscriberArr = new ParallelCollector$ParallelCollectorInnerSubscriber[i];
        for (int i2 = 0; i2 < i; i2++) {
            parallelCollector$ParallelCollectorInnerSubscriberArr[i2] = new ParallelCollector$ParallelCollectorInnerSubscriber<>(this, collector.supplier().get(), collector.accumulator(), collector.combiner());
        }
        this.subscribers = parallelCollector$ParallelCollectorInnerSubscriberArr;
        this.remaining.lazySet(i);
    }

    /* JADX WARNING: type inference failed for: r5v0, types: [A, T] */
    /* JADX WARNING: Removed duplicated region for block: B:11:0x0029 A[LOOP:2: B:11:0x0029->B:14:0x0034, LOOP_START] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0046 A[LOOP:3: B:21:0x0046->B:24:0x0051, LOOP_START] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public io.reactivex.rxjava3.internal.jdk8.ParallelCollector$SlotPair<A> addValue(A r5) {
        /*
            r4 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.jdk8.ParallelCollector$SlotPair<A>> r0 = r4.current
            java.lang.Object r0 = r0.get()
            io.reactivex.rxjava3.internal.jdk8.ParallelCollector$SlotPair r0 = (io.reactivex.rxjava3.internal.jdk8.ParallelCollector$SlotPair) r0
            r1 = 0
            if (r0 != 0) goto L_0x0021
            io.reactivex.rxjava3.internal.jdk8.ParallelCollector$SlotPair r2 = new io.reactivex.rxjava3.internal.jdk8.ParallelCollector$SlotPair
            r2.<init>()
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.jdk8.ParallelCollector$SlotPair<A>> r3 = r4.current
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
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.jdk8.ParallelCollector$SlotPair<A>> r3 = r4.current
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
            java.util.concurrent.atomic.AtomicReference<io.reactivex.rxjava3.internal.jdk8.ParallelCollector$SlotPair<A>> r5 = r4.current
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
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.jdk8.ParallelCollector$ParallelCollectorSubscriber.addValue(java.lang.Object):io.reactivex.rxjava3.internal.jdk8.ParallelCollector$SlotPair");
    }

    public void cancel() {
        for (ParallelCollector$ParallelCollectorInnerSubscriber<T, A, R> cancel : this.subscribers) {
            cancel.cancel();
        }
    }

    public void innerComplete(A a, BinaryOperator<A> binaryOperator) {
        while (true) {
            ParallelCollector$SlotPair addValue = addValue(a);
            if (addValue == null) {
                break;
            }
            try {
                a = binaryOperator.apply(addValue.first, addValue.second);
            } catch (Throwable th) {
                C3607eyd3OXAZgV.Oooo0OO(th);
                innerError(th);
                return;
            }
        }
        if (this.remaining.decrementAndGet() == 0) {
            ParallelCollector$SlotPair parallelCollector$SlotPair = this.current.get();
            this.current.lazySet((Object) null);
            try {
                R apply = this.finisher.apply(parallelCollector$SlotPair.first);
                Objects.requireNonNull(apply, "The finisher returned a null value");
                complete(apply);
            } catch (Throwable th2) {
                C3607eyd3OXAZgV.Oooo0OO(th2);
                innerError(th2);
            }
        }
    }

    public void innerError(Throwable th) {
        if (this.error.compareAndSet((Object) null, th)) {
            cancel();
            this.downstream.onError(th);
        } else if (th != this.error.get()) {
            C8252OooO0OO.OooOo00(th);
        }
    }
}
