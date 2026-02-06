package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;
import oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r;

final class SliderKt$CorrectValueSideEffect$1$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Function1<Float, Float> $scaleToOffset;
    final /* synthetic */ C8295BsUTWEAMAI $trackRange;
    final /* synthetic */ float $value;
    final /* synthetic */ C8295BsUTWEAMAI $valueRange;
    final /* synthetic */ C3036Oooo0oO $valueState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$CorrectValueSideEffect$1$1(C8295BsUTWEAMAI bsUTWEAMAI, Function1<? super Float, Float> function1, float f, C3036Oooo0oO oooo0oO, C8295BsUTWEAMAI bsUTWEAMAI2) {
        super(0);
        this.$valueRange = bsUTWEAMAI;
        this.$scaleToOffset = function1;
        this.$value = f;
        this.$valueState = oooo0oO;
        this.$trackRange = bsUTWEAMAI2;
    }

    public final void invoke() {
        float floatValue = (((Number) ((C8296DxDJysLV5r) this.$valueRange).Wja3o2vx62()).floatValue() - ((Number) ((C8296DxDJysLV5r) this.$valueRange).eyd3OXAZgV()).floatValue()) / ((float) 1000);
        float floatValue2 = this.$scaleToOffset.invoke(Float.valueOf(this.$value)).floatValue();
        if (Math.abs(floatValue2 - ((Number) this.$valueState.getValue()).floatValue()) > floatValue) {
            if (((C8296DxDJysLV5r) this.$trackRange).HISPj7KHQ7((Comparable) this.$valueState.getValue())) {
                this.$valueState.setValue(Float.valueOf(floatValue2));
            }
        }
    }
}
