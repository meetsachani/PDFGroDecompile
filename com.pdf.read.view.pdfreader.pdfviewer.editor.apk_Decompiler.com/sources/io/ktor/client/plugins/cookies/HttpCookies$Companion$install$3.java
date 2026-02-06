package io.ktor.client.plugins.cookies;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.cookies.HttpCookies$Companion$install$3", f = "HttpCookies.kt", l = {124}, m = "invokeSuspend")
final class HttpCookies$Companion$install$3 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ eyd3OXAZgV $plugin;
    /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpCookies$Companion$install$3(eyd3OXAZgV eyd3oxazgv, C9872eyd3OXAZgV<? super HttpCookies$Companion$install$3> eyd3oxazgv2) {
        super(3, eyd3oxazgv2);
        this.$plugin = eyd3oxazgv;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            eyd3OXAZgV eyd3oxazgv = this.$plugin;
            this.label = 1;
            if (eyd3oxazgv.OooO0oo((C9972eyd3OXAZgV) this.L$0, this) == coroutineSingletons) {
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
        HttpCookies$Companion$install$3 httpCookies$Companion$install$3 = new HttpCookies$Companion$install$3(this.$plugin, eyd3oxazgv3);
        httpCookies$Companion$install$3.L$0 = eyd3oxazgv2;
        return httpCookies$Companion$install$3.invokeSuspend(Unit.INSTANCE);
    }
}
