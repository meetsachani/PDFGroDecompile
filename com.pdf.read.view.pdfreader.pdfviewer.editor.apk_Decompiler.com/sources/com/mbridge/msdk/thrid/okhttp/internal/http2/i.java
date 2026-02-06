package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.ironsource.e4;
import com.mbridge.msdk.thrid.okhttp.internal.http2.c;
import com.mbridge.msdk.thrid.okhttp.p;
import com.mbridge.msdk.thrid.okio.e;
import com.mbridge.msdk.thrid.okio.r;
import com.mbridge.msdk.thrid.okio.s;
import com.mbridge.msdk.thrid.okio.t;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import okhttp3.internal.http2.Http2Stream;

public final class i {
    static final /* synthetic */ boolean l = true;
    long a = 0;

    /* renamed from: b  reason: collision with root package name */
    long f5958b;
    final int c;
    final g d;
    /* access modifiers changed from: private */
    public final Deque<p> e;
    private boolean f;
    private final b g;
    final a h;
    final c i;
    final c j;
    b k;

    public class c extends com.mbridge.msdk.thrid.okio.a {
        public c() {
        }

        public IOException b(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(e4.f);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        public void j() {
            i.this.c(b.CANCEL);
            i.this.d.l();
        }

        public void k() throws IOException {
            if (i()) {
                throw b((IOException) null);
            }
        }
    }

    public i(int i2, g gVar, boolean z, boolean z2, p pVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.e = arrayDeque;
        this.i = new c();
        this.j = new c();
        this.k = null;
        if (gVar != null) {
            this.c = i2;
            this.d = gVar;
            this.f5958b = (long) gVar.u.c();
            b bVar = new b((long) gVar.t.c());
            this.g = bVar;
            a aVar = new a();
            this.h = aVar;
            bVar.e = z2;
            aVar.c = z;
            if (pVar != null) {
                arrayDeque.add(pVar);
            }
            if (f() && pVar != null) {
                throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
            } else if (!f() && pVar == null) {
                throw new IllegalStateException("remotely-initiated streams should have headers");
            }
        } else {
            throw new NullPointerException("connection == null");
        }
    }

    public int c() {
        return this.c;
    }

