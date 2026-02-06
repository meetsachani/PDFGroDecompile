package io.ktor.client.plugins.cache;

import io.ktor.http.SJowARcXwM;
import java.util.Map;
import oOOO0O0O.oO0O00oo.C7696HISPj7KHQ7;
import oOOO0O0O.oO0O0O0.Wja3o2vx62;
import oOOO0O0O.oO0O0o.C7719HISPj7KHQ7;
import oOOO0O0O.oO0O0o0O.C7721HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public abstract class HISPj7KHQ7 {
    public static final /* synthetic */ int HISPj7KHQ7 = 0;
    /* access modifiers changed from: private */
    @NotNull
    public static final C7719HISPj7KHQ7 HttpResponseFromCache = new Object();
    @NotNull
    private static final C7721HISPj7KHQ7 key = new C7721HISPj7KHQ7("HttpCache");

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: oOOO0O0O.oO0O00oo.HISPj7KHQ7} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r14v4, resolved type: oOOO0O0O.ooOOOoo0.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00ab  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x00ad  */
    /* JADX WARNING: Removed duplicated region for block: B:9:0x0029  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object HISPj7KHQ7(io.ktor.client.plugins.cache.HISPj7KHQ7 r12, oOOO0O0O.oO0O0O0.Wja3o2vx62 r13, oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV r14, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r15) {
        /*
            r6 = 0
            r12.getClass()
            boolean r0 = r15 instanceof io.ktor.client.plugins.cache.HttpCache$findAndRefresh$1
            if (r0 == 0) goto L_0x0018
            r0 = r15
            io.ktor.client.plugins.cache.HttpCache$findAndRefresh$1 r0 = (io.ktor.client.plugins.cache.HttpCache$findAndRefresh$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0018
            int r1 = r1 - r2
            r0.label = r1
        L_0x0016:
            r15 = r0
            goto L_0x001e
        L_0x0018:
            io.ktor.client.plugins.cache.HttpCache$findAndRefresh$1 r0 = new io.ktor.client.plugins.cache.HttpCache$findAndRefresh$1
            r0.<init>(r12, r15)
            goto L_0x0016
        L_0x001e:
            java.lang.Object r0 = r15.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r15.label
            r2 = 1
            r8 = 2
            r9 = 0
            if (r1 == 0) goto L_0x0060
            if (r1 == r2) goto L_0x0046
            if (r1 != r8) goto L_0x003e
            java.lang.Object r12 = r15.L$2
            oOOO0O0O.oO0O00oo.Wja3o2vx62 r12 = (oOOO0O0O.oO0O00oo.C7697Wja3o2vx62) r12
            java.lang.Object r13 = r15.L$1
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r13 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r13
            java.lang.Object r14 = r15.L$0
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r14 = (oOOO0O0O.oO0O0O0.Wja3o2vx62) r14
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x00de
        L_0x003e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L_0x0046:
            java.lang.Object r12 = r15.L$4
            java.util.Map r12 = (java.util.Map) r12
            java.lang.Object r13 = r15.L$3
            r6 = r13
            oOOO0O0O.oO0O00oo.HISPj7KHQ7 r6 = (oOOO0O0O.oO0O00oo.C7696HISPj7KHQ7) r6
            java.lang.Object r13 = r15.L$2
            r14 = r13
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r14 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r14
            java.lang.Object r13 = r15.L$1
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r13 = (oOOO0O0O.oO0O0O0.Wja3o2vx62) r13
            java.lang.Object r1 = r15.L$0
            io.ktor.client.plugins.cache.HISPj7KHQ7 r1 = (io.ktor.client.plugins.cache.HISPj7KHQ7) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            goto L_0x00a7
        L_0x0060:
            kotlin.Wja3o2vx62.Wja3o2vx62(r0)
            io.ktor.client.call.HISPj7KHQ7 r0 = r14.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r0 = r0.BsUTWEAMAI()
            io.ktor.http.SJowARcXwM r3 = r0.getUrl()
            java.util.List r0 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo00O(r14)
            oOOO0O0O.oO0O0O.OooO0O0 r1 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.BsUTWEAMAI()
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L_0x0080
            r12.getClass()
        L_0x0080:
            if (r0 == 0) goto L_0x0086
            r12.getClass()
            goto L_0x0089
        L_0x0086:
            r12.getClass()
        L_0x0089:
            java.util.Map r10 = io.ktor.client.plugins.cache.Wja3o2vx62.R7N8DF4OVS(r14)
            r15.L$0 = r12
            r15.L$1 = r13
            r15.L$2 = r14
            r15.L$3 = r6
            r15.L$4 = r10
            r15.label = r2
            r0 = r12
            r1 = r6
            r2 = r10
            r4 = r13
            r5 = r15
            java.lang.Object r0 = r0.BsUTWEAMAI(r1, r2, r3, r4, r5)
            if (r0 != r7) goto L_0x00a5
            goto L_0x00ee
        L_0x00a5:
            r1 = r12
            r12 = r10
        L_0x00a7:
            oOOO0O0O.oO0O00oo.Wja3o2vx62 r0 = (oOOO0O0O.oO0O00oo.C7697Wja3o2vx62) r0
            if (r0 != 0) goto L_0x00ad
            r7 = r9
            goto L_0x00ee
        L_0x00ad:
            boolean r2 = r12.isEmpty()
            if (r2 == 0) goto L_0x00b7
            java.util.Map r12 = r0.SJowARcXwM()
        L_0x00b7:
            io.ktor.http.SJowARcXwM r2 = r13.getUrl()
            r3 = 0
            r1.getClass()
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r1 = io.ktor.client.plugins.cache.Wja3o2vx62.Wja3o2vx62(r14, r3)
            oOOO0O0O.oO0O00oo.Wja3o2vx62 r12 = r0.HISPj7KHQ7(r12, r1)
            r15.L$0 = r13
            r15.L$1 = r14
            r15.L$2 = r0
            r15.L$3 = r9
            r15.L$4 = r9
            r15.label = r8
            kotlin.Unit r12 = r6.HISPj7KHQ7(r2, r12)
            if (r12 != r7) goto L_0x00da
            goto L_0x00ee
        L_0x00da:
            r12 = r0
            r11 = r14
            r14 = r13
            r13 = r11
        L_0x00de:
            io.ktor.client.call.HISPj7KHQ7 r15 = r14.o0OOO0o()
            io.ktor.client.HISPj7KHQ7 r15 = r15.DxDJysLV5r()
            oOOO0O0O.oOo00OoO.SJowARcXwM r13 = r13.getCoroutineContext()
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r7 = io.ktor.client.plugins.cache.storage.eyd3OXAZgV.HISPj7KHQ7(r12, r15, r14, r13)
        L_0x00ee:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.HISPj7KHQ7.HISPj7KHQ7(io.ktor.client.plugins.cache.HISPj7KHQ7, oOOO0O0O.oO0O0O0.Wja3o2vx62, oOOO0O0O.ooOOOoo0.eyd3OXAZgV, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x00af  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object Wja3o2vx62(io.ktor.client.plugins.cache.HISPj7KHQ7 r5, io.ktor.client.request.Wja3o2vx62 r6, oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS r7, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r5.getClass()
            boolean r0 = r8 instanceof io.ktor.client.plugins.cache.HttpCache$findResponse$4
            if (r0 == 0) goto L_0x0016
            r0 = r8
            io.ktor.client.plugins.cache.HttpCache$findResponse$4 r0 = (io.ktor.client.plugins.cache.HttpCache$findResponse$4) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            io.ktor.client.plugins.cache.HttpCache$findResponse$4 r0 = new io.ktor.client.plugins.cache.HttpCache$findResponse$4
            r0.<init>(r5, r8)
        L_0x001b:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r0.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x00af
            if (r1 == r4) goto L_0x0091
            if (r1 != r3) goto L_0x0089
            java.lang.Object r5 = r0.L$1
            java.util.Set r5 = (java.util.Set) r5
            java.lang.Object r6 = r0.L$0
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Iterable r8 = (java.lang.Iterable) r8
            java.util.LinkedHashSet r5 = oOOO0O0O.oO0oO0.C8194OooOooO.OooooOo(r5, r8)
            java.util.Iterator r5 = r5.iterator()
        L_0x003f:
            boolean r7 = r5.hasNext()
            if (r7 == 0) goto L_0x0088
            java.lang.Object r7 = r5.next()
            oOOO0O0O.oO0O00oo.Wja3o2vx62 r7 = (oOOO0O0O.oO0O00oo.C7697Wja3o2vx62) r7
            java.util.Map r8 = r7.SJowARcXwM()
            boolean r0 = r8.isEmpty()
            if (r0 != 0) goto L_0x0087
            boolean r0 = r8.isEmpty()
            if (r0 == 0) goto L_0x005c
            goto L_0x0087
        L_0x005c:
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L_0x0064:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L_0x0087
            java.lang.Object r0 = r8.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r1 = r6.invoke(r1)
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r1, r0)
            if (r0 != 0) goto L_0x0064
            goto L_0x003f
        L_0x0087:
            r2 = r7
        L_0x0088:
            return r2
        L_0x0089:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0091:
            java.lang.Object r5 = r0.L$2
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r6 = r0.L$1
            io.ktor.http.SJowARcXwM r6 = (io.ktor.http.SJowARcXwM) r6
            java.lang.Object r6 = r0.L$0
            io.ktor.client.plugins.cache.HISPj7KHQ7 r6 = (io.ktor.client.plugins.cache.HISPj7KHQ7) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.util.Set r8 = (java.util.Set) r8
            r6.getClass()
            r0.L$0 = r5
            r0.L$1 = r8
            r0.L$2 = r2
            r0.label = r3
            r5 = 0
            throw r5
        L_0x00af:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            io.ktor.http.R7N8DF4OVS r8 = r6.OyIbF7L6XB()
            io.ktor.http.SJowARcXwM r8 = oOOO0O0O.oO0oOO0O.C8258OooOO0.Wja3o2vx62(r8)
            io.ktor.client.plugins.cache.HttpCache$findResponse$lookup$1 r1 = new io.ktor.client.plugins.cache.HttpCache$findResponse$lookup$1
            oOOO0O0O.oO0O0O.OooO0oo r2 = r6.HISPj7KHQ7()
            r1.<init>(r2)
            io.ktor.client.plugins.cache.HttpCache$findResponse$lookup$2 r2 = new io.ktor.client.plugins.cache.HttpCache$findResponse$lookup$2
            oOOO0O0O.oO0O0O.OooO0oo r6 = r6.HISPj7KHQ7()
            r2.<init>(r6)
            kotlin.jvm.functions.Function1 r6 = io.ktor.client.plugins.cache.eyd3OXAZgV.Wja3o2vx62(r7, r1, r2)
            r5.getClass()
            r0.L$0 = r5
            r0.L$1 = r8
            r0.L$2 = r6
            r0.label = r4
            r5 = 0
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.HISPj7KHQ7.Wja3o2vx62(io.ktor.client.plugins.cache.HISPj7KHQ7, io.ktor.client.request.Wja3o2vx62, oOOO0O0O.oOo0oooO.R7N8DF4OVS, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public abstract Object BsUTWEAMAI(C7696HISPj7KHQ7 hISPj7KHQ7, Map map, SJowARcXwM sJowARcXwM, Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV eyd3oxazgv);

    public abstract io.ktor.client.plugins.cache.storage.Wja3o2vx62 R7N8DF4OVS();

    public abstract boolean SJowARcXwM();

    public abstract io.ktor.client.plugins.cache.storage.Wja3o2vx62 cWbN6pumKk();
}
