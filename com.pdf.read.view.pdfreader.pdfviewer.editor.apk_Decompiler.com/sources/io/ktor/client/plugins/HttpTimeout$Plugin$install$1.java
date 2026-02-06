package io.ktor.client.plugins;

import io.ktor.client.call.HISPj7KHQ7;
import io.ktor.client.request.Wja3o2vx62;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.oO0O00o0.C7689OooOo0O;
import oOOO0O0O.oO0O00o0.C7690OooOo0o;
import oOOO0O0O.oO0O00o0.C7692OooOoO0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.HttpTimeout$Plugin$install$1", f = "HttpTimeout.kt", l = {146, 174}, m = "invokeSuspend")
final class HttpTimeout$Plugin$install$1 extends SuspendLambda implements Function3<C7692OooOoO0, Wja3o2vx62, C9872eyd3OXAZgV<? super HISPj7KHQ7>, Object> {
    final /* synthetic */ C7690OooOo0o $plugin;
    final /* synthetic */ io.ktor.client.HISPj7KHQ7 $scope;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HttpTimeout$Plugin$install$1(C7690OooOo0o oooOo0o, io.ktor.client.HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super HttpTimeout$Plugin$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$plugin = oooOo0o;
        this.$scope = hISPj7KHQ7;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            C7692OooOoO0 oooOoO0 = (C7692OooOoO0) this.L$0;
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) this.L$1;
            if (C8255OooO0o0.OoooO00(wja3o2vx62.OyIbF7L6XB().OooO0O0()) || (wja3o2vx62.DxDJysLV5r() instanceof io.ktor.client.request.HISPj7KHQ7)) {
                this.L$0 = null;
                this.label = 1;
                obj = oooOoO0.HISPj7KHQ7(wja3o2vx62, this);
                return obj == coroutineSingletons ? coroutineSingletons : obj;
            }
            OyIbF7L6XB oyIbF7L6XB = C7690OooOo0o.HISPj7KHQ7;
            C7689OooOo0O oooOo0O = (C7689OooOo0O) wja3o2vx62.R7N8DF4OVS();
            if (oooOo0O == null && C7690OooOo0o.BsUTWEAMAI(this.$plugin)) {
                oooOo0O = new C7689OooOo0O();
                wja3o2vx62.OooO0OO(oyIbF7L6XB, oooOo0O);
            }
            if (oooOo0O != null) {
                C7690OooOo0o oooOo0o = this.$plugin;
                io.ktor.client.HISPj7KHQ7 hISPj7KHQ7 = this.$scope;
                Long eyd3OXAZgV = oooOo0O.eyd3OXAZgV();
                if (eyd3OXAZgV == null) {
                    eyd3OXAZgV = oooOo0o.connectTimeoutMillis;
                }
                oooOo0O.R7N8DF4OVS(eyd3OXAZgV);
                Long BsUTWEAMAI = oooOo0O.BsUTWEAMAI();
                if (BsUTWEAMAI == null) {
                    BsUTWEAMAI = oooOo0o.socketTimeoutMillis;
                }
                oooOo0O.SJowARcXwM(BsUTWEAMAI);
                Long DxDJysLV5r = oooOo0O.DxDJysLV5r();
                if (DxDJysLV5r == null) {
                    DxDJysLV5r = oooOo0o.requestTimeoutMillis;
                }
                oooOo0O.cWbN6pumKk(DxDJysLV5r);
                Long DxDJysLV5r2 = oooOo0O.DxDJysLV5r();
                if (DxDJysLV5r2 == null) {
                    DxDJysLV5r2 = oooOo0o.requestTimeoutMillis;
                }
                if (!(DxDJysLV5r2 == null || DxDJysLV5r2.longValue() == Long.MAX_VALUE)) {
                    wja3o2vx62.cWbN6pumKk().Oooo000(new HttpTimeout$Plugin$install$1$1$1(kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(hISPj7KHQ7, (C9869SJowARcXwM) null, (CoroutineStart) null, new HttpTimeout$Plugin$install$1$1$killer$1(DxDJysLV5r2, wja3o2vx62, wja3o2vx62.cWbN6pumKk(), (C9872eyd3OXAZgV<? super HttpTimeout$Plugin$install$1$1$killer$1>) null), 3)));
                }
            }
            this.L$0 = null;
            this.label = 2;
            obj = oooOoO0.HISPj7KHQ7(wja3o2vx62, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
        } else if (i == 2) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    @Nullable
    public final Object invoke(@NotNull C7692OooOoO0 oooOoO0, @NotNull Wja3o2vx62 wja3o2vx62, @Nullable C9872eyd3OXAZgV<? super HISPj7KHQ7> eyd3oxazgv) {
        HttpTimeout$Plugin$install$1 httpTimeout$Plugin$install$1 = new HttpTimeout$Plugin$install$1(this.$plugin, this.$scope, eyd3oxazgv);
        httpTimeout$Plugin$install$1.L$0 = oooOoO0;
        httpTimeout$Plugin$install$1.L$1 = wja3o2vx62;
        return httpTimeout$Plugin$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
