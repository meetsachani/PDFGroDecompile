package com.applovin.impl;

import com.applovin.impl.sdk.k;
import com.facebook.bolts.SJowARcXwM;
import com.facebook.gamingservices.Wja3o2vx62;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import oOOO0O0O.OoooO0O.C0758HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3379OooO0O0;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;

public final class g4 {
    public static final Executor h = new C0758HISPj7KHQ7(3);
    public static final Executor i = new C0758HISPj7KHQ7(2);
    private final Object a = new Object();

    /* renamed from: b  reason: collision with root package name */
    private final String f3310b;
    private final List c = new ArrayList();
    private volatile boolean d = false;
    private volatile boolean e = false;
    private volatile Object f;
    private volatile Object g;

    public interface a {
        void a(Object obj);
    }

    public interface b {
        void a(boolean z, Object obj, Object obj2);
    }

    public g4(String str) {
        this.f3310b = str;
    }

    public static g4 a(String str, Object obj) {
        return new g4(str).b(obj);
    }

    public g4 b(Object obj) {
        a(true, obj, (Object) null);
        return this;
    }

    public boolean c() {
        return this.d;
    }

    public boolean d() {
        return this.d && !this.e;
    }

    public String toString() {
        String str;
        if (!this.d) {
            str = "Waiting";
        } else if (this.e) {
            str = "Success -> " + this.f;
        } else {
            str = "Failed -> " + this.g;
        }
        return "Promise(" + b() + ": " + str + ")";
    }

    private Runnable c(Executor executor, b bVar) {
        return new SJowARcXwM(this, 16, executor, bVar);
    }

    public g4 a(Object obj) {
        a(false, (Object) null, obj);
        return this;
    }

    public String b() {
        String str = this.f3310b;
        return str != null ? str : super.toString();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(Executor executor, b bVar) {
        try {
            executor.execute(new C3406SJowARcXwM(2, this, bVar));
        } catch (Throwable th) {
            a(th);
        }
    }

    public void a(Executor executor, Runnable runnable) {
        a(executor, (b) new C3379OooO0O0(runnable));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(Runnable runnable, boolean z, Object obj, Object obj2) {
        if (z) {
            runnable.run();
        }
    }

    public void a(Executor executor, a aVar) {
        a(executor, (b) new Wja3o2vx62(aVar, 23));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(a aVar, boolean z, Object obj, Object obj2) {
        if (!z) {
            aVar.a(obj2);
        }
    }

    public void a(Executor executor, b bVar) {
        Runnable c2 = c(executor, bVar);
        synchronized (this.a) {
            try {
                if (!this.d) {
                    this.c.add(c2);
                } else {
                    c2.run();
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public Object a() {
        g1.a(d());
        return this.g;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x0015, code lost:
        r3 = r2.c.iterator();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001f, code lost:
        if (r3.hasNext() == false) goto L_0x002b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0021, code lost:
        ((java.lang.Runnable) r3.next()).run();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002b, code lost:
        r2.c.clear();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0030, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(boolean r3, java.lang.Object r4, java.lang.Object r5) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.a
            monitor-enter(r0)
            boolean r1 = r2.d     // Catch:{ all -> 0x0009 }
            if (r1 == 0) goto L_0x000b
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            return
        L_0x0009:
            r3 = move-exception
            goto L_0x0031
        L_0x000b:
            r2.f = r4     // Catch:{ all -> 0x0009 }
            r2.g = r5     // Catch:{ all -> 0x0009 }
            r2.e = r3     // Catch:{ all -> 0x0009 }
            r3 = 1
            r2.d = r3     // Catch:{ all -> 0x0009 }
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            java.util.List r3 = r2.c
            java.util.Iterator r3 = r3.iterator()
        L_0x001b:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L_0x002b
            java.lang.Object r4 = r3.next()
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r4.run()
            goto L_0x001b
        L_0x002b:
            java.util.List r3 = r2.c
            r3.clear()
            return
        L_0x0031:
            monitor-exit(r0)     // Catch:{ all -> 0x0009 }
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.g4.a(boolean, java.lang.Object, java.lang.Object):void");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(b bVar) {
        try {
            bVar.a(this.e, this.f, this.g);
        } catch (Throwable th) {
            a(th);
        }
    }

    private void a(Throwable th) {
        g1.a(th);
        k kVar = k.C0;
        if (kVar != null) {
            m1 E = kVar.E();
            E.a("Promise", "PromiseCallback: " + b(), th);
        }
    }
}
