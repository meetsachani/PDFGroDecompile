package com.mbridge.msdk.tracker.network;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public class u {
    private volatile ThreadPoolExecutor a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicInteger f6031b = new AtomicInteger();
    private final Set<t<?>> c = new HashSet();
    /* access modifiers changed from: private */
    public final PriorityBlockingQueue<t<?>> d = new PriorityBlockingQueue<>();
    private final int e;
    /* access modifiers changed from: private */
    public final b f;
    /* access modifiers changed from: private */
    public final m g;
    /* access modifiers changed from: private */
    public final w h;
    private final List<c> i = new ArrayList();
    private boolean j = false;

    public class a implements ThreadFactory {
        public a() {
        }

        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "NetworkDispatcher");
        }
    }

    public class b implements Runnable {
        public b() {
        }

        public void run() {
            try {
                new n(u.this.d, u.this.g, u.this.f, u.this.h).run();
            } catch (Throwable unused) {
            }
        }
    }

    public interface c {
        void a(t<?> tVar, int i);
    }

    public u(m mVar, w wVar, int i2, b bVar) {
        this.e = i2;
        this.f = bVar;
        this.g = mVar;
        this.h = wVar;
    }

    private void a(int i2) {
        if (this.a == null) {
            try {
                b(i2);
            } catch (Throwable unused) {
                try {
                    b(5);
                } catch (Exception unused2) {
                    this.a = null;
                }
            }
        }
    }

    public void b() {
        if (!this.j || this.a == null) {
            a(this.e);
            this.j = true;
        }
    }

    public <T> void c(t<T> tVar) {
        synchronized (this.c) {
            this.c.remove(tVar);
        }
        a(tVar, 5);
    }

    public <T> void d(t<T> tVar) {
        this.d.add(tVar);
    }

    private void b(int i2) {
        this.a = new ThreadPoolExecutor(i2, i2, 100, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
    }

    public int a() {
        return this.f6031b.incrementAndGet();
    }

    public <T> void b(t<T> tVar) {
        d(tVar);
    }

    public <T> t<T> a(t<T> tVar) {
        tVar.a(this);
        synchronized (this.c) {
            this.c.add(tVar);
        }
        tVar.b(a());
        tVar.a("add-to-queue");
        a(tVar, 0);
        b(tVar);
        if (this.a == null) {
            a(this.e);
        }
        if (!this.a.isShutdown()) {
            this.a.execute(new b());
        }
        return tVar;
    }

    public void a(t<?> tVar, int i2) {
        synchronized (this.i) {
            try {
                for (c a2 : this.i) {
                    a2.a(tVar, i2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
