package io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0O00o0.OooO0o;
import oOOO0O0O.oO0O0O.C7703OooOO0o;
import oOOO0O0O.oO0O0O.DxDJysLV5r;
import oOOO0O0O.oO0O0O.eyd3OXAZgV;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9932OooO00o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.HttpPlainText$Plugin$install$1", f = "HttpPlainText.kt", l = {130}, m = "invokeSuspend")
final class HttpPlainText$Plugin$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ OooO0o $plugin;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpPlainText$Plugin$install$1(OooO0o oooO0o, C9872eyd3OXAZgV<? super HttpPlainText$Plugin$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$plugin = oooO0o;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            Object obj2 = this.L$1;
            this.$plugin.eyd3OXAZgV((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r());
            if (!(obj2 instanceof String)) {
                return Unit.INSTANCE;
            }
            DxDJysLV5r OoooOOO = C6676OooO0o.OoooOOO((C7703OooOO0o) eyd3oxazgv.DxDJysLV5r());
            if (OoooOOO != null && !C8255OooO0o0.OooO0o(OoooOOO.BsUTWEAMAI(), eyd3OXAZgV.HISPj7KHQ7().BsUTWEAMAI())) {
                return Unit.INSTANCE;
            }
            C9932OooO00o Wja3o2vx62 = OooO0o.Wja3o2vx62(this.$plugin, (io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r(), (String) obj2, OoooOOO);
            this.L$0 = null;
            this.label = 1;
            if (eyd3oxazgv.cWbN6pumKk(Wja3o2vx62, this) == coroutineSingletons) {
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
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull Object obj, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        HttpPlainText$Plugin$install$1 httpPlainText$Plugin$install$1 = new HttpPlainText$Plugin$install$1(this.$plugin, eyd3oxazgv2);
        httpPlainText$Plugin$install$1.L$0 = eyd3oxazgv;
        httpPlainText$Plugin$install$1.L$1 = obj;
        return httpPlainText$Plugin$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
