package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.DxDJysLV5r;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000oo.C1163OooOo0o;
import oOOO0O0O.o00000oo.C1165OooOoO0;
import oOOO0O0O.o00000oo.C1166OooOoOO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class VectorPainterKt$RenderVectorGroup$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ Map<String, C1163OooOo0o> $configs;
    final /* synthetic */ C1166OooOoOO $vectorNode;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VectorPainterKt$RenderVectorGroup$1(C1166OooOoOO oooOoOO, Map<String, ? extends C1163OooOo0o> map) {
        super(2);
        this.$vectorNode = oooOoOO;
        this.$configs = map;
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
        eyd3OXAZgV.eyd3OXAZgV((C1165OooOoO0) this.$vectorNode, this.$configs, cwbn6pumkk, 64, 0);
    }
}
