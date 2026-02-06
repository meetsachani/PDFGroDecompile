package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.d.a;
import com.bykv.vk.openvk.preload.a.d.b;
import com.bykv.vk.openvk.preload.a.d.c;
import java.io.IOException;

public abstract class r<T> {
    public final r<T> a() {
        return new r<T>() {
            public final void a(c cVar, T t) throws IOException {
                if (t == null) {
                    cVar.h();
                } else {
                    r.this.a(cVar, t);
                }
            }

            public final T a(a aVar) throws IOException {
                if (aVar.f() != b.NULL) {
                    return r.this.a(aVar);
                }
                aVar.j();
                return null;
            }
        };
    }

    public abstract T a(a aVar) throws IOException;

    public abstract void a(c cVar, T t) throws IOException;
}
