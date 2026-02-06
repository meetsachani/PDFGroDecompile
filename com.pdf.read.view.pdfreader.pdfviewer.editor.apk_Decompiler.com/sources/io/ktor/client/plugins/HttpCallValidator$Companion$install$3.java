package io.ktor.client.plugins;

import io.ktor.client.call.HISPj7KHQ7;
import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O00o0.C7692OooOoO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.HttpCallValidator$Companion$install$3", f = "HttpCallValidator.kt", l = {151, 152}, m = "invokeSuspend")
final class HttpCallValidator$Companion$install$3 extends SuspendLambda implements Function3<C7692OooOoO0, Wja3o2vx62, C9872eyd3OXAZgV<? super HISPj7KHQ7>, Object> {
    final /* synthetic */ BsUTWEAMAI $plugin;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpCallValidator$Companion$install$3(BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super HttpCallValidator$Companion$install$3> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$plugin = bsUTWEAMAI;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            this.L$0 = null;
            this.label = 1;
            obj = ((C7692OooOoO0) this.L$0).HISPj7KHQ7((Wja3o2vx62) this.L$1, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
        } else if (i == 2) {
            HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) this.L$0;
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            return hISPj7KHQ7;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) obj;
        BsUTWEAMAI bsUTWEAMAI = this.$plugin;
        C9972eyd3OXAZgV R7N8DF4OVS = hISPj7KHQ72.R7N8DF4OVS();
        this.L$0 = hISPj7KHQ72;
        this.label = 2;
        return BsUTWEAMAI.DxDJysLV5r(bsUTWEAMAI, R7N8DF4OVS, this) == coroutineSingletons ? coroutineSingletons : hISPj7KHQ72;
    }

    @Nullable
    public final Object invoke(@NotNull C7692OooOoO0 oooOoO0, @NotNull Wja3o2vx62 wja3o2vx62, @Nullable C9872eyd3OXAZgV<? super HISPj7KHQ7> eyd3oxazgv) {
        HttpCallValidator$Companion$install$3 httpCallValidator$Companion$install$3 = new HttpCallValidator$Companion$install$3(this.$plugin, eyd3oxazgv);
        httpCallValidator$Companion$install$3.L$0 = oooOoO0;
        httpCallValidator$Companion$install$3.L$1 = wja3o2vx62;
        return httpCallValidator$Companion$install$3.invokeSuspend(Unit.INSTANCE);
    }
}
