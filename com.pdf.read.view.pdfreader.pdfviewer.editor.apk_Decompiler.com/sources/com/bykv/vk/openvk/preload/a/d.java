package com.bykv.vk.openvk.preload.a;

import com.bykv.vk.openvk.preload.a.b.a.f;
import com.bykv.vk.openvk.preload.a.b.a.g;
import com.bykv.vk.openvk.preload.a.b.a.h;
import com.bykv.vk.openvk.preload.a.b.a.i;
import com.bykv.vk.openvk.preload.a.b.a.j;
import com.bykv.vk.openvk.preload.a.b.a.m;
import com.bykv.vk.openvk.preload.a.b.b;
import com.bykv.vk.openvk.preload.a.d.a;
import com.bykv.vk.openvk.preload.a.d.c;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;

public final class d {
    private static final com.bykv.vk.openvk.preload.a.c.a<?> a = com.bykv.vk.openvk.preload.a.c.a.a(Object.class);

    /* renamed from: b  reason: collision with root package name */
    private final ThreadLocal<Map<com.bykv.vk.openvk.preload.a.c.a<?>, a<?>>> f4016b;
    private final Map<com.bykv.vk.openvk.preload.a.c.a<?>, r<?>> c;
    private final b d;
    private final com.bykv.vk.openvk.preload.a.b.a.d e;
    private List<s> f;
    private boolean g;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public d() {
        /*
            r7 = this;
            com.bykv.vk.openvk.preload.a.b.c r1 = com.bykv.vk.openvk.preload.a.b.c.a
            com.bykv.vk.openvk.preload.a.b r2 = com.bykv.vk.openvk.preload.a.b.a
            java.util.Map r3 = java.util.Collections.emptyMap()
            com.bykv.vk.openvk.preload.a.q r5 = com.bykv.vk.openvk.preload.a.q.a
            java.util.Collections.emptyList()
            java.util.Collections.emptyList()
            java.util.List r6 = java.util.Collections.emptyList()
            r4 = 1
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.openvk.preload.a.d.<init>():void");
    }

    public static void a(double d2) {
        if (Double.isNaN(d2) || Double.isInfinite(d2)) {
            throw new IllegalArgumentException(d2 + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final String toString() {
        return "{serializeNulls:false,factories:" + this.f + ",instanceCreators:" + this.d + "}";
    }

    public static class a<T> extends r<T> {
        private r<T> a;

        public final void a(r<T> rVar) {
            if (this.a == null) {
                this.a = rVar;
                return;
            }
            throw new AssertionError();
        }

        public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
            r<T> rVar = this.a;
            if (rVar != null) {
                return rVar.a(aVar);
            }
            throw new IllegalStateException();
        }

        public final void a(c cVar, T t) throws IOException {
            r<T> rVar = this.a;
            if (rVar != null) {
                rVar.a(cVar, t);
                return;
            }
            throw new IllegalStateException();
        }
    }

    public final <T> r<T> a(com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        boolean z;
        r<T> rVar = this.c.get(aVar == null ? a : aVar);
        if (rVar != null) {
            return rVar;
        }
        Map map = this.f4016b.get();
        if (map == null) {
            map = new HashMap();
            this.f4016b.set(map);
            z = true;
        } else {
            z = false;
        }
        a aVar2 = (a) map.get(aVar);
        if (aVar2 != null) {
            return aVar2;
        }
        try {
            a aVar3 = new a();
            map.put(aVar, aVar3);
            for (s a2 : this.f) {
                r<T> a3 = a2.a(this, aVar);
                if (a3 != null) {
                    aVar3.a(a3);
                    this.c.put(aVar, a3);
                    return a3;
                }
            }
            throw new IllegalArgumentException("GSON (pangle-v3200) cannot handle ".concat(String.valueOf(aVar)));
        } finally {
            map.remove(aVar);
            if (z) {
                this.f4016b.remove();
            }
        }
    }

    public d(com.bykv.vk.openvk.preload.a.b.c cVar, c cVar2, Map<Type, f<?>> map, boolean z, q qVar, List<s> list) {
        final r rVar;
        this.f4016b = new ThreadLocal<>();
        this.c = new ConcurrentHashMap();
        b bVar = new b(map);
        this.d = bVar;
        this.g = z;
        ArrayList arrayList = new ArrayList();
        arrayList.add(m.B);
        arrayList.add(g.a);
        arrayList.add(cVar);
        arrayList.addAll(list);
        arrayList.add(m.p);
        arrayList.add(m.g);
        arrayList.add(m.d);
        arrayList.add(m.e);
        arrayList.add(m.f);
        if (qVar == q.a) {
            rVar = m.k;
        } else {
            rVar = new r<Number>() {
                public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                    Number number = (Number) obj;
                    if (number == null) {
                        cVar.h();
                    } else {
                        cVar.b(number.toString());
                    }
                }

                public final /* synthetic */ Object a(a aVar) throws IOException {
                    if (aVar.f() != com.bykv.vk.openvk.preload.a.d.b.NULL) {
                        return Long.valueOf(aVar.l());
                    }
                    aVar.j();
                    return null;
                }
            };
        }
        arrayList.add(m.a(Long.TYPE, Long.class, rVar));
        arrayList.add(m.a(Double.TYPE, Double.class, new r<Number>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                Number number = (Number) obj;
                if (number == null) {
                    cVar.h();
                    return;
                }
                d.a(number.doubleValue());
                cVar.a(number);
            }

            public final /* synthetic */ Object a(a aVar) throws IOException {
                if (aVar.f() != com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    return Double.valueOf(aVar.k());
                }
                aVar.j();
                return null;
            }
        }));
        arrayList.add(m.a(Float.TYPE, Float.class, new r<Number>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                Number number = (Number) obj;
                if (number == null) {
                    cVar.h();
                    return;
                }
                d.a((double) number.floatValue());
                cVar.a(number);
            }

            public final /* synthetic */ Object a(a aVar) throws IOException {
                if (aVar.f() != com.bykv.vk.openvk.preload.a.d.b.NULL) {
                    return Float.valueOf((float) aVar.k());
                }
                aVar.j();
                return null;
            }
        }));
        arrayList.add(m.l);
        arrayList.add(m.h);
        arrayList.add(m.i);
        arrayList.add(m.a(AtomicLong.class, new r<AtomicLong>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                rVar.a(cVar, Long.valueOf(((AtomicLong) obj).get()));
            }

            public final /* synthetic */ Object a(a aVar) throws IOException {
                return new AtomicLong(((Number) rVar.a(aVar)).longValue());
            }
        }.a()));
        arrayList.add(m.a(AtomicLongArray.class, new r<AtomicLongArray>() {
            public final /* synthetic */ void a(c cVar, Object obj) throws IOException {
                AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
                cVar.d();
                int length = atomicLongArray.length();
                for (int i = 0; i < length; i++) {
                    rVar.a(cVar, Long.valueOf(atomicLongArray.get(i)));
                }
                cVar.e();
            }

            public final /* synthetic */ Object a(a aVar) throws IOException {
                ArrayList arrayList = new ArrayList();
                aVar.a();
                while (aVar.e()) {
                    arrayList.add(Long.valueOf(((Number) rVar.a(aVar)).longValue()));
                }
                aVar.b();
                int size = arrayList.size();
                AtomicLongArray atomicLongArray = new AtomicLongArray(size);
                for (int i = 0; i < size; i++) {
                    atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
                }
                return atomicLongArray;
            }
        }.a()));
        arrayList.add(m.j);
        arrayList.add(m.m);
        arrayList.add(m.q);
        arrayList.add(m.r);
        arrayList.add(m.a(BigDecimal.class, m.n));
        arrayList.add(m.a(BigInteger.class, m.o));
        arrayList.add(m.s);
        arrayList.add(m.t);
        arrayList.add(m.v);
        arrayList.add(m.w);
        arrayList.add(m.z);
        arrayList.add(m.u);
        arrayList.add(m.f3997b);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.c.a);
        arrayList.add(m.y);
        arrayList.add(j.a);
        arrayList.add(i.a);
        arrayList.add(m.x);
        arrayList.add(com.bykv.vk.openvk.preload.a.b.a.a.a);
        arrayList.add(m.a);
        arrayList.add(new com.bykv.vk.openvk.preload.a.b.a.b(bVar));
        arrayList.add(new f(bVar));
        com.bykv.vk.openvk.preload.a.b.a.d dVar = new com.bykv.vk.openvk.preload.a.b.a.d(bVar);
        this.e = dVar;
        arrayList.add(dVar);
        arrayList.add(m.C);
        arrayList.add(new h(bVar, cVar2, cVar));
        this.f = Collections.unmodifiableList(arrayList);
    }

    public final <T> r<T> a(s sVar, com.bykv.vk.openvk.preload.a.c.a<T> aVar) {
        if (!this.f.contains(sVar)) {
            sVar = this.e;
        }
        boolean z = false;
        for (s next : this.f) {
            if (z) {
                r<T> a2 = next.a(this, aVar);
                if (a2 != null) {
                    return a2;
                }
            } else if (next == sVar) {
                z = true;
            }
        }
        throw new IllegalArgumentException("GSON cannot serialize ".concat(String.valueOf(aVar)));
    }

    public final <T> r<T> a(Class<T> cls) {
        return a(com.bykv.vk.openvk.preload.a.c.a.a(cls));
    }

    public final String a(Object obj) {
        c a2;
        boolean a3;
        boolean b2;
        boolean c2;
        c a4;
        boolean a5;
        boolean b3;
        boolean c3;
        if (obj == null) {
            k kVar = k.a;
            StringWriter stringWriter = new StringWriter();
            try {
                a4 = a((Writer) stringWriter);
                a5 = a4.a();
                a4.a(true);
                b3 = a4.b();
                a4.b(this.g);
                c3 = a4.c();
                a4.c(false);
                com.bykv.vk.openvk.preload.geckox.h.a.a((i) kVar, a4);
                a4.a(a5);
                a4.b(b3);
                a4.c(c3);
                return stringWriter.toString();
            } catch (IOException e2) {
                throw new j((Throwable) e2);
            } catch (AssertionError e3) {
                AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e3.getMessage());
                assertionError.initCause(e3);
                throw assertionError;
            } catch (IOException e4) {
                throw new j((Throwable) e4);
            } catch (Throwable th) {
                a4.a(a5);
                a4.b(b3);
                a4.c(c3);
                throw th;
            }
        } else {
            Class<?> cls = obj.getClass();
            StringWriter stringWriter2 = new StringWriter();
            try {
                a2 = a((Writer) stringWriter2);
                r<?> a6 = a(com.bykv.vk.openvk.preload.a.c.a.a((Type) cls));
                a3 = a2.a();
                a2.a(true);
                b2 = a2.b();
                a2.b(this.g);
                c2 = a2.c();
                a2.c(false);
                a6.a(a2, obj);
                a2.a(a3);
                a2.b(b2);
                a2.c(c2);
                return stringWriter2.toString();
            } catch (IOException e5) {
                throw new j((Throwable) e5);
            } catch (AssertionError e6) {
                AssertionError assertionError2 = new AssertionError("AssertionError (GSON pangle-v3200): " + e6.getMessage());
                assertionError2.initCause(e6);
                throw assertionError2;
            } catch (IOException e7) {
                throw new j((Throwable) e7);
            } catch (Throwable th2) {
                a2.a(a3);
                a2.b(b2);
                a2.c(c2);
                throw th2;
            }
        }
    }

    private static c a(Writer writer) throws IOException {
        c cVar = new c(writer);
        cVar.c(false);
        return cVar;
    }

    private <T> T a(a aVar, Type type) throws j, p {
        boolean p = aVar.p();
        aVar.a(true);
        try {
            aVar.f();
            T a2 = a(com.bykv.vk.openvk.preload.a.c.a.a(type)).a(aVar);
            aVar.a(p);
            return a2;
        } catch (EOFException e2) {
            if (1 != 0) {
                aVar.a(p);
                return null;
            }
            throw new p((Throwable) e2);
        } catch (IllegalStateException e3) {
            throw new p((Throwable) e3);
        } catch (IOException e4) {
            throw new p((Throwable) e4);
        } catch (AssertionError e5) {
            AssertionError assertionError = new AssertionError("AssertionError (GSON pangle-v3200): " + e5.getMessage());
            assertionError.initCause(e5);
            throw assertionError;
        } catch (Throwable th) {
            aVar.a(p);
            throw th;
        }
    }

    public final <T> T a(Reader reader, Type type) throws j, p {
        a aVar = new a(reader);
        aVar.a(false);
        T a2 = a(aVar, type);
        if (a2 != null) {
            try {
                if (aVar.f() != com.bykv.vk.openvk.preload.a.d.b.END_DOCUMENT) {
                    throw new j("JSON document was not fully consumed.");
                }
            } catch (com.bykv.vk.openvk.preload.a.d.d e2) {
                throw new p((Throwable) e2);
            } catch (IOException e3) {
                throw new j((Throwable) e3);
            }
        }
        return a2;
    }
}
