package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.OooO0OO;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedFullscreenAd$load$1", f = "AggregatedFullscreenAd.kt", l = {99}, m = "invokeSuspend")
public final class c$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OooO0O0 f6443b;
    public final /* synthetic */ long c;
    public final /* synthetic */ eyd3OXAZgV d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public c$b(OooO0O0 oooO0O0, long j, eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super c$b> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.f6443b = oooO0O0;
        this.c = j;
        this.d = eyd3oxazgv;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((c$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new c$b(this.f6443b, this.c, this.d, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            OooO0O0 oooO0O0 = this.f6443b;
            this.a = 1;
            if (OooO0O0.Wja3o2vx62(oooO0O0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        OooO0OO eyd3OXAZgV = this.f6443b.eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            eyd3OXAZgV.HISPj7KHQ7(this.c, new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62(7, (Object) this.d, (Object) this.f6443b));
        }
        return Unit.INSTANCE;
    }
}
