package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.ironsource.e4;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o000ooo0.OooOOO0;

public class r5 {
    private static final ExecutorService o = Executors.newFixedThreadPool(4);
    /* access modifiers changed from: private */
    public final k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final o f3458b;
    private final ScheduledThreadPoolExecutor c;
    private final ScheduledThreadPoolExecutor d;
    private final ScheduledThreadPoolExecutor e;
    private final ScheduledThreadPoolExecutor f;
    private final ScheduledThreadPoolExecutor g;
    private final ScheduledThreadPoolExecutor h;
    private final ScheduledThreadPoolExecutor i;
    private final Map j = new HashMap();
    private final List k = new ArrayList(5);
    private final Object l = new Object();
    private boolean m;
    private boolean n;

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(8:0|1|2|3|4|5|6|(3:7|8|10)) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        static {
            /*
                com.applovin.impl.r5$b[] r0 = com.applovin.impl.r5.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.applovin.impl.r5$b r1 = com.applovin.impl.r5.b.CORE     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.applovin.impl.r5$b r1 = com.applovin.impl.r5.b.CACHING     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.applovin.impl.r5$b r1 = com.applovin.impl.r5.b.MEDIATION     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.applovin.impl.r5$b r1 = com.applovin.impl.r5.b.TIMEOUT     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.r5.a.<clinit>():void");
        }
    }

    public enum b {
        CORE,
        CACHING,
        MEDIATION,
        TIMEOUT,
        OTHER
    }

    public class c implements ThreadFactory {
        private final String a;

        public class a implements Thread.UncaughtExceptionHandler {
            public a() {
            }

            public void uncaughtException(Thread thread, Throwable th) {
                o unused = r5.this.f3458b;
                if (o.a()) {
                    r5.this.f3458b.a("TaskManager", "Caught unhandled exception", th);
                }
            }
        }

        public c(String str) {
            this.a = str;
        }

        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable, "AppLovinSdk:" + this.a);
            thread.setDaemon(true);
            thread.setPriority(((Integer) r5.this.a.a(l4.O)).intValue());
            thread.setUncaughtExceptionHandler(new a());
            return thread;
        }
    }

    public static class d implements Runnable {
        private final k a;

        /* renamed from: b  reason: collision with root package name */
        private final String f3461b;
        private final o c;
        /* access modifiers changed from: private */
        public final w4 d;
        /* access modifiers changed from: private */
        public final b e;

        public d(k kVar, w4 w4Var, b bVar) {
            this.a = kVar;
            this.c = kVar.O();
            this.f3461b = w4Var.c();
            this.d = w4Var;
            this.e = bVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:18:0x0061  */
        /* JADX WARNING: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r6 = this;
                java.lang.String r0 = " queue finished task "
                com.applovin.impl.k0.a()     // Catch:{ all -> 0x0026 }
                com.applovin.impl.sdk.k r1 = r6.a     // Catch:{ all -> 0x0026 }
                boolean r1 = r1.E0()     // Catch:{ all -> 0x0026 }
                if (r1 == 0) goto L_0x0038
                com.applovin.impl.w4 r1 = r6.d     // Catch:{ all -> 0x0026 }
                boolean r1 = r1.d()     // Catch:{ all -> 0x0026 }
                if (r1 == 0) goto L_0x0016
                goto L_0x0038
            L_0x0016:
                boolean r1 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0026 }
                if (r1 == 0) goto L_0x0028
                com.applovin.impl.sdk.o r1 = r6.c     // Catch:{ all -> 0x0026 }
                java.lang.String r2 = r6.f3461b     // Catch:{ all -> 0x0026 }
                java.lang.String r3 = "Task re-scheduled..."
                r1.d(r2, r3)     // Catch:{ all -> 0x0026 }
                goto L_0x0028
            L_0x0026:
                r1 = move-exception
                goto L_0x0083
            L_0x0028:
                com.applovin.impl.sdk.k r1 = r6.a     // Catch:{ all -> 0x0026 }
                com.applovin.impl.r5 r1 = r1.q0()     // Catch:{ all -> 0x0026 }
                com.applovin.impl.w4 r2 = r6.d     // Catch:{ all -> 0x0026 }
                com.applovin.impl.r5$b r3 = r6.e     // Catch:{ all -> 0x0026 }
                r4 = 2000(0x7d0, double:9.88E-321)
                r1.a((com.applovin.impl.w4) r2, (com.applovin.impl.r5.b) r3, (long) r4)     // Catch:{ all -> 0x0026 }
                goto L_0x005b
            L_0x0038:
                com.applovin.impl.w4 r1 = r6.d     // Catch:{ all -> 0x0026 }
                java.lang.Thread r2 = java.lang.Thread.currentThread()     // Catch:{ all -> 0x0026 }
                com.applovin.impl.sdk.k r3 = r6.a     // Catch:{ all -> 0x0026 }
                com.applovin.impl.l4 r4 = com.applovin.impl.l4.w     // Catch:{ all -> 0x0026 }
                java.lang.Object r3 = r3.a((com.applovin.impl.l4) r4)     // Catch:{ all -> 0x0026 }
                java.lang.Long r3 = (java.lang.Long) r3     // Catch:{ all -> 0x0026 }
                long r3 = r3.longValue()     // Catch:{ all -> 0x0026 }
                java.util.concurrent.ScheduledFuture r1 = r1.b(r2, r3)     // Catch:{ all -> 0x0026 }
                com.applovin.impl.w4 r2 = r6.d     // Catch:{ all -> 0x0026 }
                r2.run()     // Catch:{ all -> 0x0026 }
                if (r1 == 0) goto L_0x005b
                r2 = 0
                r1.cancel(r2)     // Catch:{ all -> 0x0026 }
            L_0x005b:
                boolean r1 = com.applovin.impl.sdk.o.a()
                if (r1 == 0) goto L_0x00c1
                com.applovin.impl.sdk.o r1 = r6.c
                java.lang.String r2 = r6.f3461b
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                com.applovin.impl.r5$b r4 = r6.e
                r3.append(r4)
                r3.append(r0)
                com.applovin.impl.w4 r0 = r6.d
                java.lang.String r0 = r0.c()
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                r1.d(r2, r0)
                goto L_0x00c1
            L_0x0083:
                boolean r2 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0093 }
                if (r2 == 0) goto L_0x0095
                com.applovin.impl.sdk.o r2 = r6.c     // Catch:{ all -> 0x0093 }
                java.lang.String r3 = r6.f3461b     // Catch:{ all -> 0x0093 }
                java.lang.String r4 = "Task failed execution"
                r2.a(r3, r4, r1)     // Catch:{ all -> 0x0093 }
                goto L_0x0095
            L_0x0093:
                r1 = move-exception
                goto L_0x00c2
            L_0x0095:
                com.applovin.impl.w4 r2 = r6.d     // Catch:{ all -> 0x0093 }
                r2.a((java.lang.Throwable) r1)     // Catch:{ all -> 0x0093 }
                boolean r1 = com.applovin.impl.sdk.o.a()
                if (r1 == 0) goto L_0x00c1
                com.applovin.impl.sdk.o r1 = r6.c
                java.lang.String r2 = r6.f3461b
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                com.applovin.impl.r5$b r4 = r6.e
                r3.append(r4)
                r3.append(r0)
                com.applovin.impl.w4 r0 = r6.d
                java.lang.String r0 = r0.c()
                r3.append(r0)
                java.lang.String r0 = r3.toString()
                r1.d(r2, r0)
            L_0x00c1:
                return
            L_0x00c2:
                boolean r2 = com.applovin.impl.sdk.o.a()
                if (r2 == 0) goto L_0x00e9
                com.applovin.impl.sdk.o r2 = r6.c
                java.lang.String r3 = r6.f3461b
                java.lang.StringBuilder r4 = new java.lang.StringBuilder
                r4.<init>()
                com.applovin.impl.r5$b r5 = r6.e
                r4.append(r5)
                r4.append(r0)
                com.applovin.impl.w4 r0 = r6.d
                java.lang.String r0 = r0.c()
                r4.append(r0)
                java.lang.String r0 = r4.toString()
                r2.d(r3, r0)
            L_0x00e9:
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.r5.d.run():void");
        }
    }

    public r5(k kVar) {
        this.a = kVar;
        this.f3458b = kVar.O();
        this.n = ((Boolean) kVar.a(l4.R)).booleanValue();
        this.c = a("auxiliary_operations", ((Integer) kVar.a(l4.M)).intValue());
        this.d = a("shared_thread_pool", ((Integer) kVar.a(l4.L)).intValue());
        this.e = a("core", ((Integer) kVar.a(l4.S)).intValue());
        this.g = a("caching", ((Integer) kVar.a(l4.T)).intValue());
        this.h = a("mediation", ((Integer) kVar.a(l4.U)).intValue());
        this.f = a(e4.f, ((Integer) kVar.a(l4.V)).intValue());
        this.i = a("other", ((Integer) kVar.a(l4.W)).intValue());
    }

    public Executor c() {
        return this.n ? this.e : this.d;
    }

    public boolean d() {
        return this.m;
    }

    public void e() {
        synchronized (this.l) {
            try {
                this.m = true;
                for (d dVar : this.k) {
                    a(dVar.d, dVar.e);
                }
                this.k.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void f() {
        synchronized (this.l) {
            this.m = false;
        }
    }

    public void a(w4 w4Var, b bVar) {
        a(w4Var, bVar, 0);
    }

    public ScheduledFuture b(w4 w4Var, b bVar, long j2) {
        if (this.n) {
            return a(new d(this.a, w4Var, bVar)).schedule(w4Var, j2, TimeUnit.MILLISECONDS);
        }
        return this.c.schedule(w4Var, j2, TimeUnit.MILLISECONDS);
    }

    public void a(w4 w4Var, b bVar, long j2) {
        a(w4Var, bVar, j2, false);
    }

    public void a(w4 w4Var, b bVar, long j2, boolean z) {
        if (w4Var == null) {
            throw new IllegalArgumentException("No task specified");
        } else if (j2 >= 0) {
            d dVar = new d(this.a, w4Var, bVar);
            if (!b(dVar)) {
                a(dVar, j2, z);
            } else if (o.a()) {
                this.f3458b.d(w4Var.c(), "Task execution delayed until after init");
            }
        } else {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j2, "Invalid delay (millis) specified: "));
        }
    }

    public ExecutorService b() {
        return this.n ? this.g : o;
    }

    private boolean b(d dVar) {
        if (dVar.d.d()) {
            return false;
        }
        synchronized (this.l) {
            try {
                if (this.m) {
                    return false;
                }
                this.k.add(dVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Runnable runnable, b bVar) {
        if (this.n) {
            k kVar = this.a;
            d dVar = new d(kVar, new f6(kVar, "auxiliaryOperation", runnable), bVar);
            a(dVar).submit(dVar);
            return;
        }
        this.c.submit(runnable);
    }

    public ExecutorService a() {
        return this.n ? this.i : this.c;
    }

    public void a(w4 w4Var) {
        if (w4Var != null) {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.n ? this.e : this.d;
            try {
                if (a7.h()) {
                    scheduledThreadPoolExecutor.submit(new d(this.a, w4Var, b.CORE));
                    return;
                }
                ScheduledFuture b2 = w4Var.b(Thread.currentThread(), ((Long) this.a.a(l4.w)).longValue());
                w4Var.run();
                if (b2 != null) {
                    b2.cancel(false);
                }
            } catch (Throwable th) {
                if (o.a()) {
                    this.f3458b.a(w4Var.c(), "Task failed execution", th);
                }
                w4Var.a(th);
            }
        } else {
            throw new IllegalArgumentException("No task specified");
        }
    }

    public void a(w4 w4Var, a3 a3Var) {
        String b2 = a3Var.b();
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.j.get(b2);
        if (scheduledThreadPoolExecutor == null) {
            scheduledThreadPoolExecutor = a(b2, 1);
            this.j.put(b2, scheduledThreadPoolExecutor);
        }
        scheduledThreadPoolExecutor.submit(new d(this.a, w4Var, b.MEDIATION));
    }

    private void a(d dVar, long j2, boolean z) {
        ScheduledThreadPoolExecutor a2 = this.n ? a(dVar) : this.d;
        if (j2 <= 0) {
            a2.submit(dVar);
        } else if (z) {
            c0.a(j2, this.a, new Wja3o2vx62(2, a2, dVar));
        } else {
            a2.schedule(dVar, j2, TimeUnit.MILLISECONDS);
        }
    }

    private ScheduledThreadPoolExecutor a(d dVar) {
        int i2 = a.a[dVar.e.ordinal()];
        if (i2 == 1) {
            return this.e;
        }
        if (i2 == 2) {
            return this.g;
        }
        if (i2 == 3) {
            return this.h;
        }
        if (i2 != 4) {
            return this.i;
        }
        return this.f;
    }

    private ScheduledThreadPoolExecutor a(String str, int i2) {
        return new ScheduledThreadPoolExecutor(i2, new c(str));
    }
}
