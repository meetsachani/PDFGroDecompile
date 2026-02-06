package com.apm.insight.runtime;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

public final class p {
    private final HandlerThread a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final Queue<c> f3249b = new ConcurrentLinkedQueue();
    /* access modifiers changed from: private */
    public final Queue<Message> c = new ConcurrentLinkedQueue();
    /* access modifiers changed from: private */
    public volatile Handler d;
    /* access modifiers changed from: private */
    public final Object e = new Object();

    public class a implements Runnable {
        public a() {
        }

        public final void run() {
            while (!p.this.c.isEmpty()) {
                if (p.this.d != null) {
                    try {
                        p.this.d.sendMessageAtFrontOfQueue((Message) p.this.c.poll());
                    } catch (Throwable unused) {
                    }
                }
            }
            while (!p.this.f3249b.isEmpty()) {
                c cVar = (c) p.this.f3249b.poll();
                if (p.this.d != null) {
                    try {
                        p.this.d.sendMessageAtTime(cVar.a, cVar.f3251b);
                    } catch (Throwable unused2) {
                    }
                }
            }
        }
    }

    public class b extends HandlerThread {
        private volatile int a = 0;

        /* renamed from: b  reason: collision with root package name */
        private volatile boolean f3250b = false;

        public b(String str) {
            super(str);
        }

        /* JADX WARNING: Can't wrap try/catch for region: R(4:6|7|22|21) */
        /* JADX WARNING: Code restructure failed: missing block: B:10:?, code lost:
            com.apm.insight.b.f.a(com.apm.insight.e.g()).a().c();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:11:0x003d, code lost:
            if (r4.a < 5) goto L_0x003f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:12:0x003f, code lost:
            com.apm.insight.c.a();
            com.apm.insight.runtime.j.a(r0, "NPTH_CATCH");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:14:0x004a, code lost:
            if (r4.f3250b == false) goto L_0x004c;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:15:0x004c, code lost:
            r4.f3250b = true;
            com.apm.insight.c.a();
            com.apm.insight.runtime.j.a(new java.lang.RuntimeException(), "NPTH_ERR_MAX");
         */
        /* JADX WARNING: Code restructure failed: missing block: B:16:0x005b, code lost:
            r4.a++;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:8:0x0029, code lost:
            r0 = move-exception;
         */
        /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x0025 */
        /* JADX WARNING: Removed duplicated region for block: B:6:0x0025 A[LOOP:0: B:6:0x0025->B:21:0x0025, LOOP_START, SYNTHETIC, Splitter:B:6:0x0025] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void onLooperPrepared() {
            /*
                r4 = this;
                super.onLooperPrepared()
                com.apm.insight.runtime.p r0 = com.apm.insight.runtime.p.this
                java.lang.Object r0 = r0.e
                monitor-enter(r0)
                com.apm.insight.runtime.p r1 = com.apm.insight.runtime.p.this     // Catch:{ all -> 0x0061 }
                android.os.Handler r2 = new android.os.Handler     // Catch:{ all -> 0x0061 }
                r2.<init>()     // Catch:{ all -> 0x0061 }
                android.os.Handler unused = r1.d = r2     // Catch:{ all -> 0x0061 }
                monitor-exit(r0)     // Catch:{ all -> 0x0061 }
                com.apm.insight.runtime.p r0 = com.apm.insight.runtime.p.this
                android.os.Handler r0 = r0.d
                com.apm.insight.runtime.p$a r1 = new com.apm.insight.runtime.p$a
                com.apm.insight.runtime.p r2 = com.apm.insight.runtime.p.this
                r1.<init>()
                r0.post(r1)
            L_0x0025:
                android.os.Looper.loop()     // Catch:{ all -> 0x0029 }
                goto L_0x0025
            L_0x0029:
                r0 = move-exception
                android.content.Context r1 = com.apm.insight.e.g()     // Catch:{ all -> 0x0025 }
                com.apm.insight.b.f r1 = com.apm.insight.b.f.a(r1)     // Catch:{ all -> 0x0025 }
                com.apm.insight.b.b r1 = r1.a()     // Catch:{ all -> 0x0025 }
                r1.c()     // Catch:{ all -> 0x0025 }
                int r1 = r4.a     // Catch:{ all -> 0x0025 }
                r2 = 5
                r3 = 1
                if (r1 >= r2) goto L_0x0048
                com.apm.insight.c.a()     // Catch:{ all -> 0x0025 }
                java.lang.String r1 = "NPTH_CATCH"
                com.apm.insight.runtime.j.a(r0, r1)     // Catch:{ all -> 0x0025 }
                goto L_0x005b
            L_0x0048:
                boolean r0 = r4.f3250b     // Catch:{ all -> 0x0025 }
                if (r0 != 0) goto L_0x005b
                r4.f3250b = r3     // Catch:{ all -> 0x0025 }
                com.apm.insight.c.a()     // Catch:{ all -> 0x0025 }
                java.lang.String r0 = "NPTH_ERR_MAX"
                java.lang.RuntimeException r1 = new java.lang.RuntimeException     // Catch:{ all -> 0x0025 }
                r1.<init>()     // Catch:{ all -> 0x0025 }
                com.apm.insight.runtime.j.a(r1, r0)     // Catch:{ all -> 0x0025 }
            L_0x005b:
                int r0 = r4.a     // Catch:{ all -> 0x0025 }
                int r0 = r0 + r3
                r4.a = r0     // Catch:{ all -> 0x0025 }
                goto L_0x0025
            L_0x0061:
                r1 = move-exception
                monitor-exit(r0)     // Catch:{ all -> 0x0061 }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.runtime.p.b.onLooperPrepared():void");
        }
    }

    public static class c {
        Message a;

        /* renamed from: b  reason: collision with root package name */
        long f3251b;

        public c(Message message, long j) {
            this.a = message;
            this.f3251b = j;
        }
    }

    static {
        new Object() {
        };
        new Object() {
        };
    }

    public p(String str) {
        this.a = new b(str);
    }

    public final void b() {
        this.a.start();
    }

    public final HandlerThread c() {
        return this.a;
    }

    private Message b(Runnable runnable) {
        return Message.obtain(this.d, runnable);
    }

    public final Handler a() {
        return this.d;
    }

    private boolean b(Message message, long j) {
        if (this.d == null) {
            synchronized (this.e) {
                try {
                    if (this.d == null) {
                        this.f3249b.add(new c(message, j));
                        return true;
                    }
                } finally {
                }
            }
        }
        try {
            return this.d.sendMessageAtTime(message, j);
        } catch (Throwable unused) {
            return true;
        }
    }

    public final boolean a(Runnable runnable) {
        return a(b(runnable), 0);
    }

    public final boolean a(Runnable runnable, long j) {
        return a(b(runnable), j);
    }

    private boolean a(Message message, long j) {
        if (j < 0) {
            j = 0;
        }
        return b(message, SystemClock.uptimeMillis() + j);
    }
}
