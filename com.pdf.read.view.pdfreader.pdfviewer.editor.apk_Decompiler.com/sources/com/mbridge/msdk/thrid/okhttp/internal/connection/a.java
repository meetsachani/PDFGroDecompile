package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.ironsource.ko;
import com.mbridge.msdk.thrid.okhttp.internal.http.g;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import java.io.IOException;

public final class a implements r {
    public final t a;

    public a(t tVar) {
        this.a = tVar;
    }

    public y a(r.a aVar) throws IOException {
        g gVar = (g) aVar;
        w d = gVar.d();
        g i = gVar.i();
        return gVar.a(d, i, i.a(this.a, aVar, !d.e().equals(ko.a)), i.c());
    }
}
