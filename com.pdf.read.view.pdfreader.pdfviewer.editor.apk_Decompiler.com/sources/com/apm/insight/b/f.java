package com.apm.insight.b;

import android.content.Context;

public class f {
    private static volatile f a;
    private static g c;

    /* renamed from: b  reason: collision with root package name */
    private final b f3160b;

    private f(Context context) {
        this.f3160b = new b(context);
        g gVar = new g();
        c = gVar;
        gVar.a();
    }

    public static f a(Context context) {
        if (a == null) {
            synchronized (f.class) {
                try {
                    if (a == null) {
                        a = new f(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return a;
    }

    public static g b() {
        return c;
    }

    public final void c() {
        this.f3160b.a();
    }

    public final void d() {
        this.f3160b.b();
    }

    public final b a() {
        return this.f3160b;
    }
}
