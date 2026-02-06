package com.iab.omid.library.ironsrc.internal;

import com.iab.omid.library.ironsrc.adsession.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class c {
    private static c c = new c();
    private final ArrayList<a> a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<a> f4241b = new ArrayList<>();

    private c() {
    }

    public static c c() {
        return c;
    }

    public Collection<a> a() {
        return Collections.unmodifiableCollection(this.f4241b);
    }

    public Collection<a> b() {
        return Collections.unmodifiableCollection(this.a);
    }

    public boolean d() {
        return this.f4241b.size() > 0;
    }

    public void a(a aVar) {
        this.a.add(aVar);
    }

    public void b(a aVar) {
        boolean d = d();
        this.a.remove(aVar);
        this.f4241b.remove(aVar);
        if (d && !d()) {
            i.c().e();
        }
    }

    public void c(a aVar) {
        boolean d = d();
        this.f4241b.add(aVar);
        if (!d) {
            i.c().d();
        }
    }
}
