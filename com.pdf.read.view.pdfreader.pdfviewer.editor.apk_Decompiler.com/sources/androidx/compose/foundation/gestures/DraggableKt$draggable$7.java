package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.DraggableKt$draggable$7", f = "Draggable.kt", l = {}, m = "invokeSuspend")
final class DraggableKt$draggable$7 extends SuspendLambda implements Function3<C8365OooOo0, Float, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;

    public DraggableKt$draggable$7(C9872eyd3OXAZgV<? super DraggableKt$draggable$7> eyd3oxazgv) {
        super(3, eyd3oxazgv);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((C8365OooOo0) obj, ((Number) obj2).floatValue(), (C9872eyd3OXAZgV<? super Unit>) (C9872eyd3OXAZgV) obj3);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, float f, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return new DraggableKt$draggable$7(eyd3oxazgv).invokeSuspend(Unit.INSTANCE);
    }
}
