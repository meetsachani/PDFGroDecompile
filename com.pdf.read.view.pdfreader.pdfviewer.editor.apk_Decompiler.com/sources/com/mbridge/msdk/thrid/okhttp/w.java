package com.mbridge.msdk.thrid.okhttp;

import com.ironsource.ko;
import com.mbridge.msdk.thrid.okhttp.internal.c;
import com.mbridge.msdk.thrid.okhttp.internal.http.f;
import com.mbridge.msdk.thrid.okhttp.p;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3038OoooO;

public final class w {
    final q a;

    /* renamed from: b  reason: collision with root package name */
    final String f5982b;
    final p c;
    final x d;
    final Map<Class<?>, Object> e;
    private volatile c f;

    public static class a {
        q a;

        /* renamed from: b  reason: collision with root package name */
        String f5983b;
        p.a c;
        x d;
        Map<Class<?>, Object> e;

        public a() {
            this.e = Collections.emptyMap();
            this.f5983b = ko.a;
            this.c = new p.a();
        }

        public a a(q qVar) {
            if (qVar != null) {
                this.a = qVar;
                return this;
            }
            throw new NullPointerException("url == null");
        }

        public a b(String str) {
            if (str != null) {
                if (str.regionMatches(true, 0, "ws:", 0, 3)) {
                    str = "http:" + str.substring(3);
                } else if (str.regionMatches(true, 0, "wss:", 0, 4)) {
                    str = "https:" + str.substring(4);
                }
                return a(q.b(str));
            }
            throw new NullPointerException("url == null");
        }

        public a c() {
            return a(ko.a, (x) null);
        }

        public a d() {
            return a("HEAD", (x) null);
        }

        public a c(x xVar) {
            return a(ko.f4878b, xVar);
        }

        public a d(x xVar) {
            return a("PUT", xVar);
        }

        public a a(String str, String str2) {
            this.c.a(str, str2);
            return this;
        }

        public a a(String str) {
            this.c.b(str);
            return this;
        }

        public a(w wVar) {
            this.e = Collections.emptyMap();
            this.a = wVar.a;
            this.f5983b = wVar.f5982b;
            this.d = wVar.d;
            this.e = wVar.e.isEmpty() ? Collections.emptyMap() : new LinkedHashMap<>(wVar.e);
            this.c = wVar.c.a();
        }

        public a a(p pVar) {
            this.c = pVar.a();
            return this;
        }

        public a a(c cVar) {
            String cVar2 = cVar.toString();
            if (cVar2.isEmpty()) {
                return a("Cache-Control");
            }
            return b("Cache-Control", cVar2);
        }

        public a b(String str, String str2) {
            this.c.c(str, str2);
            return this;
        }

        public a b() {
            return a(c.d);
        }

        public a a(x xVar) {
            return a("DELETE", xVar);
        }

        public a b(x xVar) {
            return a("PATCH", xVar);
        }

        public a a(String str, x xVar) {
            if (str == null) {
                throw new NullPointerException("method == null");
            } else if (str.length() == 0) {
                throw new IllegalArgumentException("method.length() == 0");
            } else if (xVar != null && !f.a(str)) {
                throw new IllegalArgumentException(OooOOO0.OooO00o("method ", str, " must not have a request body."));
            } else if (xVar != null || !f.d(str)) {
                this.f5983b = str;
                this.d = xVar;
                return this;
            } else {
                throw new IllegalArgumentException(OooOOO0.OooO00o("method ", str, " must have a request body."));
            }
        }

        public w a() {
            if (this.a != null) {
                return new w(this);
            }
            throw new IllegalStateException("url == null");
        }
    }

    public w(a aVar) {
        this.a = aVar.a;
        this.f5982b = aVar.f5983b;
        this.c = aVar.c.a();
        this.d = aVar.d;
        this.e = c.a(aVar.e);
    }

    public String a(String str) {
        return this.c.b(str);
    }

    public c b() {
        c cVar = this.f;
        if (cVar != null) {
            return cVar;
        }
        c a2 = c.a(this.c);
        this.f = a2;
        return a2;
    }

    public p c() {
        return this.c;
    }

    public boolean d() {
        return this.a.h();
    }

    public String e() {
        return this.f5982b;
    }

    public a f() {
        return new a(this);
    }

    public q g() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.f5982b);
        sb.append(", url=");
        sb.append(this.a);
        sb.append(", tags=");
        return C3038OoooO.OooO0oO(sb, this.e, '}');
    }

    public x a() {
        return this.d;
    }
}
