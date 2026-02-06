package io.ktor.client.plugins.api;

import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.api.RequestHook$install$1", f = "KtorCallContexts.kt", l = {46}, m = "invokeSuspend")
final class RequestHook$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function4<C7678HISPj7KHQ7, Wja3o2vx62, Object, C9872eyd3OXAZgV<? super Unit>, Object> $handler;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RequestHook$install$1(Function4<? super C7678HISPj7KHQ7, ? super Wja3o2vx62, Object, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function4, C9872eyd3OXAZgV<? super RequestHook$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$handler = function4;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            Function4<C7678HISPj7KHQ7, Wja3o2vx62, Object, C9872eyd3OXAZgV<? super Unit>, Object> function4 = this.$handler;
            C7678HISPj7KHQ7 hISPj7KHQ7 = new C7678HISPj7KHQ7(0);
            Object DxDJysLV5r = eyd3oxazgv.DxDJysLV5r();
            Object BsUTWEAMAI = eyd3oxazgv.BsUTWEAMAI();
            this.label = 1;
            if (function4.invoke(hISPj7KHQ7, DxDJysLV5r, BsUTWEAMAI, this) == coroutineSingletons) {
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
        RequestHook$install$1 requestHook$install$1 = new RequestHook$install$1(this.$handler, eyd3oxazgv2);
        requestHook$install$1.L$0 = eyd3oxazgv;
        return requestHook$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
