package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2593OoooOoo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;

final class SliderKt$RangeSlider$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C2593OoooOoo $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<C8295BsUTWEAMAI, Unit> $onValueChange;
    final /* synthetic */ Function0<Unit> $onValueChangeFinished;
    final /* synthetic */ int $steps;
    final /* synthetic */ C8295BsUTWEAMAI $valueRange;
    final /* synthetic */ C8295BsUTWEAMAI $values;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$RangeSlider$3(C8295BsUTWEAMAI bsUTWEAMAI, Function1<? super C8295BsUTWEAMAI, Unit> function1, OooO0O0 oooO0O0, boolean z, C8295BsUTWEAMAI bsUTWEAMAI2, int i, Function0<Unit> function0, C2593OoooOoo ooooOoo, int i2, int i3) {
        super(2);
        this.$values = bsUTWEAMAI;
        this.$onValueChange = function1;
        this.$modifier = oooO0O0;
        this.$enabled = z;
        this.$valueRange = bsUTWEAMAI2;
        this.$steps = i;
        this.$onValueChangeFinished = function0;
        this.$colors = ooooOoo;
        this.$$changed = i2;
        this.$$default = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0325Oooo0O0.HISPj7KHQ7(this.$values, this.$onValueChange, this.$modifier, this.$enabled, this.$valueRange, this.$steps, this.$onValueChangeFinished, this.$colors, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
