package androidx.compose.material;

import androidx.compose.animation.core.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$FloatRef;
import oOOO0O0O.Ooooo00.C0866Oooo00o;
import oOOO0O0O.OooooO0.C0909OooO00o;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.material.SliderKt$animateToTarget$2", f = "Slider.kt", l = {927}, m = "invokeSuspend")
final class SliderKt$animateToTarget$2 extends SuspendLambda implements Function2<C0909OooO00o, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ float $current;
    final /* synthetic */ float $target;
    final /* synthetic */ float $velocity;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$animateToTarget$2(float f, float f2, float f3, C9872eyd3OXAZgV<? super SliderKt$animateToTarget$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$current = f;
        this.$target = f2;
        this.$velocity = f3;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SliderKt$animateToTarget$2 sliderKt$animateToTarget$2 = new SliderKt$animateToTarget$2(this.$current, this.$target, this.$velocity, eyd3oxazgv);
        sliderKt$animateToTarget$2.L$0 = obj;
        return sliderKt$animateToTarget$2;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            final C0909OooO00o oooO00o = (C0909OooO00o) this.L$0;
            final Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
            float f = this.$current;
            ref$FloatRef.element = f;
            HISPj7KHQ7 Wja3o2vx62 = SJowARcXwM.Wja3o2vx62(f);
            Float f2 = new Float(this.$target);
            C0866Oooo00o OyIbF7L6XB = C0325Oooo0O0.SliderToTickAnimation;
            Float f3 = new Float(this.$velocity);
            AnonymousClass1 r8 = new Function1<HISPj7KHQ7, Unit>() {
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((HISPj7KHQ7) obj);
                    return Unit.INSTANCE;
                }

                public final void invoke(HISPj7KHQ7 hISPj7KHQ7) {
                    C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$animateTo");
                    oooO00o.HISPj7KHQ7(((Number) hISPj7KHQ7.OooO00o()).floatValue() - ref$FloatRef.element);
                    ref$FloatRef.element = ((Number) hISPj7KHQ7.OooO00o()).floatValue();
                }
            };
            this.label = 1;
            if (Wja3o2vx62.DxDJysLV5r(f2, OyIbF7L6XB, f3, r8, this) == coroutineSingletons) {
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
        return ((SliderKt$animateToTarget$2) create(oooO00o, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
