package io.ktor.client.plugins;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O000o.HISPj7KHQ7;
import oOOO0O0O.oO0O0o0O.BsUTWEAMAI;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9935R7N8DF4OVS;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.client.plugins.BodyProgress$handle$1", f = "BodyProgress.kt", l = {38}, m = "invokeSuspend")
final class BodyProgress$handle$1 extends SuspendLambda implements Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;

    public BodyProgress$handle$1(C9872eyd3OXAZgV<? super BodyProgress$handle$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C7730eyd3OXAZgV eyd3oxazgv = (C7730eyd3OXAZgV) this.L$0;
            Object obj2 = this.L$1;
            Function3 function3 = (Function3) ((BsUTWEAMAI) ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).eyd3OXAZgV()).DxDJysLV5r(oOOO0O0O.oO0O00o0.Wja3o2vx62.UploadProgressListenerAttributeKey);
            if (function3 == null) {
                return Unit.INSTANCE;
            }
            C8255OooO0o0.OooOO0O(obj2, "null cannot be cast to non-null type io.ktor.http.content.OutgoingContent");
            HISPj7KHQ7 hISPj7KHQ7 = new HISPj7KHQ7((C9935R7N8DF4OVS) obj2, ((io.ktor.client.request.Wja3o2vx62) eyd3oxazgv.DxDJysLV5r()).cWbN6pumKk(), function3);
            this.L$0 = null;
            this.label = 1;
            if (eyd3oxazgv.cWbN6pumKk(hISPj7KHQ7, this) == coroutineSingletons) {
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
        BodyProgress$handle$1 bodyProgress$handle$1 = new BodyProgress$handle$1(eyd3oxazgv2);
        bodyProgress$handle$1.L$0 = eyd3oxazgv;
        bodyProgress$handle$1.L$1 = obj;
        return bodyProgress$handle$1.invokeSuspend(Unit.INSTANCE);
    }
}
