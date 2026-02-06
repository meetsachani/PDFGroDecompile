package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.internal.c;
import com.mbridge.msdk.thrid.okhttp.v;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class l {
    static final /* synthetic */ boolean h = true;
    private int a = 64;

    /* renamed from: b  reason: collision with root package name */
    private int f5973b = 5;
    private Runnable c;
    private ExecutorService d;
    private final Deque<v.b> e = new ArrayDeque();
    private final Deque<v.b> f = new ArrayDeque();
    private final Deque<v> g = new ArrayDeque();

    public l(ExecutorService executorService) {
        this.d = executorService;
    }

    public synchronized ExecutorService a() {
        try {
            if (this.d == null) {
                this.d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), c.a("OkHttp Dispatcher", false));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.d;
    }

    public void b(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.f5973b = i;
            }
            b();
            return;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "max < 1: "));
    }

    public synchronized int c() {
        return this.f.size() + this.g.size();
    }

    public void a(int i) {
        if (i >= 1) {
            synchronized (this) {
                this.a = i;
            }
            b();
            return;
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "max < 1: "));
    }

    public l() {
    }

    private boolean b() {
        int i;
        boolean z;
        if (h || !Thread.holdsLock(this)) {
            ArrayList arrayList = new ArrayList();
            synchronized (this) {
                try {
                    Iterator<v.b> it2 = this.e.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        v.b next = it2.next();
                        if (this.f.size() >= this.a) {
                            break;
                        } else if (b(next) < this.f5973b) {
                            it2.remove();
                            arrayList.add(next);
                            this.f.add(next);
                        }
                    }
                    z = c() > 0;
                } finally {
                    while (true) {
                    }
                }
            }
            int size = arrayList.size();
            for (i = 0; i < size; i++) {
                ((v.b) arrayList.get(i)).a(a());
            }
            return z;
        }
        throw new AssertionError();
    }

    public synchronized void a(v vVar) {
        this.g.add(vVar);
    }

    public void a(v.b bVar) {
        a(this.f, bVar);
    }

    private <T> void a(Deque<T> deque, T t) {
        Runnable runnable;
        synchronized (this) {
            if (deque.remove(t)) {
                runnable = this.c;
            } else {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        if (!b() && runnable != null) {
            runnable.run();
        }
    }

    private int b(v.b bVar) {
        int i = 0;
        for (v.b next : this.f) {
            if (!next.c().f && next.d().equals(bVar.d())) {
                i++;
            }
        }
        return i;
    }

    public void b(v vVar) {
        a(this.g, vVar);
    }
}
