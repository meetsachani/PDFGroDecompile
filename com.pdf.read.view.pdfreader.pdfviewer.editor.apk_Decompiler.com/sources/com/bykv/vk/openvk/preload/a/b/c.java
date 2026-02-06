package com.bykv.vk.openvk.preload.a.b;

import com.bykv.vk.openvk.preload.a.c.a;
import com.bykv.vk.openvk.preload.a.d;
import com.bykv.vk.openvk.preload.a.r;
import com.bykv.vk.openvk.preload.a.s;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;

public final class c implements s, Cloneable {
    public static final c a = new c();

    /* renamed from: b  reason: collision with root package name */
    private double f4008b = -1.0d;
    private int c = Sdk$SDKError.Reason.PRIVACY_URL_ERROR_VALUE;
    private boolean d = true;
    private List<com.bykv.vk.openvk.preload.geckox.a.a.c> e = Collections.emptyList();
    private List<com.bykv.vk.openvk.preload.geckox.a.a.c> f = Collections.emptyList();

    /* access modifiers changed from: private */
    /* renamed from: a */
    public c clone() {
        try {
            return (c) super.clone();
        } catch (CloneNotSupportedException e2) {
            throw new AssertionError(e2);
        }
    }

    private static boolean b(Class<?> cls) {
        if (!Enum.class.isAssignableFrom(cls)) {
            return cls.isAnonymousClass() || cls.isLocalClass();
        }
        return false;
    }

    private static boolean c(Class<?> cls) {
        return cls.isMemberClass() && !d(cls);
    }

    private static boolean d(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    public final <T> r<T> a(d dVar, a<T> aVar) {
        boolean a2 = a((Class<?>) aVar.a());
        final boolean z = a2 || a(true);
        final boolean z2 = a2 || a(false);
        if (!z && !z2) {
            return null;
        }
        final d dVar2 = dVar;
        final a<T> aVar2 = aVar;
        return new r<T>() {
            private r<T> a;

            private r<T> b() {
                r<T> rVar = this.a;
                if (rVar != null) {
                    return rVar;
                }
                r<T> a2 = dVar2.a((s) c.this, aVar2);
                this.a = a2;
                return a2;
            }

            public final T a(com.bykv.vk.openvk.preload.a.d.a aVar) throws IOException {
                if (!z2) {
                    return b().a(aVar);
                }
                aVar.n();
                return null;
            }

            public final void a(com.bykv.vk.openvk.preload.a.d.c cVar, T t) throws IOException {
                if (z) {
                    cVar.h();
                } else {
                    b().a(cVar, t);
                }
            }
        };
    }

    public final boolean a(Field field, boolean z) {
        if ((this.c & field.getModifiers()) != 0) {
            return true;
        }
        if ((this.f4008b != -1.0d && !a((com.bykv.vk.openvk.preload.a.a.c) field.getAnnotation(com.bykv.vk.openvk.preload.a.a.c.class), (com.bykv.vk.openvk.preload.a.a.d) field.getAnnotation(com.bykv.vk.openvk.preload.a.a.d.class))) || field.isSynthetic()) {
            return true;
        }
        if ((!this.d && c(field.getType())) || b(field.getType())) {
            return true;
        }
        List<com.bykv.vk.openvk.preload.geckox.a.a.c> list = z ? this.e : this.f;
        if (list.isEmpty()) {
            return false;
        }
        new com.bykv.vk.openvk.preload.geckox.a.c(field);
        for (com.bykv.vk.openvk.preload.geckox.a.a.c b2 : list) {
            if (b2.b()) {
                return true;
            }
        }
        return false;
    }

    private boolean a(Class<?> cls) {
        if (this.f4008b != -1.0d && !a((com.bykv.vk.openvk.preload.a.a.c) cls.getAnnotation(com.bykv.vk.openvk.preload.a.a.c.class), (com.bykv.vk.openvk.preload.a.a.d) cls.getAnnotation(com.bykv.vk.openvk.preload.a.a.d.class))) {
            return true;
        }
        if ((this.d || !c(cls)) && !b(cls)) {
            return false;
        }
        return true;
    }

    public final boolean a(Class<?> cls, boolean z) {
        return a(cls) || a(z);
    }

    private boolean a(boolean z) {
        for (com.bykv.vk.openvk.preload.geckox.a.a.c c2 : z ? this.e : this.f) {
            if (c2.c()) {
                return true;
            }
        }
        return false;
    }

    private boolean a(com.bykv.vk.openvk.preload.a.a.c cVar, com.bykv.vk.openvk.preload.a.a.d dVar) {
        return a(cVar) && a(dVar);
    }

    private boolean a(com.bykv.vk.openvk.preload.a.a.c cVar) {
        return cVar == null || cVar.a() <= this.f4008b;
    }

    private boolean a(com.bykv.vk.openvk.preload.a.a.d dVar) {
        return dVar == null || dVar.a() > this.f4008b;
    }
}
