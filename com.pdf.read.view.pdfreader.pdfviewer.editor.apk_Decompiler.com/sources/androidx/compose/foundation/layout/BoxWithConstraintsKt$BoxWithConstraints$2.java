package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0954OooO0oO;
import oOOO0O0O.o000000o.DxDJysLV5r;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class BoxWithConstraintsKt$BoxWithConstraints$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function3<C0954OooO0oO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ DxDJysLV5r $contentAlignment;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ boolean $propagateMinConstraints;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BoxWithConstraintsKt$BoxWithConstraints$2(OooO0O0 oooO0O0, DxDJysLV5r dxDJysLV5r, boolean z, Function3<? super C0954OooO0oO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$contentAlignment = dxDJysLV5r;
        this.$propagateMinConstraints = z;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        R7N8DF4OVS.HISPj7KHQ7(this.$modifier, this.$contentAlignment, this.$propagateMinConstraints, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
