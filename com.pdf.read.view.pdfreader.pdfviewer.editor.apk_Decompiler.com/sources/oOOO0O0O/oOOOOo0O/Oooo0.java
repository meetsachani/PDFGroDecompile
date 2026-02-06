package oOOO0O0O.oOOOOo0o;

import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;

public class Oooo0 {
    private static final Oooo0 PLATFORM = ("Dalvik".equals(System.getProperty("java.vm.name")) ? new Oooo0() : new Oooo0());
    private final boolean hasJava8Types = true;
    private final Constructor<MethodHandles.Lookup> lookupConstructor;

    public Oooo0() {
        Constructor<MethodHandles.Lookup> constructor = null;
        try {
            constructor = MethodHandles.Lookup.class.getDeclaredConstructor(new Class[]{Class.class, Integer.TYPE});
            constructor.setAccessible(true);
        } catch (NoClassDefFoundError | NoSuchMethodException unused) {
        }
        this.lookupConstructor = constructor;
    }

    public static Oooo0 R7N8DF4OVS() {
        return PLATFORM;
    }

    public final int BsUTWEAMAI() {
        return this.hasJava8Types ? 1 : 0;
    }

    public final List DxDJysLV5r() {
        return this.hasJava8Types ? Collections.singletonList(OooOOOO.HISPj7KHQ7) : Collections.emptyList();
    }

    public final List HISPj7KHQ7(Executor executor) {
        C9266OooO0oO oooO0oO = new C9266OooO0oO(executor);
        if (!this.hasJava8Types) {
            return Collections.singletonList(oooO0oO);
        }
        return Arrays.asList(new DxDJysLV5r[]{OooO0OO.HISPj7KHQ7, oooO0oO});
    }

    public final boolean SJowARcXwM(Method method) {
        return this.hasJava8Types && method.isDefault();
    }

    public final int Wja3o2vx62() {
        return this.hasJava8Types ? 2 : 1;
    }

    public Object cWbN6pumKk(Class cls, Method method, Object obj, Object... objArr) {
        Constructor<MethodHandles.Lookup> constructor = this.lookupConstructor;
        return (constructor != null ? constructor.newInstance(new Object[]{cls, -1}) : MethodHandles.lookup()).unreflectSpecial(method, cls).bindTo(obj).invokeWithArguments(objArr);
    }

    public Executor eyd3OXAZgV() {
        return null;
    }
}
