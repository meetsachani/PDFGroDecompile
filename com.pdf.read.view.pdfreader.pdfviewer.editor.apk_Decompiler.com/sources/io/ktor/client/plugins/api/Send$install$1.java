package io.ktor.client.plugins.api;

import io.ktor.client.call.HISPj7KHQ7;
import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O00o0.C7692OooOoO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.api.Send$install$1", f = "CommonHooks.kt", l = {41}, m = "invokeSuspend")
final class Send$install$1 extends SuspendLambda implements Function3<C7692OooOoO0, Wja3o2vx62, C9872eyd3OXAZgV<? super HISPj7KHQ7>, Object> {
    final /* synthetic */ Function3<oOOO0O0O.oO0O00o.Wja3o2vx62, Wja3o2vx62, C9872eyd3OXAZgV<? super HISPj7KHQ7>, Object> $handler;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Send$install$1(Function3<? super oOOO0O0O.oO0O00o.Wja3o2vx62, ? super Wja3o2vx62, ? super C9872eyd3OXAZgV<? super HISPj7KHQ7>, ? extends Object> function3, C9872eyd3OXAZgV<? super Send$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$handler = function3;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            Function3<oOOO0O0O.oO0O00o.Wja3o2vx62, Wja3o2vx62, C9872eyd3OXAZgV<? super HISPj7KHQ7>, Object> function3 = this.$handler;
            oOOO0O0O.oO0O00o.Wja3o2vx62 wja3o2vx62 = new oOOO0O0O.oO0O00o.Wja3o2vx62((C7692OooOoO0) this.L$0);
            this.L$0 = null;
            this.label = 1;
            obj = function3.invoke(wja3o2vx62, (Wja3o2vx62) this.L$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    @Nullable
    public final Object invoke(@NotNull C7692OooOoO0 oooOoO0, @NotNull Wja3o2vx62 wja3o2vx62, @Nullable C9872eyd3OXAZgV<? super HISPj7KHQ7> eyd3oxazgv) {
        Send$install$1 send$install$1 = new Send$install$1(this.$handler, eyd3oxazgv);
        send$install$1.L$0 = oooOoO0;
        send$install$1.L$1 = wja3o2vx62;
        return send$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
