package io.ktor.client.plugins.cache;

import io.ktor.client.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.cache.HttpCache$Companion$install$2", f = "HttpCache.kt", l = {188, 194, 198, 206, 210}, m = "invokeSuspend")
final class HttpCache$Companion$install$2 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ HISPj7KHQ7 $plugin;
    final /* synthetic */ HISPj7KHQ7 $scope;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpCache$Companion$install$2(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, C9872eyd3OXAZgV<? super HttpCache$Companion$install$2> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$scope = hISPj7KHQ72;
    }

    /* JADX WARNING: Removed duplicated region for block: B:46:0x011a  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0138  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0147  */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x018e  */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x01a8  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r14) {
        /*
            r13 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r13.label
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L_0x0046
            if (r1 == r6) goto L_0x0042
            if (r1 == r5) goto L_0x0035
            if (r1 == r4) goto L_0x0030
            if (r1 == r3) goto L_0x0023
            if (r1 != r2) goto L_0x001b
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x01ba
        L_0x001b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L_0x0023:
            java.lang.Object r1 = r13.L$1
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r1 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r1
            java.lang.Object r3 = r13.L$0
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r3 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x018a
        L_0x0030:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x0135
        L_0x0035:
            java.lang.Object r1 = r13.L$1
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r1 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r1
            java.lang.Object r5 = r13.L$0
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r5 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x0116
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            goto L_0x0081
        L_0x0046:
            kotlin.Wja3o2vx62.Wja3o2vx62(r14)
            java.lang.Object r14 = r13.L$0
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r14 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r14
            java.lang.Object r1 = r13.L$1
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r1 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r1
            io.ktor.client.call.HISPj7KHQ7 r8 = r1.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r8 = r8.BsUTWEAMAI()
            oOOO0O0O.oO0O0O.OooOOO0 r8 = r8.o00ooo()
            oOOO0O0O.oO0O0O.OooOOO0 r9 = oOOO0O0O.oO0O0O.OooOOO0.Get
            boolean r8 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r8, r9)
            if (r8 != 0) goto L_0x006a
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x006a:
            io.ktor.client.plugins.cache.HISPj7KHQ7 r8 = r13.$plugin
            boolean r8 = r8.getClass()
            if (r8 == 0) goto L_0x0084
            io.ktor.client.plugins.cache.HISPj7KHQ7 r2 = r13.$plugin
            io.ktor.client.HISPj7KHQ7 r3 = r13.$scope
            r13.L$0 = r7
            r13.label = r6
            java.lang.Object r14 = io.ktor.client.plugins.cache.Wja3o2vx62.DxDJysLV5r(r14, r1, r2, r3, r13)
            if (r14 != r0) goto L_0x0081
            return r0
        L_0x0081:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x0084:
            oOOO0O0O.oO0O0O.OooOOOO r6 = r1.R7N8DF4OVS()
            java.lang.String r8 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r8)
            int r6 = r6.OooO0oo()
            r8 = 200(0xc8, float:2.8E-43)
            if (r8 > r6) goto L_0x0139
            r8 = 300(0x12c, float:4.2E-43)
            if (r6 >= r8) goto L_0x0139
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r6 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r9 = "Caching response for "
            r8.<init>(r9)
            io.ktor.client.call.HISPj7KHQ7 r9 = r1.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r9 = r9.BsUTWEAMAI()
            io.ktor.http.SJowARcXwM r9 = r9.getUrl()
            r8.append(r9)
            java.lang.String r8 = r8.toString()
            r6.trace(r8)
            io.ktor.client.plugins.cache.HISPj7KHQ7 r6 = r13.$plugin
            r13.L$0 = r14
            r13.L$1 = r1
            r13.label = r5
            r5 = 0
            r6.getClass()
            io.ktor.client.call.HISPj7KHQ7 r8 = r1.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r8 = r8.BsUTWEAMAI()
            java.util.List r9 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo00O(r1)
            java.util.List r8 = oOOO0O0O.o0ooO00o.C6676OooO0o.Oooo00O(r8)
            oOOO0O0O.oO0O0O.OooO0O0 r10 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.BsUTWEAMAI()
            boolean r10 = r9.contains(r10)
            r11 = 0
            if (r10 == 0) goto L_0x00e4
            r6.getClass()
        L_0x00e4:
            if (r10 == 0) goto L_0x00ea
            r6.getClass()
            goto L_0x00ed
        L_0x00ea:
            r6.getClass()
        L_0x00ed:
            oOOO0O0O.oO0O0O.OooO0O0 r10 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.eyd3OXAZgV()
            boolean r9 = r9.contains(r10)
            if (r9 != 0) goto L_0x010f
            oOOO0O0O.oO0O0O.OooO0O0 r9 = oOOO0O0O.oO0O00oO.HISPj7KHQ7.eyd3OXAZgV()
            boolean r8 = r8.contains(r9)
            if (r8 == 0) goto L_0x0102
            goto L_0x010f
        L_0x0102:
            java.util.Map r8 = io.ktor.client.plugins.cache.Wja3o2vx62.R7N8DF4OVS(r1)
            r9 = 0
            r6.getClass()
            java.lang.Object r5 = io.ktor.client.plugins.cache.storage.eyd3OXAZgV.eyd3OXAZgV(r5, r1, r8, r9, r13)
            goto L_0x0110
        L_0x010f:
            r5 = r11
        L_0x0110:
            if (r5 != r0) goto L_0x0113
            return r0
        L_0x0113:
            r12 = r5
            r5 = r14
            r14 = r12
        L_0x0116:
            oOOO0O0O.oO0O00oo.Wja3o2vx62 r14 = (oOOO0O0O.oO0O00oo.C7697Wja3o2vx62) r14
            if (r14 == 0) goto L_0x0138
            io.ktor.client.HISPj7KHQ7 r2 = r13.$scope
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r3 = io.ktor.client.statement.HISPj7KHQ7.DxDJysLV5r(r1)
            oOOO0O0O.oOo00OoO.SJowARcXwM r1 = r1.getCoroutineContext()
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r14 = io.ktor.client.plugins.cache.storage.eyd3OXAZgV.HISPj7KHQ7(r14, r2, r3, r1)
            r13.L$0 = r7
            r13.L$1 = r7
            r13.label = r4
            java.lang.Object r14 = r5.cWbN6pumKk(r14, r13)
            if (r14 != r0) goto L_0x0135
            return r0
        L_0x0135:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        L_0x0138:
            r14 = r5
        L_0x0139:
            oOOO0O0O.oO0O0O.OooOOOO r4 = r1.R7N8DF4OVS()
            oOOO0O0O.oO0O0O.OooOOOO r5 = oOOO0O0O.oO0O0O.OooOOOO.NotModified
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)
            if (r4 == 0) goto L_0x01ba
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r4 = io.ktor.client.plugins.cache.eyd3OXAZgV.HISPj7KHQ7()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "Not modified response for "
            r5.<init>(r6)
            io.ktor.client.call.HISPj7KHQ7 r6 = r1.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r6 = r6.BsUTWEAMAI()
            io.ktor.http.SJowARcXwM r6 = r6.getUrl()
            r5.append(r6)
            java.lang.String r6 = ", replying from cache"
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.trace(r5)
            io.ktor.client.statement.HISPj7KHQ7.eyd3OXAZgV(r1)
            io.ktor.client.plugins.cache.HISPj7KHQ7 r4 = r13.$plugin
            io.ktor.client.call.HISPj7KHQ7 r5 = r1.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r5 = r5.BsUTWEAMAI()
            r13.L$0 = r14
            r13.L$1 = r1
            r13.label = r3
            java.lang.Object r3 = io.ktor.client.plugins.cache.HISPj7KHQ7.HISPj7KHQ7(r4, r5, r1, r13)
            if (r3 != r0) goto L_0x0187
            return r0
        L_0x0187:
            r12 = r3
            r3 = r14
            r14 = r12
        L_0x018a:
            oOOO0O0O.ooOOOoo0.eyd3OXAZgV r14 = (oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV) r14
            if (r14 == 0) goto L_0x01a8
            io.ktor.client.HISPj7KHQ7 r1 = r13.$scope
            oOOO0O0O.oO0O0o.Wja3o2vx62 r1 = r1.OooO0oo()
            oOOO0O0O.oO0O0o.HISPj7KHQ7 r4 = io.ktor.client.plugins.cache.HISPj7KHQ7.HttpResponseFromCache
            r1.HISPj7KHQ7(r4)
            r13.L$0 = r7
            r13.L$1 = r7
            r13.label = r2
            java.lang.Object r14 = r3.cWbN6pumKk(r14, r13)
            if (r14 != r0) goto L_0x01ba
            return r0
        L_0x01a8:
            io.ktor.client.plugins.cache.InvalidCacheStateException r14 = new io.ktor.client.plugins.cache.InvalidCacheStateException
            io.ktor.client.call.HISPj7KHQ7 r0 = r1.o0OOO0o()
            oOOO0O0O.oO0O0O0.Wja3o2vx62 r0 = r0.BsUTWEAMAI()
            io.ktor.http.SJowARcXwM r0 = r0.getUrl()
            r14.<init>(r0)
            throw r14
        L_0x01ba:
            kotlin.Unit r14 = kotlin.Unit.INSTANCE
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.cache.HttpCache$Companion$install$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull C9972eyd3OXAZgV eyd3oxazgv2, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv3) {
        HttpCache$Companion$install$2 httpCache$Companion$install$2 = new HttpCache$Companion$install$2(this.$plugin, this.$scope, eyd3oxazgv3);
        httpCache$Companion$install$2.L$0 = eyd3oxazgv;
        httpCache$Companion$install$2.L$1 = eyd3oxazgv2;
        return httpCache$Companion$install$2.invokeSuspend(Unit.INSTANCE);
    }
}
