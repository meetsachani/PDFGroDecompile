package oOOO0O0O.oO0oO0Oo;

import java.lang.reflect.Method;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO0oO0Oo.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C8237BsUTWEAMAI {
    @Nullable
    private static C8238DxDJysLV5r cache;
    @NotNull
    private static final C8238DxDJysLV5r notOnJava9 = new C8238DxDJysLV5r((Method) null, (Method) null, (Method) null);

    public static String HISPj7KHQ7(BaseContinuationImpl baseContinuationImpl) {
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        C8255OooO0o0.OooOOO0(baseContinuationImpl, "continuation");
        C8238DxDJysLV5r dxDJysLV5r = cache;
        if (dxDJysLV5r == null) {
            try {
                C8238DxDJysLV5r dxDJysLV5r2 = new C8238DxDJysLV5r(Class.class.getDeclaredMethod("getModule", (Class[]) null), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", (Class[]) null), baseContinuationImpl.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", (Class[]) null));
                cache = dxDJysLV5r2;
                dxDJysLV5r = dxDJysLV5r2;
            } catch (Exception unused) {
                dxDJysLV5r = notOnJava9;
                cache = dxDJysLV5r;
            }
        }
        if (dxDJysLV5r == notOnJava9 || (method = dxDJysLV5r.HISPj7KHQ7) == null || (invoke = method.invoke(baseContinuationImpl.getClass(), (Object[]) null)) == null || (method2 = dxDJysLV5r.Wja3o2vx62) == null || (invoke2 = method2.invoke(invoke, (Object[]) null)) == null) {
            return null;
        }
        Method method3 = dxDJysLV5r.eyd3OXAZgV;
        Object invoke3 = method3 != null ? method3.invoke(invoke2, (Object[]) null) : null;
        if (invoke3 instanceof String) {
            return (String) invoke3;
        }
        return null;
    }
}
