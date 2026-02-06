package com.mbridge.msdk.mbsignalcommon.mapping;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.o0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class b {

    public static class a<C> {
        protected Class<C> a;

        public a(Class<C> cls) {
            this.a = cls;
        }

        public C0201b a(String str, Class<?>... clsArr) throws a {
            return new C0201b(this.a, str, clsArr, 0);
        }
    }

    /* access modifiers changed from: private */
    public static void b(a aVar) throws a {
        throw aVar;
    }

    public static <T> a<T> a(ClassLoader classLoader, String str) throws a {
        try {
            return new a<>(classLoader.loadClass(str));
        } catch (Exception e) {
            b(new a(e));
            return new a<>((Class) null);
        }
    }

    /* renamed from: com.mbridge.msdk.mbsignalcommon.mapping.b$b  reason: collision with other inner class name */
    public static class C0201b {
        protected final Method a;

        public C0201b(Class<?> cls, String str, Class<?>[] clsArr, int i) throws a {
            Method method = null;
            Class<? super Object> cls2 = cls;
            if (cls == null) {
                this.a = null;
                return;
            }
            while (true) {
                Class<Object> cls3 = Object.class;
                if (cls2 == cls3 || cls2 == null) {
                    break;
                }
                try {
                    method = cls2.getDeclaredMethod(str, clsArr);
                    break;
                } catch (NoSuchMethodException e) {
                    if (MBridgeConstans.DEBUG && cls2.getSuperclass() == cls3) {
                        e.printStackTrace();
                    }
                } catch (SecurityException e2) {
                    try {
                        if (MBridgeConstans.DEBUG && cls2.getSuperclass() == cls3) {
                            e2.printStackTrace();
                        }
                    } catch (Exception e3) {
                        a aVar = new a(e3);
                        aVar.a(cls2);
                        aVar.a(str);
                        b.b(aVar);
                        this.a = null;
                        return;
                    } catch (Throwable th) {
                        this.a = null;
                        throw th;
                    }
                }
                cls2 = cls2.getSuperclass();
            }
            if (method != null) {
                if (i > 0 && (method.getModifiers() & i) != i) {
                    b.b(new a(method + " does not match modifiers: " + i));
                }
                method.setAccessible(true);
            }
            this.a = method;
        }

        public Object a(Object obj, Object... objArr) throws IllegalArgumentException, InvocationTargetException {
            Method method = this.a;
            if (method == null) {
                return null;
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                o0.a("MappingedMethod", "invoke error:" + e.getMessage());
                return null;
            }
        }

        public Method a() {
            return this.a;
        }
    }
}
