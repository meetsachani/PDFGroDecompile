package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.b;
import com.bykv.vk.openvk.preload.a.b.e;
import com.bykv.vk.openvk.preload.a.b.h;
import com.bykv.vk.openvk.preload.a.d;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.p;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Map;

public final class f implements s {
    private final b a;

    public f(b bVar) {
        this.a = bVar;
    }

    public final <T> r<T> a(d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        Type b2 = aVar.b();
        if (!Map.class.isAssignableFrom(aVar.a())) {
            return null;
        }
        Type[] b3 = com.bykv.vk.openvk.preload.a.b.a.b(b2, com.bykv.vk.openvk.preload.a.b.a.b(b2));
        Type type = b3[0];
        return new a(this, dVar, b3[0], (type == Boolean.TYPE || type == Boolean.class) ? m.c : dVar.a(com.bykv.vk.openvk.preload.a.c.a.a(type)), b3[1], dVar.a(com.bykv.vk.openvk.preload.a.c.a.a(b3[1])), this.a.a(aVar));
    }

    public final class a<K, V> extends r<Map<K, V>> {
        private final r<K> a;

        /* renamed from: b  reason: collision with root package name */
        private final r<V> f3988b;
        private final h<? extends Map<K, V>> c;

        public a(f fVar, d dVar, Type type, r<K> rVar, Type type2, r<V> rVar2, h<? extends Map<K, V>> hVar) {
            this.a = new l(dVar, rVar, type);
            this.f3988b = new l(dVar, rVar2, type2);
            this.c = hVar;
        }

        public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
            Map map = (Map) obj;
            if (map == null) {
                cVar.h();
                return;
            }
            cVar.f();
            for (Map.Entry entry : map.entrySet()) {
                cVar.a(String.valueOf(entry.getKey()));
                this.f3988b.a(cVar, entry.getValue());
            }
            cVar.g();
        }

        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            com.bykv.vk.openvk.preload.a.d.b f = aVar.f();
            if (f == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            Map map = (Map) this.c.a();
            if (f == com.bykv.vk.openvk.preload.a.d.b.BEGIN_ARRAY) {
                aVar.a();
                while (aVar.e()) {
                    aVar.a();
                    K a2 = this.a.a(aVar);
                    if (map.put(a2, this.f3988b.a(aVar)) == null) {
                        aVar.b();
                    } else {
                        throw new p("duplicate key: ".concat(String.valueOf(a2)));
                    }
                }
                aVar.b();
            } else {
                aVar.c();
                while (aVar.e()) {
                    e.a.a(aVar);
                    K a3 = this.a.a(aVar);
                    if (map.put(a3, this.f3988b.a(aVar)) != null) {
                        throw new p("duplicate key: ".concat(String.valueOf(a3)));
                    }
                }
                aVar.d();
            }
            return map;
        }
    }
}
