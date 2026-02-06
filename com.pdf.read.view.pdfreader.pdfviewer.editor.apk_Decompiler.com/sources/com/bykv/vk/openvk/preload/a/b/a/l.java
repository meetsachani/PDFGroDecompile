package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.a.h;
import com.bykv.vk.openvk.preload.a.d;
import com.bykv.vk.openvk.preload.a.d.a;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.r;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

final class l<T> extends r<T> {
    private final d a;

    /* renamed from: b  reason: collision with root package name */
    private final r<T> f3996b;
    private final Type c;

    public l(d dVar, r<T> rVar, Type type) {
        this.a = dVar;
        this.f3996b = rVar;
        this.c = type;
    }

    public final T a(a aVar) throws IOException {
        return this.f3996b.a(aVar);
    }

    public final void a(c cVar, T t) throws IOException {
        r<T> rVar = this.f3996b;
        Type type = this.c;
        if (t != null && (type == Object.class || (type instanceof TypeVariable) || (type instanceof Class))) {
            type = t.getClass();
        }
        if (type != this.c) {
            rVar = this.a.a(com.bykv.vk.openvk.preload.a.c.a.a(type));
            if (rVar instanceof h.a) {
                r<T> rVar2 = this.f3996b;
                if (!(rVar2 instanceof h.a)) {
                    rVar = rVar2;
                }
            }
        }
        rVar.a(cVar, t);
    }
}
