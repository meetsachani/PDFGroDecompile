package io.reactivex.internal.operators.parallel;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class ParallelSortedJoin$SortedJoinSubscription<T> extends AtomicInteger implements DxDJysLV5r {
    private static final long serialVersionUID = 3481980673745556697L;
    volatile boolean cancelled;
    final Comparator<? super T> comparator;
    final eyd3OXAZgV downstream;
    final AtomicReference<Throwable> error = new AtomicReference<>();
    final int[] indexes;
    final List<T>[] lists;
    final AtomicInteger remaining = new AtomicInteger();
    final AtomicLong requested = new AtomicLong();
    final ParallelSortedJoin$SortedJoinInnerSubscriber<T>[] subscribers;

    public ParallelSortedJoin$SortedJoinSubscription(eyd3OXAZgV eyd3oxazgv, int i, Comparator<? super T> comparator2) {
        this.downstream = eyd3oxazgv;
        this.comparator = comparator2;
        ParallelSortedJoin$SortedJoinInnerSubscriber<T>[] parallelSortedJoin$SortedJoinInnerSubscriberArr = new ParallelSortedJoin$SortedJoinInnerSubscriber[i];
        for (int i2 = 0; i2 < i; i2++) {
            parallelSortedJoin$SortedJoinInnerSubscriberArr[i2] = new ParallelSortedJoin$SortedJoinInnerSubscriber<>(this, i2);
        }
        this.subscribers = parallelSortedJoin$SortedJoinInnerSubscriberArr;
        this.lists = new List[i];
        this.indexes = new int[i];
        this.remaining.lazySet(i);
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            cancelAll();
            if (getAndIncrement() == 0) {
                Arrays.fill(this.lists, (Object) null);
            }
        }
    }

    public void cancelAll() {
        for (ParallelSortedJoin$SortedJoinInnerSubscriber<T> cancel : this.subscribers) {
            cancel.cancel();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x00a8, code lost:
        if (r13 != 0) goto L_0x00d4;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x00ac, code lost:
        if (r1.cancelled == false) goto L_0x00b3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x00ae, code lost:
        java.util.Arrays.fill(r3, (java.lang.Object) null);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00b2, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x00b3, code lost:
        r10 = r1.error.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x00bc, code lost:
        if (r10 == null) goto L_0x00c8;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x00be, code lost:
        cancelAll();
        java.util.Arrays.fill(r3, (java.lang.Object) null);
        r2.onError(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x00c7, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x00c8, code lost:
        if (r14 >= r4) goto L_0x00da;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x00d2, code lost:
        if (r0[r14] == r3[r14].size()) goto L_0x00d7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00d7, code lost:
        r14 = r14 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00da, code lost:
        java.util.Arrays.fill(r3, (java.lang.Object) null);
        r2.onComplete();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00e1, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00e4, code lost:
        if (r11 == 0) goto L_0x00f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00ed, code lost:
        if (r7 == Long.MAX_VALUE) goto L_0x00f5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x00ef, code lost:
        r1.requested.addAndGet(-r11);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00f5, code lost:
        r5 = get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:65:0x00f9, code lost:
        if (r5 != r6) goto L_0x0103;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:66:0x00fb, code lost:
        r5 = addAndGet(-r6);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:67:0x0100, code lost:
        if (r5 != 0) goto L_0x0103;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:68:0x0102, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void drain() {
        /*
            r16 = this;
            r1 = r16
            int r0 = r16.getAndIncrement()
            if (r0 == 0) goto L_0x0009
            return
        L_0x0009:
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r2 = r1.downstream
            java.util.List<T>[] r3 = r1.lists
            int[] r0 = r1.indexes
            int r4 = r0.length
            r6 = 1
        L_0x0011:
            java.util.concurrent.atomic.AtomicLong r7 = r1.requested
            long r7 = r7.get()
            r11 = 0
        L_0x0019:
            int r13 = (r11 > r7 ? 1 : (r11 == r7 ? 0 : -1))
            r14 = 0
            r15 = 0
            if (r13 == 0) goto L_0x00a7
            boolean r13 = r1.cancelled
            if (r13 == 0) goto L_0x0027
            java.util.Arrays.fill(r3, r15)
            return
        L_0x0027:
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r13 = r1.error
            java.lang.Object r13 = r13.get()
            java.lang.Throwable r13 = (java.lang.Throwable) r13
            if (r13 == 0) goto L_0x003b
            r16.cancelAll()
            java.util.Arrays.fill(r3, r15)
            r2.onError(r13)
            return
        L_0x003b:
            r13 = -1
            r9 = r15
        L_0x003d:
            if (r14 >= r4) goto L_0x008f
            r10 = r3[r14]
            r5 = r0[r14]
            int r15 = r10.size()
            if (r15 == r5) goto L_0x008b
            if (r9 != 0) goto L_0x0051
            java.lang.Object r9 = r10.get(r5)
        L_0x004f:
            r13 = r14
            goto L_0x008b
        L_0x0051:
            java.lang.Object r5 = r10.get(r5)
            java.util.Comparator<? super T> r10 = r1.comparator     // Catch:{ all -> 0x005f }
            int r10 = r10.compare(r9, r5)     // Catch:{ all -> 0x005f }
            if (r10 <= 0) goto L_0x008b
            r9 = r5
            goto L_0x004f
        L_0x005f:
            r0 = move-exception
            r5 = r0
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(r5)
            r16.cancelAll()
            r4 = 0
            java.util.Arrays.fill(r3, r4)
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r10 = r1.error
        L_0x006d:
            boolean r0 = r10.compareAndSet(r4, r5)
            if (r0 == 0) goto L_0x0074
            goto L_0x007d
        L_0x0074:
            java.lang.Object r0 = r10.get()
            if (r0 == 0) goto L_0x0089
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(r5)
        L_0x007d:
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r0 = r1.error
            java.lang.Object r0 = r0.get()
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            r2.onError(r0)
            return
        L_0x0089:
            r4 = 0
            goto L_0x006d
        L_0x008b:
            int r14 = r14 + 1
            r15 = 0
            goto L_0x003d
        L_0x008f:
            if (r9 != 0) goto L_0x0099
            r5 = 0
            java.util.Arrays.fill(r3, r5)
            r2.onComplete()
            return
        L_0x0099:
            r2.onNext(r9)
            r5 = r0[r13]
            r9 = 1
            int r5 = r5 + r9
            r0[r13] = r5
            r13 = 1
            long r11 = r11 + r13
            goto L_0x0019
        L_0x00a7:
            r9 = 1
            if (r13 != 0) goto L_0x00d4
            boolean r5 = r1.cancelled
            if (r5 == 0) goto L_0x00b3
            r5 = 0
            java.util.Arrays.fill(r3, r5)
            return
        L_0x00b3:
            r5 = 0
            java.util.concurrent.atomic.AtomicReference<java.lang.Throwable> r10 = r1.error
            java.lang.Object r10 = r10.get()
            java.lang.Throwable r10 = (java.lang.Throwable) r10
            if (r10 == 0) goto L_0x00c8
            r16.cancelAll()
            java.util.Arrays.fill(r3, r5)
            r2.onError(r10)
            return
        L_0x00c8:
            if (r14 >= r4) goto L_0x00da
            r5 = r0[r14]
            r10 = r3[r14]
            int r10 = r10.size()
            if (r5 == r10) goto L_0x00d7
        L_0x00d4:
            r13 = 0
            goto L_0x00e2
        L_0x00d7:
            int r14 = r14 + 1
            goto L_0x00c8
        L_0x00da:
            r5 = 0
            java.util.Arrays.fill(r3, r5)
            r2.onComplete()
            return
        L_0x00e2:
            int r5 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r5 == 0) goto L_0x00f5
            r13 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r5 = (r7 > r13 ? 1 : (r7 == r13 ? 0 : -1))
            if (r5 == 0) goto L_0x00f5
            java.util.concurrent.atomic.AtomicLong r5 = r1.requested
            long r7 = -r11
            r5.addAndGet(r7)
        L_0x00f5:
            int r5 = r16.get()
            if (r5 != r6) goto L_0x0103
            int r5 = -r6
            int r5 = r1.addAndGet(r5)
            if (r5 != 0) goto L_0x0103
            return
        L_0x0103:
            r6 = r5
            goto L_0x0011
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.parallel.ParallelSortedJoin$SortedJoinSubscription.drain():void");
    }

    public void innerError(Throwable th) {
        AtomicReference<Throwable> atomicReference = this.error;
        while (!atomicReference.compareAndSet((Object) null, th)) {
            if (atomicReference.get() != null) {
                if (th != this.error.get()) {
                    oOOO0O0O.o0000O0.DxDJysLV5r.OooOOo(th);
                    return;
                }
                return;
            }
        }
        drain();
    }

    public void innerNext(List<T> list, int i) {
        this.lists[i] = list;
        if (this.remaining.decrementAndGet() == 0) {
            drain();
        }
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this.requested, j);
            if (this.remaining.get() == 0) {
                drain();
            }
        }
    }
}
