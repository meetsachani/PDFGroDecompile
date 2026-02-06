package oOOO0O0O.oO00ooo;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: oOOO0O0O.oO00ooo.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C7638R7N8DF4OVS {
    private final String methodName;
    private final Class[] methodParams;
    private final Class<?> returnType;

    public C7638R7N8DF4OVS(Class cls, String str, Class... clsArr) {
        this.returnType = cls;
        this.methodName = str;
        this.methodParams = clsArr;
    }

    public static Method Wja3o2vx62(Class cls, String str, Class[] clsArr) {
        if (cls == null) {
            return null;
        }
        try {
            if ((cls.getModifiers() & 1) == 0) {
                return Wja3o2vx62(cls.getSuperclass(), str, clsArr);
            }
            Method method = cls.getMethod(str, clsArr);
            try {
                if ((method.getModifiers() & 1) == 0) {
                    return null;
                }
            } catch (NoSuchMethodException unused) {
            }
            return method;
        } catch (NoSuchMethodException unused2) {
            return null;
        }
    }

    public final Object BsUTWEAMAI(Object obj, Object... objArr) {
        try {
            return eyd3OXAZgV(obj, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public final void DxDJysLV5r(Object obj, Object... objArr) {
        try {
            Method HISPj7KHQ7 = HISPj7KHQ7(obj.getClass());
            if (HISPj7KHQ7 != null) {
                try {
                    HISPj7KHQ7.invoke(obj, objArr);
                } catch (IllegalAccessException unused) {
                }
            }
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    public final Method HISPj7KHQ7(Class cls) {
        Class<?> cls2;
        String str = this.methodName;
        if (str == null) {
            return null;
        }
        Method Wja3o2vx62 = Wja3o2vx62(cls, str, this.methodParams);
        if (Wja3o2vx62 == null || (cls2 = this.returnType) == null || cls2.isAssignableFrom(Wja3o2vx62.getReturnType())) {
            return Wja3o2vx62;
        }
        return null;
    }

    public final Object eyd3OXAZgV(Object obj, Object... objArr) {
        Method HISPj7KHQ7 = HISPj7KHQ7(obj.getClass());
        if (HISPj7KHQ7 != null) {
            try {
                return HISPj7KHQ7.invoke(obj, objArr);
            } catch (IllegalAccessException e) {
                AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + HISPj7KHQ7);
                assertionError.initCause(e);
                throw assertionError;
            }
        } else {
            throw new AssertionError("Method " + this.methodName + " not supported for object " + obj);
        }
    }
}
