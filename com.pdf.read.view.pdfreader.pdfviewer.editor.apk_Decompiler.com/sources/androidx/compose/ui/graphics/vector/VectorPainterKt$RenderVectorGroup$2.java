package androidx.compose.ui.graphics.vector;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000oo.C1163OooOo0o;
import oOOO0O0O.o00000oo.C1165OooOoO0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class VectorPainterKt$RenderVectorGroup$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Map<String, C1163OooOo0o> $configs;
    final /* synthetic */ C1165OooOoO0 $group;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VectorPainterKt$RenderVectorGroup$2(C1165OooOoO0 oooOoO0, Map<String, ? extends C1163OooOo0o> map, int i, int i2) {
        super(2);
        this.$group = oooOoO0;
        this.$configs = map;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        eyd3OXAZgV.eyd3OXAZgV(this.$group, this.$configs, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
