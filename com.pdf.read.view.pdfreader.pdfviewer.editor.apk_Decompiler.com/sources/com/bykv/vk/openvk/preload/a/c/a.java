package com.bykv.vk.openvk.preload.a.c;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

public class a<T> {
    private Class<? super T> a;

    /* renamed from: b  reason: collision with root package name */
    private Type f4015b;
    private int c;

    public a() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (!(genericSuperclass instanceof Class)) {
            Type a2 = com.bykv.vk.openvk.preload.a.b.a.a(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0]);
            this.f4015b = a2;
            this.a = com.bykv.vk.openvk.preload.a.b.a.b(a2);
            this.c = this.f4015b.hashCode();
            return;
        }
        throw new RuntimeException("Missing type parameter.");
    }

    public final Class<? super T> a() {
        return this.a;
    }

    public final Type b() {
        return this.f4015b;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof a) && com.bykv.vk.openvk.preload.a.b.a.a(this.f4015b, ((a) obj).f4015b);
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        return com.bykv.vk.openvk.preload.a.b.a.c(this.f4015b);
    }

    public static a<?> a(Type type) {
        return new a<>(type);
    }

    public static <T> a<T> a(Class<T> cls) {
        return new a<>(cls);
    }

    private a(Type type) {
        Type a2 = com.bykv.vk.openvk.preload.a.b.a.a((Type) com.bykv.vk.openvk.preload.falconx.a.a.a(type));
        this.f4015b = a2;
        this.a = com.bykv.vk.openvk.preload.a.b.a.b(a2);
        this.c = this.f4015b.hashCode();
    }
}
