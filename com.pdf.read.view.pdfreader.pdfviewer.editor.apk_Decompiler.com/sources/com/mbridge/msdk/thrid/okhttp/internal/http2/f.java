package com.mbridge.msdk.thrid.okhttp.internal.http2;

import com.ironsource.dc;
import com.mbridge.msdk.thrid.okhttp.internal.connection.g;
import com.mbridge.msdk.thrid.okhttp.internal.http.c;
import com.mbridge.msdk.thrid.okhttp.internal.http.e;
import com.mbridge.msdk.thrid.okhttp.internal.http.i;
import com.mbridge.msdk.thrid.okhttp.internal.http.k;
import com.mbridge.msdk.thrid.okhttp.p;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.u;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import com.mbridge.msdk.thrid.okio.h;
import com.mbridge.msdk.thrid.okio.l;
import com.mbridge.msdk.thrid.okio.s;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import okhttp3.internal.http2.Header;

public final class f implements c {
    private static final List<String> f = com.mbridge.msdk.thrid.okhttp.internal.c.a((T[]) new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", Header.TARGET_METHOD_UTF8, Header.TARGET_PATH_UTF8, Header.TARGET_SCHEME_UTF8, Header.TARGET_AUTHORITY_UTF8});
    private static final List<String> g = com.mbridge.msdk.thrid.okhttp.internal.c.a((T[]) new String[]{"connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade"});
    private final r.a a;

    /* renamed from: b  reason: collision with root package name */
    final g f5939b;
    private final g c;
    private i d;
    private final u e;

    public class a extends h {

        /* renamed from: b  reason: collision with root package name */
        boolean f5940b = false;
        long c = 0;

        public a(s sVar) {
            super(sVar);
        }

        private void a(IOException iOException) {
            if (!this.f5940b) {
                this.f5940b = true;
                f fVar = f.this;
                fVar.f5939b.a(false, fVar, this.c, iOException);
            }
        }

        public long b(com.mbridge.msdk.thrid.okio.c cVar, long j) throws IOException {
            try {
                long b2 = d().b(cVar, j);
                if (b2 > 0) {
                    this.c += b2;
                }
                return b2;
            } catch (IOException e) {
                a(e);
                throw e;
            }
        }

        public void close() throws IOException {
            super.close();
            a((IOException) null);
        }
    }

    public f(t tVar, r.a aVar, g gVar, g gVar2) {
        this.a = aVar;
        this.f5939b = gVar;
        this.c = gVar2;
        List<u> u = tVar.u();
        u uVar = u.H2_PRIOR_KNOWLEDGE;
        this.e = !u.contains(uVar) ? u.HTTP_2 : uVar;
    }

    public com.mbridge.msdk.thrid.okio.r a(w wVar, long j) {
        return this.d.d();
    }

    public void b() throws IOException {
        this.c.flush();
    }

    public void cancel() {
        i iVar = this.d;
        if (iVar != null) {
            iVar.c(b.CANCEL);
        }
    }

    public static List<c> b(w wVar) {
        p c2 = wVar.c();
        ArrayList arrayList = new ArrayList(c2.b() + 4);
        arrayList.add(new c(c.f, wVar.e()));
        arrayList.add(new c(c.g, i.a(wVar.g())));
        String a2 = wVar.a("Host");
        if (a2 != null) {
            arrayList.add(new c(c.i, a2));
        }
        arrayList.add(new c(c.h, wVar.g().l()));
        int b2 = c2.b();
        for (int i = 0; i < b2; i++) {
            com.mbridge.msdk.thrid.okio.f c3 = com.mbridge.msdk.thrid.okio.f.c(c2.a(i).toLowerCase(Locale.US));
            if (!f.contains(c3.h())) {
                arrayList.add(new c(c3, c2.b(i)));
            }
        }
        return arrayList;
    }

    public void a(w wVar) throws IOException {
        if (this.d == null) {
            i a2 = this.c.a(b(wVar), wVar.a() != null);
            this.d = a2;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            a2.h().a((long) this.a.b(), timeUnit);
            this.d.l().a((long) this.a.c(), timeUnit);
        }
    }

    public void a() throws IOException {
        this.d.d().close();
    }

    public y.a a(boolean z) throws IOException {
        y.a a2 = a(this.d.j(), this.e);
        if (!z || com.mbridge.msdk.thrid.okhttp.internal.a.a.a(a2) != 100) {
            return a2;
        }
        return null;
    }

    public static y.a a(p pVar, u uVar) throws IOException {
        p.a aVar = new p.a();
        int b2 = pVar.b();
        k kVar = null;
        for (int i = 0; i < b2; i++) {
            String a2 = pVar.a(i);
            String b3 = pVar.b(i);
            if (a2.equals(Header.RESPONSE_STATUS_UTF8)) {
                kVar = k.a("HTTP/1.1 " + b3);
            } else if (!g.contains(a2)) {
                com.mbridge.msdk.thrid.okhttp.internal.a.a.a(aVar, a2, b3);
            }
        }
        if (kVar != null) {
            return new y.a().a(uVar).a(kVar.f5928b).a(kVar.c).a(aVar.a());
        }
        throw new ProtocolException("Expected ':status' header not present");
    }

    public z a(y yVar) throws IOException {
        g gVar = this.f5939b;
        gVar.f.responseBodyStart(gVar.e);
        return new com.mbridge.msdk.thrid.okhttp.internal.http.h(yVar.b(dc.K), e.a(yVar), l.a((s) new a(this.d.e())));
    }
}
