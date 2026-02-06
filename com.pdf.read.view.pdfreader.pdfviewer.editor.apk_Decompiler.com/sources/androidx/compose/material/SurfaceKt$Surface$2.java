package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class SurfaceKt$Surface$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0886BsUTWEAMAI $border;
    final /* synthetic */ long $color;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ float $elevation;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ C1113Oooo0o $shape;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SurfaceKt$Surface$2(OooO0O0 oooO0O0, C1113Oooo0o oooo0o, long j, long j2, C0886BsUTWEAMAI bsUTWEAMAI, float f, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$shape = oooo0o;
        this.$color = j;
        this.$contentColor = j2;
        this.$border = bsUTWEAMAI;
        this.$elevation = f;
        this.$content = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r.BsUTWEAMAI(this.$modifier, this.$shape, this.$color, this.$contentColor, this.$border, this.$elevation, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
