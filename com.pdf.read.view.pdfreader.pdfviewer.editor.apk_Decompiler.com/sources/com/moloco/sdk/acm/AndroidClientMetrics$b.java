package com.moloco.sdk.acm;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.acm.AndroidClientMetrics$processQueuedEvents$1", f = "AndroidClientMetrics.kt", l = {234, 235}, m = "invokeSuspend")
public final class AndroidClientMetrics$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f4136b;

    public AndroidClientMetrics$b(C9872eyd3OXAZgV<? super AndroidClientMetrics$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((AndroidClientMetrics$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new AndroidClientMetrics$b(eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x0078  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.f4136b
            r2 = 0
            java.lang.String r3 = "it"
            java.lang.String r4 = "eventProcessor"
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L_0x0029
            if (r1 == r6) goto L_0x0021
            if (r1 != r5) goto L_0x0019
            java.lang.Object r1 = r10.a
            java.util.Iterator r1 = (java.util.Iterator) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x0072
        L_0x0019:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0021:
            java.lang.Object r1 = r10.a
            java.util.Iterator r1 = (java.util.Iterator) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x0034
        L_0x0029:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            java.util.concurrent.CopyOnWriteArrayList r11 = com.moloco.sdk.acm.HISPj7KHQ7.preInitTimerList
            java.util.Iterator r1 = r11.iterator()
        L_0x0034:
            boolean r11 = r1.hasNext()
            if (r11 == 0) goto L_0x006a
            java.lang.Object r11 = r1.next()
            com.moloco.sdk.acm.SJowARcXwM r11 = (com.moloco.sdk.acm.SJowARcXwM) r11
            com.moloco.sdk.acm.eventprocessing.DxDJysLV5r r7 = com.moloco.sdk.acm.HISPj7KHQ7.eventProcessor
            if (r7 == 0) goto L_0x0066
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r3)
            r10.a = r1
            r10.f4136b = r6
            com.moloco.sdk.acm.eventprocessing.BsUTWEAMAI r7 = (com.moloco.sdk.acm.eventprocessing.BsUTWEAMAI) r7
            kotlinx.coroutines.eyd3OXAZgV r8 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            com.moloco.sdk.acm.eventprocessing.i$d r9 = new com.moloco.sdk.acm.eventprocessing.i$d
            r9.<init>(r11, r7, r2)
            java.lang.Object r11 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r8, r9, r10)
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r11 != r7) goto L_0x0061
            goto L_0x0063
        L_0x0061:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        L_0x0063:
            if (r11 != r0) goto L_0x0034
            return r0
        L_0x0066:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r4)
            throw r2
        L_0x006a:
            java.util.concurrent.CopyOnWriteArrayList r11 = com.moloco.sdk.acm.HISPj7KHQ7.preInitCountList
            java.util.Iterator r1 = r11.iterator()
        L_0x0072:
            boolean r11 = r1.hasNext()
            if (r11 == 0) goto L_0x00a8
            java.lang.Object r11 = r1.next()
            com.moloco.sdk.acm.DxDJysLV5r r11 = (com.moloco.sdk.acm.DxDJysLV5r) r11
            com.moloco.sdk.acm.eventprocessing.DxDJysLV5r r6 = com.moloco.sdk.acm.HISPj7KHQ7.eventProcessor
            if (r6 == 0) goto L_0x00a4
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r11, r3)
            r10.a = r1
            r10.f4136b = r5
            com.moloco.sdk.acm.eventprocessing.BsUTWEAMAI r6 = (com.moloco.sdk.acm.eventprocessing.BsUTWEAMAI) r6
            kotlinx.coroutines.eyd3OXAZgV r7 = oOOO0O0O.oO0oOoO0.C8374OooOooO.Wja3o2vx62()
            com.moloco.sdk.acm.eventprocessing.i$b r8 = new com.moloco.sdk.acm.eventprocessing.i$b
            r8.<init>(r6, r11, r2)
            java.lang.Object r11 = kotlinx.coroutines.HISPj7KHQ7.OooO0Oo(r7, r8, r10)
            kotlin.coroutines.intrinsics.CoroutineSingletons r6 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            if (r11 != r6) goto L_0x009f
            goto L_0x00a1
        L_0x009f:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
        L_0x00a1:
            if (r11 != r0) goto L_0x0072
            return r0
        L_0x00a4:
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.Ooooo00(r4)
            throw r2
        L_0x00a8:
            java.util.concurrent.CopyOnWriteArrayList r11 = com.moloco.sdk.acm.HISPj7KHQ7.preInitTimerList
            r11.clear()
            java.util.concurrent.CopyOnWriteArrayList r11 = com.moloco.sdk.acm.HISPj7KHQ7.preInitCountList
            r11.clear()
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.acm.AndroidClientMetrics$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
