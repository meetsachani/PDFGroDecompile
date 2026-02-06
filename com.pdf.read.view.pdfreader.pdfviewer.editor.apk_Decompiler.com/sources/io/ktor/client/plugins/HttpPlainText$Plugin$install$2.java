package io.ktor.client.plugins;

import io.ktor.client.call.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O00o0.OooO0o;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0O0ooO.C7737BsUTWEAMAI;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9969DxDJysLV5r;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.HttpPlainText$Plugin$install$2", f = "HttpPlainText.kt", l = {136, 138}, m = "invokeSuspend")
final class HttpPlainText$Plugin$install$2 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, C9969DxDJysLV5r, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ OooO0o $plugin;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpPlainText$Plugin$install$2(OooO0o oooO0o, C9872eyd3OXAZgV<? super HttpPlainText$Plugin$install$2> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$plugin = oooO0o;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        C7730eyd3OXAZgV eyd3oxazgv;
        C9764HISPj7KHQ7 hISPj7KHQ7;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv2 = (C7730eyd3OXAZgV) this.L$0;
            C9969DxDJysLV5r dxDJysLV5r = (C9969DxDJysLV5r) this.L$1;
            C9764HISPj7KHQ7 HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7();
            Object Wja3o2vx62 = dxDJysLV5r.Wja3o2vx62();
            if (!C8255OooO0o0.OooO0o(HISPj7KHQ7.Wja3o2vx62(), C8256OooO0oO.Wja3o2vx62(String.class)) || !(Wja3o2vx62 instanceof R7N8DF4OVS)) {
                return Unit.INSTANCE;
            }
            this.L$0 = eyd3oxazgv2;
            this.L$1 = HISPj7KHQ7;
            this.label = 1;
            Object OooOo0 = ((R7N8DF4OVS) Wja3o2vx62).OooOo0(Long.MAX_VALUE, this);
            if (OooOo0 == coroutineSingletons) {
                return coroutineSingletons;
            }
            eyd3oxazgv = eyd3oxazgv2;
            obj = OooOo0;
            hISPj7KHQ7 = HISPj7KHQ7;
        } else if (i == 1) {
            hISPj7KHQ7 = (C9764HISPj7KHQ7) this.L$1;
            eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else if (i == 2) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        C9969DxDJysLV5r dxDJysLV5r2 = new C9969DxDJysLV5r(hISPj7KHQ7, this.$plugin.DxDJysLV5r((HISPj7KHQ7) eyd3oxazgv.DxDJysLV5r(), (C7737BsUTWEAMAI) obj));
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        if (eyd3oxazgv.cWbN6pumKk(dxDJysLV5r2, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        return Unit.INSTANCE;
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull C9969DxDJysLV5r dxDJysLV5r, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        HttpPlainText$Plugin$install$2 httpPlainText$Plugin$install$2 = new HttpPlainText$Plugin$install$2(this.$plugin, eyd3oxazgv2);
        httpPlainText$Plugin$install$2.L$0 = eyd3oxazgv;
        httpPlainText$Plugin$install$2.L$1 = dxDJysLV5r;
        return httpPlainText$Plugin$install$2.invokeSuspend(Unit.INSTANCE);
    }
}
