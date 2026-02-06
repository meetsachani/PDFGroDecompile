package androidx.compose.foundation.lazy;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooooo0.C1017DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LazyListScopeImpl$item$3 extends Lambda implements Function4<C1017DxDJysLV5r, Integer, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ Function3<C1017DxDJysLV5r, C3061cWbN6pumKk, Integer, Unit> $content;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyListScopeImpl$item$3(Function3<? super C1017DxDJysLV5r, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3) {
        super(4);
        this.$content = function3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke((C1017DxDJysLV5r) obj, ((Number) obj2).intValue(), (C3061cWbN6pumKk) obj3, ((Number) obj4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C1017DxDJysLV5r dxDJysLV5r, int i, C3061cWbN6pumKk cwbn6pumkk, int i2) {
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "$this$$receiver");
        if ((i2 & 14) == 0) {
            i2 |= ((DxDJysLV5r) cwbn6pumkk).OooO0oO(dxDJysLV5r) ? 4 : 2;
        }
        if ((i2 & 651) == 130) {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r2.OoooO0()) {
                dxDJysLV5r2.o0OoOo0();
                return;
            }
        }
        this.$content.invoke(dxDJysLV5r, cwbn6pumkk, Integer.valueOf(i2 & 14));
    }
}
