package io.ktor.client.plugins.api;

import io.ktor.client.call.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import oOOO0O0O.oO0O00o.C7678HISPj7KHQ7;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0O0oo0.R7N8DF4OVS;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OOo.C9764HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9931HISPj7KHQ7;
import oOOO0O0O.ooOOOoo0.C9969DxDJysLV5r;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.api.TransformResponseBodyHook$install$1", f = "KtorCallContexts.kt", l = {108, 115}, m = "invokeSuspend")
final class TransformResponseBodyHook$install$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, C9969DxDJysLV5r, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function5<C7678HISPj7KHQ7, C9972eyd3OXAZgV, R7N8DF4OVS, C9764HISPj7KHQ7, C9872eyd3OXAZgV<Object>, Object> $handler;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TransformResponseBodyHook$install$1(Function5<? super C7678HISPj7KHQ7, ? super C9972eyd3OXAZgV, ? super R7N8DF4OVS, ? super C9764HISPj7KHQ7, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function5, C9872eyd3OXAZgV<? super TransformResponseBodyHook$install$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$handler = function5;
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
            C9969DxDJysLV5r dxDJysLV5r = (C9969DxDJysLV5r) eyd3oxazgv2.BsUTWEAMAI();
            C9764HISPj7KHQ7 HISPj7KHQ7 = dxDJysLV5r.HISPj7KHQ7();
            Object Wja3o2vx62 = dxDJysLV5r.Wja3o2vx62();
            if (!(Wja3o2vx62 instanceof R7N8DF4OVS)) {
                return Unit.INSTANCE;
            }
            Function5<C7678HISPj7KHQ7, C9972eyd3OXAZgV, R7N8DF4OVS, C9764HISPj7KHQ7, C9872eyd3OXAZgV<Object>, Object> function5 = this.$handler;
            C7678HISPj7KHQ7 hISPj7KHQ72 = new C7678HISPj7KHQ7(3);
            C9972eyd3OXAZgV R7N8DF4OVS = ((HISPj7KHQ7) eyd3oxazgv2.DxDJysLV5r()).R7N8DF4OVS();
            this.L$0 = eyd3oxazgv2;
            this.L$1 = HISPj7KHQ7;
            this.label = 1;
            Object invoke = function5.invoke(hISPj7KHQ72, R7N8DF4OVS, Wja3o2vx62, HISPj7KHQ7, this);
            if (invoke == coroutineSingletons) {
                return coroutineSingletons;
            }
            eyd3oxazgv = eyd3oxazgv2;
            obj = invoke;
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
        if (obj == null) {
            return Unit.INSTANCE;
        }
        if ((obj instanceof C9931HISPj7KHQ7) || hISPj7KHQ7.Wja3o2vx62().isInstance(obj)) {
            C9969DxDJysLV5r dxDJysLV5r2 = new C9969DxDJysLV5r(hISPj7KHQ7, obj);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 2;
            if (eyd3oxazgv.cWbN6pumKk(dxDJysLV5r2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("transformResponseBody returned " + obj + " but expected value of type " + hISPj7KHQ7);
    }

    @Nullable
    public final Object invoke(@NotNull C7730eyd3OXAZgV eyd3oxazgv, @NotNull C9969DxDJysLV5r dxDJysLV5r, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv2) {
        TransformResponseBodyHook$install$1 transformResponseBodyHook$install$1 = new TransformResponseBodyHook$install$1(this.$handler, eyd3oxazgv2);
        transformResponseBodyHook$install$1.L$0 = eyd3oxazgv;
        return transformResponseBodyHook$install$1.invokeSuspend(Unit.INSTANCE);
    }
}
