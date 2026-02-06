package io.ktor.client.plugins;

import io.ktor.client.utils.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0O0o0O.BsUTWEAMAI;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.ooOOOoo0.C9972eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.BodyProgress$handle$2", f = "BodyProgress.kt", l = {45}, m = "invokeSuspend")
final class BodyProgress$handle$2 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, C9972eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public BodyProgress$handle$2(C9872eyd3OXAZgV<? super BodyProgress$handle$2> eyd3oxazgv) {
        super(3, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            C9972eyd3OXAZgV eyd3oxazgv2 = (C9972eyd3OXAZgV) this.L$1;
            Function3 function3 = (Function3) ((BsUTWEAMAI) eyd3oxazgv2.o0OOO0o().BsUTWEAMAI().eyd3OXAZgV()).DxDJysLV5r(oOOO0O0O.oO0O00o0.Wja3o2vx62.DownloadProgressListenerAttributeKey);
            if (function3 == null) {
                return Unit.INSTANCE;
            }
            C9972eyd3OXAZgV R7N8DF4OVS = C3607eyd3OXAZgV.Oooo0o(eyd3oxazgv2.o0OOO0o(), HISPj7KHQ7.HISPj7KHQ7(eyd3oxazgv2.Wja3o2vx62(), eyd3oxazgv2.getCoroutineContext(), C6676OooO0o.o000oOoO(eyd3oxazgv2), function3)).R7N8DF4OVS();
            this.L$0 = null;
            this.label = 1;
            if (eyd3oxazgv.cWbN6pumKk(R7N8DF4OVS, this) == coroutineSingletons) {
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
        BodyProgress$handle$2 bodyProgress$handle$2 = new BodyProgress$handle$2(eyd3oxazgv3);
        bodyProgress$handle$2.L$0 = eyd3oxazgv;
        bodyProgress$handle$2.L$1 = eyd3oxazgv2;
        return bodyProgress$handle$2.invokeSuspend(Unit.INSTANCE);
    }
}
