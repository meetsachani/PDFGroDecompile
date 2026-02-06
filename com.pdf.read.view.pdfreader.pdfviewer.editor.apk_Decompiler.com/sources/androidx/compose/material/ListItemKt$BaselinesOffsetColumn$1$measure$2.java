package androidx.compose.material;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ListItemKt$BaselinesOffsetColumn$1$measure$2 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ List<C1186OooOoO> $placeables;
    final /* synthetic */ Integer[] $y;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ListItemKt$BaselinesOffsetColumn$1$measure$2(List<? extends C1186OooOoO> list, Integer[] numArr) {
        super(1);
        this.$placeables = list;
        this.$y = numArr;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        List<C1186OooOoO> list = this.$placeables;
        Integer[] numArr = this.$y;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C1187OooOoO0.OooO00o(oooOoO0, list.get(i), 0, numArr[i].intValue());
        }
    }
}
