package oOOO0O0O.o000OoOO;

import android.os.CancellationSignal;

/* renamed from: oOOO0O0O.o000OoOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1464eyd3OXAZgV {
    private boolean mCancelInProgress;
    private Object mCancellationSignalObj;
    private boolean mIsCanceled;
    private C1462Wja3o2vx62 mOnCancelListener;

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0014, code lost:
        if (r0 == null) goto L_0x001c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r0.onCancel();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x001a, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x001c, code lost:
        if (r1 == null) goto L_0x002f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x001e, code lost:
        ((android.os.CancellationSignal) r1).cancel();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0024, code lost:
        monitor-enter(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:?, code lost:
        r3.mCancelInProgress = false;
        notifyAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x002b, code lost:
        throw r0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x002f, code lost:
        monitor-enter(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        r3.mCancelInProgress = false;
        notifyAll();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0035, code lost:
        monitor-exit(r3);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0036, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void HISPj7KHQ7() {
        /*
            r3 = this;
            monitor-enter(r3)
            boolean r0 = r3.mIsCanceled     // Catch:{ all -> 0x0007 }
            if (r0 == 0) goto L_0x0009
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            return
        L_0x0007:
            r0 = move-exception
            goto L_0x003a
        L_0x0009:
            r0 = 1
            r3.mIsCanceled = r0     // Catch:{ all -> 0x0007 }
            r3.mCancelInProgress = r0     // Catch:{ all -> 0x0007 }
            oOOO0O0O.o000OoOO.Wja3o2vx62 r0 = r3.mOnCancelListener     // Catch:{ all -> 0x0007 }
            java.lang.Object r1 = r3.mCancellationSignalObj     // Catch:{ all -> 0x0007 }
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            r2 = 0
            if (r0 == 0) goto L_0x001c
            r0.onCancel()     // Catch:{ all -> 0x001a }
            goto L_0x001c
        L_0x001a:
            r0 = move-exception
            goto L_0x0024
        L_0x001c:
            if (r1 == 0) goto L_0x002f
            android.os.CancellationSignal r1 = (android.os.CancellationSignal) r1     // Catch:{ all -> 0x001a }
            r1.cancel()     // Catch:{ all -> 0x001a }
            goto L_0x002f
        L_0x0024:
            monitor-enter(r3)
            r3.mCancelInProgress = r2     // Catch:{ all -> 0x002c }
            r3.notifyAll()     // Catch:{ all -> 0x002c }
            monitor-exit(r3)     // Catch:{ all -> 0x002c }
            throw r0
        L_0x002c:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x002c }
            throw r0
        L_0x002f:
            monitor-enter(r3)
            r3.mCancelInProgress = r2     // Catch:{ all -> 0x0037 }
            r3.notifyAll()     // Catch:{ all -> 0x0037 }
            monitor-exit(r3)     // Catch:{ all -> 0x0037 }
            return
        L_0x0037:
            r0 = move-exception
            monitor-exit(r3)     // Catch:{ all -> 0x0037 }
            throw r0
        L_0x003a:
            monitor-exit(r3)     // Catch:{ all -> 0x0007 }
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OoOO.C1464eyd3OXAZgV.HISPj7KHQ7():void");
    }

    public final Object Wja3o2vx62() {
        Object obj;
        synchronized (this) {
            try {
                if (this.mCancellationSignalObj == null) {
                    CancellationSignal cancellationSignal = new CancellationSignal();
                    this.mCancellationSignalObj = cancellationSignal;
                    if (this.mIsCanceled) {
                        cancellationSignal.cancel();
                    }
                }
                obj = this.mCancellationSignalObj;
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:1:0x0001 */
    /* JADX WARNING: Removed duplicated region for block: B:1:0x0001 A[LOOP:0: B:1:0x0001->B:23:0x0001, LOOP_START, SYNTHETIC, Splitter:B:1:0x0001] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(oOOO0O0O.o000OoOO.C1462Wja3o2vx62 r2) {
        /*
            r1 = this;
            monitor-enter(r1)
        L_0x0001:
            boolean r0 = r1.mCancelInProgress     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x0009
            r1.wait()     // Catch:{ InterruptedException -> 0x0001 }
            goto L_0x0001
        L_0x0009:
            oOOO0O0O.o000OoOO.Wja3o2vx62 r0 = r1.mOnCancelListener     // Catch:{ all -> 0x000f }
            if (r0 != r2) goto L_0x0011
            monitor-exit(r1)     // Catch:{ all -> 0x000f }
            return
        L_0x000f:
            r2 = move-exception
            goto L_0x001e
        L_0x0011:
            r1.mOnCancelListener = r2     // Catch:{ all -> 0x000f }
            boolean r0 = r1.mIsCanceled     // Catch:{ all -> 0x000f }
            if (r0 == 0) goto L_0x001c
            monitor-exit(r1)     // Catch:{ all -> 0x000f }
            r2.onCancel()
            return
        L_0x001c:
            monitor-exit(r1)     // Catch:{ all -> 0x000f }
            return
        L_0x001e:
            monitor-exit(r1)     // Catch:{ all -> 0x000f }
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o000OoOO.C1464eyd3OXAZgV.eyd3OXAZgV(oOOO0O0O.o000OoOO.Wja3o2vx62):void");
    }
}
