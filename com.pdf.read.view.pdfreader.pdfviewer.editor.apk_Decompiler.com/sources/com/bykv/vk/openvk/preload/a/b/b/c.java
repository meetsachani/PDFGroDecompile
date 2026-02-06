package com.bykv.vk.openvk.preload.a.b.b;

import com.bykv.vk.openvk.preload.a.j;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;

final class c extends b {
    private static Class a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f4007b = b();
    private final Field c = c();

    private boolean b(AccessibleObject accessibleObject) {
        if (this.f4007b == null || this.c == null) {
            return false;
        }
        try {
            Long l = (Long) a.getMethod("objectFieldOffset", new Class[]{Field.class}).invoke(this.f4007b, new Object[]{this.c});
            l.longValue();
            a.getMethod("putBoolean", new Class[]{Object.class, Long.TYPE, Boolean.TYPE}).invoke(this.f4007b, new Object[]{accessibleObject, l, Boolean.TRUE});
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private static Field c() {
        try {
            return AccessibleObject.class.getDeclaredField("override");
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    public final void a(AccessibleObject accessibleObject) {
        if (!b(accessibleObject)) {
            try {
                accessibleObject.setAccessible(true);
            } catch (SecurityException e) {
                throw new j("Gson couldn't modify fields for " + accessibleObject + "\nand sun.misc.Unsafe not found.\nEither write a custom type adapter, or make fields accessible, or include sun.misc.Unsafe.", e);
            }
        }
    }

    private static Object b() {
        try {
            Class<?> cls = Class.forName("sun.misc.Unsafe");
            a = cls;
            Field declaredField = cls.getDeclaredField("theUnsafe");
            declaredField.setAccessible(true);
            return declaredField.get((Object) null);
        } catch (Exception unused) {
            return null;
        }
    }
}
