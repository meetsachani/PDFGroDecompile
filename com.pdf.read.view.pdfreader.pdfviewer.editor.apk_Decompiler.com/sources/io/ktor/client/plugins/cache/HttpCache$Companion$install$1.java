package io.ktor.client.plugins.cache;

import io.ktor.client.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.cache.HttpCache$Companion$install$1", f = "HttpCache.kt", l = {145, 149, 155, 165, 170}, m = "invokeSuspend")
final class HttpCache$Companion$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ HISPj7KHQ7 $plugin;
    final /* synthetic */ HISPj7KHQ7 $scope;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpCache$Companion$install$1(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, C9872eyd3OXAZgV<? super HttpCache$Companion$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$scope = hISPj7KHQ72;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:43:0x0150, code lost:
        if (r2 == kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED) goto L_0x025a;
     */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x0279  */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x02ee  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            java.lang.String r3 = "110"
            r4 = 5
            r5 = 4
            r6 = 3
            r7 = 2
            r8 = 1
            r9 = 0
            if (r2 == 0) goto L_0x0041
            if (r2 == r8) goto L_0x003c
            if (r2 == r7) goto L_0x0031
            if (r2 == r6) goto L_0x002c
            if (r2 == r5) goto L_0x0027
            if (r2 != r4) goto L_0x001f
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            goto L_0x03c6
        L_0x001f:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0027:
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            goto L_0x034c
        L_0x002c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            goto L_0x02eb
        L_0x0031:
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r2 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            r7 = r18
            goto L_0x0275
        L_0x003c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            goto L_0x025d
        L_0x0041:
            kotlin.Wja3o2vx62.Wja3o2vx62(r18)
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r2 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r2
            java.lang.Object r10 = r0.L$1
            boolean r11 = r10 instanceof oOOO0O0O.oOo0oooO.C9939eyd3OXAZgV
            if (r11 != 0) goto L_0x0051
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x0051:
            java.lang.Object r11 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r11 = (io.ktor.client.request.Wja3o2vx62) r11
            oOOO0O0O.oO0O0O.OooOOO0 r11 = r11.SJowARcXwM()
            oOOO0O0O.oO0O0O.OooOOO0 r12 = oOOO0O0O.oO0O0O.OooOOO0.Get
            boolean r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r12)
            if (r11 == 0) goto L_0x0440
            java.lang.Object r11 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r11 = (io.ktor.client.request.Wja3o2vx62) r11
            io.ktor.http.R7N8DF4OVS r11 = r11.OyIbF7L6XB()
            oOOO0O0O.oO0O0O.OooOo0o r11 = r11.OooO0O0()
            int r12 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7
            java.lang.String r12 = r11.R7N8DF4OVS()
            java.lang.String r13 = "http"
            boolean r12 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r12, r13)
            if (r12 != 0) goto L_0x008d
            java.lang.String r11 = r11.R7N8DF4OVS()
            java.lang.String r12 = "https"
            boolean r11 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r12)
            if (r11 == 0) goto L_0x0440
        L_0x008d:
            io.ktor.client.plugins.cache.HISPj7KHQ7 r11 = r0.$plugin
            boolean r11 = r11.getClass()
            if (r11 == 0) goto L_0x0260
            io.ktor.client.plugins.cache.HISPj7KHQ7 r4 = r0.$plugin
            oOOO0O0O.oOo0oooO.R7N8DF4OVS r10 = (oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS) r10
            io.ktor.client.HISPj7KHQ7 r5 = r0.$scope
            r0.L$0 = r9
            r0.label = r8
            java.lang.Object r6 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r6 = (io.ktor.client.request.Wja3o2vx62) r6
            io.ktor.http.R7N8DF4OVS r7 = r6.OyIbF7L6XB()
            io.ktor.http.SJowARcXwM r7 = oOOO0O0O.oO0oOO0O.C8258OooOO0.Wja3o2vx62(r7)
            io.ktor.client.plugins.cache.HttpCacheLegacyKt$findResponse$lookup$1 r8 = new io.ktor.client.plugins.cache.HttpCacheLegacyKt$findResponse$lookup$1
            oOOO0O0O.oO0O0O.OooO0oo r11 = r6.HISPj7KHQ7()
            r8.<init>(r11)
            io.ktor.client.plugins.cache.HttpCacheLegacyKt$findResponse$lookup$2 r11 = new io.ktor.client.plugins.cache.HttpCacheLegacyKt$findResponse$lookup$2
            oOOO0O0O.oO0O0O.OooO0oo r6 = r6.HISPj7KHQ7()
            r11.<init>(r6)
            kotlin.jvm.functions.Function1 r6 = io.ktor.client.plugins.cache.eyd3OXAZgV.Wja3o2vx62(r10, r8, r11)
            io.ktor.client.plugins.cache.storage.Wja3o2vx62 r8 = r4.R7N8DF4OVS()
            java.util.Set r8 = r8.Wja3o2vx62(r7)
            io.ktor.client.plugins.cache.storage.Wja3o2vx62 r4 = r4.cWbN6pumKk()
            java.util.Set r4 = r4.Wja3o2vx62(r7)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.LinkedHashSet r4 = oOOO0O0O.oO0oO0.C8194OooOooO.OooooOo(r8, r4)
            java.util.Iterator r4 = r4.iterator()
        L_0x00dd:
            boolean r7 = r4.hasNext()
            if (r7 == 0) goto L_0x0126
            java.lang.Object r7 = r4.next()
            oOOO0O0O.oO0O00oO.eyd3OXAZgV r7 = (oOOO0O0O.oO0O00oO.eyd3OXAZgV) r7
            java.util.Map r8 = r7.BsUTWEAMAI()
            boolean r10 = r8.isEmpty()
            if (r10 != 0) goto L_0x0125
            boolean r10 = r8.isEmpty()
            if (r10 == 0) goto L_0x00fa
            goto L_0x0125
        L_0x00fa:
            java.util.Set r8 = r8.entrySet()
            java.util.Iterator r8 = r8.iterator()
        L_0x0102:
            boolean r10 = r8.hasNext()
            if (r10 == 0) goto L_0x0125
            java.lang.Object r10 = r8.next()
            java.util.Map$Entry r10 = (java.util.Map.Entry) r10
            java.lang.Object r11 = r10.getKey()
            java.lang.String r11 = (java.lang.String) r11
            java.lang.Object r10 = r10.getValue()
            java.lang.String r10 = (java.lang.String) r10
            java.lang.Object r11 = r6.invoke(r11)
            boolean r10 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r11, r10)
            if (r10 != 0) goto L_0x0102
            goto L_0x00dd
        L_0x0125:
            r9 = r7
        L_0x0126:
            if (r9 != 0) goto L_0x0158
            java.lang.Object r3 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r3 = (io.ktor.client.request.Wja3o2vx62) r3
            oOOO0O0O.oO0O0O.OooO0oo r3 = r3.HISPj7KHQ7()
            java.lang.String r4 = oOOO0O0O.oO0O0O.OooOO0.DxDJysLV5r()
            java.lang.String r3 = r3.SJowARcXwM(r4)
            java.util.List r3 = io.ktor.http.Wja3o2vx62.cWbN6pumKk(r3)
            oOOO0O0O.oO0O0O.OooO0O0 r4 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.DxDJysLV5r()
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L_0x0154
            int r3 = io.ktor.client.plugins.cache.HISPj7KHQ7.HISPj7KHQ7
            java.lang.Object r2 = oOOO0O0O.oO0O00oO.Wja3o2vx62.eyd3OXAZgV(r2, r5, r0)
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r2 != r3) goto L_0x0154
            goto L_0x025a
        L_0x0154:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            goto L_0x025a
        L_0x0158:
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r4 = r9.R7N8DF4OVS()
            io.ktor.client.call.HISPj7KHQ7 r4 = r4.o0OOO0o()
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r6 = r9.Wja3o2vx62()
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r7 = r9.eyd3OXAZgV()
            oOOO0O0O.oO0O0O.OooO0oO r7 = r7.HISPj7KHQ7()
            java.lang.Object r8 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r8 = (io.ktor.client.request.Wja3o2vx62) r8
            io.ktor.client.plugins.cache.ValidateStatus r6 = io.ktor.client.plugins.cache.Wja3o2vx62.BsUTWEAMAI(r6, r7, r8)
            io.ktor.client.plugins.cache.ValidateStatus r7 = io.ktor.client.plugins.cache.ValidateStatus.ShouldNotValidate
            if (r6 != r7) goto L_0x01a0
            int r3 = io.ktor.client.plugins.cache.HISPj7KHQ7.HISPj7KHQ7
            r2.Wja3o2vx62()
            oOOO0O0O.oO0O0o.Wja3o2vx62 r3 = r5.OooO0oo()
            oOOO0O0O.oO0O0o.HISPj7KHQ7 r5 = io.ktor.client.plugins.cache.HISPj7KHQ7.HttpResponseFromCache
            r4.R7N8DF4OVS()
            r3.HISPj7KHQ7(r5)
            java.lang.Object r2 = r2.cWbN6pumKk(r4, r0)
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r2 != r3) goto L_0x0196
            goto L_0x0198
        L_0x0196:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L_0x0198:
            if (r2 != r3) goto L_0x019c
            goto L_0x025a
        L_0x019c:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            goto L_0x025a
        L_0x01a0:
            io.ktor.client.plugins.cache.ValidateStatus r7 = io.ktor.client.plugins.cache.ValidateStatus.ShouldWarn
            if (r6 != r7) goto L_0x0222
            java.lang.Object r6 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r6 = (io.ktor.client.request.Wja3o2vx62) r6
            oOOO0O0O.oO0O0O0.eyd3OXAZgV r6 = r6.Wja3o2vx62()
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r7 = r4.R7N8DF4OVS()
            oOOO0O0O.oO0O0O.OooOOOO r9 = r7.R7N8DF4OVS()
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r7 = r4.R7N8DF4OVS()
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r10 = r7.DxDJysLV5r()
            oOOO0O0O.oO0O0O.OooO0o r7 = oOOO0O0O.oO0O0O.C7701OooO0oO.HISPj7KHQ7
            oOOO0O0O.oO0O0O.OooO0oo r7 = new oOOO0O0O.oO0O0O.OooO0oo
            r7.<init>()
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r8 = r4.R7N8DF4OVS()
            oOOO0O0O.oO0O0O.OooO0oO r8 = r8.HISPj7KHQ7()
            r7.BsUTWEAMAI(r8)
            java.lang.String r8 = oOOO0O0O.oO0O0O.OooOO0.OooOo0O()
            r7.DxDJysLV5r(r8, r3)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            oOOO0O0O.oO0O0O.OooO r11 = r7.OooO0o0()
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r3 = r4.R7N8DF4OVS()
            oOOO0O0O.oO0O0O.OooOOO r12 = r3.cWbN6pumKk()
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r3 = r4.R7N8DF4OVS()
            oOOO0O0O.oO0O0oo0.R7N8DF4OVS r13 = r3.Wja3o2vx62()
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r3 = r4.R7N8DF4OVS()
            oOOO0O0O.oOo00OoO.SJowARcXwM r14 = r3.getCoroutineContext()
            oOOO0O0O.oO0O0O0.BsUTWEAMAI r3 = new oOOO0O0O.oO0O0O0.BsUTWEAMAI
            r8 = r3
            r8.<init>(r9, r10, r11, r12, r13, r14)
            io.ktor.client.call.HISPj7KHQ7 r4 = new io.ktor.client.call.HISPj7KHQ7
            r4.<init>(r5, r6, r3)
            r2.Wja3o2vx62()
            oOOO0O0O.oO0O0o.Wja3o2vx62 r3 = r5.OooO0oo()
            oOOO0O0O.oO0O0o.HISPj7KHQ7 r5 = io.ktor.client.plugins.cache.HISPj7KHQ7.HttpResponseFromCache
            r4.R7N8DF4OVS()
            r3.HISPj7KHQ7(r5)
            java.lang.Object r2 = r2.cWbN6pumKk(r4, r0)
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r2 != r3) goto L_0x021a
            goto L_0x021c
        L_0x021a:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L_0x021c:
            if (r2 != r3) goto L_0x021f
            goto L_0x025a
        L_0x021f:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            goto L_0x025a
        L_0x0222:
            oOOO0O0O.oO0O0O.OooO0oO r3 = r9.DxDJysLV5r()
            java.lang.String r4 = oOOO0O0O.oO0O0O.OooOO0.OooO0OO()
            java.lang.String r3 = r3.eyd3OXAZgV(r4)
            if (r3 == 0) goto L_0x023d
            java.lang.Object r4 = r2.DxDJysLV5r()
            oOOO0O0O.oO0O0O.OooOO0o r4 = (oOOO0O0O.oO0O0O.C7703OooOO0o) r4
            java.lang.String r5 = oOOO0O0O.oO0O0O.OooOO0.OooO0o()
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0O0(r4, r5, r3)
        L_0x023d:
            oOOO0O0O.oO0O0O.OooO0oO r3 = r9.DxDJysLV5r()
            java.lang.String r4 = oOOO0O0O.oO0O0O.OooOO0.OooO()
            java.lang.String r3 = r3.eyd3OXAZgV(r4)
            if (r3 == 0) goto L_0x0258
            java.lang.Object r2 = r2.DxDJysLV5r()
            oOOO0O0O.oO0O0O.OooOO0o r2 = (oOOO0O0O.oO0O0O.C7703OooOO0o) r2
            java.lang.String r4 = oOOO0O0O.oO0O0O.OooOO0.OooO0o0()
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0O0(r2, r4, r3)
        L_0x0258:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L_0x025a:
            if (r2 != r1) goto L_0x025d
            return r1
        L_0x025d:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x0260:
            io.ktor.client.plugins.cache.HISPj7KHQ7 r8 = r0.$plugin
            java.lang.Object r11 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r11 = (io.ktor.client.request.Wja3o2vx62) r11
            oOOO0O0O.oOo0oooO.R7N8DF4OVS r10 = (oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS) r10
            r0.L$0 = r2
            r0.label = r7
            java.lang.Object r7 = io.ktor.client.plugins.cache.HISPj7KHQ7.Wja3o2vx62(r8, r11, r10, r0)
            if (r7 != r1) goto L_0x0275
            return r1
        L_0x0275:
            oOOO0O0O.oO0O00oo.Wja3o2vx62 r7 = (oOOO0O0O.oO0O00oo.C7697Wja3o2vx62) r7
            if (r7 != 0) goto L_0x02ee
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r3 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "No cached response for "
            r4.<init>(r5)
            java.lang.Object r5 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r5 = (io.ktor.client.request.Wja3o2vx62) r5
            io.ktor.http.R7N8DF4OVS r5 = r5.OyIbF7L6XB()
            r4.append(r5)
            java.lang.String r5 = " found"
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.trace(r4)
            java.lang.Object r3 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r3 = (io.ktor.client.request.Wja3o2vx62) r3
            oOOO0O0O.oO0O0O.OooO0oo r3 = r3.HISPj7KHQ7()
            java.lang.String r4 = oOOO0O0O.oO0O0O.OooOO0.DxDJysLV5r()
            java.lang.String r3 = r3.SJowARcXwM(r4)
            java.util.List r3 = io.ktor.http.Wja3o2vx62.cWbN6pumKk(r3)
            oOOO0O0O.oO0O0O.OooO0O0 r4 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.DxDJysLV5r()
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L_0x02eb
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r3 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "No cache found and \"only-if-cached\" set for "
            r4.<init>(r5)
            java.lang.Object r5 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r5 = (io.ktor.client.request.Wja3o2vx62) r5
            io.ktor.http.R7N8DF4OVS r5 = r5.OyIbF7L6XB()
            r4.append(r5)
            java.lang.String r4 = r4.toString()
            r3.trace(r4)
            int r3 = io.ktor.client.plugins.cache.HISPj7KHQ7.HISPj7KHQ7
            io.ktor.client.HISPj7KHQ7 r3 = r0.$scope
            r0.L$0 = r9
            r0.label = r6
            java.lang.Object r2 = oOOO0O0O.oO0O00oO.Wja3o2vx62.eyd3OXAZgV(r2, r3, r0)
            if (r2 != r1) goto L_0x02eb
            return r1
        L_0x02eb:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x02ee:
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r6 = r7.eyd3OXAZgV()
            oOOO0O0O.oO0O0O.OooO0oO r8 = r7.DxDJysLV5r()
            java.lang.Object r10 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r10 = (io.ktor.client.request.Wja3o2vx62) r10
            io.ktor.client.plugins.cache.ValidateStatus r6 = io.ktor.client.plugins.cache.Wja3o2vx62.BsUTWEAMAI(r6, r8, r10)
            io.ktor.client.plugins.cache.ValidateStatus r8 = io.ktor.client.plugins.cache.ValidateStatus.ShouldNotValidate
            if (r6 != r8) goto L_0x034f
            io.ktor.client.HISPj7KHQ7 r3 = r0.$scope
            oOOO0O0O.oO0O00oO.DxDJysLV5r r4 = new oOOO0O0O.oO0O00oO.DxDJysLV5r
            java.lang.Object r6 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r6 = (io.ktor.client.request.Wja3o2vx62) r6
            oOOO0O0O.oO0O0O0.eyd3OXAZgV r6 = r6.Wja3o2vx62()
            r4.<init>(r6)
            java.lang.Object r6 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r6 = (io.ktor.client.request.Wja3o2vx62) r6
            oOOO0O0O.oO0oOoO0.OoooOoO r6 = r6.cWbN6pumKk()
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r3 = io.ktor.client.plugins.cache.storage.eyd3OXAZgV.HISPj7KHQ7(r7, r3, r4, r6)
            io.ktor.client.call.HISPj7KHQ7 r3 = r3.o0OOO0o()
            int r4 = io.ktor.client.plugins.cache.HISPj7KHQ7.HISPj7KHQ7
            io.ktor.client.HISPj7KHQ7 r4 = r0.$scope
            r0.L$0 = r9
            r0.label = r5
            r2.Wja3o2vx62()
            oOOO0O0O.oO0O0o.Wja3o2vx62 r4 = r4.OooO0oo()
            oOOO0O0O.oO0O0o.HISPj7KHQ7 r5 = io.ktor.client.plugins.cache.HISPj7KHQ7.HttpResponseFromCache
            r3.R7N8DF4OVS()
            r4.HISPj7KHQ7(r5)
            java.lang.Object r2 = r2.cWbN6pumKk(r3, r0)
            if (r2 != r1) goto L_0x0347
            goto L_0x0349
        L_0x0347:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L_0x0349:
            if (r2 != r1) goto L_0x034c
            return r1
        L_0x034c:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x034f:
            io.ktor.client.plugins.cache.ValidateStatus r5 = io.ktor.client.plugins.cache.ValidateStatus.ShouldWarn
            if (r6 != r5) goto L_0x03c9
            int r5 = io.ktor.client.plugins.cache.HISPj7KHQ7.HISPj7KHQ7
            io.ktor.client.HISPj7KHQ7 r5 = r0.$scope
            java.lang.Object r6 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r6 = (io.ktor.client.request.Wja3o2vx62) r6
            oOOO0O0O.oO0oOoO0.OoooOoO r16 = r6.cWbN6pumKk()
            r0.L$0 = r9
            r0.label = r4
            java.lang.Object r4 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r4 = (io.ktor.client.request.Wja3o2vx62) r4
            oOOO0O0O.oO0O0O0.eyd3OXAZgV r4 = r4.Wja3o2vx62()
            oOOO0O0O.oO0O0O.OooOOOO r11 = r7.cWbN6pumKk()
            oOOO0O0O.oOo0o0oO.Wja3o2vx62 r12 = r7.BsUTWEAMAI()
            oOOO0O0O.oO0O0O.OooO0o r6 = oOOO0O0O.oO0O0O.C7701OooO0oO.HISPj7KHQ7
            oOOO0O0O.oO0O0O.OooO0oo r6 = new oOOO0O0O.oO0O0O.OooO0oo
            r6.<init>()
            oOOO0O0O.oO0O0O.OooO0oO r8 = r7.DxDJysLV5r()
            r6.BsUTWEAMAI(r8)
            java.lang.String r8 = oOOO0O0O.oO0O0O.OooOO0.OooOo0O()
            r6.DxDJysLV5r(r8, r3)
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            oOOO0O0O.oO0O0O.OooO r13 = r6.OooO0o0()
            oOOO0O0O.oO0O0O.OooOOO r14 = r7.OyIbF7L6XB()
            byte[] r3 = r7.Wja3o2vx62()
            io.ktor.utils.io.HISPj7KHQ7 r15 = oOOO0O0O.o00O00O.HISPj7KHQ7.Wja3o2vx62(r3)
            oOOO0O0O.oO0O0O0.BsUTWEAMAI r3 = new oOOO0O0O.oO0O0O0.BsUTWEAMAI
            r10 = r3
            r10.<init>(r11, r12, r13, r14, r15, r16)
            io.ktor.client.call.HISPj7KHQ7 r6 = new io.ktor.client.call.HISPj7KHQ7
            r6.<init>(r5, r4, r3)
            r2.Wja3o2vx62()
            oOOO0O0O.oO0O0o.Wja3o2vx62 r3 = r5.OooO0oo()
            oOOO0O0O.oO0O0o.HISPj7KHQ7 r4 = io.ktor.client.plugins.cache.HISPj7KHQ7.HttpResponseFromCache
            r6.R7N8DF4OVS()
            r3.HISPj7KHQ7(r4)
            java.lang.Object r2 = r2.cWbN6pumKk(r6, r0)
            if (r2 != r1) goto L_0x03c1
            goto L_0x03c3
        L_0x03c1:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
        L_0x03c3:
            if (r2 != r1) goto L_0x03c6
            return r1
        L_0x03c6:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x03c9:
            oOOO0O0O.oO0O0O.OooO0oO r1 = r7.DxDJysLV5r()
            java.lang.String r3 = oOOO0O0O.oO0O0O.OooOO0.OooO0OO()
            java.lang.String r1 = r1.eyd3OXAZgV(r3)
            java.lang.String r3 = " for "
            if (r1 == 0) goto L_0x0404
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r4 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.String r5 = "Adding If-None-Match="
            java.lang.StringBuilder r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r5, r1, r3)
            java.lang.Object r6 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r6 = (io.ktor.client.request.Wja3o2vx62) r6
            io.ktor.http.R7N8DF4OVS r6 = r6.OyIbF7L6XB()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.trace(r5)
            java.lang.Object r4 = r2.DxDJysLV5r()
            oOOO0O0O.oO0O0O.OooOO0o r4 = (oOOO0O0O.oO0O0O.C7703OooOO0o) r4
            java.lang.String r5 = oOOO0O0O.oO0O0O.OooOO0.OooO0o()
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0O0(r4, r5, r1)
        L_0x0404:
            oOOO0O0O.oO0O0O.OooO0oO r1 = r7.DxDJysLV5r()
            java.lang.String r4 = oOOO0O0O.oO0O0O.OooOO0.OooO()
            java.lang.String r1 = r1.eyd3OXAZgV(r4)
            if (r1 == 0) goto L_0x043d
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r4 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.String r5 = "Adding If-Modified-Since="
            java.lang.StringBuilder r3 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOOO0(r5, r1, r3)
            java.lang.Object r5 = r2.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r5 = (io.ktor.client.request.Wja3o2vx62) r5
            io.ktor.http.R7N8DF4OVS r5 = r5.OyIbF7L6XB()
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            r4.trace(r3)
            java.lang.Object r2 = r2.DxDJysLV5r()
            oOOO0O0O.oO0O0O.OooOO0o r2 = (oOOO0O0O.oO0O0O.C7703OooOO0o) r2
            java.lang.String r3 = oOOO0O0O.oO0O0O.OooOO0.OooO0o0()
            oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7.Oooo0O0(r2, r3, r1)
        L_0x043d:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x0440:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.HttpCache$Companion$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        HttpCache$Companion$install$1 httpCache$Companion$install$1 = new HttpCache$Companion$install$1(this.$plugin, this.$scope, eyd3oxazgv2);
        httpCache$Companion$install$1.L$0 = eyd3oxazgv;
        httpCache$Companion$install$1.L$1 = obj;
        return httpCache$Companion$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
