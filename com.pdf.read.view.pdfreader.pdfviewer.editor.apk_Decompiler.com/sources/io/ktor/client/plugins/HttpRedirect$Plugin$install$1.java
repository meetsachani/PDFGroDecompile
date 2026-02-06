package io.ktor.client.plugins;

import io.ktor.client.call.HISPj7KHQ7;
import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O00o0.C7692OooOoO0;
import oOOO0O0O.oO0O00o0.OooO;
import oOOO0O0O.oO0O00o0.OooOO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.HttpRedirect$Plugin$install$1", f = "HttpRedirect.kt", l = {64, 69}, m = "invokeSuspend")
final class HttpRedirect$Plugin$install$1 extends SuspendLambda implements Function3<C7692OooOoO0, Wja3o2vx62, C9872eyd3OXAZgV<? super HISPj7KHQ7>, Object> {
    final /* synthetic */ OooO $plugin;
    final /* synthetic */ io.ktor.client.HISPj7KHQ7 $scope;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpRedirect$Plugin$install$1(OooO oooO, io.ktor.client.HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super HttpRedirect$Plugin$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$plugin = oooO;
        this.$scope = hISPj7KHQ7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Wja3o2vx62 wja3o2vx62;
        C7692OooOoO0 oooOoO0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            C7692OooOoO0 oooOoO02 = (C7692OooOoO0) this.L$0;
            Wja3o2vx62 wja3o2vx622 = (Wja3o2vx62) this.L$1;
            this.L$0 = oooOoO02;
            this.L$1 = wja3o2vx622;
            this.label = 1;
            Object HISPj7KHQ7 = oooOoO02.HISPj7KHQ7(wja3o2vx622, this);
            if (HISPj7KHQ7 == coroutineSingletons) {
                return coroutineSingletons;
            }
            oooOoO0 = oooOoO02;
            wja3o2vx62 = wja3o2vx622;
            obj = HISPj7KHQ7;
        } else if (i == 1) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            wja3o2vx62 = (Wja3o2vx62) this.L$1;
            oooOoO0 = (C7692OooOoO0) this.L$0;
        } else if (i == 2) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) obj;
        if (this.$plugin.checkHttpMethod && !OooOO0.ALLOWED_FOR_REDIRECT.contains(hISPj7KHQ7.BsUTWEAMAI().o00ooo())) {
            return hISPj7KHQ7;
        }
        R7N8DF4OVS r7n8df4ovs = OooO.HISPj7KHQ7;
        boolean HISPj7KHQ72 = this.$plugin.allowHttpsDowngrade;
        io.ktor.client.HISPj7KHQ7 hISPj7KHQ72 = this.$scope;
        this.L$0 = null;
        this.L$1 = null;
        this.label = 2;
        obj = R7N8DF4OVS.eyd3OXAZgV(r7n8df4ovs, oooOoO0, wja3o2vx62, hISPj7KHQ7, HISPj7KHQ72, hISPj7KHQ72, this);
        return obj == coroutineSingletons ? coroutineSingletons : obj;
    }

    @Nullable
    public final Object invoke(@NotNull C7692OooOoO0 oooOoO0, @NotNull Wja3o2vx62 wja3o2vx62, @Nullable C9872eyd3OXAZgV<? super HISPj7KHQ7> eyd3oxazgv) {
        HttpRedirect$Plugin$install$1 httpRedirect$Plugin$install$1 = new HttpRedirect$Plugin$install$1(this.$plugin, this.$scope, eyd3oxazgv);
        httpRedirect$Plugin$install$1.L$0 = oooOoO0;
        httpRedirect$Plugin$install$1.L$1 = wja3o2vx62;
        return httpRedirect$Plugin$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
