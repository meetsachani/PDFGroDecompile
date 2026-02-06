package com.mbridge.msdk.thrid.okhttp.internal.http1;

import com.ironsource.dc;
import com.mbridge.msdk.thrid.okhttp.internal.http.h;
import com.mbridge.msdk.thrid.okhttp.internal.http.k;
import com.mbridge.msdk.thrid.okhttp.p;
import com.mbridge.msdk.thrid.okhttp.q;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import com.mbridge.msdk.thrid.okio.i;
import com.mbridge.msdk.thrid.okio.l;
import com.mbridge.msdk.thrid.okio.r;
import com.mbridge.msdk.thrid.okio.s;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class a implements com.mbridge.msdk.thrid.okhttp.internal.http.c {
    final t a;

    /* renamed from: b  reason: collision with root package name */
    final com.mbridge.msdk.thrid.okhttp.internal.connection.g f5929b;
    final com.mbridge.msdk.thrid.okio.e c;
    final com.mbridge.msdk.thrid.okio.d d;
    int e = 0;
    private long f = 262144;

    public abstract class b implements s {
        protected final i a;

        /* renamed from: b  reason: collision with root package name */
        protected boolean f5930b;
        protected long c;

        private b() {
            this.a = new i(a.this.c.b());
            this.c = 0;
        }

        public final void a(boolean z, IOException iOException) throws IOException {
            a aVar = a.this;
            int i = aVar.e;
            if (i != 6) {
                if (i == 5) {
                    aVar.a(this.a);
                    a aVar2 = a.this;
                    aVar2.e = 6;
                    com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = aVar2.f5929b;
                    if (gVar != null) {
                        gVar.a(!z, aVar2, this.c, iOException);
                        return;
                    }
                    return;
                }
                throw new IllegalStateException("state: " + a.this.e);
            }
        }

        public com.mbridge.msdk.thrid.okio.t b() {
            return this.a;
        }

        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            try {
                long b2 = a.this.c.b(cVar, j);
                if (b2 > 0) {
                    this.c += b2;
                }
                return b2;
            } catch (IOException e) {
                a(false, e);
                throw e;
            }
        }
    }

    public final class c implements r {
        private final i a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f5931b;

        public c() {
            this.a = new i(a.this.d.b());
        }

        public void a(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (this.f5931b) {
                throw new IllegalStateException("closed");
            } else if (j != 0) {
                a.this.d.a(j);
                a.this.d.a("\r\n");
                a.this.d.a(cVar, j);
                a.this.d.a("\r\n");
            }
        }

        public com.mbridge.msdk.thrid.okio.t b() {
            return this.a;
        }

        public synchronized void close() throws IOException {
            if (!this.f5931b) {
                this.f5931b = true;
                a.this.d.a("0\r\n\r\n");
                a.this.a(this.a);
                a.this.e = 3;
            }
        }

        public synchronized void flush() throws IOException {
            if (!this.f5931b) {
                a.this.d.flush();
            }
        }
    }

    public class d extends b {
        private final q e;
        private long f = -1;
        private boolean g = true;

        public d(q qVar) {
            super();
            this.e = qVar;
        }

        private void d() throws IOException {
            if (this.f != -1) {
                a.this.c.c();
            }
            try {
                this.f = a.this.c.i();
                String trim = a.this.c.c().trim();
                if (this.f < 0 || (!trim.isEmpty() && !trim.startsWith(";"))) {
                    throw new ProtocolException("expected chunk size and optional extensions but was \"" + this.f + trim + "\"");
                } else if (this.f == 0) {
                    this.g = false;
                    com.mbridge.msdk.thrid.okhttp.internal.http.e.a(a.this.a.i(), this.e, a.this.f());
                    a(true, (IOException) null);
                }
            } catch (NumberFormatException e2) {
                throw new ProtocolException(e2.getMessage());
            }
        }

        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: "));
            } else if (this.f5930b) {
                throw new IllegalStateException("closed");
            } else if (!this.g) {
                return -1;
            } else {
                long j2 = this.f;
                if (j2 == 0 || j2 == -1) {
                    d();
                    if (!this.g) {
                        return -1;
                    }
                }
                long b2 = super.b(cVar, Math.min(j, this.f));
                if (b2 != -1) {
                    this.f -= b2;
                    return b2;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            }
        }

        public void close() throws IOException {
            if (!this.f5930b) {
                if (this.g && !com.mbridge.msdk.thrid.okhttp.internal.c.a((s) this, 100, TimeUnit.MILLISECONDS)) {
                    a(false, (IOException) null);
                }
                this.f5930b = true;
            }
        }
    }

    public final class e implements r {
        private final i a;

        /* renamed from: b  reason: collision with root package name */
        private boolean f5932b;
        private long c;

        public e(long j) {
            this.a = new i(a.this.d.b());
            this.c = j;
        }

        public void a(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (!this.f5932b) {
                com.mbridge.msdk.thrid.okhttp.internal.c.a(cVar.size(), 0, j);
                if (j <= this.c) {
                    a.this.d.a(cVar, j);
                    this.c -= j;
                    return;
                }
                throw new ProtocolException("expected " + this.c + " bytes but received " + j);
            }
            throw new IllegalStateException("closed");
        }

        public com.mbridge.msdk.thrid.okio.t b() {
            return this.a;
        }

        public void close() throws IOException {
            if (!this.f5932b) {
                this.f5932b = true;
                if (this.c <= 0) {
                    a.this.a(this.a);
                    a.this.e = 3;
                    return;
                }
                throw new ProtocolException("unexpected end of stream");
            }
        }

        public void flush() throws IOException {
            if (!this.f5932b) {
                a.this.d.flush();
            }
        }
    }

    public class f extends b {
        private long e;

        public f(long j) throws IOException {
            super();
            this.e = j;
            if (j == 0) {
                a(true, (IOException) null);
            }
        }

        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: "));
            } else if (!this.f5930b) {
                long j2 = this.e;
                if (j2 == 0) {
                    return -1;
                }
                long b2 = super.b(cVar, Math.min(j2, j));
                if (b2 != -1) {
                    long j3 = this.e - b2;
                    this.e = j3;
                    if (j3 == 0) {
                        a(true, (IOException) null);
                    }
                    return b2;
                }
                ProtocolException protocolException = new ProtocolException("unexpected end of stream");
                a(false, protocolException);
                throw protocolException;
            } else {
                throw new IllegalStateException("closed");
            }
        }

        public void close() throws IOException {
            if (!this.f5930b) {
                if (this.e != 0 && !com.mbridge.msdk.thrid.okhttp.internal.c.a((s) this, 100, TimeUnit.MILLISECONDS)) {
                    a(false, (IOException) null);
                }
                this.f5930b = true;
            }
        }
    }

    public class g extends b {
        private boolean e;

        public g() {
            super();
        }

        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException(OooOOO0.BsUTWEAMAI(j, "byteCount < 0: "));
            } else if (this.f5930b) {
                throw new IllegalStateException("closed");
            } else if (this.e) {
                return -1;
            } else {
                long b2 = super.b(cVar, j);
                if (b2 != -1) {
                    return b2;
                }
                this.e = true;
                a(true, (IOException) null);
                return -1;
            }
        }

        public void close() throws IOException {
            if (!this.f5930b) {
                if (!this.e) {
                    a(false, (IOException) null);
                }
                this.f5930b = true;
            }
        }
    }

    public a(t tVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, com.mbridge.msdk.thrid.okio.e eVar, com.mbridge.msdk.thrid.okio.d dVar) {
        this.a = tVar;
        this.f5929b = gVar;
        this.c = eVar;
        this.d = dVar;
    }

    private String e() throws IOException {
        String d2 = this.c.d(this.f);
        this.f -= (long) d2.length();
        return d2;
    }

    public r a(w wVar, long j) {
        if ("chunked".equalsIgnoreCase(wVar.a("Transfer-Encoding"))) {
            return c();
        }
        if (j != -1) {
            return a(j);
        }
        throw new IllegalStateException("Cannot stream a request body without chunked encoding or a known content length!");
    }

    public void b() throws IOException {
        this.d.flush();
    }

    public r c() {
        if (this.e == 1) {
            this.e = 2;
            return new c();
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public void cancel() {
        com.mbridge.msdk.thrid.okhttp.internal.connection.c c2 = this.f5929b.c();
        if (c2 != null) {
            c2.d();
        }
    }

    public s d() throws IOException {
        if (this.e == 4) {
            com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = this.f5929b;
            if (gVar != null) {
                this.e = 5;
                gVar.e();
                return new g();
            }
            throw new IllegalStateException("streamAllocation == null");
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public p f() throws IOException {
        p.a aVar = new p.a();
        while (true) {
            String e2 = e();
            if (e2.length() == 0) {
                return aVar.a();
            }
            com.mbridge.msdk.thrid.okhttp.internal.a.a.a(aVar, e2);
        }
    }

    public s b(long j) throws IOException {
        if (this.e == 4) {
            this.e = 5;
            return new f(j);
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public void a(w wVar) throws IOException {
        a(wVar.c(), com.mbridge.msdk.thrid.okhttp.internal.http.i.a(wVar, this.f5929b.c().c().b().type()));
    }

    public z a(y yVar) throws IOException {
        com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar = this.f5929b;
        gVar.f.responseBodyStart(gVar.e);
        String b2 = yVar.b(dc.K);
        if (!com.mbridge.msdk.thrid.okhttp.internal.http.e.b(yVar)) {
            return new h(b2, 0, l.a(b(0)));
        }
        if ("chunked".equalsIgnoreCase(yVar.b("Transfer-Encoding"))) {
            return new h(b2, -1, l.a(a(yVar.r().g())));
        }
        long a2 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(yVar);
        if (a2 != -1) {
            return new h(b2, a2, l.a(b(a2)));
        }
        return new h(b2, -1, l.a(d()));
    }

    public void a() throws IOException {
        this.d.flush();
    }

    public void a(p pVar, String str) throws IOException {
        if (this.e == 0) {
            this.d.a(str).a("\r\n");
            int b2 = pVar.b();
            for (int i = 0; i < b2; i++) {
                this.d.a(pVar.a(i)).a(": ").a(pVar.b(i)).a("\r\n");
            }
            this.d.a("\r\n");
            this.e = 1;
            return;
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public y.a a(boolean z) throws IOException {
        int i = this.e;
        if (i == 1 || i == 3) {
            try {
                k a2 = k.a(e());
                y.a a3 = new y.a().a(a2.a).a(a2.f5928b).a(a2.c).a(f());
                if (z && a2.f5928b == 100) {
                    return null;
                }
                if (a2.f5928b == 100) {
                    this.e = 3;
                    return a3;
                }
                this.e = 4;
                return a3;
            } catch (EOFException e2) {
                IOException iOException = new IOException("unexpected end of stream on " + this.f5929b);
                iOException.initCause(e2);
                throw iOException;
            }
        } else {
            throw new IllegalStateException("state: " + this.e);
        }
    }

    public r a(long j) {
        if (this.e == 1) {
            this.e = 2;
            return new e(j);
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public s a(q qVar) throws IOException {
        if (this.e == 4) {
            this.e = 5;
            return new d(qVar);
        }
        throw new IllegalStateException("state: " + this.e);
    }

    public void a(i iVar) {
        com.mbridge.msdk.thrid.okio.t g2 = iVar.g();
        iVar.a(com.mbridge.msdk.thrid.okio.t.d);
        g2.a();
        g2.b();
    }
}
