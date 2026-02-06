package androidx.compose.material;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.OooO0O0;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooO0.C0909OooO00o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.SliderDraggableState$drag$2", f = "Slider.kt", l = {1156}, m = "invokeSuspend")
final class SliderDraggableState$drag$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function2<C0909OooO00o, C9872eyd3OXAZgV<? super Unit>, Object> $block;
    final /* synthetic */ MutatePriority $dragPriority;
    int label;
    final /* synthetic */ Oooo0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderDraggableState$drag$2(Oooo0 oooo0, MutatePriority mutatePriority, Function2<? super C0909OooO00o, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, C9872eyd3OXAZgV<? super SliderDraggableState$drag$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooo0;
        this.$dragPriority = mutatePriority;
        this.$block = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new SliderDraggableState$drag$2(this.this$0, this.$dragPriority, this.$block, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Oooo0.BsUTWEAMAI(this.this$0, true);
            OooO0O0 DxDJysLV5r = this.this$0.scrollMutex;
            C0909OooO00o eyd3OXAZgV = this.this$0.dragScope;
            MutatePriority mutatePriority = this.$dragPriority;
            Function2<C0909OooO00o, C9872eyd3OXAZgV<? super Unit>, Object> function2 = this.$block;
            this.label = 1;
            if (DxDJysLV5r.DxDJysLV5r(eyd3OXAZgV, mutatePriority, function2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Oooo0.BsUTWEAMAI(this.this$0, false);
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SliderDraggableState$drag$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
