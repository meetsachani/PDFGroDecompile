package androidx.compose.material;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2593OoooOoo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class SliderKt$RangeSliderImpl$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ C2593OoooOoo $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $endInteractionSource;
    final /* synthetic */ OooO0O0 $endThumbSemantics;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ float $positionFractionEnd;
    final /* synthetic */ float $positionFractionStart;
    final /* synthetic */ C0933OooO0OO $startInteractionSource;
    final /* synthetic */ OooO0O0 $startThumbSemantics;
    final /* synthetic */ List<Float> $tickFractions;
    final /* synthetic */ float $width;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$RangeSliderImpl$2(boolean z, float f, float f2, List<Float> list, C2593OoooOoo ooooOoo, float f3, C0933OooO0OO oooO0OO, C0933OooO0OO oooO0OO2, OooO0O0 oooO0O0, OooO0O0 oooO0O02, OooO0O0 oooO0O03, int i, int i2) {
        super(2);
        this.$enabled = z;
        this.$positionFractionStart = f;
        this.$positionFractionEnd = f2;
        this.$tickFractions = list;
        this.$colors = ooooOoo;
        this.$width = f3;
        this.$startInteractionSource = oooO0OO;
        this.$endInteractionSource = oooO0OO2;
        this.$modifier = oooO0O0;
        this.$startThumbSemantics = oooO0O02;
        this.$endThumbSemantics = oooO0O03;
        this.$$changed = i;
        this.$$changed1 = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0325Oooo0O0.R7N8DF4OVS(this.$enabled, this.$positionFractionStart, this.$positionFractionEnd, this.$tickFractions, this.$colors, this.$width, this.$startInteractionSource, this.$endInteractionSource, this.$modifier, this.$startThumbSemantics, this.$endThumbSemantics, cwbn6pumkk, this.$$changed | 1, this.$$changed1);
    }
}
