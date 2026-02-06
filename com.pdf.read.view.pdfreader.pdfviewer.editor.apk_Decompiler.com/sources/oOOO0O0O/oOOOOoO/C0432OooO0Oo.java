package oOOO0O0O.OooOOoo;

import android.os.Handler;
import android.os.HandlerThread;

/* renamed from: oOOO0O0O.OooOOoo.OooO0Oo  reason: case insensitive filesystem */
public final class C0432OooO0Oo {
    private static final int MSG_DESTRUCTION = 0;
    private static final int MSG_INVOKE_RUNNABLE = 1;
    private Handler.Callback mCallback = new OyIbF7L6XB(this);
    private final int mDestructAfterMillisec = 10000;
    private int mGeneration = 0;
    private Handler mHandler;
    private final Object mLock = new Object();
    private final int mPriority = 10;
    private HandlerThread mThread;
    private final String mThreadName = "fonts";

    /* JADX WARNING: Can't wrap try/catch for region: R(5:10|11|12|13|(4:25|15|16|17)(1:18)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:12:0x0040 */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x004e  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0046 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object BsUTWEAMAI(oOOO0O0O.OooOOoo.C0433Wja3o2vx62 r12, int r13) {
        /*
            r11 = this;
            java.util.concurrent.locks.ReentrantLock r6 = new java.util.concurrent.locks.ReentrantLock
            r6.<init>()
            java.util.concurrent.locks.Condition r7 = r6.newCondition()
            java.util.concurrent.atomic.AtomicReference r8 = new java.util.concurrent.atomic.AtomicReference
            r8.<init>()
            java.util.concurrent.atomic.AtomicBoolean r9 = new java.util.concurrent.atomic.AtomicBoolean
            r0 = 1
            r9.<init>(r0)
            oOOO0O0O.OooOOoo.OooO0O0 r10 = new oOOO0O0O.OooOOoo.OooO0O0
            r0 = r10
            r1 = r8
            r2 = r12
            r3 = r6
            r4 = r9
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            r11.eyd3OXAZgV(r10)
            r6.lock()
            boolean r12 = r9.get()     // Catch:{ all -> 0x0033 }
            if (r12 != 0) goto L_0x0035
            java.lang.Object r12 = r8.get()     // Catch:{ all -> 0x0033 }
            r6.unlock()
            return r12
        L_0x0033:
            r12 = move-exception
            goto L_0x005d
        L_0x0035:
            java.util.concurrent.TimeUnit r12 = java.util.concurrent.TimeUnit.MILLISECONDS     // Catch:{ all -> 0x0033 }
            long r0 = (long) r13     // Catch:{ all -> 0x0033 }
            long r12 = r12.toNanos(r0)     // Catch:{ all -> 0x0033 }
        L_0x003c:
            long r12 = r7.awaitNanos(r12)     // Catch:{ InterruptedException -> 0x0040 }
        L_0x0040:
            boolean r0 = r9.get()     // Catch:{ all -> 0x0033 }
            if (r0 != 0) goto L_0x004e
            java.lang.Object r12 = r8.get()     // Catch:{ all -> 0x0033 }
            r6.unlock()
            return r12
        L_0x004e:
            r0 = 0
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r0 <= 0) goto L_0x0055
            goto L_0x003c
        L_0x0055:
            java.lang.InterruptedException r12 = new java.lang.InterruptedException     // Catch:{ all -> 0x0033 }
            java.lang.String r13 = "timeout"
            r12.<init>(r13)     // Catch:{ all -> 0x0033 }
            throw r12     // Catch:{ all -> 0x0033 }
        L_0x005d:
            r6.unlock()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOOoo.C0432OooO0Oo.BsUTWEAMAI(oOOO0O0O.OooOOoo.Wja3o2vx62, int):java.lang.Object");
    }

    public final void DxDJysLV5r(C0433Wja3o2vx62 wja3o2vx62, C0430DxDJysLV5r dxDJysLV5r) {
        eyd3OXAZgV(new OooO00o(wja3o2vx62, 0, new Handler(), dxDJysLV5r));
    }

    public final void HISPj7KHQ7() {
        synchronized (this.mLock) {
            try {
                if (!this.mHandler.hasMessages(1)) {
                    this.mThread.quit();
                    this.mThread = null;
                    this.mHandler = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void Wja3o2vx62(Runnable runnable) {
        runnable.run();
        synchronized (this.mLock) {
            this.mHandler.removeMessages(0);
            Handler handler = this.mHandler;
            handler.sendMessageDelayed(handler.obtainMessage(0), (long) this.mDestructAfterMillisec);
        }
    }

    public final void eyd3OXAZgV(Runnable runnable) {
        synchronized (this.mLock) {
            try {
                if (this.mThread == null) {
                    HandlerThread handlerThread = new HandlerThread(this.mThreadName, this.mPriority);
                    this.mThread = handlerThread;
                    handlerThread.start();
                    this.mHandler = new Handler(this.mThread.getLooper(), this.mCallback);
                    this.mGeneration++;
                }
                this.mHandler.removeMessages(0);
                Handler handler = this.mHandler;
                handler.sendMessage(handler.obtainMessage(1, runnable));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