    public r d() {
        synchronized (this) {
            try {
                if (!this.f) {
                    if (!f()) {
                        throw new IllegalStateException("reply before requesting the sink");
                    }
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
        return this.h;
    }

    public s e() {
        return this.g;
    }

    public boolean f() {
        return this.d.a == ((this.c & 1) == 1);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0026, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized boolean g() {
        /*
            r3 = this;
            monitor-enter(r3)
            com.mbridge.msdk.thrid.okhttp.internal.http2.b r0 = r3.k     // Catch:{ all -> 0x0013 }
            r1 = 0
            if (r0 == 0) goto L_0x0008
            monitor-exit(r3)
            return r1
        L_0x0008:
            com.mbridge.msdk.thrid.okhttp.internal.http2.i$b r0 = r3.g     // Catch:{ all -> 0x0013 }
            boolean r2 = r0.e     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x0015
            boolean r0 = r0.d     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0025
            goto L_0x0015
        L_0x0013:
            r0 = move-exception
            goto L_0x0028
        L_0x0015:
            com.mbridge.msdk.thrid.okhttp.internal.http2.i$a r0 = r3.h     // Catch:{ all -> 0x0013 }
            boolean r2 = r0.c     // Catch:{ all -> 0x0013 }
            if (r2 != 0) goto L_0x001f
            boolean r0 = r0.f5959b     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0025
        L_0x001f:
            boolean r0 = r3.f     // Catch:{ all -> 0x0013 }
            if (r0 == 0) goto L_0x0025
            monitor-exit(r3)
            return r1
        L_0x0025:
            monitor-exit(r3)
            r0 = 1
            return r0
        L_0x0028:
            monitor-exit(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.i.g():boolean");
    }

    public t h() {
        return this.i;
    }

    public void i() {
        boolean g2;
        if (l || !Thread.holdsLock(this)) {
            synchronized (this) {
                this.g.e = true;
                g2 = g();
                notifyAll();
            }
            if (!g2) {
                this.d.c(this.c);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    /* JADX INFO: finally extract failed */
    public synchronized p j() throws IOException {
        this.i.h();
        while (this.e.isEmpty() && this.k == null) {
            try {
                k();
            } catch (Throwable th) {
                this.i.k();
                throw th;
            }
        }
        this.i.k();
        if (!this.e.isEmpty()) {
        } else {
            throw new n(this.k);
        }
        return this.e.removeFirst();
    }

    public void k() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }

    public t l() {
        return this.j;
    }

    private boolean b(b bVar) {
        if (l || !Thread.holdsLock(this)) {
            synchronized (this) {
                try {
                    if (this.k != null) {
                        return false;
                    }
                    if (this.g.e && this.h.c) {
                        return false;
                    }
                    this.k = bVar;
                    notifyAll();
                    this.d.c(this.c);
                    return true;
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        } else {
            throw new AssertionError();
        }
    }

    public void a(b bVar) throws IOException {
        if (b(bVar)) {
            this.d.b(this.c, bVar);
        }
    }

    public void c(b bVar) {
        if (b(bVar)) {
            this.d.c(this.c, bVar);
        }
    }

    public final class a implements r {
        static final /* synthetic */ boolean e = true;
        private final com.mbridge.msdk.thrid.okio.c a = new com.mbridge.msdk.thrid.okio.c();

        /* renamed from: b  reason: collision with root package name */
        boolean f5959b;
        boolean c;

        public a() {
        }

        public void a(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (e || !Thread.holdsLock(i.this)) {
                this.a.a(cVar, j);
                while (this.a.size() >= Http2Stream.EMIT_BUFFER_SIZE) {
                    a(false);
                }
                return;
            }
            throw new AssertionError();
        }

        public t b() {
            return i.this.j;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0026, code lost:
            if (r8.d.h.c != false) goto L_0x004f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x0032, code lost:
            if (r8.a.size() <= 0) goto L_0x0042;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:21:0x003c, code lost:
            if (r8.a.size() <= 0) goto L_0x004f;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x003e, code lost:
            a(true);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0042, code lost:
            r0 = r8.d;
            r0.d.a(r0.c, true, (com.mbridge.msdk.thrid.okio.c) null, 0);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:24:0x004f, code lost:
            r2 = r8.d;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x0051, code lost:
            monitor-enter(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:27:?, code lost:
            r8.f5959b = true;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:28:0x0054, code lost:
            monitor-exit(r2);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:29:0x0055, code lost:
            r8.d.d.flush();
            r8.d.a();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:30:0x0061, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void close() throws java.io.IOException {
            /*
                r8 = this;
                boolean r0 = e
                if (r0 != 0) goto L_0x0013
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this
                boolean r0 = java.lang.Thread.holdsLock(r0)
                if (r0 != 0) goto L_0x000d
                goto L_0x0013
            L_0x000d:
                java.lang.AssertionError r0 = new java.lang.AssertionError
                r0.<init>()
                throw r0
            L_0x0013:
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this
                monitor-enter(r0)
                boolean r1 = r8.f5959b     // Catch:{ all -> 0x001c }
                if (r1 == 0) goto L_0x001e
                monitor-exit(r0)     // Catch:{ all -> 0x001c }
                return
            L_0x001c:
                r1 = move-exception
                goto L_0x0065
            L_0x001e:
                monitor-exit(r0)     // Catch:{ all -> 0x001c }
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this
                com.mbridge.msdk.thrid.okhttp.internal.http2.i$a r0 = r0.h
                boolean r0 = r0.c
                r1 = 1
                if (r0 != 0) goto L_0x004f
                com.mbridge.msdk.thrid.okio.c r0 = r8.a
                long r2 = r0.size()
                r4 = 0
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 <= 0) goto L_0x0042
            L_0x0034:
                com.mbridge.msdk.thrid.okio.c r0 = r8.a
                long r2 = r0.size()
                int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r0 <= 0) goto L_0x004f
                r8.a(r1)
                goto L_0x0034
            L_0x0042:
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r2 = r0.d
                int r3 = r0.c
                r5 = 0
                r6 = 0
                r4 = 1
                r2.a((int) r3, (boolean) r4, (com.mbridge.msdk.thrid.okio.c) r5, (long) r6)
            L_0x004f:
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r2 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this
                monitor-enter(r2)
                r8.f5959b = r1     // Catch:{ all -> 0x0062 }
                monitor-exit(r2)     // Catch:{ all -> 0x0062 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r0 = r0.d
                r0.flush()
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this
                r0.a()
                return
            L_0x0062:
                r0 = move-exception
                monitor-exit(r2)     // Catch:{ all -> 0x0062 }
                throw r0
            L_0x0065:
                monitor-exit(r0)     // Catch:{ all -> 0x001c }
                throw r1
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.i.a.close():void");
        }

        public void flush() throws IOException {
            if (e || !Thread.holdsLock(i.this)) {
                synchronized (i.this) {
                    i.this.b();
                }
                while (this.a.size() > 0) {
                    a(false);
                    i.this.d.flush();
                }
                return;
            }
            throw new AssertionError();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:16:?, code lost:
            r1.j.k();
            r11.d.b();
            r9 = java.lang.Math.min(r11.d.f5958b, r11.a.size());
            r1 = r11.d;
            r1.f5958b -= r9;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void a(boolean r12) throws java.io.IOException {
            /*
                r11 = this;
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this
                monitor-enter(r0)
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this     // Catch:{ all -> 0x0079 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.i$c r1 = r1.j     // Catch:{ all -> 0x0079 }
                r1.h()     // Catch:{ all -> 0x0079 }
            L_0x000a:
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this     // Catch:{ all -> 0x0024 }
                long r2 = r1.f5958b     // Catch:{ all -> 0x0024 }
                r4 = 0
                int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                if (r2 > 0) goto L_0x0026
                boolean r2 = r11.c     // Catch:{ all -> 0x0024 }
                if (r2 != 0) goto L_0x0026
                boolean r2 = r11.f5959b     // Catch:{ all -> 0x0024 }
                if (r2 != 0) goto L_0x0026
                com.mbridge.msdk.thrid.okhttp.internal.http2.b r2 = r1.k     // Catch:{ all -> 0x0024 }
                if (r2 != 0) goto L_0x0026
                r1.k()     // Catch:{ all -> 0x0024 }
                goto L_0x000a
            L_0x0024:
                r12 = move-exception
                goto L_0x007b
            L_0x0026:
                com.mbridge.msdk.thrid.okhttp.internal.http2.i$c r1 = r1.j     // Catch:{ all -> 0x0079 }
                r1.k()     // Catch:{ all -> 0x0079 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this     // Catch:{ all -> 0x0079 }
                r1.b()     // Catch:{ all -> 0x0079 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this     // Catch:{ all -> 0x0079 }
                long r1 = r1.f5958b     // Catch:{ all -> 0x0079 }
                com.mbridge.msdk.thrid.okio.c r3 = r11.a     // Catch:{ all -> 0x0079 }
                long r3 = r3.size()     // Catch:{ all -> 0x0079 }
                long r9 = java.lang.Math.min(r1, r3)     // Catch:{ all -> 0x0079 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this     // Catch:{ all -> 0x0079 }
                long r2 = r1.f5958b     // Catch:{ all -> 0x0079 }
                long r2 = r2 - r9
                r1.f5958b = r2     // Catch:{ all -> 0x0079 }
                monitor-exit(r0)     // Catch:{ all -> 0x0079 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.i$c r0 = r1.j
                r0.h()
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this     // Catch:{ all -> 0x0060 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.g r5 = r0.d     // Catch:{ all -> 0x0060 }
                int r6 = r0.c     // Catch:{ all -> 0x0060 }
                if (r12 == 0) goto L_0x0062
                com.mbridge.msdk.thrid.okio.c r12 = r11.a     // Catch:{ all -> 0x0060 }
                long r0 = r12.size()     // Catch:{ all -> 0x0060 }
                int r12 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r12 != 0) goto L_0x0062
                r12 = 1
            L_0x005e:
                r7 = r12
                goto L_0x0064
            L_0x0060:
                r12 = move-exception
                goto L_0x0071
            L_0x0062:
                r12 = 0
                goto L_0x005e
            L_0x0064:
                com.mbridge.msdk.thrid.okio.c r8 = r11.a     // Catch:{ all -> 0x0060 }
                r5.a((int) r6, (boolean) r7, (com.mbridge.msdk.thrid.okio.c) r8, (long) r9)     // Catch:{ all -> 0x0060 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r12 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this
                com.mbridge.msdk.thrid.okhttp.internal.http2.i$c r12 = r12.j
                r12.k()
                return
            L_0x0071:
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r0 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this
                com.mbridge.msdk.thrid.okhttp.internal.http2.i$c r0 = r0.j
                r0.k()
                throw r12
            L_0x0079:
                r12 = move-exception
                goto L_0x0083
            L_0x007b:
                com.mbridge.msdk.thrid.okhttp.internal.http2.i r1 = com.mbridge.msdk.thrid.okhttp.internal.http2.i.this     // Catch:{ all -> 0x0079 }
                com.mbridge.msdk.thrid.okhttp.internal.http2.i$c r1 = r1.j     // Catch:{ all -> 0x0079 }
                r1.k()     // Catch:{ all -> 0x0079 }
                throw r12     // Catch:{ all -> 0x0079 }
            L_0x0083:
                monitor-exit(r0)     // Catch:{ all -> 0x0079 }
                throw r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.http2.i.a.a(boolean):void");
        }
    }

    public void a(List<c> list) {
        boolean g2;
        if (l || !Thread.holdsLock(this)) {
            synchronized (this) {
                this.f = true;
                this.e.add(com.mbridge.msdk.thrid.okhttp.internal.c.b(list));
                g2 = g();
                notifyAll();
            }
            if (!g2) {
                this.d.c(this.c);
                return;
            }
            return;
        }
        throw new AssertionError();
    }

    public synchronized void d(b bVar) {
        if (this.k == null) {
            this.k = bVar;
            notifyAll();
        }
    }

    public void a(e eVar, int i2) throws IOException {
        if (l || !Thread.holdsLock(this)) {
            this.g.a(eVar, (long) i2);
            return;
        }
        throw new AssertionError();
    }

    public void b() throws IOException {
        a aVar = this.h;
        if (aVar.f5959b) {
            throw new IOException("stream closed");
        } else if (aVar.c) {
            throw new IOException("stream finished");
        } else if (this.k != null) {
            throw new n(this.k);
        }
    }

    public void a() throws IOException {
        boolean z;
        boolean g2;
        if (l || !Thread.holdsLock(this)) {
            synchronized (this) {
                try {
                    b bVar = this.g;
                    if (!bVar.e && bVar.d) {
                        a aVar = this.h;
                        if (!aVar.c) {
                            if (aVar.f5959b) {
                            }
                        }
                        z = true;
                        g2 = g();
                    }
                    z = false;
                    g2 = g();
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            if (z) {
                a(b.CANCEL);
            } else if (!g2) {
                this.d.c(this.c);
            }
        } else {
            throw new AssertionError();
        }
    }

    public void a(long j2) {
        this.f5958b += j2;
        if (j2 > 0) {
            notifyAll();
        }
    }

    public final class b implements s {
        static final /* synthetic */ boolean g = true;
        private final com.mbridge.msdk.thrid.okio.c a = new com.mbridge.msdk.thrid.okio.c();

        /* renamed from: b  reason: collision with root package name */
        private final com.mbridge.msdk.thrid.okio.c f5960b = new com.mbridge.msdk.thrid.okio.c();
        private final long c;
        boolean d;
        boolean e;

        public b(long j) {
            this.c = j;
        }

        private void f(long j) {
            if (g || !Thread.holdsLock(i.this)) {
                i.this.d.g(j);
                return;
            }
            throw new AssertionError();
        }

        public void a(e eVar, long j) throws IOException {
            boolean z;
            boolean z2;
            boolean z3;
            long j2;
            if (g || !Thread.holdsLock(i.this)) {
                while (j > 0) {
                    synchronized (i.this) {
                        z = this.e;
                        z2 = false;
                        z3 = this.f5960b.size() + j > this.c;
                    }
                    if (z3) {
                        eVar.skip(j);
                        i.this.c(b.FLOW_CONTROL_ERROR);
                        return;
                    } else if (z) {
                        eVar.skip(j);
                        return;
                    } else {
                        long b2 = eVar.b(this.a, j);
                        if (b2 != -1) {
                            j -= b2;
                            synchronized (i.this) {
                                try {
                                    if (this.d) {
                                        j2 = this.a.size();
                                        this.a.k();
                                    } else {
                                        if (this.f5960b.size() == 0) {
                                            z2 = true;
                                        }
                                        this.f5960b.a((s) this.a);
                                        if (z2) {
                                            i.this.notifyAll();
                                        }
                                        j2 = 0;
                                    }
                                } catch (Throwable th) {
                                    while (true) {
                                        throw th;
                                    }
                                }
                            }
                            if (j2 > 0) {
                                f(j2);
                            }
                        } else {
                            throw new EOFException();
                        }
                    }
                }
                return;
            }
            throw new AssertionError();
        }

        /* JADX INFO: finally extract failed */
        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            b bVar;
            long b2;
            if (j >= 0) {
                while (true) {
                    synchronized (i.this) {
                        try {
                            i.this.i.h();
                            i iVar = i.this;
                            bVar = iVar.k;
                            if (bVar == null) {
                                bVar = null;
                            }
                            if (!this.d) {
                                if (!iVar.e.isEmpty()) {
                                    c.a unused = i.this.getClass();
                                }
                                if (this.f5960b.size() > 0) {
                                    com.mbridge.msdk.thrid.okio.c cVar2 = this.f5960b;
                                    b2 = cVar2.b(cVar, Math.min(j, cVar2.size()));
                                    i iVar2 = i.this;
                                    long j2 = iVar2.a + b2;
                                    iVar2.a = j2;
                                    if (bVar == null && j2 >= ((long) (iVar2.d.t.c() / 2))) {
                                        i iVar3 = i.this;
                                        iVar3.d.a(iVar3.c, iVar3.a);
                                        i.this.a = 0;
                                    }
                                } else if (this.e || bVar != null) {
                                    b2 = -1;
                                } else {
                                    i.this.k();
                                    i.this.i.k();
                                }
                            } else {
                                throw new IOException("stream closed");
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                i.this.i.k();
                if (b2 != -1) {
                    f(b2);
                    return b2;
                } else if (bVar == null) {
                    return -1;
                } else {
                    throw new n(bVar);
                }
            } else {
                throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: "));
            }
        }

        public void close() throws IOException {
            long size;
            synchronized (i.this) {
                try {
                    this.d = true;
                    size = this.f5960b.size();
                    this.f5960b.k();
                    if (!i.this.e.isEmpty()) {
                        c.a unused = i.this.getClass();
                    }
                    i.this.notifyAll();
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            if (size > 0) {
                f(size);
            }
            i.this.a();
        }

        public t b() {
            return i.this.i;
        }
    }
}
