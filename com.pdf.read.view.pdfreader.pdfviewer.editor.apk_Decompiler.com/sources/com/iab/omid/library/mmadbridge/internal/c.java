package com.iab.omid.library.mmadbridge.internal;

import com.iab.omid.library.mmadbridge.adsession.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;

public class c {
    private static c c = new c();
    private final ArrayList<a> a = new ArrayList<>();

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<a> f4267b = new ArrayList<>();

    private c() {
    }

    public static c c() {
        return c;
    }

    public Collection<a> a() {
        return Collections.unmodifiableCollection(this.f4267b);
    }

    public Collection<a> b() {
        return Collections.unmodifiableCollection(this.a);
    }

    public boolean d() {
        return this.f4267b.size() > 0;
    }

    public void a(a aVar) {
        this.a.add(aVar);
    }

    public void b(a aVar) {
        boolean d = d();
        this.a.remove(aVar);
        this.f4267b.remove(aVar);
        if (d && !d()) {
            i.c().e();
        }
    }

    public void c(a aVar) {
        boolean d = d();
        this.f4267b.add(aVar);
        if (!d) {
            i.c().d();
        }
    }
}
