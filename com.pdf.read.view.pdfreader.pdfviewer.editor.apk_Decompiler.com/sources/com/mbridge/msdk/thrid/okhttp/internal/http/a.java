package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.ironsource.dc;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.thrid.okhttp.internal.c;
import com.mbridge.msdk.thrid.okhttp.internal.d;
import com.mbridge.msdk.thrid.okhttp.j;
import com.mbridge.msdk.thrid.okhttp.k;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.x;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import com.mbridge.msdk.thrid.okio.l;
import com.mbridge.msdk.thrid.okio.s;
import java.io.IOException;
import java.util.List;

public final class a implements r {
    private final k a;

    public a(k kVar) {
        this.a = kVar;
    }

    public y a(r.a aVar) throws IOException {
        w d = aVar.d();
        w.a f = d.f();
        x a2 = d.a();
        if (a2 != null) {
            a2.b();
            long a3 = a2.a();
            if (a3 != -1) {
                f.b("Content-Length", Long.toString(a3));
                f.a("Transfer-Encoding");
            } else {
                f.b("Transfer-Encoding", "chunked");
                f.a("Content-Length");
            }
        }
        boolean z = false;
        if (d.a("Host") == null) {
            f.b("Host", c.a(d.g(), false));
        }
        if (d.a("Connection") == null) {
            f.b("Connection", "Keep-Alive");
        }
        if (d.a("Accept-Encoding") == null && d.a(Command.HTTP_HEADER_RANGE) == null) {
            f.b("Accept-Encoding", "gzip");
            z = true;
        }
        List<j> a4 = this.a.a(d.g());
        if (!a4.isEmpty()) {
            f.b("Cookie", a(a4));
        }
        if (d.a(Command.HTTP_HEADER_USER_AGENT) == null) {
            f.b(Command.HTTP_HEADER_USER_AGENT, d.a());
        }
        y a5 = aVar.a(f.a());
        e.a(this.a, d.g(), a5.m());
        y.a a6 = a5.o().a(d);
        if (z && "gzip".equalsIgnoreCase(a5.b("Content-Encoding")) && e.b(a5)) {
            com.mbridge.msdk.thrid.okio.j jVar = new com.mbridge.msdk.thrid.okio.j(a5.d().k());
            a6.a(a5.m().a().b("Content-Encoding").b("Content-Length").a());
            a6.a((z) new h(a5.b(dc.K), -1, l.a((s) jVar)));
        }
        return a6.a();
    }

    private String a(List<j> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            j jVar = list.get(i);
            sb.append(jVar.a());
            sb.append(dc.T);
            sb.append(jVar.b());
        }
        return sb.toString();
    }
}
