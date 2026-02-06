package androidx.compose.material;

import androidx.compose.foundation.layout.Wja3o2vx62;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0950OooO0OO;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class AlertDialogKt$AlertDialogFlowRow$1$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ List<Integer> $crossAxisPositions;
    final /* synthetic */ int $mainAxisLayoutSize;
    final /* synthetic */ float $mainAxisSpacing;
    final /* synthetic */ List<List<C1186OooOoO>> $sequences;
    final /* synthetic */ C1179OooOOOo $this_Layout;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AlertDialogKt$AlertDialogFlowRow$1$measure$1(List<List<C1186OooOoO>> list, C1179OooOOOo oooOOOo, float f, int i, List<Integer> list2) {
        super(1);
        this.$sequences = list;
        this.$this_Layout = oooOOOo;
        this.$mainAxisSpacing = f;
        this.$mainAxisLayoutSize = i;
        this.$crossAxisPositions = list2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        List<List<C1186OooOoO>> list = this.$sequences;
        C1179OooOOOo oooOOOo = this.$this_Layout;
        float f = this.$mainAxisSpacing;
        int i = this.$mainAxisLayoutSize;
        List<Integer> list2 = this.$crossAxisPositions;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            List list3 = list.get(i3);
            int size2 = list3.size();
            int[] iArr = new int[size2];
            int i4 = i2;
            while (i4 < size2) {
                iArr[i4] = ((C1186OooOoO) list3.get(i4)).OooOoOO() + (i4 < OooOO0O.o00Oo0(list3) ? oooOOOo.OooOo00(f) : i2);
                i4++;
            }
            C0950OooO0OO HISPj7KHQ7 = Wja3o2vx62.HISPj7KHQ7();
            int[] iArr2 = new int[size2];
            for (int i5 = i2; i5 < size2; i5++) {
                iArr2[i5] = i2;
            }
            HISPj7KHQ7.Wja3o2vx62(oooOOOo, i, iArr, iArr2);
            int size3 = list3.size();
            for (int i6 = i2; i6 < size3; i6++) {
                C1187OooOoO0.R7N8DF4OVS((C1186OooOoO) list3.get(i6), iArr2[i6], list2.get(i3).intValue(), 0.0f);
            }
            i3++;
            i2 = 0;
        }
    }
}
