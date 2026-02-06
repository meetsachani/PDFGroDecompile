package com.bykv.vk.openvk.preload.geckox.c;

import com.bykv.vk.openvk.preload.a.d;
import com.bykv.vk.openvk.preload.a.e;

public final class b {
    private static b a = new b();

    /* renamed from: b  reason: collision with root package name */
    private d f4041b;

    private b() {
        e eVar = new e();
        eVar.a(Boolean.class, new a());
        eVar.a(Boolean.TYPE, new a());
        this.f4041b = eVar.a();
    }

    public static b a() {
        return a;
    }

    public final d b() {
        return this.f4041b;
    }
}
