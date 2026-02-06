package androidx.compose.material;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2593OoooOoo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class SliderKt$Track$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ C2593OoooOoo $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ float $positionFractionEnd;
    final /* synthetic */ float $positionFractionStart;
    final /* synthetic */ float $thumbPx;
    final /* synthetic */ List<Float> $tickFractions;
    final /* synthetic */ float $trackStrokeWidth;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SliderKt$Track$2(OooO0O0 oooO0O0, C2593OoooOoo ooooOoo, boolean z, float f, float f2, List<Float> list, float f3, float f4, int i) {
        super(2);
        this.$modifier = oooO0O0;
        this.$colors = ooooOoo;
        this.$enabled = z;
        this.$positionFractionStart = f;
        this.$positionFractionEnd = f2;
        this.$tickFractions = list;
        this.$thumbPx = f3;
        this.$trackStrokeWidth = f4;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0325Oooo0O0.DxDJysLV5r(this.$modifier, this.$colors, this.$enabled, this.$positionFractionStart, this.$positionFractionEnd, this.$tickFractions, this.$thumbPx, this.$trackStrokeWidth, cwbn6pumkk, this.$$changed | 1);
    }
}
