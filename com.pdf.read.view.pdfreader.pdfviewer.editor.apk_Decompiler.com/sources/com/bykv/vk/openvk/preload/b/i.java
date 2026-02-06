package com.bykv.vk.openvk.preload.b;

import java.util.List;

final class i implements b {
    protected e a;

    /* renamed from: b  reason: collision with root package name */
    private int f4026b;
    private List<h> c;
    private d d;

    public static final class a extends Exception {
        public a(Throwable th) {
            super(th);
        }
    }

    public i(List<h> list, int i, e eVar, d dVar) {
        this.c = list;
        this.f4026b = i;
        this.a = eVar;
        this.d = dVar;
    }

    private d c(Class cls) {
        d dVar = this.d;
        while (dVar != null && dVar.getClass() != cls) {
            dVar = dVar.a;
        }
        return dVar;
    }

    public final Object a(Object obj) throws Exception {
        d dVar = this.d;
        if (dVar != null) {
            dVar.c = obj;
            dVar.e();
        }
        if (this.f4026b >= this.c.size()) {
            return obj;
        }
        h hVar = this.c.get(this.f4026b);
        Class<? extends d> cls = hVar.a;
        d dVar2 = (d) this.a.a(cls);
        if (dVar2 != null) {
            com.bykv.vk.openvk.preload.b.b.a a2 = hVar.a();
            i iVar = new i(this.c, this.f4026b + 1, this.a, dVar2);
            dVar2.a(iVar, this.d, obj, a2, hVar.b());
            dVar2.c();
            try {
                Object a3 = dVar2.a(iVar, obj);
                dVar2.d();
                return a3;
            } catch (a e) {
                dVar2.c(e.getCause());
                throw e;
            } catch (Throwable th) {
                dVar2.b(th);
                throw new a(th);
            }
        } else {
            throw new IllegalArgumentException("interceptor == null , index = " + obj + " , class: " + cls);
        }
    }

    public final Object b(Class cls) {
        d c2 = c(cls);
        if (c2 != null) {
            return c2.c;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
    }

    public final Object a(Class cls) {
        d c2 = c(cls);
        if (c2 != null) {
            return c2.f4022b;
        }
        throw new IllegalArgumentException("can not find pre Interceptor , class:".concat(String.valueOf(cls)));
    }
}
