package androidx.window.reflection;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ReflectionUtils$validateImplementation$1$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ Class<?> $implementation;
    final /* synthetic */ Method $it;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReflectionUtils$validateImplementation$1$1(Class<?> cls, Method method) {
        super(0);
        this.$implementation = cls;
        this.$it = method;
    }

    public final Boolean invoke() {
        boolean z;
        Class<?> cls = this.$implementation;
        String name = this.$it.getName();
        Class[] parameterTypes = this.$it.getParameterTypes();
        Method method = cls.getMethod(name, (Class[]) Arrays.copyOf(parameterTypes, parameterTypes.length));
        C8255OooO0o0.OooOO0o(method, "implementedMethod");
        if (Modifier.isPublic(method.getModifiers())) {
            Class<?> returnType = this.$it.getReturnType();
            C8255OooO0o0.OooOO0o(returnType, "it.returnType");
            if (method.getReturnType().equals(returnType)) {
                z = true;
                return Boolean.valueOf(z);
            }
        }
        z = false;
        return Boolean.valueOf(z);
    }
}
