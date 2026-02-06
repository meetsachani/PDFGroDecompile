package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.C6913OooO0o0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.DxDJysLV5r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.VastBannerView$listenToPlayerEvents$1", f = "VastBannerView.kt", l = {}, m = "invokeSuspend")
public final class h0$a extends SuspendLambda implements Function2<DxDJysLV5r, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6472b;
    public final /* synthetic */ OooO c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h0$a(OooO oooO, C9872eyd3OXAZgV<? super h0$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = oooO;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull DxDJysLV5r dxDJysLV5r, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((h0$a) create(dxDJysLV5r, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        h0$a h0_a = new h0$a(this.c, eyd3oxazgv);
        h0_a.f6472b = obj;
        return h0_a;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) this.f6472b;
            if (C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.Wja3o2vx62.SJowARcXwM)) {
                C6913OooO0o0 oooO0o0 = (C6913OooO0o0) this.c.getAdShowListener();
                if (oooO0o0 != null) {
                    oooO0o0.a(true);
                }
            } else if (C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.Wja3o2vx62.eyd3OXAZgV)) {
                C6913OooO0o0 oooO0o02 = (C6913OooO0o0) this.c.getAdShowListener();
                if (oooO0o02 != null) {
                    oooO0o02.a(false);
                }
            } else if (C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.Wja3o2vx62.HISPj7KHQ7)) {
                C6913OooO0o0 oooO0o03 = (C6913OooO0o0) this.c.getAdShowListener();
                if (oooO0o03 != null) {
                    oooO0o03.a();
                }
            } else if (dxDJysLV5r instanceof eyd3OXAZgV) {
                C6913OooO0o0 oooO0o04 = (C6913OooO0o0) this.c.getAdShowListener();
                if (oooO0o04 != null) {
                    oooO0o04.HISPj7KHQ7(((eyd3OXAZgV) dxDJysLV5r).HISPj7KHQ7);
                }
            } else if (!C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.Wja3o2vx62.R7N8DF4OVS) && !C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.Wja3o2vx62.Wja3o2vx62) && !C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.Wja3o2vx62.DxDJysLV5r) && !C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.Wja3o2vx62.cWbN6pumKk)) {
                C8255OooO0o0.OooO0o(dxDJysLV5r, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.Wja3o2vx62.BsUTWEAMAI);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
