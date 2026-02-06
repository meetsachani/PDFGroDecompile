package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.b.h;
import com.bykv.vk.openvk.preload.a.d;
import com.bykv.vk.openvk.preload.a.d.c;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;

public final class b implements s {
    private final com.bykv.vk.openvk.preload.a.b.b a;

    public b(com.bykv.vk.openvk.preload.a.b.b bVar) {
        this.a = bVar;
    }

    public final <T> r<T> a(d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        Type b2 = aVar.b();
        Class<? super T> a2 = aVar.a();
        if (!Collection.class.isAssignableFrom(a2)) {
            return null;
        }
        Type a3 = com.bykv.vk.openvk.preload.a.b.a.a(b2, (Class<?>) a2);
        return new a(dVar, a3, dVar.a(com.bykv.vk.openvk.preload.a.c.a.a(a3)), this.a.a(aVar));
    }

    public static final class a<E> extends r<Collection<E>> {
        private final r<E> a;

        /* renamed from: b  reason: collision with root package name */
        private final h<? extends Collection<E>> f3984b;

        public a(d dVar, Type type, r<E> rVar, h<? extends Collection<E>> hVar) {
            this.a = new l(dVar, rVar, type);
            this.f3984b = hVar;
        }

        public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
            Collection<Object> collection = (Collection) obj;
            if (collection == null) {
                cVar.h();
                return;
            }
            cVar.d();
            for (Object a2 : collection) {
                this.a.a(cVar, a2);
            }
            cVar.e();
        }

        public final /* synthetic */ Object a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            Collection collection = (Collection) this.f3984b.a();
            aVar.a();
            while (aVar.e()) {
                collection.add(this.a.a(aVar));
            }
            aVar.b();
            return collection;
        }
    }
}
