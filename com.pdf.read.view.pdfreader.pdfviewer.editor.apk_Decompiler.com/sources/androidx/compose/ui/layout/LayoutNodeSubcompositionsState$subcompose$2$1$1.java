package androidx.compose.ui.layout;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1177OooO0oo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class LayoutNodeSubcompositionsState$subcompose$2$1$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C1177OooO0oo $nodeState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LayoutNodeSubcompositionsState$subcompose$2$1$1(C1177OooO0oo oooO0oo, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2) {
        super(2);
        this.$nodeState = oooO0oo;
        this.$content = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        boolean HISPj7KHQ7 = this.$nodeState.HISPj7KHQ7();
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$content;
        DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r2.o0ooOoO(Boolean.valueOf(HISPj7KHQ7));
        boolean OooO0oo = dxDJysLV5r2.OooO0oo(HISPj7KHQ7);
        if (HISPj7KHQ7) {
            function2.invoke(dxDJysLV5r2, 0);
        } else {
            dxDJysLV5r2.OooOOo(OooO0oo);
        }
        dxDJysLV5r2.OooOoo();
    }
}
