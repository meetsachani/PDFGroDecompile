package androidx.compose.foundation.lazy.grid;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0908OooO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.foundation.lazy.grid.LazyGridState$scrollToItem$2", f = "LazyGridState.kt", l = {}, m = "invokeSuspend")
final class LazyGridState$scrollToItem$2 extends SuspendLambda implements Function2<C0908OooO, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ int $scrollOffset;
    int label;
    final /* synthetic */ SJowARcXwM this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridState$scrollToItem$2(SJowARcXwM sJowARcXwM, int i, int i2, C9872eyd3OXAZgV<? super LazyGridState$scrollToItem$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = sJowARcXwM;
        this.$index = i;
        this.$scrollOffset = i2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new LazyGridState$scrollToItem$2(this.this$0, this.$index, this.$scrollOffset, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.this$0.OooOOO(this.$index, this.$scrollOffset);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C0908OooO oooO, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((LazyGridState$scrollToItem$2) create(oooO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
