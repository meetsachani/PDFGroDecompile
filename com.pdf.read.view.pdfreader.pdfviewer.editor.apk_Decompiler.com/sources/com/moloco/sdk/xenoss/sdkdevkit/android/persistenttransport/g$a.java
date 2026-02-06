package com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.NonPersistentHttpRequestImpl$send$1", f = "NonPersistentHttpRequest.kt", l = {48, 52}, m = "invokeSuspend")
public final class g$a extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public int f6815b;
    public final /* synthetic */ DxDJysLV5r c;
    public final /* synthetic */ String d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g$a(DxDJysLV5r dxDJysLV5r, String str, C9872eyd3OXAZgV<? super g$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = dxDJysLV5r;
        this.d = str;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((g$a) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new g$a(this.c, this.d, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0075  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.f6815b
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0021
            if (r1 == r4) goto L_0x001b
            if (r1 != r3) goto L_0x0013
            int r1 = r12.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0082
        L_0x0013:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x001b:
            int r1 = r12.a
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0068
        L_0x0021:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            r1 = r2
        L_0x0025:
            r13 = 5
            if (r1 >= r13) goto L_0x0084
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.DxDJysLV5r r13 = r12.c
            r5 = 0
            android.content.Context r5 = oOOO0O0O.o0000O0.DxDJysLV5r.eyd3OXAZgV(r5)
            r13.getClass()
            boolean r13 = com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.DxDJysLV5r.Wja3o2vx62(r5)
            com.moloco.sdk.internal.MolocoLogger r5 = com.moloco.sdk.internal.MolocoLogger.INSTANCE
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "Network available: "
            r6.<init>(r7)
            r6.append(r13)
            java.lang.String r7 = " for non persistent request"
            r6.append(r7)
            java.lang.String r7 = r6.toString()
            r8 = 0
            r9 = 0
            java.lang.String r6 = "NonPersistentRequest"
            r10 = 12
            r11 = 0
            com.moloco.sdk.internal.MolocoLogger.info$default(r5, r6, r7, r8, r9, r10, r11)
            if (r13 == 0) goto L_0x006f
            com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.DxDJysLV5r r13 = r12.c
            io.ktor.client.HISPj7KHQ7 r13 = r13.Wja3o2vx62
            java.lang.String r5 = r12.d
            r12.a = r1
            r12.f6815b = r4
            java.lang.Object r13 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.DxDJysLV5r(r13, r5, r12)
            if (r13 != r0) goto L_0x0068
            return r0
        L_0x0068:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            goto L_0x0070
        L_0x006f:
            r13 = r2
        L_0x0070:
            if (r13 == 0) goto L_0x0075
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L_0x0075:
            r12.a = r1
            r12.f6815b = r3
            r5 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r13 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r5, r12)
            if (r13 != r0) goto L_0x0082
            return r0
        L_0x0082:
            int r1 = r1 + r4
            goto L_0x0025
        L_0x0084:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.persistenttransport.g$a.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
