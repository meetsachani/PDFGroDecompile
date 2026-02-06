package io.ktor.client.plugins.api;

import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.api.SetupRequest$install$1", f = "CommonHooks.kt", l = {20}, m = "invokeSuspend")
final class SetupRequest$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function2<Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> $handler;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SetupRequest$install$1(Function2<? super Wja3o2vx62, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, C9872eyd3OXAZgV<? super SetupRequest$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$handler = function2;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            Function2<Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$handler;
            Object DxDJysLV5r = ((C7730eyd3OXAZgV) this.L$0).DxDJysLV5r();
            this.label = 1;
            if (function2.invoke(DxDJysLV5r, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        SetupRequest$install$1 setupRequest$install$1 = new SetupRequest$install$1(this.$handler, eyd3oxazgv2);
        setupRequest$install$1.L$0 = eyd3oxazgv;
        return setupRequest$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
