package oOOO0O0O.oOOO0OO0;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import oOOO0O0O.o00o00o.C2726OooO;

public final class HISPj7KHQ7 implements InvocationHandler {
    private final Object mDelegate;

    public HISPj7KHQ7(C2726OooO oooO) {
        this.mDelegate = oooO;
    }

    public final Object invoke(Object obj, Method method, Object[] objArr) {
        try {
            return Class.forName(method.getDeclaringClass().getName(), true, this.mDelegate.getClass().getClassLoader()).getDeclaredMethod(method.getName(), method.getParameterTypes()).invoke(this.mDelegate, objArr);
        } catch (InvocationTargetException e) {
            throw e.getTargetException();
        } catch (ReflectiveOperationException e2) {
            throw new RuntimeException("Reflection failed for method " + method, e2);
        }
    }
}
