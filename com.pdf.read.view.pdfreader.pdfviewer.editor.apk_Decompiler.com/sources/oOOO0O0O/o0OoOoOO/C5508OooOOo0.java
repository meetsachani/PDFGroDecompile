package oOOO0O0O.o0OoooOo;

import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Oooo000;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.AccessControlException;

/* renamed from: oOOO0O0O.o0OoooOo.OooOOo0  reason: case insensitive filesystem */
public final class C5508OooOOo0 implements InvocationHandler {
    private static final ImmutableMap<String, Method> typeVariableMethods;
    /* access modifiers changed from: private */
    public final C5507OooOOOo typeVariableImpl;

    static {
        Oooo000 builder = ImmutableMap.builder();
        Class<C5507OooOOOo> cls = C5507OooOOOo.class;
        for (Method method : cls.getMethods()) {
            if (method.getDeclaringClass().equals(cls)) {
                try {
                    method.setAccessible(true);
                } catch (AccessControlException unused) {
                }
                builder.R7N8DF4OVS(method.getName(), method);
            }
        }
        typeVariableMethods = builder.Wja3o2vx62();
    }

    public C5508OooOOo0(C5507OooOOOo oooOOOo) {
        this.typeVariableImpl = oooOOOo;
    }

    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        Method method2 = typeVariableMethods.get(name);
        if (method2 != null) {
            try {
                return method2.invoke(this.typeVariableImpl, objArr);
            } catch (InvocationTargetException e) {
                throw e.getCause();
            }
        } else {
            throw new UnsupportedOperationException(name);
        }
    }
}
