package coil.compose;

import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o0000OO.R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AsyncImageKt$Content$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ DxDJysLV5r $alignment;
    final /* synthetic */ float $alpha;
    final /* synthetic */ C1093OooOO0o $colorFilter;
    final /* synthetic */ String $contentDescription;
    final /* synthetic */ R7N8DF4OVS $contentScale;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ HISPj7KHQ7 $painter;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AsyncImageKt$Content$2(OooO0O0 oooO0O0, HISPj7KHQ7 hISPj7KHQ7, String str, DxDJysLV5r dxDJysLV5r, R7N8DF4OVS r7n8df4ovs, float f, C1093OooOO0o oooOO0o, int i) {
        super(2);
        this.$modifier = oooO0O0;
        this.$painter = hISPj7KHQ7;
        this.$contentDescription = str;
        this.$alignment = dxDJysLV5r;
        this.$contentScale = r7n8df4ovs;
        this.$alpha = f;
        this.$colorFilter = oooOO0o;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Wja3o2vx62.DxDJysLV5r(this.$modifier, this.$painter, this.$contentDescription, this.$alignment, this.$contentScale, this.$alpha, this.$colorFilter, cwbn6pumkk, this.$$changed | 1);
    }
}
