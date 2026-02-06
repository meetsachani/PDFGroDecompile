package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class VectorPainter$composeVector$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ Function4<Float, Float, C3061cWbN6pumKk, Integer, Unit> $composable;
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VectorPainter$composeVector$1(Function4<? super Float, ? super Float, ? super C3061cWbN6pumKk, ? super Integer, Unit> function4, DxDJysLV5r dxDJysLV5r) {
        super(2);
        this.$composable = function4;
        this.this$0 = dxDJysLV5r;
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
        this.$composable.invoke(Float.valueOf(this.this$0.vector.OooO00o()), Float.valueOf(this.this$0.vector.OyIbF7L6XB()), cwbn6pumkk, 0);
    }
}
