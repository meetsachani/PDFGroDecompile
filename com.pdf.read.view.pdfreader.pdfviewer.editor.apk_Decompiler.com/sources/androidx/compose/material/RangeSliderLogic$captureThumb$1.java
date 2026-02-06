package androidx.compose.material;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.OooooOO.C0931OooO00o;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOO.C0934OooO0Oo;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.RangeSliderLogic$captureThumb$1", f = "Slider.kt", l = {1041}, m = "invokeSuspend")
final class RangeSliderLogic$captureThumb$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ boolean $draggingStart;
    final /* synthetic */ C0931OooO00o $interaction;
    int label;
    final /* synthetic */ C0321OooOooo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RangeSliderLogic$captureThumb$1(C0321OooOooo oooOooo, boolean z, C0931OooO00o oooO00o, C9872eyd3OXAZgV<? super RangeSliderLogic$captureThumb$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.this$0 = oooOooo;
        this.$draggingStart = z;
        this.$interaction = oooO00o;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new RangeSliderLogic$captureThumb$1(this.this$0, this.$draggingStart, this.$interaction, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C0933OooO0OO HISPj7KHQ7 = this.this$0.HISPj7KHQ7(this.$draggingStart);
            C0931OooO00o oooO00o = this.$interaction;
            this.label = 1;
            if (((C0934OooO0Oo) HISPj7KHQ7).HISPj7KHQ7(oooO00o, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((RangeSliderLogic$captureThumb$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
