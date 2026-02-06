package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.d;
import com.mbridge.msdk.thrid.okhttp.h;
import com.mbridge.msdk.thrid.okhttp.internal.connection.f;
import com.mbridge.msdk.thrid.okhttp.internal.http.c;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.t;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.Socket;
import java.util.List;

public final class g {
    static final /* synthetic */ boolean o = true;
    public final com.mbridge.msdk.thrid.okhttp.a a;

    /* renamed from: b  reason: collision with root package name */
    private f.a f5921b;
    private a0 c;
    private final h d;
    public final d e;
    public final n f;
    private final Object g;
    private final f h;
    private int i;
    private c j;
    private boolean k;
    private boolean l;
    private boolean m;
    private c n;

    public static final class a extends WeakReference<g> {
        public final Object a;

        public a(g gVar, Object obj) {
            super(gVar);
            this.a = obj;
        }
    }

    public g(h hVar, com.mbridge.msdk.thrid.okhttp.a aVar, d dVar, n nVar, Object obj) {
        this.d = hVar;
        this.a = aVar;
        this.e = dVar;
        this.f = nVar;
        this.h = new f(aVar, i(), dVar, nVar);
        this.g = obj;
    }

    private Socket g() {
        if (o || Thread.holdsLock(this.d)) {
            c cVar = this.j;
            if (cVar == null || !cVar.k) {
                return null;
            }
            return a(false, false, true);
        }
        throw new AssertionError();
    }

