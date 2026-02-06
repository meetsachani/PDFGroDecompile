package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;

public final class SliderKt$Slider$3$draggableState$1$1 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ Ref$FloatRef $maxPx;
    final /* synthetic */ Ref$FloatRef $minPx;
    final /* synthetic */ o00000O $onValueChangeState;
    final /* synthetic */ C3036Oooo0oO $pressOffset;
    final /* synthetic */ C3036Oooo0oO $rawOffset;
    final /* synthetic */ C8295BsUTWEAMAI $valueRange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$Slider$3$draggableState$1$1(C3036Oooo0oO oooo0oO, C3036Oooo0oO oooo0oO2, Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, o00000O o00000o, C8295BsUTWEAMAI bsUTWEAMAI) {
        super(1);
        this.$rawOffset = oooo0oO;
        this.$pressOffset = oooo0oO2;
        this.$minPx = ref$FloatRef;
        this.$maxPx = ref$FloatRef2;
        this.$onValueChangeState = o00000o;
        this.$valueRange = bsUTWEAMAI;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        C3036Oooo0oO oooo0oO = this.$rawOffset;
        oooo0oO.setValue(Float.valueOf(((Number) this.$pressOffset.getValue()).floatValue() + ((Number) oooo0oO.getValue()).floatValue() + f));
        this.$pressOffset.setValue(Float.valueOf(0.0f));
        ((Function1) this.$onValueChangeState.getValue()).invoke(Float.valueOf(SliderKt$Slider$3.invoke$scaleToUserValue(this.$minPx, this.$maxPx, this.$valueRange, C6676OooO0o.Oooo(((Number) this.$rawOffset.getValue()).floatValue(), this.$minPx.element, this.$maxPx.element))));
    }
}
