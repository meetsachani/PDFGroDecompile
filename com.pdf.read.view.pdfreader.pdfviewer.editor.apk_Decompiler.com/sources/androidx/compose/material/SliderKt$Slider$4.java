package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2593OoooOoo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOOoO.C8295BsUTWEAMAI;

final class SliderKt$Slider$4 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C2593OoooOoo $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<Float, Unit> $onValueChange;
    final /* synthetic */ Function0<Unit> $onValueChangeFinished;
    final /* synthetic */ int $steps;
    final /* synthetic */ float $value;
    final /* synthetic */ C8295BsUTWEAMAI $valueRange;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$Slider$4(float f, Function1<? super Float, Unit> function1, OooO0O0 oooO0O0, boolean z, C8295BsUTWEAMAI bsUTWEAMAI, int i, Function0<Unit> function0, C0933OooO0OO oooO0OO, C2593OoooOoo ooooOoo, int i2, int i3) {
        super(2);
        this.$value = f;
        this.$onValueChange = function1;
        this.$modifier = oooO0O0;
        this.$enabled = z;
        this.$valueRange = bsUTWEAMAI;
        this.$steps = i;
        this.$onValueChangeFinished = function0;
        this.$interactionSource = oooO0OO;
        this.$colors = ooooOoo;
        this.$$changed = i2;
        this.$$default = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0325Oooo0O0.Wja3o2vx62(this.$value, this.$onValueChange, this.$modifier, this.$enabled, this.$valueRange, this.$steps, this.$onValueChangeFinished, this.$interactionSource, this.$colors, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
