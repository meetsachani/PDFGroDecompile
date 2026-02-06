package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$IntRef;
import oOOO0O0O.OooooOo.C0959OooOOO;
import oOOO0O0O.OooooOo.C0975OooOoo0;
import oOOO0O0O.o0000OO.C1178OooOO0o;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

final class RowColumnImplKt$rowColumnMeasurePolicy$1$measure$4 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ Function5<Integer, int[], LayoutDirection, C1491Wja3o2vx62, int[], Unit> $arrangement;
    final /* synthetic */ Ref$IntRef $beforeCrossAxisAlignmentLine;
    final /* synthetic */ C0959OooOOO $crossAxisAlignment;
    final /* synthetic */ int $crossAxisLayoutSize;
    final /* synthetic */ int $mainAxisLayoutSize;
    final /* synthetic */ int[] $mainAxisPositions;
    final /* synthetic */ List<C1178OooOO0o> $measurables;
    final /* synthetic */ LayoutOrientation $orientation;
    final /* synthetic */ C1186OooOoO[] $placeables;
    final /* synthetic */ C0975OooOoo0[] $rowColumnParentData;
    final /* synthetic */ C1179OooOOOo $this_measure;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RowColumnImplKt$rowColumnMeasurePolicy$1$measure$4(List<? extends C1178OooOO0o> list, C1186OooOoO[] oooOoOArr, Function5<? super Integer, ? super int[], ? super LayoutDirection, ? super C1491Wja3o2vx62, ? super int[], Unit> function5, int i, C1179OooOOOo oooOOOo, int[] iArr, LayoutOrientation layoutOrientation, C0975OooOoo0[] oooOoo0Arr, C0959OooOOO oooOOO, int i2, Ref$IntRef ref$IntRef) {
        super(1);
        this.$measurables = list;
        this.$placeables = oooOoOArr;
        this.$arrangement = function5;
        this.$mainAxisLayoutSize = i;
        this.$this_measure = oooOOOo;
        this.$mainAxisPositions = iArr;
        this.$orientation = layoutOrientation;
        this.$rowColumnParentData = oooOoo0Arr;
        this.$crossAxisAlignment = oooOOO;
        this.$crossAxisLayoutSize = i2;
        this.$beforeCrossAxisAlignmentLine = ref$IntRef;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        LayoutDirection layoutDirection;
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        int size = this.$measurables.size();
        int[] iArr = new int[size];
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C1186OooOoO oooOoO = this.$placeables[i2];
            C8255OooO0o0.OooOO0(oooOoO);
            iArr[i2] = Wja3o2vx62.OyIbF7L6XB(oooOoO, this.$orientation);
        }
        this.$arrangement.invoke(Integer.valueOf(this.$mainAxisLayoutSize), iArr, this.$this_measure.getLayoutDirection(), this.$this_measure, this.$mainAxisPositions);
        C1186OooOoO[] oooOoOArr = this.$placeables;
        C0975OooOoo0[] oooOoo0Arr = this.$rowColumnParentData;
        C0959OooOOO oooOOO = this.$crossAxisAlignment;
        int i3 = this.$crossAxisLayoutSize;
        LayoutOrientation layoutOrientation = this.$orientation;
        C1179OooOOOo oooOOOo = this.$this_measure;
        Ref$IntRef ref$IntRef = this.$beforeCrossAxisAlignmentLine;
        int[] iArr2 = this.$mainAxisPositions;
        int length = oooOoOArr.length;
        int i4 = 0;
        while (i < length) {
            C1186OooOoO oooOoO2 = oooOoOArr[i];
            int i5 = i4 + 1;
            C8255OooO0o0.OooOO0(oooOoO2);
            C0975OooOoo0 oooOoo0 = oooOoo0Arr[i4];
            C0959OooOOO HISPj7KHQ7 = oooOoo0 != null ? oooOoo0.HISPj7KHQ7() : null;
            if (HISPj7KHQ7 == null) {
                HISPj7KHQ7 = oooOOO;
            }
            LayoutOrientation layoutOrientation2 = LayoutOrientation.Horizontal;
            int OooO0oO = i3 - (layoutOrientation == layoutOrientation2 ? oooOoO2.OooO0oO() : oooOoO2.OooOoOO());
            if (layoutOrientation == layoutOrientation2) {
                layoutDirection = LayoutDirection.Ltr;
            } else {
                layoutDirection = oooOOOo.getLayoutDirection();
            }
            C1186OooOoO[] oooOoOArr2 = oooOoOArr;
            LayoutDirection layoutDirection2 = layoutDirection;
            C0975OooOoo0[] oooOoo0Arr2 = oooOoo0Arr;
            int i6 = ref$IntRef.element;
            int HISPj7KHQ72 = HISPj7KHQ7.HISPj7KHQ7(OooO0oO, layoutDirection2, oooOoO2);
            if (layoutOrientation == layoutOrientation2) {
                C1187OooOoO0.R7N8DF4OVS(oooOoO2, iArr2[i4], HISPj7KHQ72, 0.0f);
            } else {
                C1187OooOoO0.R7N8DF4OVS(oooOoO2, HISPj7KHQ72, iArr2[i4], 0.0f);
            }
            i++;
            oooOoOArr = oooOoOArr2;
            i4 = i5;
            oooOoo0Arr = oooOoo0Arr2;
        }
    }
}
