package io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O00o0.C7693OooOoOO;
import oOOO0O0O.oO0O00o0.C7694OooOoo0;
import oOOO0O0O.oO0O0O.C7703OooOO0o;
import oOOO0O0O.oO0O0O.OooOO0;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOOOo00.HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.UserAgent$Plugin$install$1", f = "UserAgent.kt", l = {}, m = "invokeSuspend")
final class UserAgent$Plugin$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C7693OooOoOO $plugin;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UserAgent$Plugin$install$1(C7693OooOoOO oooOoOO, C9872eyd3OXAZgV<? super UserAgent$Plugin$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$plugin = oooOoOO;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            HISPj7KHQ7 HISPj7KHQ7 = C7694OooOoo0.LOGGER;
            HISPj7KHQ7.trace("Adding User-Agent header: " + this.$plugin.Wja3o2vx62() + " for " + ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).OyIbF7L6XB());
            C8275HISPj7KHQ7.Oooo0O0((C7703OooOO0o) eyd3oxazgv.DxDJysLV5r(), OooOO0.OooOo00(), this.$plugin.Wja3o2vx62());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        UserAgent$Plugin$install$1 userAgent$Plugin$install$1 = new UserAgent$Plugin$install$1(this.$plugin, eyd3oxazgv2);
        userAgent$Plugin$install$1.L$0 = eyd3oxazgv;
        return userAgent$Plugin$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
