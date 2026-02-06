package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo0o.C0886BsUTWEAMAI;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0974OooOoo;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2544OooO0O0;
import oOOO0O0O.o00Ooo.C2546OooO0Oo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ButtonKt$Button$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C0886BsUTWEAMAI $border;
    final /* synthetic */ C2544OooO0O0 $colors;
    final /* synthetic */ Function3<C0974OooOoo, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ C2546OooO0Oo $elevation;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ C1113Oooo0o $shape;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ButtonKt$Button$3(Function0<Unit> function0, OooO0O0 oooO0O0, boolean z, C0933OooO0OO oooO0OO, C2546OooO0Oo oooO0Oo, C1113Oooo0o oooo0o, C0886BsUTWEAMAI bsUTWEAMAI, C2544OooO0O0 oooO0O02, C0971OooOoO oooOoO, Function3<? super C0974OooOoo, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$onClick = function0;
        this.$modifier = oooO0O0;
        this.$enabled = z;
        this.$interactionSource = oooO0OO;
        this.$elevation = oooO0Oo;
        this.$shape = oooo0o;
        this.$border = bsUTWEAMAI;
        this.$colors = oooO0O02;
        this.$contentPadding = oooOoO;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r.Wja3o2vx62(this.$onClick, this.$modifier, this.$enabled, this.$interactionSource, this.$elevation, this.$shape, this.$border, this.$colors, this.$contentPadding, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
