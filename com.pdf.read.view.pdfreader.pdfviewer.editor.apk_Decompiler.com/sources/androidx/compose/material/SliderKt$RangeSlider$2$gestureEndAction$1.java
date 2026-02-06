package androidx.compose.material;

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
import oOOO0O0O.Ooooo00.C0866Oooo00o;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;
import oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class SliderKt$RangeSlider$2$gestureEndAction$1 extends Lambda implements Function1<Boolean, Unit> {
    final /* synthetic */ Ref$FloatRef $maxPx;
    final /* synthetic */ Ref$FloatRef $minPx;
    final /* synthetic */ Function0<Unit> $onValueChangeFinished;
    final /* synthetic */ o00000O $onValueChangeState;
    final /* synthetic */ C3036Oooo0oO $rawOffsetEnd;
    final /* synthetic */ C3036Oooo0oO $rawOffsetStart;
    final /* synthetic */ C8365OooOo0 $scope;
    final /* synthetic */ List<Float> $tickFractions;
    final /* synthetic */ C8295BsUTWEAMAI $valueRange;

    @C8241eyd3OXAZgV(c = "androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1$1", f = "Slider.kt", l = {352}, m = "invokeSuspend")
    /* renamed from: androidx.compose.material.SliderKt$RangeSlider$2$gestureEndAction$1$1  reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
        int label;

        public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
            return new AnonymousClass1(floatValue, OooO00o, function02, z2, oooo0oO, oooo0oO2, o00000o, ref$FloatRef, ref$FloatRef2, bsUTWEAMAI, eyd3oxazgv);
        }

        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                Wja3o2vx62.Wja3o2vx62(obj);
                androidx.compose.animation.core.HISPj7KHQ7 Wja3o2vx62 = SJowARcXwM.Wja3o2vx62(floatValue);
                Float f = new Float(OooO00o);
                C0866Oooo00o OyIbF7L6XB = C0325Oooo0O0.SliderToTickAnimation;
                Float f2 = new Float(0.0f);
                final boolean z = z2;
                final C3036Oooo0oO oooo0oO = oooo0oO;
                final C3036Oooo0oO oooo0oO2 = oooo0oO2;
                final o00000O o00000o = o00000o;
                final Ref$FloatRef ref$FloatRef = ref$FloatRef;
                final Ref$FloatRef ref$FloatRef2 = ref$FloatRef2;
                final C8295BsUTWEAMAI bsUTWEAMAI = bsUTWEAMAI;
                AnonymousClass1 r8 = new Function1<androidx.compose.animation.core.HISPj7KHQ7, Unit>() {
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((androidx.compose.animation.core.HISPj7KHQ7) obj);
                        return Unit.INSTANCE;
                    }

                    public final void invoke(androidx.compose.animation.core.HISPj7KHQ7 hISPj7KHQ7) {
                        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "$this$animateTo");
                        (z ? oooo0oO : oooo0oO2).setValue(hISPj7KHQ7.OooO00o());
                        ((Function1) o00000o.getValue()).invoke(SliderKt$RangeSlider$2.access$invoke$scaleToUserValue(ref$FloatRef, ref$FloatRef2, bsUTWEAMAI, new C8296DxDJysLV5r(((Number) oooo0oO.getValue()).floatValue(), ((Number) oooo0oO2.getValue()).floatValue())));
                    }
                };
                this.label = 1;
                if (Wja3o2vx62.DxDJysLV5r(f, OyIbF7L6XB, f2, r8, this) == coroutineSingletons) {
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
    public SliderKt$RangeSlider$2$gestureEndAction$1(C3036Oooo0oO oooo0oO, C3036Oooo0oO oooo0oO2, List<Float> list, Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, Function0<Unit> function0, C8365OooOo0 oooOo0, o00000O o00000o, C8295BsUTWEAMAI bsUTWEAMAI) {
        super(1);
        this.$rawOffsetStart = oooo0oO;
        this.$rawOffsetEnd = oooo0oO2;
        this.$tickFractions = list;
        this.$minPx = ref$FloatRef;
        this.$maxPx = ref$FloatRef2;
        this.$onValueChangeFinished = function0;
        this.$scope = oooOo0;
        this.$onValueChangeState = o00000o;
        this.$valueRange = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        final float floatValue = ((Number) (z ? this.$rawOffsetStart : this.$rawOffsetEnd).getValue()).floatValue();
        final float OooO00o = C0325Oooo0O0.OooO00o(floatValue, this.$tickFractions, this.$minPx.element, this.$maxPx.element);
        if (floatValue == OooO00o) {
            Function0<Unit> function0 = this.$onValueChangeFinished;
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        C8365OooOo0 oooOo0 = this.$scope;
        final Function0<Unit> function02 = this.$onValueChangeFinished;
        final C3036Oooo0oO oooo0oO = this.$rawOffsetStart;
        final C3036Oooo0oO oooo0oO2 = this.$rawOffsetEnd;
        final o00000O o00000o = this.$onValueChangeState;
        final Ref$FloatRef ref$FloatRef = this.$minPx;
        final Ref$FloatRef ref$FloatRef2 = this.$maxPx;
        final C8295BsUTWEAMAI bsUTWEAMAI = this.$valueRange;
        final boolean z2 = z;
        HISPj7KHQ7.SJowARcXwM(oooOo0, (C9869SJowARcXwM) null, (CoroutineStart) null, new AnonymousClass1((C9872eyd3OXAZgV<? super AnonymousClass1>) null), 3);
    }
}
