package com.ironsource;

import android.os.Handler;
import android.os.HandlerThread;
import com.ironsource.mediationsdk.logger.d;

public class wu extends Thread {

    /* renamed from: b  reason: collision with root package name */
    private static wu f5330b;
    private a a;

    public class a extends HandlerThread {
        private Handler a;

        public a(String str) {
            super(str);
            setUncaughtExceptionHandler(new d());
        }

        public Handler a() {
            return this.a;
        }

        public void b() {
            this.a = new Handler(getLooper());
        }
    }

    private wu() {
        a aVar = new a(getClass().getSimpleName());
        this.a = aVar;
        aVar.start();
        this.a.b();
    }

    public static synchronized wu a() {
        wu wuVar;
        synchronized (wu.class) {
            try {
                if (f5330b == null) {
                    f5330b = new wu();
                }
                wuVar = f5330b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wuVar;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0014, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(java.lang.Runnable r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            com.ironsource.wu$a r0 = r1.a     // Catch:{ all -> 0x0011 }
            if (r0 != 0) goto L_0x0007
            monitor-exit(r1)
            return
        L_0x0007:
            android.os.Handler r0 = r0.a()     // Catch:{ all -> 0x0011 }
            if (r0 == 0) goto L_0x0013
            r0.post(r2)     // Catch:{ all -> 0x0011 }
            goto L_0x0013
        L_0x0011:
            r2 = move-exception
            goto L_0x0015
        L_0x0013:
            monitor-exit(r1)
            return
        L_0x0015:
            monitor-exit(r1)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.wu.a(java.lang.Runnable):void");
    }
}
