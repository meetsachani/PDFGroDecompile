package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import java.util.Timer;
import java.util.TimerTask;
import oOOO0O0O.OoooOoo.C0810OooO0o;

public class t6 {
    /* access modifiers changed from: private */
    public final k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public Timer f3533b;
    /* access modifiers changed from: private */
    public long c;
    /* access modifiers changed from: private */
    public long d;
    /* access modifiers changed from: private */
    public long e;
    /* access modifiers changed from: private */
    public boolean f;
    /* access modifiers changed from: private */
    public final Runnable g;
    private long h;
    /* access modifiers changed from: private */
    public final Object i = new Object();

    public class a extends TimerTask {
        public a() {
        }

        /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r5 = this;
                r0 = 0
                com.applovin.impl.t6 r1 = com.applovin.impl.t6.this     // Catch:{ all -> 0x0037 }
                java.lang.Runnable r1 = r1.g     // Catch:{ all -> 0x0037 }
                r1.run()     // Catch:{ all -> 0x0037 }
                com.applovin.impl.t6 r1 = com.applovin.impl.t6.this
                java.lang.Object r1 = r1.i
                monitor-enter(r1)
                com.applovin.impl.t6 r2 = com.applovin.impl.t6.this     // Catch:{ all -> 0x002c }
                boolean r2 = r2.f     // Catch:{ all -> 0x002c }
                if (r2 == 0) goto L_0x002e
                com.applovin.impl.t6 r0 = com.applovin.impl.t6.this     // Catch:{ all -> 0x002c }
                long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x002c }
                long unused = r0.c = r2     // Catch:{ all -> 0x002c }
                com.applovin.impl.t6 r0 = com.applovin.impl.t6.this     // Catch:{ all -> 0x002c }
                long r2 = r0.e     // Catch:{ all -> 0x002c }
                long unused = r0.d = r2     // Catch:{ all -> 0x002c }
                goto L_0x0033
            L_0x002c:
                r0 = move-exception
                goto L_0x0035
            L_0x002e:
                com.applovin.impl.t6 r2 = com.applovin.impl.t6.this     // Catch:{ all -> 0x002c }
                java.util.Timer unused = r2.f3533b = r0     // Catch:{ all -> 0x002c }
            L_0x0033:
                monitor-exit(r1)     // Catch:{ all -> 0x002c }
                goto L_0x009e
            L_0x0035:
                monitor-exit(r1)     // Catch:{ all -> 0x002c }
                throw r0
            L_0x0037:
                r1 = move-exception
                com.applovin.impl.t6 r2 = com.applovin.impl.t6.this     // Catch:{ all -> 0x0061 }
                com.applovin.impl.sdk.k r2 = r2.a     // Catch:{ all -> 0x0061 }
                if (r2 == 0) goto L_0x0074
                com.applovin.impl.t6 r2 = com.applovin.impl.t6.this     // Catch:{ all -> 0x0061 }
                com.applovin.impl.sdk.k r2 = r2.a     // Catch:{ all -> 0x0061 }
                r2.O()     // Catch:{ all -> 0x0061 }
                boolean r2 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0061 }
                if (r2 == 0) goto L_0x0063
                com.applovin.impl.t6 r2 = com.applovin.impl.t6.this     // Catch:{ all -> 0x0061 }
                com.applovin.impl.sdk.k r2 = r2.a     // Catch:{ all -> 0x0061 }
                com.applovin.impl.sdk.o r2 = r2.O()     // Catch:{ all -> 0x0061 }
                java.lang.String r3 = "Timer"
                java.lang.String r4 = "Encountered error while executing timed task"
                r2.a(r3, r4, r1)     // Catch:{ all -> 0x0061 }
                goto L_0x0063
            L_0x0061:
                r1 = move-exception
                goto L_0x00a1
            L_0x0063:
                com.applovin.impl.t6 r2 = com.applovin.impl.t6.this     // Catch:{ all -> 0x0061 }
                com.applovin.impl.sdk.k r2 = r2.a     // Catch:{ all -> 0x0061 }
                com.applovin.impl.m1 r2 = r2.E()     // Catch:{ all -> 0x0061 }
                java.lang.String r3 = "Timer"
                java.lang.String r4 = "executingTimedTask"
                r2.a((java.lang.String) r3, (java.lang.String) r4, (java.lang.Throwable) r1)     // Catch:{ all -> 0x0061 }
            L_0x0074:
                com.applovin.impl.t6 r1 = com.applovin.impl.t6.this
                java.lang.Object r1 = r1.i
                monitor-enter(r1)
                com.applovin.impl.t6 r2 = com.applovin.impl.t6.this     // Catch:{ all -> 0x0096 }
                boolean r2 = r2.f     // Catch:{ all -> 0x0096 }
                if (r2 == 0) goto L_0x0098
                com.applovin.impl.t6 r0 = com.applovin.impl.t6.this     // Catch:{ all -> 0x0096 }
                long r2 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x0096 }
                long unused = r0.c = r2     // Catch:{ all -> 0x0096 }
                com.applovin.impl.t6 r0 = com.applovin.impl.t6.this     // Catch:{ all -> 0x0096 }
                long r2 = r0.e     // Catch:{ all -> 0x0096 }
                long unused = r0.d = r2     // Catch:{ all -> 0x0096 }
                goto L_0x009d
            L_0x0096:
                r0 = move-exception
                goto L_0x009f
            L_0x0098:
                com.applovin.impl.t6 r2 = com.applovin.impl.t6.this     // Catch:{ all -> 0x0096 }
                java.util.Timer unused = r2.f3533b = r0     // Catch:{ all -> 0x0096 }
            L_0x009d:
                monitor-exit(r1)     // Catch:{ all -> 0x0096 }
            L_0x009e:
                return
            L_0x009f:
                monitor-exit(r1)     // Catch:{ all -> 0x0096 }
                throw r0
            L_0x00a1:
                com.applovin.impl.t6 r2 = com.applovin.impl.t6.this
                java.lang.Object r2 = r2.i
                monitor-enter(r2)
                com.applovin.impl.t6 r3 = com.applovin.impl.t6.this     // Catch:{ all -> 0x00c3 }
                boolean r3 = r3.f     // Catch:{ all -> 0x00c3 }
                if (r3 == 0) goto L_0x00c5
                com.applovin.impl.t6 r0 = com.applovin.impl.t6.this     // Catch:{ all -> 0x00c3 }
                long r3 = java.lang.System.currentTimeMillis()     // Catch:{ all -> 0x00c3 }
                long unused = r0.c = r3     // Catch:{ all -> 0x00c3 }
                com.applovin.impl.t6 r0 = com.applovin.impl.t6.this     // Catch:{ all -> 0x00c3 }
                long r3 = r0.e     // Catch:{ all -> 0x00c3 }
                long unused = r0.d = r3     // Catch:{ all -> 0x00c3 }
                goto L_0x00ca
            L_0x00c3:
                r0 = move-exception
                goto L_0x00cc
            L_0x00c5:
                com.applovin.impl.t6 r3 = com.applovin.impl.t6.this     // Catch:{ all -> 0x00c3 }
                java.util.Timer unused = r3.f3533b = r0     // Catch:{ all -> 0x00c3 }
            L_0x00ca:
                monitor-exit(r2)     // Catch:{ all -> 0x00c3 }
                throw r1
            L_0x00cc:
                monitor-exit(r2)     // Catch:{ all -> 0x00c3 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.t6.a.run():void");
        }
    }

    private t6(k kVar, Runnable runnable) {
        this.a = kVar;
        this.g = runnable;
    }

    public long c() {
        if (this.f3533b == null) {
            return this.d - this.h;
        }
        return this.d - (System.currentTimeMillis() - this.c);
    }

    /* JADX INFO: finally extract failed */
    public void d() {
        synchronized (this.i) {
            Timer timer = this.f3533b;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.h = Math.max(1, System.currentTimeMillis() - this.c);
                    this.f3533b = null;
                } catch (Throwable th) {
                    this.f3533b = null;
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: finally extract failed */
    public void e() {
        synchronized (this.i) {
            long j = this.h;
            if (j > 0) {
                try {
                    long j2 = this.d - j;
                    this.d = j2;
                    if (j2 < 0) {
                        this.d = 0;
                    }
                    this.f3533b = new Timer();
                    a(b(), this.d, this.f, this.e);
                    this.c = System.currentTimeMillis();
                    this.h = 0;
                } catch (Throwable th) {
                    this.h = 0;
                    throw th;
                }
            }
        }
    }

    private TimerTask b() {
        return new a();
    }

    public static t6 a(long j, k kVar, Runnable runnable) {
        return a(j, false, kVar, runnable);
    }

    public static t6 a(long j, boolean z, k kVar, Runnable runnable) {
        if (j < 0) {
            throw new IllegalArgumentException(C0810OooO0o.OooO0oO("Cannot create a scheduled timer. Invalid fire time passed in: ", ".", j));
        } else if (runnable != null) {
            t6 t6Var = new t6(kVar, runnable);
            t6Var.c = System.currentTimeMillis();
            t6Var.d = j;
            t6Var.f = z;
            t6Var.e = j;
            try {
                t6Var.f3533b = new Timer();
                t6Var.a(t6Var.b(), j, z, t6Var.e);
            } catch (OutOfMemoryError e2) {
                kVar.O();
                if (o.a()) {
                    kVar.O().a("Timer", "Failed to create timer due to OOM error", e2);
                }
            }
            return t6Var;
        } else {
            throw new IllegalArgumentException("Cannot create a scheduled timer. Runnable is null.");
        }
    }

    public void a() {
        synchronized (this.i) {
            Timer timer = this.f3533b;
            if (timer != null) {
                try {
                    timer.cancel();
                    this.f3533b = null;
                } catch (Throwable th) {
                    this.f3533b = null;
                    this.h = 0;
                    throw th;
                }
                this.h = 0;
            }
        }
    }

    private void a(TimerTask timerTask, long j, boolean z, long j2) {
        if (z) {
            this.f3533b.schedule(timerTask, j, j2);
        } else {
            this.f3533b.schedule(timerTask, j);
        }
    }
}
