package com.bytedance.sdk.component;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.sdk.component.Is;
import java.util.LinkedList;

public class vDE {
    private static Object EM = new Object();
    private static final LinkedList<Runnable> Eq = new LinkedList<>();
    private static final Object Is = new Object();
    private static volatile Handler vDE;

    public static class Is extends Handler {
        public Is(Looper looper) {
            super(looper);
        }

        public void handleMessage(Message message) {
            if (message.what == 1) {
                try {
                    vDE.Eq();
                } catch (OutOfMemoryError unused) {
                }
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0034, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003c, code lost:
        throw r1;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void Eq() {
        /*
            java.lang.Object r0 = EM
            monitor-enter(r0)
            java.lang.Object r1 = Is     // Catch:{ all -> 0x0034 }
            monitor-enter(r1)     // Catch:{ all -> 0x0034 }
            java.util.LinkedList<java.lang.Runnable> r2 = Eq     // Catch:{ all -> 0x0038 }
            java.lang.Object r3 = r2.clone()     // Catch:{ all -> 0x0038 }
            java.util.LinkedList r3 = (java.util.LinkedList) r3     // Catch:{ all -> 0x0038 }
            r2.clear()     // Catch:{ all -> 0x0038 }
            android.os.Handler r2 = vDE()     // Catch:{ all -> 0x0038 }
            r4 = 1
            r2.removeMessages(r4)     // Catch:{ all -> 0x0038 }
            monitor-exit(r1)     // Catch:{ all -> 0x0038 }
            int r1 = r3.size()     // Catch:{ all -> 0x0034 }
            if (r1 <= 0) goto L_0x0036
            java.util.Iterator r1 = r3.iterator()     // Catch:{ all -> 0x0034 }
        L_0x0024:
            boolean r2 = r1.hasNext()     // Catch:{ all -> 0x0034 }
            if (r2 == 0) goto L_0x0036
            java.lang.Object r2 = r1.next()     // Catch:{ all -> 0x0034 }
            java.lang.Runnable r2 = (java.lang.Runnable) r2     // Catch:{ all -> 0x0034 }
            r2.run()     // Catch:{ all -> 0x0034 }
            goto L_0x0024
        L_0x0034:
            r1 = move-exception
            goto L_0x003b
        L_0x0036:
            monitor-exit(r0)     // Catch:{ all -> 0x0034 }
            return
        L_0x0038:
            r2 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x0034 }
            throw r2     // Catch:{ all -> 0x0034 }
        L_0x003b:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.vDE.Eq():void");
    }

    private static Handler vDE() {
        Handler handler;
        if (vDE != null) {
            return vDE;
        }
        synchronized (Is) {
            try {
                if (vDE == null) {
                    Is.C0046Is is = Is.Is;
                    HandlerThread safeHandlerThread = is != null ? is.getSafeHandlerThread("queued-work-looper", -2) : null;
                    if (safeHandlerThread == null) {
                        safeHandlerThread = new HandlerThread("queued-work-looper", -2);
                        safeHandlerThread.start();
                    }
                    vDE = new Is(safeHandlerThread.getLooper());
                }
                handler = vDE;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    public static void Is(Runnable runnable, boolean z) {
        try {
            Handler vDE2 = vDE();
            synchronized (Is) {
                Eq.add(runnable);
                if (z) {
                    vDE2.sendEmptyMessageDelayed(1, 100);
                } else {
                    vDE2.sendEmptyMessage(1);
                }
            }
        } catch (OutOfMemoryError unused) {
        } catch (Throwable th) {
            throw th;
        }
    }
}
