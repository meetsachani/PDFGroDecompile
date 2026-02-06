package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000OO.Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.TransformableKt$detectZoom$2", f = "Transformable.kt", l = {97}, m = "invokeSuspend")
final class TransformableKt$detectZoom$2 extends RestrictedSuspendLambda implements Function2<Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;

    public TransformableKt$detectZoom$2(C9872eyd3OXAZgV<? super TransformableKt$detectZoom$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        TransformableKt$detectZoom$2 transformableKt$detectZoom$2 = new TransformableKt$detectZoom$2(eyd3oxazgv);
        transformableKt$detectZoom$2.L$0 = obj;
        return transformableKt$detectZoom$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
            this.label = 1;
            if (cWbN6pumKk.eyd3OXAZgV((Wja3o2vx62) this.L$0, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            kotlin.Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(Wja3o2vx62 wja3o2vx62, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((TransformableKt$detectZoom$2) create(wja3o2vx62, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
