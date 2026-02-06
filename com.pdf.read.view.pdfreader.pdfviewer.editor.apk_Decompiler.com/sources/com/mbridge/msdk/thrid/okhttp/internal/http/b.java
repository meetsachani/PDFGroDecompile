package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okio.c;
import com.mbridge.msdk.thrid.okio.d;
import com.mbridge.msdk.thrid.okio.g;
import com.mbridge.msdk.thrid.okio.l;
import java.io.IOException;
import java.net.ProtocolException;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class b implements r {
    private final boolean a;

    public static final class a extends g {

        /* renamed from: b  reason: collision with root package name */
        long f5922b;

        public a(com.mbridge.msdk.thrid.okio.r rVar) {
            super(rVar);
        }

        public void a(c cVar, long j) throws IOException {
            super.a(cVar, j);
            this.f5922b += j;
        }
    }

    public b(boolean z) {
        this.a = z;
    }

    public y a(r.a aVar) throws IOException {
        g gVar = (g) aVar;
        c h = gVar.h();
        com.mbridge.msdk.thrid.okhttp.internal.connection.g i = gVar.i();
        com.mbridge.msdk.thrid.okhttp.internal.connection.c cVar = (com.mbridge.msdk.thrid.okhttp.internal.connection.c) gVar.f();
        w d = gVar.d();
        long currentTimeMillis = System.currentTimeMillis();
        gVar.g().requestHeadersStart(gVar.e());
        h.a(d);
        gVar.g().requestHeadersEnd(gVar.e(), d);
        y.a aVar2 = null;
        if (f.a(d.e()) && d.a() != null) {
            if ("100-continue".equalsIgnoreCase(d.a("Expect"))) {
                h.b();
                gVar.g().responseHeadersStart(gVar.e());
                aVar2 = h.a(true);
            }
            if (aVar2 == null) {
                gVar.g().requestBodyStart(gVar.e());
                a aVar3 = new a(h.a(d, d.a().a()));
                d a2 = l.a((com.mbridge.msdk.thrid.okio.r) aVar3);
                d.a().a(a2);
                a2.close();
                gVar.g().requestBodyEnd(gVar.e(), aVar3.f5922b);
            } else if (!cVar.f()) {
                i.e();
            }
        }
        h.a();
        if (aVar2 == null) {
            gVar.g().responseHeadersStart(gVar.e());
            aVar2 = h.a(false);
        }
        y a3 = aVar2.a(d).a(i.c().b()).b(currentTimeMillis).a(System.currentTimeMillis()).a();
        int k = a3.k();
        if (k == 100) {
            a3 = h.a(false).a(d).a(i.c().b()).b(currentTimeMillis).a(System.currentTimeMillis()).a();
            k = a3.k();
        }
        gVar.g().responseHeadersEnd(gVar.e(), a3);
        y a4 = (!this.a || k != 101) ? a3.o().a(h.a(a3)).a() : a3.o().a(com.mbridge.msdk.thrid.okhttp.internal.c.c).a();
        if ("close".equalsIgnoreCase(a4.r().a("Connection")) || "close".equalsIgnoreCase(a4.b("Connection"))) {
            i.e();
        }
        if ((k != 204 && k != 205) || a4.d().h() <= 0) {
            return a4;
        }
        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(k, "HTTP ", " had non-zero Content-Length: ");
        OooOO0.append(a4.d().h());
        throw new ProtocolException(OooOO0.toString());
    }
}
