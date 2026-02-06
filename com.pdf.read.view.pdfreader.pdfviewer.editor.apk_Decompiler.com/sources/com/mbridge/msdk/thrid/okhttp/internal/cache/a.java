package com.mbridge.msdk.thrid.okhttp.internal.cache;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.ironsource.dc;
import com.mbridge.msdk.thrid.okhttp.internal.c;
import com.mbridge.msdk.thrid.okhttp.internal.cache.b;
import com.mbridge.msdk.thrid.okhttp.p;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.u;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import java.io.Closeable;
import java.io.IOException;

public final class a implements r {
    public a(c cVar) {
    }

    public static boolean b(String str) {
        return !"Connection".equalsIgnoreCase(str) && !"Keep-Alive".equalsIgnoreCase(str) && !"Proxy-Authenticate".equalsIgnoreCase(str) && !"Proxy-Authorization".equalsIgnoreCase(str) && !"TE".equalsIgnoreCase(str) && !"Trailers".equalsIgnoreCase(str) && !"Transfer-Encoding".equalsIgnoreCase(str) && !"Upgrade".equalsIgnoreCase(str);
    }

    public y a(r.a aVar) throws IOException {
        b c = new b.a(System.currentTimeMillis(), aVar.d(), (y) null).c();
        w wVar = c.a;
        y yVar = c.f5914b;
        if (wVar == null && yVar == null) {
            return new y.a().a(aVar.d()).a(u.HTTP_1_1).a((int) PglCryptUtils.BASE64_FAILED).a("Unsatisfiable Request (only-if-cached)").a(c.c).b(-1).a(System.currentTimeMillis()).a();
        }
        if (wVar == null) {
            return yVar.o().a(a(yVar)).a();
        }
        y a = aVar.a(wVar);
        if (yVar != null) {
            if (a.k() != 304) {
                c.a((Closeable) yVar.d());
            } else {
                yVar.o().a(a(yVar.m(), a.m())).b(a.s()).a(a.q()).a(a(yVar)).c(a(a)).a();
                a.d().close();
                throw null;
            }
        }
        return a.o().a(a(yVar)).c(a(a)).a();
    }

    private static y a(y yVar) {
        return (yVar == null || yVar.d() == null) ? yVar : yVar.o().a((z) null).a();
    }

    private static p a(p pVar, p pVar2) {
        p.a aVar = new p.a();
        int b2 = pVar.b();
        for (int i = 0; i < b2; i++) {
            String a = pVar.a(i);
            String b3 = pVar.b(i);
            if ((!"Warning".equalsIgnoreCase(a) || !b3.startsWith("1")) && (a(a) || !b(a) || pVar2.b(a) == null)) {
                com.mbridge.msdk.thrid.okhttp.internal.a.a.a(aVar, a, b3);
            }
        }
        int b4 = pVar2.b();
        for (int i2 = 0; i2 < b4; i2++) {
            String a2 = pVar2.a(i2);
            if (!a(a2) && b(a2)) {
                com.mbridge.msdk.thrid.okhttp.internal.a.a.a(aVar, a2, pVar2.b(i2));
            }
        }
        return aVar.a();
    }

    public static boolean a(String str) {
        return "Content-Length".equalsIgnoreCase(str) || "Content-Encoding".equalsIgnoreCase(str) || dc.K.equalsIgnoreCase(str);
    }
}
