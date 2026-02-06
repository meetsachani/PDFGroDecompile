package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.internal.c;
import com.mbridge.msdk.thrid.okhttp.internal.connection.d;
import com.mbridge.msdk.thrid.okhttp.internal.connection.g;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class h {
    private static final Executor g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), c.a("OkHttp ConnectionPool", true));
    static final /* synthetic */ boolean h = true;
    private final int a;

    /* renamed from: b  reason: collision with root package name */
    private final long f5909b;
    private final Runnable c;
    private final Deque<com.mbridge.msdk.thrid.okhttp.internal.connection.c> d;
    final d e;
    boolean f;

    public class a implements Runnable {
        public a() {
        }

        /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
        /* JADX WARNING: Missing exception handler attribute for start block: B:10:0x002a */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void run() {
            /*
                r6 = this;
            L_0x0000:
                com.mbridge.msdk.thrid.okhttp.h r0 = com.mbridge.msdk.thrid.okhttp.h.this
                long r1 = java.lang.System.nanoTime()
                long r0 = r0.a((long) r1)
                r2 = -1
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 != 0) goto L_0x0011
                return
            L_0x0011:
                r2 = 0
                int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
                if (r2 <= 0) goto L_0x0000
                r2 = 1000000(0xf4240, double:4.940656E-318)
                long r4 = r0 / r2
                long r2 = r2 * r4
                long r0 = r0 - r2
                com.mbridge.msdk.thrid.okhttp.h r2 = com.mbridge.msdk.thrid.okhttp.h.this
                monitor-enter(r2)
                com.mbridge.msdk.thrid.okhttp.h r3 = com.mbridge.msdk.thrid.okhttp.h.this     // Catch:{ InterruptedException -> 0x002a }
                int r0 = (int) r0     // Catch:{ InterruptedException -> 0x002a }
                r3.wait(r4, r0)     // Catch:{ InterruptedException -> 0x002a }
                goto L_0x002a
            L_0x0028:
                r0 = move-exception
                goto L_0x002c
            L_0x002a:
                monitor-exit(r2)     // Catch:{ all -> 0x0028 }
                goto L_0x0000
            L_0x002c:
                monitor-exit(r2)     // Catch:{ all -> 0x0028 }
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.h.a.run():void");
        }
    }

    public h() {
        this(5, 5, TimeUnit.MINUTES);
    }

    public com.mbridge.msdk.thrid.okhttp.internal.connection.c a(a aVar, g gVar, a0 a0Var) {
        if (h || Thread.holdsLock(this)) {
            for (com.mbridge.msdk.thrid.okhttp.internal.connection.c next : this.d) {
                if (next.a(aVar, a0Var)) {
                    gVar.a(next, true);
                    return next;
                }
            }
            return null;
        }
        throw new AssertionError();
    }

    public void b(com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar) {
        if (h || Thread.holdsLock(this)) {
            if (!this.f) {
                this.f = true;
                g.execute(this.c);
            }
            this.d.add(cVar);
            return;
        }
        throw new AssertionError();
    }

    public h(int i, long j, TimeUnit timeUnit) {
        this.c = new a();
        this.d = new ArrayDeque();
        this.e = new d();
        this.a = i;
        this.f5909b = timeUnit.toNanos(j);
        if (j <= 0) {
            throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "keepAliveDuration <= 0: "));
        }
    }

    public Socket a(a aVar, g gVar) {
        if (h || Thread.holdsLock(this)) {
            for (com.mbridge.msdk.thrid.okhttp.internal.connection.c next : this.d) {
                if (next.a(aVar, (a0) null) && next.f() && next != gVar.c()) {
                    return gVar.b(next);
                }
            }
            return null;
        }
        throw new AssertionError();
    }

    public boolean a(com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar) {
        if (!h && !Thread.holdsLock(this)) {
            throw new AssertionError();
        } else if (cVar.k || this.a == 0) {
            this.d.remove(cVar);
            return true;
        } else {
            notifyAll();
            return false;
        }
    }

    public long a(long j) {
        synchronized (this) {
            try {
                com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar = null;
                long j2 = Long.MIN_VALUE;
                int i = 0;
                int i2 = 0;
                for (com.mbridge.msdk.thrid.okhttp.internal.connection.c next : this.d) {
                    if (a(next, j) > 0) {
                        i2++;
                    } else {
                        i++;
                        long j3 = j - next.o;
                        if (j3 > j2) {
                            cVar = next;
                            j2 = j3;
                        }
                    }
                }
                long j4 = this.f5909b;
                if (j2 < j4) {
                    if (i <= this.a) {
                        if (i > 0) {
                            long j5 = j4 - j2;
                            return j5;
                        } else if (i2 > 0) {
                            return j4;
                        } else {
                            this.f = false;
                            return -1;
                        }
                    }
                }
                this.d.remove(cVar);
                c.a(cVar.g());
                return 0;
            } finally {
                while (true) {
                }
            }
        }
    }

    private int a(com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar, long j) {
        List<Reference<g>> list = cVar.n;
        int i = 0;
        while (i < list.size()) {
            Reference reference = list.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a("A connection to " + cVar.c().a().k() + " was leaked. Did you forget to close a response body?", ((g.a) reference).a);
                list.remove(i);
                cVar.k = true;
                if (list.isEmpty()) {
                    cVar.o = j - this.f5909b;
                    return 0;
                }
            }
        }
        return list.size();
    }
}
