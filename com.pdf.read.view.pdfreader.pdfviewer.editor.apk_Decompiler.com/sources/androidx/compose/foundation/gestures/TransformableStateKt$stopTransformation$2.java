package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0921OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.TransformableStateKt$stopTransformation$2", f = "TransformableState.kt", l = {}, m = "invokeSuspend")
final class TransformableStateKt$stopTransformation$2 extends SuspendLambda implements Function2<C0921OooOOO0, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;

    public TransformableStateKt$stopTransformation$2(C9872eyd3OXAZgV<? super TransformableStateKt$stopTransformation$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new TransformableStateKt$stopTransformation$2(eyd3oxazgv);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        C2371HISPj7KHQ7.OooOo00(obj);
        return invoke((C0921OooOOO0) null, (C9872eyd3OXAZgV<? super Unit>) (C9872eyd3OXAZgV) obj2);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C0921OooOOO0 oooOOO0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((TransformableStateKt$stopTransformation$2) create(oooOOO0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
