package io.ktor.client.plugins.api;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.api.ResponseHook$install$1", f = "KtorCallContexts.kt", l = {59}, m = "invokeSuspend")
final class ResponseHook$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function3<C7678HISPj7KHQ7, C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> $handler;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ResponseHook$install$1(Function3<? super C7678HISPj7KHQ7, ? super C9972eyd3OXAZgV, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function3, C9872eyd3OXAZgV<? super ResponseHook$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$handler = function3;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Function3<C7678HISPj7KHQ7, C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> function3 = this.$handler;
            C7678HISPj7KHQ7 hISPj7KHQ7 = new C7678HISPj7KHQ7(1);
            Object BsUTWEAMAI = ((C7730eyd3OXAZgV) this.L$0).BsUTWEAMAI();
            this.label = 1;
            if (function3.invoke(hISPj7KHQ7, BsUTWEAMAI, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull C9972eyd3OXAZgV eyd3oxazgv2, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv3) {
        ResponseHook$install$1 responseHook$install$1 = new ResponseHook$install$1(this.$handler, eyd3oxazgv3);
        responseHook$install$1.L$0 = eyd3oxazgv;
        return responseHook$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
