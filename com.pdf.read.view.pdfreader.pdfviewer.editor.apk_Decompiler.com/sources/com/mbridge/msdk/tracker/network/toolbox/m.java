package com.mbridge.msdk.tracker.network.toolbox;

import com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier;
import com.mbridge.msdk.thrid.okhttp.h;
import com.mbridge.msdk.thrid.okhttp.internal.c;
import com.mbridge.msdk.thrid.okhttp.l;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.s;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.u;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.x;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import com.mbridge.msdk.tracker.network.g;
import com.mbridge.msdk.tracker.network.p;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;

public class m extends a {
    private final t a = a();

    private static x a(com.mbridge.msdk.tracker.network.t tVar) {
        byte[] b2;
        if (tVar == null || (b2 = tVar.b()) == null) {
            return null;
        }
        return x.a((s) null, b2);
    }

    public g a(com.mbridge.msdk.tracker.network.t<?> tVar, Map<String, String> map) throws IOException {
        p h = tVar.h();
        if (this.a != null) {
            int q = tVar.q() <= 0 ? 30000 : tVar.q();
            long r = tVar.r();
            String a2 = tVar.g() == 0 ? d.a(tVar.t(), tVar) : tVar.t();
            if (h != null) {
                h.f(a2);
                long j = (long) q;
                h.e(j);
                h.f(j);
                h.j(j);
                h.a(tVar.n());
            }
            a(tVar, h);
            ArrayList arrayList = new ArrayList();
            arrayList.add(u.HTTP_1_1);
            arrayList.add(u.HTTP_2);
            t.b a3 = this.a.s().a((List<u>) arrayList).a((HostnameVerifier) new MBridgeHostnameVerifier(a2));
            long j2 = (long) q;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            t.b a4 = a3.d(j2, timeUnit).b(j2, timeUnit).a(h == null ? com.mbridge.msdk.thrid.okhttp.m.a : new j(h.H(), h.b(), h)).e(j2, timeUnit).a(Math.max(r, 0), timeUnit);
            a(h, a4);
            w.a aVar = new w.a();
            for (Map.Entry next : tVar.f().entrySet()) {
                aVar.a((String) next.getKey(), (String) next.getValue());
            }
            aVar.a("Connection", "close");
            a(aVar, tVar);
            y d = a4.a().a(aVar.b(a2).a()).d();
            com.mbridge.msdk.thrid.okhttp.p m = d.m();
            ArrayList arrayList2 = new ArrayList();
            int b2 = m.b();
            for (int i = 0; i < b2; i++) {
                String a5 = m.a(i);
                String b3 = m.b(i);
                if (a5 != null) {
                    arrayList2.add(new g(a5, b3));
                }
            }
            z d2 = d.d();
            if (d2 == null) {
                return new g(d.k(), arrayList2);
            }
            return new g(d.k(), arrayList2, a(d2), d2.d());
        }
        throw new IOException("okhttp client is null");
    }

    private static void a(p pVar, t.b bVar) {
        if (pVar != null && bVar != null) {
            try {
                bVar.a((n) new OKHTTPEventListener(pVar));
            } catch (Exception unused) {
            }
        }
    }

    private static void a(com.mbridge.msdk.tracker.network.t<?> tVar, p pVar) {
        if (pVar != null && tVar != null) {
            try {
                pVar.g(tVar.m());
            } catch (Exception unused) {
            }
        }
    }

    private int a(z zVar) {
        if (zVar == null) {
            return 0;
        }
        if (zVar.h() > 2147483647L) {
            return -1;
        }
        return (int) zVar.h();
    }

    private t a() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        l lVar = new l(new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, timeUnit, new SynchronousQueue(), c.a("OkHttp Dispatcher", false)));
        lVar.b(50);
        lVar.a(256);
        t.b bVar = new t.b();
        bVar.d(30, timeUnit);
        bVar.b(30, timeUnit);
        bVar.e(30, timeUnit);
        bVar.a(true);
        bVar.a(new h(32, 5, TimeUnit.MINUTES));
        bVar.a(lVar);
        return bVar.a();
    }

    private static void a(w.a aVar, com.mbridge.msdk.tracker.network.t<?> tVar) throws IOException {
        switch (tVar.g()) {
            case 0:
                aVar.c();
                return;
            case 1:
                x a2 = a((com.mbridge.msdk.tracker.network.t) tVar);
                if (a2 != null) {
                    aVar.c(a2);
                    return;
                }
                throw new IOException("can't create request body for post");
            case 2:
                x a3 = a((com.mbridge.msdk.tracker.network.t) tVar);
                if (a3 != null) {
                    aVar.d(a3);
                    return;
                }
                throw new IOException("can't create request body for put");
            case 3:
                aVar.b();
                return;
            case 4:
                aVar.d();
                return;
            case 5:
                aVar.a("OPTIONS", (x) null);
                return;
            case 6:
                aVar.a("TRACE", (x) null);
                return;
            case 7:
                x a4 = a((com.mbridge.msdk.tracker.network.t) tVar);
                if (a4 != null) {
                    aVar.b(a4);
                    return;
                }
                throw new IOException("can't create request body for patch");
            default:
                throw new IllegalStateException("Unknown method type.");
        }
    }
}
