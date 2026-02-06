package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.runtime.Recomposer$awaitIdle$2", f = "Recomposer.kt", l = {}, m = "invokeSuspend")
final class Recomposer$awaitIdle$2 extends SuspendLambda implements Function2<Recomposer$State, C9872eyd3OXAZgV<? super Boolean>, Object> {
    /* synthetic */ Object L$0;
    int label;

    public Recomposer$awaitIdle$2(C9872eyd3OXAZgV<? super Recomposer$awaitIdle$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        Recomposer$awaitIdle$2 recomposer$awaitIdle$2 = new Recomposer$awaitIdle$2(eyd3oxazgv);
        recomposer$awaitIdle$2.L$0 = obj;
        return recomposer$awaitIdle$2;
    }

    public final Object invoke(Recomposer$State recomposer$State, C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        return ((Recomposer$awaitIdle$2) create(recomposer$State, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Boolean.valueOf(((Recomposer$State) this.L$0).compareTo(Recomposer$State.Idle) > 0);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
