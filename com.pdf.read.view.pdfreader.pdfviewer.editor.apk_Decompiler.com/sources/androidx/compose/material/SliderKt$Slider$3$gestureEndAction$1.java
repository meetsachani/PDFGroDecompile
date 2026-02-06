package androidx.compose.material;

import androidx.compose.foundation.MutatePriority;
import java.util.List;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class SliderKt$Slider$3$gestureEndAction$1 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ Oooo0 $draggableState;
    final /* synthetic */ Ref$FloatRef $maxPx;
    final /* synthetic */ Ref$FloatRef $minPx;
    final /* synthetic */ Function0<Unit> $onValueChangeFinished;
    final /* synthetic */ C3036Oooo0oO $rawOffset;
    final /* synthetic */ C8365OooOo0 $scope;
    final /* synthetic */ List<Float> $tickFractions;

    @C8241eyd3OXAZgV(c = "androidx.compose.material.SliderKt$Slider$3$gestureEndAction$1$1", f = "Slider.kt", l = {204}, m = "invokeSuspend")
    /* renamed from: androidx.compose.material.SliderKt$Slider$3$gestureEndAction$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(oooo0, floatValue, OooO00o, f2, function02, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                Oooo0 oooo0 = oooo0;
                float f = floatValue;
                float f2 = OooO00o;
                float f3 = f2;
                this.label = 1;
                int i2 = C0325Oooo0O0.HISPj7KHQ7;
                Object HISPj7KHQ7 = oooo0.HISPj7KHQ7(MutatePriority.Default, new SliderKt$animateToTarget$2(f, f2, f3, (C9872eyd3OXAZgV<? super SliderKt$animateToTarget$2>) null), this);
                if (HISPj7KHQ7 != coroutineSingletons) {
                    HISPj7KHQ7 = Unit.INSTANCE;
                }
                if (HISPj7KHQ7 == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i == 1) {
                Wja3o2vx62.Wja3o2vx62(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Function0<Unit> function0 = function02;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
            return ((AnonymousClass1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$Slider$3$gestureEndAction$1(C3036Oooo0oO oooo0oO, List<Float> list, Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, C8365OooOo0 oooOo0, Oooo0 oooo0, Function0<Unit> function0) {
        super(1);
        this.$rawOffset = oooo0oO;
        this.$tickFractions = list;
        this.$minPx = ref$FloatRef;
        this.$maxPx = ref$FloatRef2;
        this.$scope = oooOo0;
        this.$draggableState = oooo0;
        this.$onValueChangeFinished = function0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        Function0<Unit> function0;
        final float floatValue = ((Number) this.$rawOffset.getValue()).floatValue();
        final float OooO00o = C0325Oooo0O0.OooO00o(floatValue, this.$tickFractions, this.$minPx.element, this.$maxPx.element);
        if (floatValue != OooO00o) {
            C8365OooOo0 oooOo0 = this.$scope;
            final Oooo0 oooo0 = this.$draggableState;
            final Function0<Unit> function02 = this.$onValueChangeFinished;
            final float f2 = f;
            HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
        } else if (!this.$draggableState.cWbN6pumKk() && (function0 = this.$onValueChangeFinished) != null) {
            function0.invoke();
        }
    }
}
