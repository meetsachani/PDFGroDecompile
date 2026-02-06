package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;

abstract class FlowableReplay$BoundedReplayBuffer<T> extends AtomicReference<FlowableReplay$Node> implements DxDJysLV5r {
    private static final long serialVersionUID = 2346567790059478686L;
    final boolean eagerTruncate;
    long index;
    int size;
    FlowableReplay$Node tail;

    public FlowableReplay$BoundedReplayBuffer(boolean z) {
        this.eagerTruncate = z;
        FlowableReplay$Node flowableReplay$Node = new FlowableReplay$Node((Object) null, 0);
        this.tail = flowableReplay$Node;
        set(flowableReplay$Node);
    }

    public final void addLast(FlowableReplay$Node flowableReplay$Node) {
        this.tail.set(flowableReplay$Node);
        this.tail = flowableReplay$Node;
        this.size++;
    }

    public final void collect(Collection<? super T> collection) {
        FlowableReplay$Node head = getHead();
        while (true) {
            head = (FlowableReplay$Node) head.get();
            if (head != null) {
                Object leaveTransform = leaveTransform(head.value);
                if (!NotificationLite.isComplete(leaveTransform) && !NotificationLite.isError(leaveTransform)) {
                    collection.add(NotificationLite.getValue(leaveTransform));
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    public final void complete() {
        Object enterTransform = enterTransform(NotificationLite.complete(), true);
        long j = this.index + 1;
        this.index = j;
        addLast(new FlowableReplay$Node(enterTransform, j));
        truncateFinal();
    }

    public Object enterTransform(Object obj, boolean z) {
        return obj;
    }

    public final void error(Throwable th) {
        Object enterTransform = enterTransform(NotificationLite.error(th), true);
        long j = this.index + 1;
        this.index = j;
        addLast(new FlowableReplay$Node(enterTransform, j));
        truncateFinal();
    }

    public FlowableReplay$Node getHead() {
        return (FlowableReplay$Node) get();
    }

    public boolean hasCompleted() {
        Object obj = this.tail.value;
        return obj != null && NotificationLite.isComplete(leaveTransform(obj));
    }

    public boolean hasError() {
        Object obj = this.tail.value;
        return obj != null && NotificationLite.isError(leaveTransform(obj));
    }

    public Object leaveTransform(Object obj) {
        return obj;
    }

    public final void next(T t) {
        Object enterTransform = enterTransform(NotificationLite.next(t), false);
        long j = this.index + 1;
        this.index = j;
        addLast(new FlowableReplay$Node(enterTransform, j));
        truncate();
    }

    public final void removeFirst() {
        FlowableReplay$Node flowableReplay$Node = (FlowableReplay$Node) ((FlowableReplay$Node) get()).get();
        if (flowableReplay$Node != null) {
            this.size--;
            setFirst(flowableReplay$Node);
            return;
        }
        throw new IllegalStateException("Empty list!");
    }

    public final void removeSome(int i) {
        FlowableReplay$Node flowableReplay$Node = (FlowableReplay$Node) get();
        while (i > 0) {
            flowableReplay$Node = (FlowableReplay$Node) flowableReplay$Node.get();
            i--;
            this.size--;
        }
        setFirst(flowableReplay$Node);
        FlowableReplay$Node flowableReplay$Node2 = (FlowableReplay$Node) get();
        if (flowableReplay$Node2.get() == null) {
            this.tail = flowableReplay$Node2;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0010, code lost:
        r2 = r14.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:12:0x001c, code lost:
        if (r2 != Long.MAX_VALUE) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001e, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0020, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0021, code lost:
        r5 = (io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$Node) r14.index();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0029, code lost:
        if (r5 != null) goto L_0x0038;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x002b, code lost:
        r5 = getHead();
        r14.index = r5;
        oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO0OO(r14.totalRequested, r5.index);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0038, code lost:
        r8 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0039, code lost:
        r10 = (r2 > 0 ? 1 : (r2 == 0 ? 0 : -1));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003c, code lost:
        if (r10 == 0) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0042, code lost:
        if (r14.isDisposed() == false) goto L_0x0047;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0044, code lost:
        r14.index = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0046, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0047, code lost:
        r12 = (io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$Node) r5.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004d, code lost:
        if (r12 == null) goto L_0x0086;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004f, code lost:
        r5 = leaveTransform(r12.value);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x005b, code lost:
        if (io.reactivex.rxjava3.internal.util.NotificationLite.accept(r5, r14.child) == false) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x005d, code lost:
        r14.index = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x005f, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0060, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0062, code lost:
        r8 = r8 + 1;
        r2 = r2 - 1;
        r5 = r12;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0068, code lost:
        oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r0);
        r14.index = null;
        r14.dispose();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0074, code lost:
        if (io.reactivex.rxjava3.internal.util.NotificationLite.isError(r5) != false) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x007c, code lost:
        r14.child.onError(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0082, code lost:
        oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOo00(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0086, code lost:
        if (r10 != 0) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x008c, code lost:
        if (r14.isDisposed() == false) goto L_0x0091;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x008e, code lost:
        r14.index = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0090, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0093, code lost:
        if (r8 == 0) goto L_0x009c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0095, code lost:
        r14.index = r5;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0097, code lost:
        if (r0 != false) goto L_0x009c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0099, code lost:
        r14.produced(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x009c, code lost:
        monitor-enter(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x009f, code lost:
        if (r14.missed != false) goto L_0x00a7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x00a1, code lost:
        r14.emitting = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x00a3, code lost:
        monitor-exit(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x00a4, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00a5, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x00a7, code lost:
        r14.missed = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x00a9, code lost:
        monitor-exit(r14);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x00ad, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:78:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void replay(io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$InnerSubscription<T> r14) {
        /*
            r13 = this;
            monitor-enter(r14)
            boolean r0 = r14.emitting     // Catch:{ all -> 0x000a }
            r1 = 1
            if (r0 == 0) goto L_0x000d
            r14.missed = r1     // Catch:{ all -> 0x000a }
            monitor-exit(r14)     // Catch:{ all -> 0x000a }
            return
        L_0x000a:
            r0 = move-exception
            goto L_0x00ae
        L_0x000d:
            r14.emitting = r1     // Catch:{ all -> 0x000a }
            monitor-exit(r14)     // Catch:{ all -> 0x000a }
        L_0x0010:
            long r2 = r14.get()
            r4 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            r4 = 0
            if (r0 != 0) goto L_0x0020
            r0 = r1
            goto L_0x0021
        L_0x0020:
            r0 = r4
        L_0x0021:
            java.lang.Object r5 = r14.index()
            io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$Node r5 = (io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$Node) r5
            r6 = 0
            if (r5 != 0) goto L_0x0038
            io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$Node r5 = r13.getHead()
            r14.index = r5
            java.util.concurrent.atomic.AtomicLong r8 = r14.totalRequested
            long r9 = r5.index
            oOOO0O0O.o0O000oo.C3595DxDJysLV5r.OooO0OO(r8, r9)
        L_0x0038:
            r8 = r6
        L_0x0039:
            int r10 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            r11 = 0
            if (r10 == 0) goto L_0x0086
            boolean r12 = r14.isDisposed()
            if (r12 == 0) goto L_0x0047
            r14.index = r11
            return
        L_0x0047:
            java.lang.Object r12 = r5.get()
            io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$Node r12 = (io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$Node) r12
            if (r12 == 0) goto L_0x0086
            java.lang.Object r5 = r12.value
            java.lang.Object r5 = r13.leaveTransform(r5)
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r10 = r14.child     // Catch:{ all -> 0x0060 }
            boolean r10 = io.reactivex.rxjava3.internal.util.NotificationLite.accept((java.lang.Object) r5, (oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r10)     // Catch:{ all -> 0x0060 }
            if (r10 == 0) goto L_0x0062
            r14.index = r11     // Catch:{ all -> 0x0060 }
            return
        L_0x0060:
            r0 = move-exception
            goto L_0x0068
        L_0x0062:
            r10 = 1
            long r8 = r8 + r10
            long r2 = r2 - r10
            r5 = r12
            goto L_0x0039
        L_0x0068:
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r0)
            r14.index = r11
            r14.dispose()
            boolean r1 = io.reactivex.rxjava3.internal.util.NotificationLite.isError(r5)
            if (r1 != 0) goto L_0x0082
            boolean r1 = io.reactivex.rxjava3.internal.util.NotificationLite.isComplete(r5)
            if (r1 != 0) goto L_0x0082
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r14 = r14.child
            r14.onError(r0)
            goto L_0x0085
        L_0x0082:
            oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOo00(r0)
        L_0x0085:
            return
        L_0x0086:
            if (r10 != 0) goto L_0x0091
            boolean r2 = r14.isDisposed()
            if (r2 == 0) goto L_0x0091
            r14.index = r11
            return
        L_0x0091:
            int r2 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r2 == 0) goto L_0x009c
            r14.index = r5
            if (r0 != 0) goto L_0x009c
            r14.produced(r8)
        L_0x009c:
            monitor-enter(r14)
            boolean r0 = r14.missed     // Catch:{ all -> 0x00a5 }
            if (r0 != 0) goto L_0x00a7
            r14.emitting = r4     // Catch:{ all -> 0x00a5 }
            monitor-exit(r14)     // Catch:{ all -> 0x00a5 }
            return
        L_0x00a5:
            r0 = move-exception
            goto L_0x00ac
        L_0x00a7:
            r14.missed = r4     // Catch:{ all -> 0x00a5 }
            monitor-exit(r14)     // Catch:{ all -> 0x00a5 }
            goto L_0x0010
        L_0x00ac:
            monitor-exit(r14)     // Catch:{ all -> 0x00a5 }
            throw r0
        L_0x00ae:
            monitor-exit(r14)     // Catch:{ all -> 0x000a }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer.replay(io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$InnerSubscription):void");
    }

    public final void setFirst(FlowableReplay$Node flowableReplay$Node) {
        if (this.eagerTruncate) {
            FlowableReplay$Node flowableReplay$Node2 = new FlowableReplay$Node((Object) null, flowableReplay$Node.index);
            flowableReplay$Node2.lazySet(flowableReplay$Node.get());
            flowableReplay$Node = flowableReplay$Node2;
        }
        set(flowableReplay$Node);
    }

    public final void trimHead() {
        FlowableReplay$Node flowableReplay$Node = (FlowableReplay$Node) get();
        if (flowableReplay$Node.value != null) {
            FlowableReplay$Node flowableReplay$Node2 = new FlowableReplay$Node((Object) null, 0);
            flowableReplay$Node2.lazySet(flowableReplay$Node.get());
            set(flowableReplay$Node2);
        }
    }

    public abstract void truncate();

    public void truncateFinal() {
        trimHead();
    }
}
