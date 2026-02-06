package io.reactivex.processors;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.NotificationLite;
import java.util.concurrent.atomic.AtomicLong;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.oO0OooO.C8014HISPj7KHQ7;
import oOOO0O0O.oO0OooO.C8015Wja3o2vx62;
import oOOO0O0O.oO0o000.C8078Wja3o2vx62;
import oOOO0O0O.oOOOOOoo.DxDJysLV5r;
import oOOO0O0O.oOOOOOoo.eyd3OXAZgV;

final class BehaviorProcessor$BehaviorSubscription<T> extends AtomicLong implements DxDJysLV5r, C8014HISPj7KHQ7 {
    private static final long serialVersionUID = 3293175281126227086L;
    volatile boolean cancelled;
    final eyd3OXAZgV downstream;
    boolean emitting;
    boolean fastPath;
    long index;
    boolean next;
    C8015Wja3o2vx62 queue;
    final C8078Wja3o2vx62 state;

    public BehaviorProcessor$BehaviorSubscription(eyd3OXAZgV eyd3oxazgv, C8078Wja3o2vx62 wja3o2vx62) {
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
        r0.Wja3o2vx62(r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void emitLoop() {
        /*
            r2 = this;
        L_0x0000:
            boolean r0 = r2.cancelled
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            monitor-enter(r2)
            oOOO0O0O.oO0OooO.Wja3o2vx62 r0 = r2.queue     // Catch:{ all -> 0x000f }
            if (r0 != 0) goto L_0x0011
            r0 = 0
            r2.emitting = r0     // Catch:{ all -> 0x000f }
            monitor-exit(r2)     // Catch:{ all -> 0x000f }
            return
        L_0x000f:
            r0 = move-exception
            goto L_0x0019
        L_0x0011:
            r1 = 0
            r2.queue = r1     // Catch:{ all -> 0x000f }
            monitor-exit(r2)     // Catch:{ all -> 0x000f }
            r0.Wja3o2vx62(r2)
            goto L_0x0000
        L_0x0019:
            monitor-exit(r2)     // Catch:{ all -> 0x000f }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.BehaviorProcessor$BehaviorSubscription.emitLoop():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0032, code lost:
        r2.fastPath = true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void emitNext(java.lang.Object r3, long r4) {
        /*
            r2 = this;
            boolean r0 = r2.cancelled
            if (r0 == 0) goto L_0x0005
            return
        L_0x0005:
            boolean r0 = r2.fastPath
            if (r0 != 0) goto L_0x0037
            monitor-enter(r2)
            boolean r0 = r2.cancelled     // Catch:{ all -> 0x0010 }
            if (r0 == 0) goto L_0x0012
            monitor-exit(r2)     // Catch:{ all -> 0x0010 }
            return
        L_0x0010:
            r3 = move-exception
            goto L_0x0035
        L_0x0012:
            long r0 = r2.index     // Catch:{ all -> 0x0010 }
            int r4 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r4 != 0) goto L_0x001a
            monitor-exit(r2)     // Catch:{ all -> 0x0010 }
            return
        L_0x001a:
            boolean r4 = r2.emitting     // Catch:{ all -> 0x0010 }
            if (r4 == 0) goto L_0x002e
            oOOO0O0O.oO0OooO.Wja3o2vx62 r4 = r2.queue     // Catch:{ all -> 0x0010 }
            if (r4 != 0) goto L_0x0029
            oOOO0O0O.oO0OooO.Wja3o2vx62 r4 = new oOOO0O0O.oO0OooO.Wja3o2vx62     // Catch:{ all -> 0x0010 }
            r4.<init>()     // Catch:{ all -> 0x0010 }
            r2.queue = r4     // Catch:{ all -> 0x0010 }
        L_0x0029:
            r4.HISPj7KHQ7(r3)     // Catch:{ all -> 0x0010 }
            monitor-exit(r2)     // Catch:{ all -> 0x0010 }
            return
        L_0x002e:
            r4 = 1
            r2.next = r4     // Catch:{ all -> 0x0010 }
            monitor-exit(r2)     // Catch:{ all -> 0x0010 }
            r2.fastPath = r4
            goto L_0x0037
        L_0x0035:
            monitor-exit(r2)     // Catch:{ all -> 0x0010 }
            throw r3
        L_0x0037:
            r2.test(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.processors.BehaviorProcessor$BehaviorSubscription.emitNext(java.lang.Object, long):void");
    }

    public boolean isFull() {
        return get() == 0;
    }

    public void request(long j) {
        if (SubscriptionHelper.validate(j)) {
            C4651Wja3o2vx62.SJowARcXwM(this, j);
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
