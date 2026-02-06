package com.mbridge.msdk.thrid.okhttp;

import com.mbridge.msdk.thrid.okhttp.p;
import java.io.Closeable;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class y implements Closeable {
    final w a;

    /* renamed from: b  reason: collision with root package name */
    final u f5985b;
    final int c;
    final String d;
    final o e;
    final p f;
    final z g;
    final y h;
    final y i;
    final y j;
    final long k;
    final long l;
    private volatile c m;

    public static class a {
        w a;

        /* renamed from: b  reason: collision with root package name */
        u f5986b;
        int c;
        String d;
        o e;
        p.a f;
        z g;
        y h;
        y i;
        y j;
        long k;
        long l;

        public a() {
            this.c = -1;
            this.f = new p.a();
        }

        public a a(w wVar) {
            this.a = wVar;
            return this;
        }

        public a b(String str, String str2) {
            this.f.c(str, str2);
            return this;
        }

        public a c(y yVar) {
            if (yVar != null) {
                a("networkResponse", yVar);
            }
            this.h = yVar;
            return this;
        }

        public a d(y yVar) {
            if (yVar != null) {
                b(yVar);
            }
            this.j = yVar;
            return this;
        }

        private void b(y yVar) {
            if (yVar.g != null) {
                throw new IllegalArgumentException("priorResponse.body != null");
            }
        }

        public a a(u uVar) {
            this.f5986b = uVar;
            return this;
        }

        public a a(int i2) {
            this.c = i2;
            return this;
        }

        public a(y yVar) {
            this.c = -1;
            this.a = yVar.a;
            this.f5986b = yVar.f5985b;
            this.c = yVar.c;
            this.d = yVar.d;
            this.e = yVar.e;
            this.f = yVar.f.a();
            this.g = yVar.g;
            this.h = yVar.h;
            this.i = yVar.i;
            this.j = yVar.j;
            this.k = yVar.k;
            this.l = yVar.l;
        }

        public a a(String str) {
            this.d = str;
            return this;
        }

        public a b(long j2) {
            this.k = j2;
            return this;
        }

        public a a(o oVar) {
            this.e = oVar;
            return this;
        }

        public a a(String str, String str2) {
            this.f.a(str, str2);
            return this;
        }

        public a a(p pVar) {
            this.f = pVar.a();
            return this;
        }

        public a a(z zVar) {
            this.g = zVar;
            return this;
        }

        public a a(y yVar) {
            if (yVar != null) {
                a("cacheResponse", yVar);
            }
            this.i = yVar;
            return this;
        }

        private void a(String str, y yVar) {
            if (yVar.g != null) {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.OyIbF7L6XB(str, ".body != null"));
            } else if (yVar.h != null) {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.OyIbF7L6XB(str, ".networkResponse != null"));
            } else if (yVar.i != null) {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.OyIbF7L6XB(str, ".cacheResponse != null"));
            } else if (yVar.j != null) {
                throw new IllegalArgumentException(C2371HISPj7KHQ7.OyIbF7L6XB(str, ".priorResponse != null"));
            }
        }

        public a a(long j2) {
            this.l = j2;
            return this;
        }

        public y a() {
            if (this.a == null) {
                throw new IllegalStateException("request == null");
            } else if (this.f5986b == null) {
                throw new IllegalStateException("protocol == null");
            } else if (this.c < 0) {
                throw new IllegalStateException("code < 0: " + this.c);
            } else if (this.d != null) {
                return new y(this);
            } else {
                throw new IllegalStateException("message == null");
            }
        }
    }

    public y(a aVar) {
        this.a = aVar.a;
        this.f5985b = aVar.f5986b;
        this.c = aVar.c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f.a();
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.j;
        this.k = aVar.k;
        this.l = aVar.l;
    }

    public String a(String str, String str2) {
        String b2 = this.f.b(str);
        return b2 != null ? b2 : str2;
    }

    public String b(String str) {
        return a(str, (String) null);
    }

    public void close() {
        z zVar = this.g;
        if (zVar != null) {
            zVar.close();
            return;
        }
        throw new IllegalStateException("response is not eligible for a body and must not be closed");
    }

    public z d() {
        return this.g;
    }

    public c h() {
        c cVar = this.m;
        if (cVar != null) {
            return cVar;
        }
        c a2 = c.a(this.f);
        this.m = a2;
        return a2;
    }

    public int k() {
        return this.c;
    }

    public o l() {
        return this.e;
    }

    public p m() {
        return this.f;
    }

    public boolean n() {
        int i2 = this.c;
        return i2 >= 200 && i2 < 300;
    }

    public a o() {
        return new a(this);
    }

    public y p() {
        return this.j;
    }

    public long q() {
        return this.l;
    }

    public w r() {
        return this.a;
    }

    public long s() {
        return this.k;
    }

    public String toString() {
        return "Response{protocol=" + this.f5985b + ", code=" + this.c + ", message=" + this.d + ", url=" + this.a.g() + '}';
    }
}
