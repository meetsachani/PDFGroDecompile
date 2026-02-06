package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import androidx.compose.animation.core.HISPj7KHQ7;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6955OooO0oO;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastProgressBarKt$VastProgressBar$1", f = "VastProgressBar.kt", l = {43, 45, 53}, m = "invokeSuspend")
public final class m$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ HISPj7KHQ7 f6724b;
    public final /* synthetic */ float c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ C6955OooO0oO e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public m$b(HISPj7KHQ7 hISPj7KHQ7, float f, boolean z, C6955OooO0oO oooO0oO, C9872eyd3OXAZgV<? super m$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.f6724b = hISPj7KHQ7;
        this.c = f;
        this.d = z;
        this.e = oooO0oO;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((m$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new m$b(this.f6724b, this.c, this.d, this.e, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0064, code lost:
        if (r13 < 0) goto L_0x0074;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.a
            r2 = 3
            r3 = 1
            r4 = 2
            if (r1 == 0) goto L_0x0021
            if (r1 == r3) goto L_0x001d
            if (r1 == r4) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            goto L_0x0018
        L_0x0010:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0018:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x009c
        L_0x001d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0036
        L_0x0021:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            androidx.compose.animation.core.HISPj7KHQ7 r13 = r12.f6724b
            float r1 = r12.c
            java.lang.Float r5 = new java.lang.Float
            r5.<init>(r1)
            r12.a = r3
            java.lang.Object r13 = r13.OooO0Oo(r5, r12)
            if (r13 != r0) goto L_0x0036
            return r0
        L_0x0036:
            boolean r13 = r12.d
            if (r13 == 0) goto L_0x0091
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0oO r13 = r12.e
            boolean r13 = r13 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6954OooO0o0
            if (r13 == 0) goto L_0x0091
            androidx.compose.animation.core.HISPj7KHQ7 r5 = r12.f6724b
            java.lang.Float r6 = new java.lang.Float
            r13 = 1065353216(0x3f800000, float:1.0)
            r6.<init>(r13)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0oO r13 = r12.e
            boolean r1 = r13 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0OO
            r2 = 0
            if (r1 == 0) goto L_0x0051
            goto L_0x0074
        L_0x0051:
            boolean r1 = r13 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6954OooO0o0
            if (r1 == 0) goto L_0x0067
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0o0 r13 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6954OooO0o0) r13
            long r7 = r13.Wja3o2vx62
            r9 = 0
            int r1 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r1 != 0) goto L_0x0060
            goto L_0x0074
        L_0x0060:
            long r9 = r13.HISPj7KHQ7
            long r7 = r7 - r9
            int r13 = (int) r7
            if (r13 >= 0) goto L_0x0075
            goto L_0x0074
        L_0x0067:
            boolean r1 = r13 instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0o
            if (r1 == 0) goto L_0x006c
            goto L_0x0074
        L_0x006c:
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.OooO0Oo r1 = com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.C6953OooO0Oo.HISPj7KHQ7
            boolean r13 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r13, r1)
            if (r13 == 0) goto L_0x008b
        L_0x0074:
            r13 = r2
        L_0x0075:
            oOOO0O0O.Ooooo00.OooO0oo r1 = oOOO0O0O.Ooooo00.C0843OooOO0.Wja3o2vx62()
            oOOO0O0O.Ooooo00.Oooo00o r7 = oOOO0O0O.o00oo000.OooO0O0.Oooo00o(r13, r2, r1, r4)
            r12.a = r4
            r8 = 0
            r9 = 0
            r11 = 12
            r10 = r12
            java.lang.Object r13 = androidx.compose.animation.core.HISPj7KHQ7.BsUTWEAMAI(r5, r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L_0x009c
            return r0
        L_0x008b:
            kotlin.NoWhenBranchMatchedException r13 = new kotlin.NoWhenBranchMatchedException
            r13.<init>()
            throw r13
        L_0x0091:
            androidx.compose.animation.core.HISPj7KHQ7 r13 = r12.f6724b
            r12.a = r2
            java.lang.Object r13 = r13.OooO0o0(r12)
            if (r13 != r0) goto L_0x009c
            return r0
        L_0x009c:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.m$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
