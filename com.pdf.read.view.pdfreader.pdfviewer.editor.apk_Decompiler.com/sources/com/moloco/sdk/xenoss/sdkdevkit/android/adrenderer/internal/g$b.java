package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo0.C8493OoooOOo;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.CountdownFlowKt$countdownSecondsStateFlow$1", f = "CountdownFlow.kt", l = {53}, m = "invokeSuspend")
public final class g$b extends SuspendLambda implements Function2<C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> {
    public int a;

    /* renamed from: b  reason: collision with root package name */
    public /* synthetic */ Object f6471b;
    public final /* synthetic */ Ref$IntRef c;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public g$b(Ref$IntRef ref$IntRef, C9872eyd3OXAZgV<? super g$b> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.c = ref$IntRef;
    }

    @Nullable
    /* renamed from: a */
    public final Object invoke(@NotNull C8510cWbN6pumKk cwbn6pumkk, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((g$b) create(cwbn6pumkk, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        g$b g_b = new g$b(this.c, eyd3oxazgv);
        g_b.f6471b = obj;
        return g_b;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.a;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8493OoooOOo ooooOOo = new C8493OoooOOo(new g$a(this.c.element, (C9872eyd3OXAZgV<? super g$a>) null));
            C6918OooO0oo oooO0oo = new C6918OooO0oo(0, this.c, (C8510cWbN6pumKk) this.f6471b);
            this.a = 1;
            if (ooooOOo.collect(oooO0oo, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }
}
