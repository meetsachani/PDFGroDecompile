package com.moloco.sdk.internal.publisher;

import android.view.MotionEvent;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.OooOO0;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8487OoooO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.internal.publisher.BannerViewImpl$recreateXenossAd$touchInterceptor$1$2$1", f = "Banner.kt", l = {251}, m = "invokeSuspend")
public final class m$k extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MotionEvent f6321b;
    public final /* synthetic */ OooOO0 c;
    public final /* synthetic */ C6888OooOO0o d;
    public final /* synthetic */ C8487OoooO e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m$k(MotionEvent motionEvent, OooOO0 oooOO0, C6888OooOO0o oooOO0o, C8487OoooO ooooO, C9872eyd3OXAZgV<? super m$k> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6321b = motionEvent;
        this.c = oooOO0;
        this.d = oooOO0o;
        this.e = ooooO;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((m$k) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new m$k(this.f6321b, this.c, this.d, this.e, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0093, code lost:
        if (r0 == r7) goto L_0x0098;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r20) {
        /*
            r19 = this;
            r6 = r19
            kotlin.coroutines.intrinsics.CoroutineSingletons r7 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r6.a
            r1 = 1
            if (r0 == 0) goto L_0x0018
            if (r0 != r1) goto L_0x0010
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            goto L_0x009b
        L_0x0010:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x0018:
            kotlin.Wja3o2vx62.Wja3o2vx62(r20)
            android.view.MotionEvent r0 = r6.f6321b
            if (r0 == 0) goto L_0x009b
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.OooOO0 r2 = r6.c
            com.moloco.sdk.internal.publisher.OooOO0o r3 = r6.d
            oOOO0O0O.oO0oOoo0.OoooO r4 = r6.e
            com.moloco.sdk.internal.services.OooOO0o r5 = r3.o0000oO0
            com.moloco.sdk.internal.publisher.OooO0o r8 = r3.o0000ooO
            java.lang.String r9 = r8.R7N8DF4OVS
            java.lang.String r8 = r8.BsUTWEAMAI
            r6.a = r1
            int r1 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.OooOO0.o0000OO0
            oOOO0O0O.oO0oO00o.SJowARcXwM r1 = com.moloco.sdk.internal.OooOOOO.HISPj7KHQ7
            java.lang.Object r1 = r1.getValue()
            com.moloco.sdk.internal.OooOOO r1 = (com.moloco.sdk.internal.OooOOO) r1
            r2.getClass()
            int r10 = r0.getAction()
            if (r10 != 0) goto L_0x0096
            r10 = 2
            int[] r10 = new int[r10]
            r2.getLocationOnScreen(r10)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.HISPj7KHQ7 r18 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.staticrenderer.model.HISPj7KHQ7
            int r12 = oOOO0O0O.oO0oO0.C8179OooO0oO.o00ooo(r10)
            int r13 = oOOO0O0O.oO0oO0.C8179OooO0oO.o0OOO0o(r10)
            int r14 = r2.getHeight()
            int r15 = r2.getWidth()
            float r2 = r0.getX()
            int r11 = oOOO0O0O.oO0oO0.C8179OooO0oO.o00ooo(r10)
            float r11 = (float) r11
            float r2 = r2 + r11
            int r2 = (int) r2
            float r0 = r0.getY()
            int r10 = oOOO0O0O.oO0oO0.C8179OooO0oO.o0OOO0o(r10)
            float r10 = (float) r10
            float r0 = r0 + r10
            int r0 = (int) r0
            r11 = r18
            r16 = r2
            r17 = r0
            r11.<init>(r12, r13, r14, r15, r16, r17)
            if (r9 == 0) goto L_0x0083
            long r10 = java.lang.System.currentTimeMillis()
            r0 = 0
            r1.HISPj7KHQ7(r9, r10, r0)
        L_0x0083:
            if (r8 == 0) goto L_0x0096
            r0 = r5
            com.moloco.sdk.internal.services.OooOOO0 r0 = (com.moloco.sdk.internal.services.OooOOO0) r0
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.SJowARcXwM r3 = r3.o000
            r1 = r8
            r2 = r18
            r5 = r19
            java.lang.Object r0 = r0.HISPj7KHQ7(r1, r2, r3, r4, r5)
            if (r0 != r7) goto L_0x0096
            goto L_0x0098
        L_0x0096:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x0098:
            if (r0 != r7) goto L_0x009b
            return r7
        L_0x009b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.internal.publisher.m$k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
