package androidx.compose.material;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0909OooO00o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.SwipeableState$snapInternalToOffset$2", f = "Swipeable.kt", l = {}, m = "invokeSuspend")
final class SwipeableState$snapInternalToOffset$2 extends SuspendLambda implements Function2<C0909OooO00o, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ float $target;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ C0333OoooO00 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SwipeableState$snapInternalToOffset$2(float f, C0333OoooO00 ooooO00, C9872eyd3OXAZgV<? super SwipeableState$snapInternalToOffset$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$target = f;
        this.this$0 = ooooO00;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SwipeableState$snapInternalToOffset$2 swipeableState$snapInternalToOffset$2 = new SwipeableState$snapInternalToOffset$2(this.$target, this.this$0, eyd3oxazgv);
        swipeableState$snapInternalToOffset$2.L$0 = obj;
        return swipeableState$snapInternalToOffset$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            ((C0909OooO00o) this.L$0).HISPj7KHQ7(this.$target - ((Number) this.this$0.absoluteOffset.getValue()).floatValue());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C0909OooO00o oooO00o, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SwipeableState$snapInternalToOffset$2) create(oooO00o, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
