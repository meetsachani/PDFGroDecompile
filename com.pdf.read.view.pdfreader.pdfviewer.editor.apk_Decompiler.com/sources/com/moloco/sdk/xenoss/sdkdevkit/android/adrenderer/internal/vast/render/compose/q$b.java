package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.SJowARcXwM;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.VastVideoPlayerKt$VastVideoPlayer$2", f = "VastVideoPlayer.kt", l = {112, 114}, m = "invokeSuspend")
public final class q$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public Object a;

    /* renamed from: b  reason: collision with root package name */
    public int f6751b;
    public final /* synthetic */ SJowARcXwM c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public q$b(SJowARcXwM sJowARcXwM, C9872eyd3OXAZgV<? super q$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = sJowARcXwM;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((q$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new q$b(this.c, eyd3oxazgv);
    }

    /* JADX WARNING: type inference failed for: r1v5, types: [android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0060  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r7) {
        /*
            r6 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r6.f6751b
            r2 = 0
            r3 = 4
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x0027
            if (r1 == r5) goto L_0x001e
            if (r1 != r4) goto L_0x0016
            java.lang.Object r0 = r6.a
            android.view.View r0 = (android.view.View) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            goto L_0x0057
        L_0x0016:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L_0x001e:
            java.lang.Object r1 = r6.a
            android.view.View r1 = (android.view.View) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            r7 = r1
            goto L_0x0043
        L_0x0027:
            kotlin.Wja3o2vx62.Wja3o2vx62(r7)
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.SJowARcXwM r7 = r6.c
            oOOO0O0O.o0Oo0OOo.OooOoO0 r7 = r7.BsUTWEAMAI()
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.videoplayer.SJowARcXwM r1 = r6.c
            if (r7 != 0) goto L_0x0035
            goto L_0x0038
        L_0x0035:
            r7.setVisibility(r3)
        L_0x0038:
            r6.a = r7
            r6.f6751b = r5
            java.lang.Object r1 = r1.R7N8DF4OVS(r6)
            if (r1 != r0) goto L_0x0043
            return r0
        L_0x0043:
            if (r7 != 0) goto L_0x0046
            goto L_0x0049
        L_0x0046:
            r7.setVisibility(r2)
        L_0x0049:
            r6.a = r7
            r6.f6751b = r4
            r4 = 50
            java.lang.Object r1 = kotlinx.coroutines.HISPj7KHQ7.DxDJysLV5r(r4, r6)
            if (r1 != r0) goto L_0x0056
            return r0
        L_0x0056:
            r0 = r7
        L_0x0057:
            if (r0 != 0) goto L_0x005a
            goto L_0x005d
        L_0x005a:
            r0.setVisibility(r3)
        L_0x005d:
            if (r0 != 0) goto L_0x0060
            goto L_0x0063
        L_0x0060:
            r0.setVisibility(r2)
        L_0x0063:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.q$b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
