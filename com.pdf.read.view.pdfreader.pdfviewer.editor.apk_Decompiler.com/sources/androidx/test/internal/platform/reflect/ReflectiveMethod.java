package androidx.test.internal.platform.reflect;

import android.view.View;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ReflectiveMethod<T> {
    private final String className;
    private final Class<?> clazz;
    private boolean initialized;
    private Method method;
    private final String methodName;
    private final Class<?>[] paramTypes;

    public ReflectiveMethod(String str, String str2, Class... clsArr) {
        this.initialized = false;
        this.className = str;
        this.clazz = null;
        this.paramTypes = clsArr;
        this.methodName = str2;
    }

    public final synchronized void HISPj7KHQ7() {
        if (!this.initialized) {
            Class<?> cls = this.clazz;
            if (cls == null) {
                cls = Class.forName(this.className);
            }
            Method declaredMethod = cls.getDeclaredMethod(this.methodName, this.paramTypes);
            this.method = declaredMethod;
            declaredMethod.setAccessible(true);
            this.initialized = true;
        }
    }

    public final Object Wja3o2vx62(Object obj, Object... objArr) {
        try {
            HISPj7KHQ7();
            return this.method.invoke(obj, objArr);
        } catch (ClassNotFoundException e) {
            throw new ReflectionException(e);
        } catch (InvocationTargetException e2) {
            throw new ReflectionException(e2);
        } catch (NoSuchMethodException e3) {
            throw new ReflectionException(e3);
        } catch (IllegalAccessException e4) {
            throw new ReflectionException(e4);
        }
    }

    public ReflectiveMethod(Class... clsArr) {
        this.initialized = false;
        this.className = null;
        this.clazz = View.class;
        this.paramTypes = clsArr;
        this.methodName = "getViewRootImpl";
    }
}
