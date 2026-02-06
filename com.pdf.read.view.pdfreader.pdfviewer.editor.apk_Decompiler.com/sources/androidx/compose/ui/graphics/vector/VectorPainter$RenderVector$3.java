package androidx.compose.ui.graphics.vector;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class VectorPainter$RenderVector$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function4<Float, Float, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ String $name;
    final /* synthetic */ DxDJysLV5r $tmp0_rcvr;
    final /* synthetic */ float $viewportHeight;
    final /* synthetic */ float $viewportWidth;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VectorPainter$RenderVector$3(DxDJysLV5r dxDJysLV5r, String str, float f, float f2, Function4<? super Float, ? super Float, ? super C3061cWbN6pumKk, ? super Integer, Unit> function4, int i) {
        super(2);
        this.$tmp0_rcvr = dxDJysLV5r;
        this.$name = str;
        this.$viewportWidth = f;
        this.$viewportHeight = f2;
        this.$content = function4;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        this.$tmp0_rcvr.OooO00o(this.$name, this.$viewportWidth, this.$viewportHeight, this.$content, cwbn6pumkk, this.$$changed | 1);
    }
}
