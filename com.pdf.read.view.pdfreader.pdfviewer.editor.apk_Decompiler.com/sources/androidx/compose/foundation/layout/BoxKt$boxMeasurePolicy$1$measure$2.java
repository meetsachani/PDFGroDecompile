package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BoxKt$boxMeasurePolicy$1$measure$2 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ DxDJysLV5r $alignment;
    final /* synthetic */ int $boxHeight;
    final /* synthetic */ int $boxWidth;
    final /* synthetic */ C1178OooOO0o $measurable;
    final /* synthetic */ C1186OooOoO $placeable;
    final /* synthetic */ C1179OooOOOo $this_MeasurePolicy;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BoxKt$boxMeasurePolicy$1$measure$2(C1186OooOoO oooOoO, C1178OooOO0o oooOO0o, C1179OooOOOo oooOOOo, int i, int i2, DxDJysLV5r dxDJysLV5r) {
        super(1);
        this.$placeable = oooOoO;
        this.$measurable = oooOO0o;
        this.$this_MeasurePolicy = oooOOOo;
        this.$boxWidth = i;
        this.$boxHeight = i2;
        this.$alignment = dxDJysLV5r;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        BsUTWEAMAI.Wja3o2vx62(oooOoO0, this.$placeable, this.$measurable, this.$this_MeasurePolicy.getLayoutDirection(), this.$boxWidth, this.$boxHeight, this.$alignment);
    }
}
