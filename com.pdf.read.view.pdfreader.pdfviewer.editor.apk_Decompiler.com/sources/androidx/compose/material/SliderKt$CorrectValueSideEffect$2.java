package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;

final class SliderKt$CorrectValueSideEffect$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function1<Float, Float> $scaleToOffset;
    final /* synthetic */ C8295BsUTWEAMAI $trackRange;
    final /* synthetic */ float $value;
    final /* synthetic */ C8295BsUTWEAMAI $valueRange;
    final /* synthetic */ C3036Oooo0oO $valueState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$CorrectValueSideEffect$2(Function1<? super Float, Float> function1, C8295BsUTWEAMAI bsUTWEAMAI, C8295BsUTWEAMAI bsUTWEAMAI2, C3036Oooo0oO oooo0oO, float f, int i) {
        super(2);
        this.$scaleToOffset = function1;
        this.$valueRange = bsUTWEAMAI;
        this.$trackRange = bsUTWEAMAI2;
        this.$valueState = oooo0oO;
        this.$value = f;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0325Oooo0O0.BsUTWEAMAI(this.$scaleToOffset, this.$valueRange, this.$trackRange, this.$valueState, this.$value, cwbn6pumkk, this.$$changed | 1);
    }
}
