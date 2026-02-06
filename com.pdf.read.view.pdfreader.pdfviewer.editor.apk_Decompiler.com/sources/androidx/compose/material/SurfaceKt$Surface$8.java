package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class SurfaceKt$Surface$8 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0886BsUTWEAMAI $border;
    final /* synthetic */ long $color;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ float $elevation;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ boolean $selected;
    final /* synthetic */ C1113Oooo0o $shape;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SurfaceKt$Surface$8(boolean z, Function0<Unit> function0, OooO0O0 oooO0O0, boolean z2, C1113Oooo0o oooo0o, long j, long j2, C0886BsUTWEAMAI bsUTWEAMAI, float f, C0933OooO0OO oooO0OO, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2, int i3) {
        super(2);
        this.$selected = z;
        this.$onClick = function0;
        this.$modifier = oooO0O0;
        this.$enabled = z2;
        this.$shape = oooo0o;
        this.$color = j;
        this.$contentColor = j2;
        this.$border = bsUTWEAMAI;
        this.$elevation = f;
        this.$interactionSource = oooO0OO;
        this.$content = function2;
        this.$$changed = i;
        this.$$changed1 = i2;
        this.$$default = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        boolean z = this.$selected;
        boolean z2 = z;
        DxDJysLV5r.cWbN6pumKk(z2, this.$onClick, this.$modifier, this.$enabled, this.$shape, this.$color, this.$contentColor, this.$border, this.$elevation, this.$interactionSource, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$changed1, this.$$default);
    }
}
