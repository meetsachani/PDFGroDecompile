package androidx.compose.material;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.SliderKt$Slider$3$drag$1$1", f = "Slider.kt", l = {}, m = "invokeSuspend")
public final class SliderKt$Slider$3$drag$1$1 extends SuspendLambda implements Function3<C8365OooOo0, Float, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ o00000O $gestureEndAction;
    /* synthetic */ float F$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$Slider$3$drag$1$1(o00000O o00000o, C9872eyd3OXAZgV<? super SliderKt$Slider$3$drag$1$1> eyd3oxazgv) {
        super(3, eyd3oxazgv);
        this.$gestureEndAction = o00000o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((C8365OooOo0) obj, ((Number) obj2).floatValue(), (C9872eyd3OXAZgV<? super Unit>) (C9872eyd3OXAZgV) obj3);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            ((Function1) this.$gestureEndAction.getValue()).invoke(new Float(this.F$0));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(C8365OooOo0 oooOo0, float f, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        SliderKt$Slider$3$drag$1$1 sliderKt$Slider$3$drag$1$1 = new SliderKt$Slider$3$drag$1$1(this.$gestureEndAction, eyd3oxazgv);
        sliderKt$Slider$3$drag$1$1.F$0 = f;
        return sliderKt$Slider$3$drag$1$1.invokeSuspend(Unit.INSTANCE);
    }
}
