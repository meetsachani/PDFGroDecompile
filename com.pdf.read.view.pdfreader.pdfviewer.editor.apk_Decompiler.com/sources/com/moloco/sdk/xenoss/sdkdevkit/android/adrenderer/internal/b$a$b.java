package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.BsUTWEAMAI;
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

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.AggregatedBanner$adLoader$1$load$1", f = "AggregatedBanner.kt", l = {106}, m = "invokeSuspend")
public final class b$a$b extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ cWbN6pumKk f6437b;
    public final /* synthetic */ SJowARcXwM c;
    public final /* synthetic */ long d;
    public final /* synthetic */ eyd3OXAZgV e;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public b$a$b(cWbN6pumKk cwbn6pumkk, SJowARcXwM sJowARcXwM, long j, eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super b$a$b> eyd3oxazgv2) {
        super(2, eyd3oxazgv2);
        this.f6437b = cwbn6pumkk;
        this.c = sJowARcXwM;
        this.d = j;
        this.e = eyd3oxazgv;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((b$a$b) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new b$a$b(this.f6437b, this.c, this.d, this.e, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            cWbN6pumKk cwbn6pumkk = this.f6437b;
            this.a = 1;
            if (cWbN6pumKk.Wja3o2vx62(cwbn6pumkk, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        BsUTWEAMAI DxDJysLV5r = this.c.getBannerImpl();
        if (DxDJysLV5r != null) {
            DxDJysLV5r.HISPj7KHQ7(this.d, new com.moloco.sdk.acm.eventprocessing.Wja3o2vx62(6, (Object) this.e, (Object) this.c));
        }
        return Unit.INSTANCE;
    }
}
