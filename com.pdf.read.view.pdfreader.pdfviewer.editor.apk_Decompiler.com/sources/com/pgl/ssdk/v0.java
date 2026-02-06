package com.pgl.ssdk;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public final class v0 {
    private static Method a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f6843b;
    private static Method c;

    static {
        Class<String> cls = String.class;
        Class<Class> cls2 = Class.class;
        try {
            a = cls2.getDeclaredMethod("forName", new Class[]{cls});
            f6843b = cls2.getDeclaredMethod("getDeclaredMethod", new Class[]{cls, Class[].class});
            c = cls2.getDeclaredMethod("getDeclaredField", new Class[]{cls});
        } catch (NoSuchMethodException | NullPointerException unused) {
        }
    }

    public static Object a(Object obj, Class cls, String str, Object obj2) {
        try {
            Field a2 = a(cls, str);
            if (a2 == null) {
                return obj2;
            }
            a2.setAccessible(true);
            return a2.get(obj);
        } catch (Throwable unused) {
            return obj2;
        }
    }

    public static Field a(Class cls, String str) {
        if (!a()) {
            return null;
        }
        try {
            Field field = (Field) c.invoke(cls, new Object[]{str});
            try {
                field.setAccessible(true);
            } catch (Throwable unused) {
            }
            return field;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static Method a(Class cls, String str, Class[] clsArr) {
        if (!a()) {
            return null;
        }
        try {
            Method method = (Method) f6843b.invoke(cls, new Object[]{str, clsArr});
            try {
                method.setAccessible(true);
            } catch (Throwable unused) {
            }
            return method;
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static Object a(Object obj, Class cls, String str, Class[] clsArr, Object... objArr) {
        try {
            Method a2 = a(cls, str, clsArr);
            if (a2 != null) {
                return a2.invoke(obj, objArr);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static boolean a() {
        return (a == null || f6843b == null || c == null) ? false : true;
    }
}
