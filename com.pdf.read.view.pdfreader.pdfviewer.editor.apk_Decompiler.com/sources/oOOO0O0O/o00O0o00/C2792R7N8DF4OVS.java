package oOOO0O0O.o00o0O00;

import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;

/* renamed from: oOOO0O0O.o00o0O00.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C2792R7N8DF4OVS {
    private final ClassLoader loader;

    public C2792R7N8DF4OVS(ClassLoader classLoader) {
        this.loader = classLoader;
    }

    public final void HISPj7KHQ7(Object obj, C8267cWbN6pumKk cwbn6pumkk, Function1 function1) {
        C8255OooO0o0.OooOOO0(obj, "obj");
        Method method = obj.getClass().getMethod("setSplitInfoCallback", new Class[]{Wja3o2vx62()});
        Object newProxyInstance = Proxy.newProxyInstance(this.loader, new Class[]{Wja3o2vx62()}, new C2783BsUTWEAMAI(cwbn6pumkk, function1));
        C8255OooO0o0.OooOO0o(newProxyInstance, "newProxyInstance(loader,…onsumerClass()), handler)");
        method.invoke(obj, new Object[]{newProxyInstance});
    }

    public final Class Wja3o2vx62() {
        Class<?> loadClass = this.loader.loadClass("java.util.function.Consumer");
        C8255OooO0o0.OooOO0o(loadClass, "loader.loadClass(\"java.util.function.Consumer\")");
        return loadClass;
    }
}
