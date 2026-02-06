package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.DraggableKt$draggable$6", f = "Draggable.kt", l = {}, m = "invokeSuspend")
final class DraggableKt$draggable$6 extends SuspendLambda implements Function3<C8365OooOo0, eyd3OXAZgV, C9872eyd3OXAZgV<? super Unit>, Object> {
    int label;

    public DraggableKt$draggable$6(C9872eyd3OXAZgV<? super DraggableKt$draggable$6> eyd3oxazgv) {
        super(3, eyd3oxazgv);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m84invoked4ec7I((C8365OooOo0) obj, ((eyd3OXAZgV) obj2).OooO0OO(), (C9872eyd3OXAZgV) obj3);
    }

    /* renamed from: invoke-d-4ec7I  reason: not valid java name */
    public final Object m84invoked4ec7I(C8365OooOo0 oooOo0, long j, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return new DraggableKt$draggable$6(eyd3oxazgv).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
