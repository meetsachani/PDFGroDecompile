package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.NotificationLite;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicReference;

class FlowableReplay$BoundedReplayBuffer<T> extends AtomicReference<FlowableReplay$Node> implements C7018OooO0oO {
    private static final long serialVersionUID = 2346567790059478686L;
    long index;
    int size;
    FlowableReplay$Node tail;

    public FlowableReplay$BoundedReplayBuffer() {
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
        Object enterTransform = enterTransform(NotificationLite.complete());
        long j = this.index + 1;
        this.index = j;
        addLast(new FlowableReplay$Node(enterTransform, j));
        truncateFinal();
    }

    public Object enterTransform(Object obj) {
        return obj;
    }

    public final void error(Throwable th) {
        Object enterTransform = enterTransform(NotificationLite.error(th));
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
        Object enterTransform = enterTransform(NotificationLite.next(t));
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

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0015, code lost:
        if (r15.isDisposed() == false) goto L_0x001a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0017, code lost:
        r15.index = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0019, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x001a, code lost:
        r3 = r15.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0026, code lost:
        if (r3 != Long.MAX_VALUE) goto L_0x002a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0028, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x002a, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002b, code lost:
        r6 = (io.reactivex.internal.operators.flowable.FlowableReplay$Node) r15.index();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0033, code lost:
        if (r6 != null) goto L_0x0042;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0035, code lost:
        r6 = getHead();
        r15.index = r6;
        oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.SJowARcXwM(r15.totalRequested, r6.index);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0042, code lost:
        r9 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0045, code lost:
        if (r3 == 0) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0047, code lost:
        r11 = (io.reactivex.internal.operators.flowable.FlowableReplay$Node) r6.get();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x004d, code lost:
        if (r11 == null) goto L_0x008b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004f, code lost:
        r6 = leaveTransform(r11.value);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x005b, code lost:
        if (io.reactivex.internal.util.NotificationLite.accept(r6, r15.child) == false) goto L_0x0062;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x005d, code lost:
        r15.index = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x005f, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0060, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0062, code lost:
        r9 = r9 + 1;
        r3 = r3 - 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x006a, code lost:
        if (r15.isDisposed() == false) goto L_0x006f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x006c, code lost:
        r15.index = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x006e, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x006f, code lost:
        r6 = r11;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0071, code lost:
        oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(r0);
        r15.index = null;
        r15.dispose();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x007d, code lost:
        if (io.reactivex.internal.util.NotificationLite.isError(r6) != false) goto L_?;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0085, code lost:
        r15.child.onError(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x008d, code lost:
        if (r9 == 0) goto L_0x0096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x008f, code lost:
        r15.index = r6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0091, code lost:
        if (r0 != false) goto L_0x0096;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0093, code lost:
        r15.produced(r9);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0096, code lost:
        monitor-enter(r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x0099, code lost:
        if (r15.missed != false) goto L_0x00a1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x009b, code lost:
        r15.emitting = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x009d, code lost:
        monitor-exit(r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x009e, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x009f, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x00a1, code lost:
        r15.missed = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x00a3, code lost:
        monitor-exit(r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x00a7, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:75:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:77:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void replay(io.reactivex.internal.operators.flowable.FlowableReplay$InnerSubscription<T> r15) {
        /*
            r14 = this;
            monitor-enter(r15)
            boolean r0 = r15.emitting     // Catch:{ all -> 0x000a }
            r1 = 1
            if (r0 == 0) goto L_0x000d
            r15.missed = r1     // Catch:{ all -> 0x000a }
            monitor-exit(r15)     // Catch:{ all -> 0x000a }
            return
        L_0x000a:
            r0 = move-exception
            goto L_0x00a8
        L_0x000d:
            r15.emitting = r1     // Catch:{ all -> 0x000a }
            monitor-exit(r15)     // Catch:{ all -> 0x000a }
        L_0x0010:
            boolean r0 = r15.isDisposed()
            r2 = 0
            if (r0 == 0) goto L_0x001a
            r15.index = r2
            return
        L_0x001a:
            long r3 = r15.get()
            r5 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            r5 = 0
            if (r0 != 0) goto L_0x002a
            r0 = r1
            goto L_0x002b
        L_0x002a:
            r0 = r5
        L_0x002b:
            java.lang.Object r6 = r15.index()
            io.reactivex.internal.operators.flowable.FlowableReplay$Node r6 = (io.reactivex.internal.operators.flowable.FlowableReplay$Node) r6
            r7 = 0
            if (r6 != 0) goto L_0x0042
            io.reactivex.internal.operators.flowable.FlowableReplay$Node r6 = r14.getHead()
            r15.index = r6
            java.util.concurrent.atomic.AtomicLong r9 = r15.totalRequested
            long r10 = r6.index
            oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.SJowARcXwM(r9, r10)
        L_0x0042:
            r9 = r7
        L_0x0043:
            int r11 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r11 == 0) goto L_0x008b
            java.lang.Object r11 = r6.get()
            io.reactivex.internal.operators.flowable.FlowableReplay$Node r11 = (io.reactivex.internal.operators.flowable.FlowableReplay$Node) r11
            if (r11 == 0) goto L_0x008b
            java.lang.Object r6 = r11.value
            java.lang.Object r6 = r14.leaveTransform(r6)
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r12 = r15.child     // Catch:{ all -> 0x0060 }
            boolean r12 = io.reactivex.internal.util.NotificationLite.accept((java.lang.Object) r6, (oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r12)     // Catch:{ all -> 0x0060 }
            if (r12 == 0) goto L_0x0062
            r15.index = r2     // Catch:{ all -> 0x0060 }
            return
        L_0x0060:
            r0 = move-exception
            goto L_0x0071
        L_0x0062:
            r12 = 1
            long r9 = r9 + r12
            long r3 = r3 - r12
            boolean r6 = r15.isDisposed()
            if (r6 == 0) goto L_0x006f
            r15.index = r2
            return
        L_0x006f:
            r6 = r11
            goto L_0x0043
        L_0x0071:
            oOOO0O0O.o0000O0.DxDJysLV5r.OooOoo0(r0)
            r15.index = r2
            r15.dispose()
            boolean r1 = io.reactivex.internal.util.NotificationLite.isError(r6)
            if (r1 != 0) goto L_0x008a
            boolean r1 = io.reactivex.internal.util.NotificationLite.isComplete(r6)
            if (r1 != 0) goto L_0x008a
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r15 = r15.child
            r15.onError(r0)
        L_0x008a:
            return
        L_0x008b:
            int r2 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r2 == 0) goto L_0x0096
            r15.index = r6
            if (r0 != 0) goto L_0x0096
            r15.produced(r9)
        L_0x0096:
            monitor-enter(r15)
            boolean r0 = r15.missed     // Catch:{ all -> 0x009f }
            if (r0 != 0) goto L_0x00a1
            r15.emitting = r5     // Catch:{ all -> 0x009f }
            monitor-exit(r15)     // Catch:{ all -> 0x009f }
            return
        L_0x009f:
            r0 = move-exception
            goto L_0x00a6
        L_0x00a1:
            r15.missed = r5     // Catch:{ all -> 0x009f }
            monitor-exit(r15)     // Catch:{ all -> 0x009f }
            goto L_0x0010
        L_0x00a6:
            monitor-exit(r15)     // Catch:{ all -> 0x009f }
            throw r0
        L_0x00a8:
            monitor-exit(r15)     // Catch:{ all -> 0x000a }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.flowable.FlowableReplay$BoundedReplayBuffer.replay(io.reactivex.internal.operators.flowable.FlowableReplay$InnerSubscription):void");
    }

    public final void setFirst(FlowableReplay$Node flowableReplay$Node) {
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

    public void truncate() {
    }

    public void truncateFinal() {
        trimHead();
    }
}
