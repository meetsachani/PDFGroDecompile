package com.bykv.vk.openvk.preload.a.b.a;

import com.bykv.vk.openvk.preload.a.c;
import com.bykv.vk.openvk.preload.a.d;
import com.bykv.vk.openvk.preload.a.p;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class h implements s {
    private final com.bykv.vk.openvk.preload.a.b.b a;

    /* renamed from: b  reason: collision with root package name */
    private final c f3990b;
    private final com.bykv.vk.openvk.preload.a.b.c c;
    private final com.bykv.vk.openvk.preload.a.b.b.b d = com.bykv.vk.openvk.preload.a.b.b.b.a();

    public static abstract class b {
        final String a;

        /* renamed from: b  reason: collision with root package name */
        final boolean f3992b;
        final boolean c;

        public b(String str, boolean z, boolean z2) {
            this.a = str;
            this.f3992b = z;
            this.c = z2;
        }

        public abstract void a(com.bykv.vk.openvk.preload.a.d.a aVar, Object obj) throws IOException, IllegalAccessException;

        public abstract void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException, IllegalAccessException;

        public abstract boolean a(Object obj) throws IOException, IllegalAccessException;
    }

    public h(com.bykv.vk.openvk.preload.a.b.b bVar, c cVar, com.bykv.vk.openvk.preload.a.b.c cVar2) {
        this.a = bVar;
        this.f3990b = cVar;
        this.c = cVar2;
    }

    private boolean a(Field field, boolean z) {
        com.bykv.vk.openvk.preload.a.b.c cVar = this.c;
        return !cVar.a(field.getType(), z) && !cVar.a(field, z);
    }

    private List<String> a(Field field) {
        com.bykv.vk.openvk.preload.a.a.b bVar = (com.bykv.vk.openvk.preload.a.a.b) field.getAnnotation(com.bykv.vk.openvk.preload.a.a.b.class);
        if (bVar == null) {
            return Collections.singletonList(this.f3990b.a(field));
        }
        String a2 = bVar.a();
        String[] b2 = bVar.b();
        if (b2.length == 0) {
            return Collections.singletonList(a2);
        }
        ArrayList arrayList = new ArrayList(b2.length + 1);
        arrayList.add(a2);
        for (String add : b2) {
            arrayList.add(add);
        }
        return arrayList;
    }

    public static final class a<T> extends r<T> {
        private final com.bykv.vk.openvk.preload.a.b.h<T> a;

        /* renamed from: b  reason: collision with root package name */
        private final Map<String, b> f3991b;

        public a(com.bykv.vk.openvk.preload.a.b.h<T> hVar, Map<String, b> map) {
            this.a = hVar;
            this.f3991b = map;
        }

        public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            if (aVar.f() == com.bykv.vk.openvk.preload.a.d.b.NULL) {
                aVar.j();
                return null;
            }
            T a2 = this.a.a();
            try {
                aVar.c();
                while (aVar.e()) {
                    b bVar = this.f3991b.get(aVar.g());
                    if (bVar != null) {
                        if (bVar.c) {
                            bVar.a(aVar, (Object) a2);
                        }
                    }
                    aVar.n();
                }
                aVar.d();
                return a2;
            } catch (IllegalStateException e) {
                throw new p((Throwable) e);
            } catch (IllegalAccessException e2) {
                throw new AssertionError(e2);
            }
        }

        public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t) throws IOException {
            if (t == null) {
                cVar.h();
                return;
            }
            cVar.f();
            try {
                for (b next : this.f3991b.values()) {
                    if (next.a(t)) {
                        cVar.a(next.a);
                        next.a(cVar, (Object) t);
                    }
                }
                cVar.g();
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            }
        }
    }

    public final <T> r<T> a(d dVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        Class<? super T> a2 = aVar.a();
        if (!Object.class.isAssignableFrom(a2)) {
            return null;
        }
        return new a(this.a.a(aVar), a(dVar, aVar, a2));
    }

    private Map<String, b> a(d dVar, com.bykv.vk.openvk.preload.a.c.a<?> aVar, Class<?> cls) {
        com.bykv.vk.openvk.preload.a.c.a<?> aVar2;
        Class<? super Object> cls2;
        int i;
        Field[] fieldArr;
        int i2;
        boolean z;
        h hVar = this;
        d dVar2 = dVar;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (cls.isInterface()) {
            return linkedHashMap;
        }
        Type b2 = aVar.b();
        com.bykv.vk.openvk.preload.a.c.a<?> aVar3 = aVar;
        Class<? super Object> cls3 = cls;
        while (cls3 != Object.class) {
            Field[] declaredFields = cls3.getDeclaredFields();
            int length = declaredFields.length;
            boolean z2 = false;
            int i3 = 0;
            while (i3 < length) {
                Field field = declaredFields[i3];
                boolean a2 = hVar.a(field, true);
                boolean a3 = hVar.a(field, z2);
                if (a2 || a3) {
                    hVar.d.a(field);
                    Type a4 = com.bykv.vk.openvk.preload.a.b.a.a(aVar3.b(), (Class<?>) cls3, field.getGenericType());
                    List<String> a5 = hVar.a(field);
                    int size = a5.size();
                    int i4 = z2;
                    cls2 = cls3;
                    b bVar = null;
                    while (i4 < size) {
                        com.bykv.vk.openvk.preload.a.c.a<?> aVar4 = aVar3;
                        String str = a5.get(i4);
                        boolean z3 = i4 != 0 ? z2 : a2;
                        com.bykv.vk.openvk.preload.a.c.a<?> a6 = com.bykv.vk.openvk.preload.a.c.a.a(a4);
                        Class<? super Object> a7 = a6.a();
                        boolean z4 = (a7 instanceof Class) && a7.isPrimitive();
                        com.bykv.vk.openvk.preload.a.a.a aVar5 = (com.bykv.vk.openvk.preload.a.a.a) field.getAnnotation(com.bykv.vk.openvk.preload.a.a.a.class);
                        r<?> a8 = aVar5 != null ? d.a(hVar.a, dVar2, a6, aVar5) : null;
                        boolean z5 = a8 != null;
                        if (a8 == null) {
                            a8 = dVar2.a(a6);
                        }
                        r<?> rVar = a8;
                        int i5 = i4;
                        int i6 = size;
                        List<String> list = a5;
                        AnonymousClass1 r0 = r1;
                        final Field field2 = field;
                        Field field3 = field;
                        final boolean z6 = z5;
                        int i7 = i3;
                        final r<?> rVar2 = rVar;
                        final d dVar3 = dVar;
                        int i8 = length;
                        final com.bykv.vk.openvk.preload.a.c.a<?> aVar6 = a6;
                        Field[] fieldArr2 = declaredFields;
                        final boolean z7 = z4;
                        AnonymousClass1 r1 = new b(str, z3, a3) {
                            public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, Object obj) throws IOException, IllegalAccessException {
                                r rVar;
                                Object obj2 = field2.get(obj);
                                if (z6) {
                                    rVar = rVar2;
                                } else {
                                    rVar = new l(dVar3, rVar2, aVar6.b());
                                }
                                rVar.a(cVar, obj2);
                            }

                            public final void a(com.bykv.vk.openvk.preload.a.d.a aVar, Object obj) throws IOException, IllegalAccessException {
                                Object a = rVar2.a(aVar);
                                if (a != null || !z7) {
                                    field2.set(obj, a);
                                }
                            }

                            public final boolean a(Object obj) throws IOException, IllegalAccessException {
                                if (this.f3992b && field2.get(obj) != obj) {
                                    return true;
                                }
                                return false;
                            }
                        };
                        b bVar2 = (b) linkedHashMap.put(str, r0);
                        if (bVar == null) {
                            bVar = bVar2;
                        }
                        i4 = i5 + 1;
                        hVar = this;
                        aVar3 = aVar4;
                        a2 = z3;
                        z2 = false;
                        length = i8;
                        declaredFields = fieldArr2;
                        size = i6;
                        a5 = list;
                        field = field3;
                        i3 = i7;
                    }
                    i = i3;
                    z = z2;
                    i2 = length;
                    fieldArr = declaredFields;
                    aVar2 = aVar3;
                    if (bVar != null) {
                        throw new IllegalArgumentException(b2 + " declares multiple JSON fields named " + bVar.a);
                    }
                } else {
                    i = i3;
                    z = z2;
                    i2 = length;
                    fieldArr = declaredFields;
                    aVar2 = aVar3;
                    cls2 = cls3;
                }
                i3 = i + 1;
                hVar = this;
                cls3 = cls2;
                aVar3 = aVar2;
                z2 = z;
                length = i2;
                declaredFields = fieldArr;
            }
            Class<? super Object> cls4 = cls3;
            aVar3 = com.bykv.vk.openvk.preload.a.c.a.a(com.bykv.vk.openvk.preload.a.b.a.a(aVar3.b(), (Class<?>) cls4, cls4.getGenericSuperclass()));
            cls3 = aVar3.a();
            hVar = this;
        }
        return linkedHashMap;
    }
}
