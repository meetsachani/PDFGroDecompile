package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0909OooO00o;
import oOOO0O0O.OooooO0.C0914OooO0o0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.gestures.IgnorePointerDraggableState$drag$2", f = "Draggable.kt", l = {478}, m = "invokeSuspend")
final class IgnorePointerDraggableState$drag$2 extends SuspendLambda implements Function2<C0909OooO00o, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function2<C0914OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public IgnorePointerDraggableState$drag$2(SJowARcXwM sJowARcXwM, Function2<? super C0914OooO0o0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, C9872eyd3OXAZgV<? super IgnorePointerDraggableState$drag$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = sJowARcXwM;
        this.$block = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        IgnorePointerDraggableState$drag$2 ignorePointerDraggableState$drag$2 = new IgnorePointerDraggableState$drag$2(this.this$0, this.$block, eyd3oxazgv);
        ignorePointerDraggableState$drag$2.L$0 = obj;
        return ignorePointerDraggableState$drag$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.this$0.eyd3OXAZgV((C0909OooO00o) this.L$0);
            Function2<C0914OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$block;
            SJowARcXwM sJowARcXwM = this.this$0;
            this.label = 1;
            if (function2.invoke(sJowARcXwM, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C0909OooO00o oooO00o, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((IgnorePointerDraggableState$drag$2) create(oooO00o, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
