package oOOO0O0O.oO0ooO00;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooOOO0  reason: case insensitive filesystem */
public final class C8658OooOOO0 implements C8700OoooooO {
    @NotNull
    private final ConcurrentHashMap<Class<?>, C8647OooO0O0> cache = new ConcurrentHashMap<>();
    @NotNull
    private final Function1<KClass<?>, KSerializer> compute;

    public C8658OooOOO0(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "compute");
        this.compute = function1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0011, code lost:
        r2 = new oOOO0O0O.oO0ooO00.C8647OooO0O0(r4.compute.invoke(r5));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlinx.serialization.KSerializer HISPj7KHQ7(kotlin.reflect.KClass r5) {
        /*
            r4 = this;
            java.lang.String r0 = "key"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.Class<?>, oOOO0O0O.oO0ooO00.OooO0O0> r0 = r4.cache
            java.lang.Class r1 = oOOO0O0O.o00oo000.OooO0O0.OooOO0o(r5)
            java.lang.Object r2 = r0.get(r1)
            if (r2 != 0) goto L_0x0026
            oOOO0O0O.oO0ooO00.OooO0O0 r2 = new oOOO0O0O.oO0ooO00.OooO0O0
            kotlin.jvm.functions.Function1<kotlin.reflect.KClass<?>, kotlinx.serialization.KSerializer> r3 = r4.compute
            java.lang.Object r5 = r3.invoke(r5)
            kotlinx.serialization.KSerializer r5 = (kotlinx.serialization.KSerializer) r5
            r2.<init>(r5)
            java.lang.Object r5 = r0.putIfAbsent(r1, r2)
            if (r5 != 0) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r2 = r5
        L_0x0026:
            oOOO0O0O.oO0ooO00.OooO0O0 r2 = (oOOO0O0O.oO0ooO00.C8647OooO0O0) r2
            kotlinx.serialization.KSerializer r5 = r2.HISPj7KHQ7
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO00.C8658OooOOO0.HISPj7KHQ7(kotlin.reflect.KClass):kotlinx.serialization.KSerializer");
    }
}
