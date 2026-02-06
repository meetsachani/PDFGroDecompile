package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.cWbN6pumKk;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.AdGoNextActionImpl$1", f = "AdGoNextAction.kt", l = {}, m = "invokeSuspend")
public final class d$a extends SuspendLambda implements Function2<C6962OooOO0o, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6681b;

    public d$a(C9872eyd3OXAZgV<? super d$a> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@Nullable C6962OooOO0o oooOO0o, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((d$a) create(oooOO0o, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        d$a d_a = new d$a(eyd3oxazgv);
        d_a.f6681b = obj;
        return d_a;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.a == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C6962OooOO0o oooOO0o = (C6962OooOO0o) this.f6681b;
            cWbN6pumKk cwbn6pumkk = oooOO0o instanceof C6961OooO0oo ? ((C6961OooO0oo) oooOO0o).HISPj7KHQ7 : oooOO0o instanceof OooO ? ((OooO) oooOO0o).HISPj7KHQ7 : null;
            if (cwbn6pumkk == null) {
                return Unit.INSTANCE;
            }
            cwbn6pumkk.reset();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
