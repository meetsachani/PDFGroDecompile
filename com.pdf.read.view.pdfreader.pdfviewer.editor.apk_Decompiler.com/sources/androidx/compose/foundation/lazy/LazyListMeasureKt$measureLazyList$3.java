package androidx.compose.foundation.lazy;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooooo0.C1029OooOO0O;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LazyListMeasureKt$measureLazyList$3 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1029OooOO0O $headerItem;
    final /* synthetic */ List<C1029OooOO0O> $positionedItems;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyListMeasureKt$measureLazyList$3(List<C1029OooOO0O> list, C1029OooOO0O oooOO0O) {
        super(1);
        this.$positionedItems = list;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$invoke");
        List<C1029OooOO0O> list = this.$positionedItems;
        C1029OooOO0O oooOO0O = this.$headerItem;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            C1029OooOO0O oooOO0O2 = list.get(i);
            if (oooOO0O2 != oooOO0O) {
                oooOO0O2.OooO0O0(oooOoO0);
            }
        }
    }
}