    private d i() {
        return com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d);
    }

    public c a(t tVar, r.a aVar, boolean z) {
        try {
            c a2 = a(aVar.a(), aVar.b(), aVar.c(), tVar.t(), tVar.z(), z).a(tVar, aVar, this);
            synchronized (this.d) {
                this.n = a2;
            }
            return a2;
        } catch (IOException e2) {
            throw new e(e2);
        }
    }

    public c b() {
        c cVar;
        synchronized (this.d) {
            cVar = this.n;
        }
        return cVar;
    }

    public synchronized c c() {
        return this.j;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r1.f5921b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean d() {
        /*
            r1 = this;
            com.mbridge.msdk.thrid.okhttp.a0 r0 = r1.c
            if (r0 != 0) goto L_0x0019
            com.mbridge.msdk.thrid.okhttp.internal.connection.f$a r0 = r1.f5921b
            if (r0 == 0) goto L_0x000e
            boolean r0 = r0.b()
            if (r0 != 0) goto L_0x0019
        L_0x000e:
            com.mbridge.msdk.thrid.okhttp.internal.connection.f r0 = r1.h
            boolean r0 = r0.a()
            if (r0 == 0) goto L_0x0017
            goto L_0x0019
        L_0x0017:
            r0 = 0
            goto L_0x001a
        L_0x0019:
            r0 = 1
        L_0x001a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.connection.g.d():boolean");
    }

    public void e() {
        c cVar;
        Socket a2;
        synchronized (this.d) {
            cVar = this.j;
            a2 = a(true, false, false);
            if (this.j != null) {
                cVar = null;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(a2);
        if (cVar != null) {
            this.f.connectionReleased(this.e, cVar);
        }
    }

    public void f() {
        c cVar;
        Socket a2;
        synchronized (this.d) {
            cVar = this.j;
            a2 = a(false, true, false);
            if (this.j != null) {
                cVar = null;
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(a2);
        if (cVar != null) {
            com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.e, (IOException) null);
            this.f.connectionReleased(this.e, cVar);
            this.f.callEnd(this.e);
        }
    }

    public a0 h() {
        return this.c;
    }

    public String toString() {
        c c2 = c();
        return c2 != null ? c2.toString() : this.a.toString();
    }

    public Socket b(c cVar) {
        if (!o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        } else if (this.n == null && this.j.n.size() == 1) {
            Socket a2 = a(true, false, false);
            this.j = cVar;
            cVar.n.add(this.j.n.get(0));
            return a2;
        } else {
            throw new IllegalStateException();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x001a, code lost:
        if (r0.a(r9) != false) goto L_0x0020;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0020, code lost:
        return r0;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.mbridge.msdk.thrid.okhttp.internal.connection.c a(int r4, int r5, int r6, int r7, boolean r8, boolean r9) throws java.io.IOException {
        /*
            r3 = this;
        L_0x0000:
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r0 = r3.a(r4, r5, r6, r7, r8)
            com.mbridge.msdk.thrid.okhttp.h r1 = r3.d
            monitor-enter(r1)
            int r2 = r0.l     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x0015
            boolean r2 = r0.f()     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x0015
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            return r0
        L_0x0013:
            r4 = move-exception
            goto L_0x0021
        L_0x0015:
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            boolean r1 = r0.a((boolean) r9)
            if (r1 != 0) goto L_0x0020
            r3.e()
            goto L_0x0000
        L_0x0020:
            return r0
        L_0x0021:
            monitor-exit(r1)     // Catch:{ all -> 0x0013 }
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.connection.g.a(int, int, int, int, boolean, boolean):com.mbridge.msdk.thrid.okhttp.internal.connection.c");
    }

    private c a(int i2, int i3, int i4, int i5, boolean z) throws IOException {
        c cVar;
        Socket g2;
        c cVar2;
        Socket socket;
        boolean z2;
        a0 a0Var;
        boolean z3;
        f.a aVar;
        synchronized (this.d) {
            try {
                if (this.l) {
                    throw new IllegalStateException("released");
                } else if (this.n != null) {
                    throw new IllegalStateException("codec != null");
                } else if (!this.m) {
                    cVar = this.j;
                    g2 = g();
                    cVar2 = this.j;
                    socket = null;
                    if (cVar2 != null) {
                        cVar = null;
                    } else {
                        cVar2 = null;
                    }
                    if (!this.k) {
                        cVar = null;
                    }
                    if (cVar2 == null) {
                        com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d, this.a, this, (a0) null);
                        c cVar3 = this.j;
                        if (cVar3 != null) {
                            z2 = true;
                            cVar2 = cVar3;
                            a0Var = null;
                        } else {
                            a0Var = this.c;
                        }
                    } else {
                        a0Var = null;
                    }
                    z2 = false;
                } else {
                    throw new IOException("Canceled");
                }
            } finally {
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(g2);
        if (cVar != null) {
            this.f.connectionReleased(this.e, cVar);
        }
        if (z2) {
            this.f.connectionAcquired(this.e, cVar2);
        }
        if (cVar2 != null) {
            this.c = this.j.c();
            return cVar2;
        }
        if (a0Var != null || ((aVar = this.f5921b) != null && aVar.b())) {
            z3 = false;
        } else {
            this.f5921b = this.h.c();
            z3 = true;
        }
        synchronized (this.d) {
            try {
                if (!this.m) {
                    if (z3) {
                        List<a0> a2 = this.f5921b.a();
                        int size = a2.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size) {
                                break;
                            }
                            a0 a0Var2 = a2.get(i6);
                            com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d, this.a, this, a0Var2);
                            c cVar4 = this.j;
                            if (cVar4 != null) {
                                this.c = a0Var2;
                                z2 = true;
                                cVar2 = cVar4;
                                break;
                            }
                            i6++;
                        }
                    }
                    if (!z2) {
                        if (a0Var == null) {
                            a0Var = this.f5921b.c();
                        }
                        this.c = a0Var;
                        this.i = 0;
                        cVar2 = new c(this.d, a0Var);
                        a(cVar2, false);
                    }
                } else {
                    throw new IOException("Canceled");
                }
            } finally {
            }
        }
        if (z2) {
            this.f.connectionAcquired(this.e, cVar2);
            return cVar2;
        }
        cVar2.a(i2, i3, i4, i5, z, this.e, this.f);
        i().a(cVar2.c());
        synchronized (this.d) {
            try {
                this.k = true;
                com.mbridge.msdk.thrid.okhttp.internal.a.a.b(this.d, cVar2);
                if (cVar2.f()) {
                    socket = com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d, this.a, this);
                    cVar2 = this.j;
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(socket);
        this.f.connectionAcquired(this.e, cVar2);
        return cVar2;
    }

    public void a(boolean z, c cVar, long j2, IOException iOException) {
        c cVar2;
        Socket a2;
        boolean z2;
        this.f.responseBodyEnd(this.e, j2);
        synchronized (this.d) {
            if (cVar != null) {
                try {
                    if (cVar == this.n) {
                        if (!z) {
                            this.j.l++;
                        }
                        cVar2 = this.j;
                        a2 = a(z, false, true);
                        if (this.j != null) {
                            cVar2 = null;
                        }
                        z2 = this.l;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            throw new IllegalStateException("expected " + this.n + " but was " + cVar);
        }
        com.mbridge.msdk.thrid.okhttp.internal.c.a(a2);
        if (cVar2 != null) {
            this.f.connectionReleased(this.e, cVar2);
        }
        if (iOException != null) {
            this.f.callFailed(this.e, com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.e, iOException));
        } else if (z2) {
            com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.e, (IOException) null);
            this.f.callEnd(this.e);
        }
    }

    private Socket a(boolean z, boolean z2, boolean z3) {
        Socket socket;
        if (o || Thread.holdsLock(this.d)) {
            if (z3) {
                this.n = null;
            }
            if (z2) {
                this.l = true;
            }
            c cVar = this.j;
            if (cVar == null) {
                return null;
            }
            if (z) {
                cVar.k = true;
            }
            if (this.n != null) {
                return null;
            }
            if (!this.l && !cVar.k) {
                return null;
            }
            a(cVar);
            if (this.j.n.isEmpty()) {
                this.j.o = System.nanoTime();
                if (com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.d, this.j)) {
                    socket = this.j.g();
                    this.j = null;
                    return socket;
                }
            }
            socket = null;
            this.j = null;
            return socket;
        }
        throw new AssertionError();
    }

    public void a() {
        c cVar;
        c cVar2;
        synchronized (this.d) {
            this.m = true;
            cVar = this.n;
            cVar2 = this.j;
        }
        if (cVar != null) {
            cVar.cancel();
        } else if (cVar2 != null) {
            cVar2.d();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x0053 A[Catch:{ all -> 0x001d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(java.io.IOException r7) {
        /*
            r6 = this;
            com.mbridge.msdk.thrid.okhttp.h r0 = r6.d
            monitor-enter(r0)
            boolean r1 = r7 instanceof com.mbridge.msdk.thrid.okhttp.internal.http2.n     // Catch:{ all -> 0x001d }
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L_0x0026
            com.mbridge.msdk.thrid.okhttp.internal.http2.n r7 = (com.mbridge.msdk.thrid.okhttp.internal.http2.n) r7     // Catch:{ all -> 0x001d }
            com.mbridge.msdk.thrid.okhttp.internal.http2.b r7 = r7.a     // Catch:{ all -> 0x001d }
            com.mbridge.msdk.thrid.okhttp.internal.http2.b r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.REFUSED_STREAM     // Catch:{ all -> 0x001d }
            if (r7 != r1) goto L_0x001f
            int r7 = r6.i     // Catch:{ all -> 0x001d }
            int r7 = r7 + r3
            r6.i = r7     // Catch:{ all -> 0x001d }
            if (r7 <= r3) goto L_0x0048
            r6.c = r2     // Catch:{ all -> 0x001d }
        L_0x001b:
            r7 = r3
            goto L_0x0049
        L_0x001d:
            r7 = move-exception
            goto L_0x0067
        L_0x001f:
            com.mbridge.msdk.thrid.okhttp.internal.http2.b r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.b.CANCEL     // Catch:{ all -> 0x001d }
            if (r7 == r1) goto L_0x0048
            r6.c = r2     // Catch:{ all -> 0x001d }
            goto L_0x001b
        L_0x0026:
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r1 = r6.j     // Catch:{ all -> 0x001d }
            if (r1 == 0) goto L_0x0048
            boolean r1 = r1.f()     // Catch:{ all -> 0x001d }
            if (r1 == 0) goto L_0x0034
            boolean r1 = r7 instanceof com.mbridge.msdk.thrid.okhttp.internal.http2.a     // Catch:{ all -> 0x001d }
            if (r1 == 0) goto L_0x0048
        L_0x0034:
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r1 = r6.j     // Catch:{ all -> 0x001d }
            int r1 = r1.l     // Catch:{ all -> 0x001d }
            if (r1 != 0) goto L_0x001b
            com.mbridge.msdk.thrid.okhttp.a0 r1 = r6.c     // Catch:{ all -> 0x001d }
            if (r1 == 0) goto L_0x0045
            if (r7 == 0) goto L_0x0045
            com.mbridge.msdk.thrid.okhttp.internal.connection.f r5 = r6.h     // Catch:{ all -> 0x001d }
            r5.a((com.mbridge.msdk.thrid.okhttp.a0) r1, (java.io.IOException) r7)     // Catch:{ all -> 0x001d }
        L_0x0045:
            r6.c = r2     // Catch:{ all -> 0x001d }
            goto L_0x001b
        L_0x0048:
            r7 = r4
        L_0x0049:
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r1 = r6.j     // Catch:{ all -> 0x001d }
            java.net.Socket r7 = r6.a((boolean) r7, (boolean) r4, (boolean) r3)     // Catch:{ all -> 0x001d }
            com.mbridge.msdk.thrid.okhttp.internal.connection.c r3 = r6.j     // Catch:{ all -> 0x001d }
            if (r3 != 0) goto L_0x0059
            boolean r3 = r6.k     // Catch:{ all -> 0x001d }
            if (r3 != 0) goto L_0x0058
            goto L_0x0059
        L_0x0058:
            r2 = r1
        L_0x0059:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            com.mbridge.msdk.thrid.okhttp.internal.c.a((java.net.Socket) r7)
            if (r2 == 0) goto L_0x0066
            com.mbridge.msdk.thrid.okhttp.n r7 = r6.f
            com.mbridge.msdk.thrid.okhttp.d r0 = r6.e
            r7.connectionReleased(r0, r2)
        L_0x0066:
            return
        L_0x0067:
            monitor-exit(r0)     // Catch:{ all -> 0x001d }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.connection.g.a(java.io.IOException):void");
    }

    public void a(c cVar, boolean z) {
        if (!o && !Thread.holdsLock(this.d)) {
            throw new AssertionError();
        } else if (this.j == null) {
            this.j = cVar;
            this.k = z;
            cVar.n.add(new a(this, this.g));
        } else {
            throw new IllegalStateException();
        }
    }

    private void a(c cVar) {
        int size = cVar.n.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (cVar.n.get(i2).get() == this) {
                cVar.n.remove(i2);
                return;
            }
        }
        throw new IllegalStateException();
    }
}
