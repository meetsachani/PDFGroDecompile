package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oO0oOOoO.C8296DxDJysLV5r;

public final class SliderKt$RangeSlider$2$endThumbSemantics$1$1 extends Lambda implements Function1<Float, Unit> {
    final /* synthetic */ float $coercedStart;
    final /* synthetic */ o00000O $onValueChangeState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$RangeSlider$2$endThumbSemantics$1$1(o00000O o00000o, float f) {
        super(1);
        this.$onValueChangeState = o00000o;
        this.$coercedStart = f;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Number) obj).floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(float f) {
        ((Function1) this.$onValueChangeState.getValue()).invoke(new C8296DxDJysLV5r(this.$coercedStart, f));
    }
}
