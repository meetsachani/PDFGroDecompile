package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.CountdownFlowKt$countdownSecondsFlow$1", f = "CountdownFlow.kt", l = {26, 29, 30}, m = "invokeSuspend")
public final class g$a extends SuspendLambda implements Function2<C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6470b;
    public /* synthetic */ Object c;
    public final /* synthetic */ int d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g$a(int i, C9872eyd3OXAZgV<? super g$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.d = i;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8510cWbN6pumKk cwbn6pumkk, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((g$a) create(cwbn6pumkk, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        g$a g_a = new g$a(this.d, eyd3oxazgv);
        g_a.c = obj;
        return g_a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0071 A[RETURN] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.f6470b
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x002c
            if (r1 == r4) goto L_0x0022
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            goto L_0x0022
        L_0x0010:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0018:
            int r1 = r7.a
            java.lang.Object r4 = r7.c
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r4 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x005e
        L_0x0022:
            int r1 = r7.a
            java.lang.Object r4 = r7.c
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r4 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0048
        L_0x002c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Object r8 = r7.c
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r8 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r8
            int r1 = r7.d
            oOOO0O0O.oO0oO00o.OooO0oO r5 = new oOOO0O0O.oO0oO00o.OooO0oO
            r5.<init>(r1)
            r7.c = r8
            r7.a = r1
            r7.f6470b = r4
            java.lang.Object r4 = r8.emit(r5, r7)
            if (r4 != r0) goto L_0x0047
            return r0
        L_0x0047:
            r4 = r8
        L_0x0048:
            r8 = 0
            int r8 = java.lang.Integer.compareUnsigned(r1, r8)
            if (r8 <= 0) goto L_0x0072
            r7.c = r4
            r7.a = r1
            r7.f6470b = r3
            r5 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r8 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r5, r7)
            if (r8 != r0) goto L_0x005e
            return r0
        L_0x005e:
            int r1 = r1 + -1
            oOOO0O0O.oO0oO00o.OooO0oO r8 = new oOOO0O0O.oO0oO00o.OooO0oO
            r8.<init>(r1)
            r7.c = r4
            r7.a = r1
            r7.f6470b = r2
            java.lang.Object r8 = r4.emit(r8, r7)
            if (r8 != r0) goto L_0x0048
            return r0
        L_0x0072:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.g$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
