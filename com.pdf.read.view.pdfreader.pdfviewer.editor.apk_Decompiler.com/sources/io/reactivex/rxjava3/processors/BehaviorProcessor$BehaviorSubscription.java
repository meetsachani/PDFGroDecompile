package io.reactivex.rxjava3.processors;

import io.reactivex.rxjava3.exceptions.MissingBackpressureException;
import io.reactivex.rxjava3.internal.subscriptions.SubscriptionHelper;
import io.reactivex.rxjava3.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0O000oo.C3595DxDJysLV5r;
import oOOO0O0O.oO0o0O00.OyIbF7L6XB;
import oOOO0O0O.oO0o0o00.C8142HISPj7KHQ7;
import oOOO0O0O.oO0o0o0o.C8148Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class BehaviorProcessor$BehaviorSubscription<T> extends AtomicLong implements DxDJysLV5r, OyIbF7L6XB {
    private static final long serialVersionUID = 3293175281126227086L;
    volatile boolean cancelled;
    final eyd3OXAZgV downstream;
    boolean emitting;
    boolean fastPath;
    long index;
    boolean next;
    C8142HISPj7KHQ7 queue;
    final C8148Wja3o2vx62 state;

    public BehaviorProcessor$BehaviorSubscription(eyd3OXAZgV eyd3oxazgv, C8148Wja3o2vx62 wja3o2vx62) {
        this.downstream = eyd3oxazgv;
    }

    public void cancel() {
        if (!this.cancelled) {
            this.cancelled = true;
            throw null;
        }
    }

    public void emitFirst() {
        if (!this.cancelled) {
            synchronized (this) {
                try {
                    if (!this.cancelled) {
                        if (!this.next) {
                            throw null;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0015, code lost:
        r0 = r0.HISPj7KHQ7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0017, code lost:
        if (r0 == null) goto L_0x0000;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0019, code lost:
        r2 = 0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x001b, code lost:
        if (r2 >= 4) goto L_0x002c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x001d, code lost:
        r4 = r0[r2];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x001f, code lost:
        if (r4 != null) goto L_0x0022;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0026, code lost:
        if (test(r4) == false) goto L_0x0029;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0029, code lost:
        r2 = r2 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x002c, code lost:
        r0 = r0[4];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void emitLoop() {
        /*
            r5 = this;
        L_0x0000:
            boolean r0 = r5.cancelled
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            monitor-enter(r5)
            oOOO0O0O.oO0o0o00.HISPj7KHQ7 r0 = r5.queue     // Catch:{ all -> 0x000f }
            r1 = 0
            if (r0 != 0) goto L_0x0011
            r5.emitting = r1     // Catch:{ all -> 0x000f }
            monitor-exit(r5)     // Catch:{ all -> 0x000f }
            return
        L_0x000f:
            r0 = move-exception
            goto L_0x0031
        L_0x0011:
            r2 = 0
            r5.queue = r2     // Catch:{ all -> 0x000f }
            monitor-exit(r5)     // Catch:{ all -> 0x000f }
            java.lang.Object[] r0 = r0.HISPj7KHQ7
        L_0x0017:
            if (r0 == 0) goto L_0x0000
            r2 = r1
        L_0x001a:
            r3 = 4
            if (r2 >= r3) goto L_0x002c
            r4 = r0[r2]
            if (r4 != 0) goto L_0x0022
            goto L_0x002c
        L_0x0022:
            boolean r3 = r5.test(r4)
            if (r3 == 0) goto L_0x0029
            goto L_0x0000
        L_0x0029:
            int r2 = r2 + 1
            goto L_0x001a
        L_0x002c:
            r0 = r0[r3]
            java.lang.Object[] r0 = (java.lang.Object[]) r0
            goto L_0x0017
        L_0x0031:
            monitor-exit(r5)     // Catch:{ all -> 0x000f }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.processors.BehaviorProcessor$BehaviorSubscription.emitLoop():void");
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.Object[]} */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0045, code lost:
        r3.fastPath = true;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void emitNext(java.lang.Object r4, long r5) {
        /*
            r3 = this;
            boolean r0 = r3.cancelled
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            boolean r0 = r3.fastPath
            if (r0 != 0) goto L_0x004a
            monitor-enter(r3)
            boolean r0 = r3.cancelled     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x0012
            monitor-exit(r3)     // Catch:{ all -> 0x0010 }
            return
        L_0x0010:
            r4 = move-exception
            goto L_0x0048
        L_0x0012:
            long r0 = r3.index     // Catch:{ all -> 0x0010 }
            int r5 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r5 != 0) goto L_0x001a
            monitor-exit(r3)     // Catch:{ all -> 0x0010 }
            return
        L_0x001a:
            boolean r5 = r3.emitting     // Catch:{ all -> 0x0010 }
            r6 = 1
            if (r5 == 0) goto L_0x0042
            oOOO0O0O.oO0o0o00.HISPj7KHQ7 r5 = r3.queue     // Catch:{ all -> 0x0010 }
            if (r5 != 0) goto L_0x002a
            oOOO0O0O.oO0o0o00.HISPj7KHQ7 r5 = new oOOO0O0O.oO0o0o00.HISPj7KHQ7     // Catch:{ all -> 0x0010 }
            r5.<init>()     // Catch:{ all -> 0x0010 }
            r3.queue = r5     // Catch:{ all -> 0x0010 }
        L_0x002a:
            int r0 = r5.eyd3OXAZgV     // Catch:{ all -> 0x0010 }
            r1 = 4
            if (r0 != r1) goto L_0x0039
            r0 = 5
            java.lang.Object[] r0 = new java.lang.Object[r0]     // Catch:{ all -> 0x0010 }
            java.lang.Object[] r2 = r5.Wja3o2vx62     // Catch:{ all -> 0x0010 }
            r2[r1] = r0     // Catch:{ all -> 0x0010 }
            r5.Wja3o2vx62 = r0     // Catch:{ all -> 0x0010 }
            r0 = 0
        L_0x0039:
            java.lang.Object[] r1 = r5.Wja3o2vx62     // Catch:{ all -> 0x0010 }
            r1[r0] = r4     // Catch:{ all -> 0x0010 }
            int r0 = r0 + r6
            r5.eyd3OXAZgV = r0     // Catch:{ all -> 0x0010 }
            monitor-exit(r3)     // Catch:{ all -> 0x0010 }
            return
        L_0x0042:
            r3.next = r6     // Catch:{ all -> 0x0010 }
            monitor-exit(r3)     // Catch:{ all -> 0x0010 }
            r3.fastPath = r6
            goto L_0x004a
        L_0x0048:
            monitor-exit(r3)     // Catch:{ all -> 0x0010 }
            throw r4
        L_0x004a:
            r3.test(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.rxjava3.processors.BehaviorProcessor$BehaviorSubscription.emitNext(java.lang.Object, long):void");
    }

    public boolean isFull() {
        return get() == 0;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C3595DxDJysLV5r.OooO0OO(this, j);
        }
    }

    public boolean test(Object obj) {
        if (this.cancelled) {
            return true;
        }
        if (NotificationLite.isComplete(obj)) {
            this.downstream.onComplete();
            return true;
        } else if (NotificationLite.isError(obj)) {
            this.downstream.onError(NotificationLite.getError(obj));
            return true;
        } else {
            long j = get();
            if (j != 0) {
                this.downstream.onNext(NotificationLite.getValue(obj));
                if (j == Long.MAX_VALUE) {
                    return false;
                }
                decrementAndGet();
                return false;
            }
            cancel();
            this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
            return true;
        }
    }
}
