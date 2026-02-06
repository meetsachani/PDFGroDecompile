package oOOO0O0O.oO0ooO00;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function2;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlinx.serialization.KSerializer;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO00.OooOOO  reason: case insensitive filesystem */
public final class C8657OooOOO implements C8689OoooOOo {
    @NotNull
    private final ConcurrentHashMap<Class<?>, C8688OoooOOO> cache = new ConcurrentHashMap<>();
    @NotNull
    private final Function2<KClass<Object>, List<? extends KType>, KSerializer> compute;

    public C8657OooOOO(Function2 function2) {
        C8255OooO0o0.OooOOO0(function2, "compute");
        this.compute = function2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0011, code lost:
        r2 = new oOOO0O0O.oO0ooO00.C8688OoooOOO();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object HISPj7KHQ7(kotlin.reflect.KClass r6, java.util.ArrayList r7) {
        /*
            r5 = this;
            java.lang.String r0 = "key"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.Class<?>, oOOO0O0O.oO0ooO00.OoooOOO> r0 = r5.cache
            java.lang.Class r1 = oOOO0O0O.o00oo000.OooO0O0.OooOO0o(r6)
            java.lang.Object r2 = r0.get(r1)
            if (r2 != 0) goto L_0x001e
            oOOO0O0O.oO0ooO00.OoooOOO r2 = new oOOO0O0O.oO0ooO00.OoooOOO
            r2.<init>()
            java.lang.Object r0 = r0.putIfAbsent(r1, r2)
            if (r0 != 0) goto L_0x001d
            goto L_0x001e
        L_0x001d:
            r2 = r0
        L_0x001e:
            oOOO0O0O.oO0ooO00.OoooOOO r2 = (oOOO0O0O.oO0ooO00.C8688OoooOOO) r2
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = oOOO0O0O.oO0oO0.C8181OooOO0o.o0ooOO0(r7, r1)
            r0.<init>(r1)
            java.util.Iterator r1 = r7.iterator()
        L_0x002f:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L_0x0044
            java.lang.Object r3 = r1.next()
            kotlin.reflect.KType r3 = (kotlin.reflect.KType) r3
            oOOO0O0O.oO0ooO00.Oooo00O r4 = new oOOO0O0O.oO0ooO00.Oooo00O
            r4.<init>(r3)
            r0.add(r4)
            goto L_0x002f
        L_0x0044:
            java.util.concurrent.ConcurrentHashMap r1 = r2.serializers
            java.lang.Object r2 = r1.get(r0)
            if (r2 != 0) goto L_0x0071
            kotlin.jvm.functions.Function2<kotlin.reflect.KClass<java.lang.Object>, java.util.List<? extends kotlin.reflect.KType>, kotlinx.serialization.KSerializer> r2 = r5.compute     // Catch:{ all -> 0x005b }
            java.lang.Object r6 = r2.invoke(r6, r7)     // Catch:{ all -> 0x005b }
            kotlinx.serialization.KSerializer r6 = (kotlinx.serialization.KSerializer) r6     // Catch:{ all -> 0x005b }
            java.lang.Object r6 = kotlin.Result.m4391constructorimpl(r6)     // Catch:{ all -> 0x005b }
            goto L_0x0064
        L_0x005b:
            r6 = move-exception
            kotlin.Result$Failure r6 = kotlin.Wja3o2vx62.HISPj7KHQ7(r6)
            java.lang.Object r6 = kotlin.Result.m4391constructorimpl(r6)
        L_0x0064:
            kotlin.Result r6 = kotlin.Result.m4390boximpl(r6)
            java.lang.Object r7 = r1.putIfAbsent(r0, r6)
            if (r7 != 0) goto L_0x0070
            r2 = r6
            goto L_0x0071
        L_0x0070:
            r2 = r7
        L_0x0071:
            java.lang.String r6 = "getOrPut(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r2, r6)
            kotlin.Result r2 = (kotlin.Result) r2
            java.lang.Object r6 = r2.m4400unboximpl()
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0ooO00.C8657OooOOO.HISPj7KHQ7(kotlin.reflect.KClass, java.util.ArrayList):java.lang.Object");
    }
}
