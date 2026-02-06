package oOOO0O0O.o00o0O00;

import java.lang.reflect.Proxy;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8267cWbN6pumKk;

/* renamed from: oOOO0O0O.o00o0O00.OooO0Oo  reason: case insensitive filesystem */
public final class C2789OooO0Oo {
    private final ClassLoader loader;

    public C2789OooO0Oo(ClassLoader classLoader) {
        this.loader = classLoader;
    }

    public final Object HISPj7KHQ7(C8267cWbN6pumKk cwbn6pumkk, Function1 function1) {
        C2788OooO0OO oooO0OO = new C2788OooO0OO(cwbn6pumkk, function1);
        ClassLoader classLoader = this.loader;
        Class<?> loadClass = classLoader.loadClass("java.util.function.Predicate");
        C8255OooO0o0.OooOO0o(loadClass, "loader.loadClass(\"java.util.function.Predicate\")");
        Object newProxyInstance = Proxy.newProxyInstance(classLoader, new Class[]{loadClass}, oooO0OO);
        C8255OooO0o0.OooOO0o(newProxyInstance, "newProxyInstance(loader,…row()), predicateHandler)");
        return newProxyInstance;
    }

    public final Class Wja3o2vx62() {
        try {
            Class<?> loadClass = this.loader.loadClass("java.util.function.Predicate");
            C8255OooO0o0.OooOO0o(loadClass, "loader.loadClass(\"java.util.function.Predicate\")");
            return loadClass;
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
