package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.mbridge.msdk.thrid.okhttp.d;
import com.mbridge.msdk.thrid.okhttp.internal.connection.c;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import java.io.IOException;
import java.util.List;

public final class g implements r.a {
    private final List<r> a;

    /* renamed from: b  reason: collision with root package name */
    private final com.mbridge.msdk.thrid.okhttp.internal.connection.g f5925b;
    private final c c;
    private final c d;
    private final int e;
    private final w f;
    private final d g;
    private final n h;
    private final int i;
    private final int j;
    private final int k;
    private int l;

    public g(List<r> list, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, c cVar, c cVar2, int i2, w wVar, d dVar, n nVar, int i3, int i4, int i5) {
        this.a = list;
        this.d = cVar2;
        this.f5925b = gVar;
        this.c = cVar;
        this.e = i2;
        this.f = wVar;
        this.g = dVar;
        this.h = nVar;
        this.i = i3;
        this.j = i4;
        this.k = i5;
    }

    public int a() {
        return this.i;
    }

    public int b() {
        return this.j;
    }

    public int c() {
        return this.k;
    }

    public w d() {
        return this.f;
    }

    public d e() {
        return this.g;
    }

    public com.mbridge.msdk.thrid.okhttp.g f() {
        return this.d;
    }

    public n g() {
        return this.h;
    }

    public c h() {
        return this.c;
    }

    public com.mbridge.msdk.thrid.okhttp.internal.connection.g i() {
        return this.f5925b;
    }

    public y a(w wVar) throws IOException {
        return a(wVar, this.f5925b, this.c, this.d);
    }

    public y a(w wVar, com.mbridge.msdk.thrid.okhttp.internal.connection.g gVar, c cVar, c cVar2) throws IOException {
        if (this.e < this.a.size()) {
            this.l++;
            if (this.c != null && !this.d.a(wVar.g())) {
                throw new IllegalStateException("network interceptor " + this.a.get(this.e - 1) + " must retain the same host and port");
            } else if (this.c == null || this.l <= 1) {
                g gVar2 = new g(this.a, gVar, cVar, cVar2, this.e + 1, wVar, this.g, this.h, this.i, this.j, this.k);
                r rVar = this.a.get(this.e);
                y a2 = rVar.a(gVar2);
                if (cVar != null && this.e + 1 < this.a.size() && gVar2.l != 1) {
                    throw new IllegalStateException("network interceptor " + rVar + " must call proceed() exactly once");
                } else if (a2 == null) {
                    throw new NullPointerException("interceptor " + rVar + " returned null");
                } else if (a2.d() != null) {
                    return a2;
                } else {
                    throw new IllegalStateException("interceptor " + rVar + " returned a response with no body");
                }
            } else {
                throw new IllegalStateException("network interceptor " + this.a.get(this.e - 1) + " must call proceed() exactly once");
            }
        } else {
            throw new AssertionError();
        }
    }
}
