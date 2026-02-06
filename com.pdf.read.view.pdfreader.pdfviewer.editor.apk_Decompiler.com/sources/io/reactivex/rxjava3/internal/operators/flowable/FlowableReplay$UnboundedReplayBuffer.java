package io.reactivex.rxjava3.internal.operators.flowable;

import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.ArrayList;

final class FlowableReplay$UnboundedReplayBuffer<T> extends ArrayList<Object> implements DxDJysLV5r {
    private static final long serialVersionUID = 7063189396499112664L;
    volatile int size;

    public FlowableReplay$UnboundedReplayBuffer(int i) {
        super(i);
    }

    public void complete() {
        add(NotificationLite.complete());
        this.size++;
    }

    public void error(Throwable th) {
        add(NotificationLite.error(th));
        this.size++;
    }

    public void next(T t) {
        add(NotificationLite.next(t));
        this.size++;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0010, code lost:
        r0 = r15.child;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0016, code lost:
        if (r15.isDisposed() == false) goto L_0x0019;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0018, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0019, code lost:
        r1 = r14.size;
        r2 = (java.lang.Integer) r15.index();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0022, code lost:
        if (r2 == null) goto L_0x0029;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0024, code lost:
        r2 = r2.intValue();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0029, code lost:
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x002a, code lost:
        r4 = r15.get();
        r8 = r4;
        r10 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0034, code lost:
        if (r8 == 0) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0036, code lost:
        if (r2 >= r1) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0038, code lost:
        r12 = get(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0040, code lost:
        if (io.reactivex.rxjava3.internal.util.NotificationLite.accept(r12, r0) == false) goto L_0x0043;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0042, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0047, code lost:
        if (r15.isDisposed() == false) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0049, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x004a, code lost:
        r2 = r2 + 1;
        r8 = r8 - 1;
        r10 = r10 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x0051, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0052, code lost:
        oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r1);
        r15.dispose();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x005c, code lost:
        if (io.reactivex.rxjava3.internal.util.NotificationLite.isError(r12) != false) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0064, code lost:
        r0.onError(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0068, code lost:
        oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOo00(r1);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x006e, code lost:
        if (r10 == 0) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0070, code lost:
        r15.index = java.lang.Integer.valueOf(r2);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x007d, code lost:
        if (r4 == Long.MAX_VALUE) goto L_0x0082;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x007f, code lost:
        r15.produced(r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0082, code lost:
        monitor-enter(r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:47:0x0085, code lost:
        if (r15.missed != false) goto L_0x008d;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0087, code lost:
        r15.emitting = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0089, code lost:
        monitor-exit(r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x008a, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x008b, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:53:0x008d, code lost:
        r15.missed = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:54:0x008f, code lost:
        monitor-exit(r15);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:57:0x0092, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:70:?, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:71:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void replay(io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$InnerSubscription<T> r15) {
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
            goto L_0x0093
        L_0x000d:
            r15.emitting = r1     // Catch:{ all -> 0x000a }
            monitor-exit(r15)     // Catch:{ all -> 0x000a }
            oOOO0O0O.oOOOOOoo.eyd3OXAZgV r0 = r15.child
        L_0x0012:
            boolean r1 = r15.isDisposed()
            if (r1 == 0) goto L_0x0019
            return
        L_0x0019:
            int r1 = r14.size
            java.lang.Object r2 = r15.index()
            java.lang.Integer r2 = (java.lang.Integer) r2
            r3 = 0
            if (r2 == 0) goto L_0x0029
            int r2 = r2.intValue()
            goto L_0x002a
        L_0x0029:
            r2 = r3
        L_0x002a:
            long r4 = r15.get()
            r6 = 0
            r8 = r4
            r10 = r6
        L_0x0032:
            int r12 = (r8 > r6 ? 1 : (r8 == r6 ? 0 : -1))
            if (r12 == 0) goto L_0x006c
            if (r2 >= r1) goto L_0x006c
            java.lang.Object r12 = r14.get(r2)
            boolean r12 = io.reactivex.rxjava3.internal.util.NotificationLite.accept((java.lang.Object) r12, (oOOO0O0O.oOOOOOoo.eyd3OXAZgV) r0)     // Catch:{ all -> 0x0051 }
            if (r12 == 0) goto L_0x0043
            return
        L_0x0043:
            boolean r12 = r15.isDisposed()
            if (r12 == 0) goto L_0x004a
            return
        L_0x004a:
            int r2 = r2 + 1
            r12 = 1
            long r8 = r8 - r12
            long r10 = r10 + r12
            goto L_0x0032
        L_0x0051:
            r1 = move-exception
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.Oooo0OO(r1)
            r15.dispose()
            boolean r15 = io.reactivex.rxjava3.internal.util.NotificationLite.isError(r12)
            if (r15 != 0) goto L_0x0068
            boolean r15 = io.reactivex.rxjava3.internal.util.NotificationLite.isComplete(r12)
            if (r15 != 0) goto L_0x0068
            r0.onError(r1)
            goto L_0x006b
        L_0x0068:
            oOOO0O0O.oO0oOO0O.C8252OooO0OO.OooOo00(r1)
        L_0x006b:
            return
        L_0x006c:
            int r1 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r1 == 0) goto L_0x0082
            java.lang.Integer r1 = java.lang.Integer.valueOf(r2)
            r15.index = r1
            r1 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r1 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r1 == 0) goto L_0x0082
            r15.produced(r10)
        L_0x0082:
            monitor-enter(r15)
            boolean r1 = r15.missed     // Catch:{ all -> 0x008b }
            if (r1 != 0) goto L_0x008d
            r15.emitting = r3     // Catch:{ all -> 0x008b }
            monitor-exit(r15)     // Catch:{ all -> 0x008b }
            return
        L_0x008b:
            r0 = move-exception
            goto L_0x0091
        L_0x008d:
            r15.missed = r3     // Catch:{ all -> 0x008b }
            monitor-exit(r15)     // Catch:{ all -> 0x008b }
            goto L_0x0012
        L_0x0091:
            monitor-exit(r15)     // Catch:{ all -> 0x008b }
            throw r0
        L_0x0093:
            monitor-exit(r15)     // Catch:{ all -> 0x000a }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$UnboundedReplayBuffer.replay(io.reactivex.rxjava3.internal.operators.flowable.FlowableReplay$InnerSubscription):void");
    }
}
