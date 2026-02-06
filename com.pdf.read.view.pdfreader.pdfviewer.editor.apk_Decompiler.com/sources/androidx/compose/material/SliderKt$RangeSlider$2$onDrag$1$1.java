package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;
import oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r;

public final class SliderKt$RangeSlider$2$onDrag$1$1 extends Lambda implements Function2<Boolean, Float, Unit> {
    final /* synthetic */ Ref$FloatRef $maxPx;
    final /* synthetic */ Ref$FloatRef $minPx;
    final /* synthetic */ o00000O $onValueChangeState;
    final /* synthetic */ C3036Oooo0oO $rawOffsetEnd;
    final /* synthetic */ C3036Oooo0oO $rawOffsetStart;
    final /* synthetic */ C8295BsUTWEAMAI $valueRange;
    final /* synthetic */ C8295BsUTWEAMAI $values;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$RangeSlider$2$onDrag$1$1(C3036Oooo0oO oooo0oO, C3036Oooo0oO oooo0oO2, C8295BsUTWEAMAI bsUTWEAMAI, Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, o00000O o00000o, C8295BsUTWEAMAI bsUTWEAMAI2) {
        super(2);
        this.$rawOffsetStart = oooo0oO;
        this.$rawOffsetEnd = oooo0oO2;
        this.$values = bsUTWEAMAI;
        this.$minPx = ref$FloatRef;
        this.$maxPx = ref$FloatRef2;
        this.$onValueChangeState = o00000o;
        this.$valueRange = bsUTWEAMAI2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke(((Boolean) obj).booleanValue(), ((Number) obj2).floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z, float f) {
        C8296DxDJysLV5r dxDJysLV5r;
        if (z) {
            C3036Oooo0oO oooo0oO = this.$rawOffsetStart;
            oooo0oO.setValue(Float.valueOf(((Number) oooo0oO.getValue()).floatValue() + f));
            this.$rawOffsetEnd.setValue(Float.valueOf(SliderKt$RangeSlider$2.invoke$scaleToOffset(this.$valueRange, this.$minPx, this.$maxPx, ((Number) ((C8296DxDJysLV5r) this.$values).Wja3o2vx62()).floatValue())));
            float floatValue = ((Number) this.$rawOffsetEnd.getValue()).floatValue();
            dxDJysLV5r = new C8296DxDJysLV5r(C6676OooO0o.Oooo(((Number) this.$rawOffsetStart.getValue()).floatValue(), this.$minPx.element, floatValue), floatValue);
        } else {
            C3036Oooo0oO oooo0oO2 = this.$rawOffsetEnd;
            oooo0oO2.setValue(Float.valueOf(((Number) oooo0oO2.getValue()).floatValue() + f));
            this.$rawOffsetStart.setValue(Float.valueOf(SliderKt$RangeSlider$2.invoke$scaleToOffset(this.$valueRange, this.$minPx, this.$maxPx, ((Number) ((C8296DxDJysLV5r) this.$values).eyd3OXAZgV()).floatValue())));
            float floatValue2 = ((Number) this.$rawOffsetStart.getValue()).floatValue();
            dxDJysLV5r = new C8296DxDJysLV5r(floatValue2, C6676OooO0o.Oooo(((Number) this.$rawOffsetEnd.getValue()).floatValue(), floatValue2, this.$maxPx.element));
        }
        ((Function1) this.$onValueChangeState.getValue()).invoke(SliderKt$RangeSlider$2.invoke$scaleToUserValue(this.$minPx, this.$maxPx, this.$valueRange, dxDJysLV5r));
    }
}
