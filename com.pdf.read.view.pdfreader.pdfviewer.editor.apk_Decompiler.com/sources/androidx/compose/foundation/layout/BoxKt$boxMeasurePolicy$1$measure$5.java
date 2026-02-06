package androidx.compose.foundation.layout;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BoxKt$boxMeasurePolicy$1$measure$5 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ DxDJysLV5r $alignment;
    final /* synthetic */ Ref$IntRef $boxHeight;
    final /* synthetic */ Ref$IntRef $boxWidth;
    final /* synthetic */ List<C1178OooOO0o> $measurables;
    final /* synthetic */ C1186OooOoO[] $placeables;
    final /* synthetic */ C1179OooOOOo $this_MeasurePolicy;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BoxKt$boxMeasurePolicy$1$measure$5(C1186OooOoO[] oooOoOArr, List<? extends C1178OooOO0o> list, C1179OooOOOo oooOOOo, Ref$IntRef ref$IntRef, Ref$IntRef ref$IntRef2, DxDJysLV5r dxDJysLV5r) {
        super(1);
        this.$placeables = oooOoOArr;
        this.$measurables = list;
        this.$this_MeasurePolicy = oooOOOo;
        this.$boxWidth = ref$IntRef;
        this.$boxHeight = ref$IntRef2;
        this.$alignment = dxDJysLV5r;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1186OooOoO[] oooOoOArr = this.$placeables;
        List<C1178OooOO0o> list = this.$measurables;
        C1179OooOOOo oooOOOo = this.$this_MeasurePolicy;
        Ref$IntRef ref$IntRef = this.$boxWidth;
        Ref$IntRef ref$IntRef2 = this.$boxHeight;
        DxDJysLV5r dxDJysLV5r = this.$alignment;
        int length = oooOoOArr.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            C1186OooOoO oooOoO = oooOoOArr[i2];
            int i3 = i + 1;
            if (oooOoO != null) {
                BsUTWEAMAI.Wja3o2vx62(oooOoO0, oooOoO, list.get(i), oooOOOo.getLayoutDirection(), ref$IntRef.element, ref$IntRef2.element, dxDJysLV5r);
                i2++;
                i = i3;
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.compose.ui.layout.Placeable");
            }
        }
    }
}
