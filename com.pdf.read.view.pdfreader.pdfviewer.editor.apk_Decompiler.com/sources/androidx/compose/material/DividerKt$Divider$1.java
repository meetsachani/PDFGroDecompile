package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class DividerKt$Divider$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $color;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ float $startIndent;
    final /* synthetic */ float $thickness;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DividerKt$Divider$1(OooO0O0 oooO0O0, long j, float f, float f2, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$color = j;
        this.$thickness = f;
        this.$startIndent = f2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        OooO0O0 oooO0O0 = this.$modifier;
        OooOOO.HISPj7KHQ7(this.$thickness, this.$startIndent, this.$$changed | 1, this.$$default, this.$color, oooO0O0, cwbn6pumkk);
    }
}
