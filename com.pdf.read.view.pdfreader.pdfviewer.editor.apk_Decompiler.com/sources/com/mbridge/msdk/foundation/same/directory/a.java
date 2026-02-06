package com.mbridge.msdk.foundation.same.directory;

import java.util.ArrayList;
import java.util.List;

public class a {
    private List<a> a;

    /* renamed from: b  reason: collision with root package name */
    private String f5567b;
    private a c;
    private c d;

    public void a(c cVar, String str) {
        a aVar = new a();
        aVar.a(cVar);
        aVar.a(str);
        a(aVar);
    }

    public String b() {
        return this.f5567b;
    }

    public a c() {
        return this.c;
    }

    public c d() {
        return this.d;
    }

    public void b(a aVar) {
        this.c = aVar;
    }

    public void a(a aVar) {
        if (this.a == null) {
            this.a = new ArrayList();
        }
        aVar.b(this);
        this.a.add(aVar);
    }

    public void a(List<a> list) {
        if (list != null && list.size() != 0) {
            for (a a2 : list) {
                a(a2);
            }
        }
    }

    public List<a> a() {
        return this.a;
    }

    public void a(String str) {
        this.f5567b = str;
    }

    public void a(c cVar) {
        this.d = cVar;
    }
}
