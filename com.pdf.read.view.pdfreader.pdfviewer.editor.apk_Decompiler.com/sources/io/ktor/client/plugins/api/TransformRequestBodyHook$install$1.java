package io.ktor.client.plugins.api;

import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.api.TransformRequestBodyHook$install$1", f = "KtorCallContexts.kt", l = {82, 83}, m = "invokeSuspend")
final class TransformRequestBodyHook$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function5<C7678HISPj7KHQ7, Wja3o2vx62, Object, C9764HISPj7KHQ7, C9872eyd3OXAZgV<? super C9935R7N8DF4OVS>, Object> $handler;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TransformRequestBodyHook$install$1(Function5<? super C7678HISPj7KHQ7, ? super Wja3o2vx62, Object, ? super C9764HISPj7KHQ7, ? super C9872eyd3OXAZgV<? super C9935R7N8DF4OVS>, ? extends Object> function5, C9872eyd3OXAZgV<? super TransformRequestBodyHook$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$handler = function5;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.oO0O0oOo.eyd3OXAZgV} */
    /* JADX WARNING: Multi-variable type inference failed */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0020
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x005e
        L_0x0010:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0018:
            java.lang.Object r1 = r10.L$0
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r1 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x004e
        L_0x0020:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            java.lang.Object r11 = r10.L$0
            r1 = r11
            oOOO0O0O.oO0O0oOo.eyd3OXAZgV r1 = (oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV) r1
            kotlin.jvm.functions.Function5<oOOO0O0O.oO0O00o.HISPj7KHQ7, io.ktor.client.request.Wja3o2vx62, java.lang.Object, oOOO0O0O.oOo00OOo.HISPj7KHQ7, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super oOOO0O0O.oOo0oooO.R7N8DF4OVS>, java.lang.Object> r4 = r10.$handler
            oOOO0O0O.oO0O00o.HISPj7KHQ7 r5 = new oOOO0O0O.oO0O00o.HISPj7KHQ7
            r11 = 2
            r5.<init>(r11)
            java.lang.Object r6 = r1.DxDJysLV5r()
            java.lang.Object r7 = r1.BsUTWEAMAI()
            java.lang.Object r11 = r1.DxDJysLV5r()
            io.ktor.client.request.Wja3o2vx62 r11 = (io.ktor.client.request.Wja3o2vx62) r11
            oOOO0O0O.oOo00OOo.HISPj7KHQ7 r8 = r11.BsUTWEAMAI()
            r10.L$0 = r1
            r10.label = r3
            r9 = r10
            java.lang.Object r11 = r4.invoke(r5, r6, r7, r8, r9)
            if (r11 != r0) goto L_0x004e
            return r0
        L_0x004e:
            oOOO0O0O.oOo0oooO.R7N8DF4OVS r11 = (oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS) r11
            if (r11 == 0) goto L_0x005e
            r3 = 0
            r10.L$0 = r3
            r10.label = r2
            java.lang.Object r11 = r1.cWbN6pumKk(r11, r10)
            if (r11 != r0) goto L_0x005e
            return r0
        L_0x005e:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.client.plugins.api.TransformRequestBodyHook$install$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        TransformRequestBodyHook$install$1 transformRequestBodyHook$install$1 = new TransformRequestBodyHook$install$1(this.$handler, eyd3oxazgv2);
        transformRequestBodyHook$install$1.L$0 = eyd3oxazgv;
        return transformRequestBodyHook$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
