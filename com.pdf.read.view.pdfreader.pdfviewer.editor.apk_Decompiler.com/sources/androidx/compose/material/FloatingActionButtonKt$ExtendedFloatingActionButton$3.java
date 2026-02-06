package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00000Oo.C1113Oooo0o;
import oOOO0O0O.o00Ooo.C2579Oooo0OO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class FloatingActionButtonKt$ExtendedFloatingActionButton$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ long $backgroundColor;
    final /* synthetic */ long $contentColor;
    final /* synthetic */ C2579Oooo0OO $elevation;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $icon;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ C1113Oooo0o $shape;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $text;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public FloatingActionButtonKt$ExtendedFloatingActionButton$3(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function0<Unit> function0, OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, C0933OooO0OO oooO0OO, C1113Oooo0o oooo0o, long j, long j2, C2579Oooo0OO oooo0OO, int i, int i2) {
        super(2);
        this.$text = function2;
        this.$onClick = function0;
        this.$modifier = oooO0O0;
        this.$icon = function22;
        this.$interactionSource = oooO0OO;
        this.$shape = oooo0o;
        this.$backgroundColor = j;
        this.$contentColor = j2;
        this.$elevation = oooo0OO;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0309OooOOo.HISPj7KHQ7(this.$text, this.$onClick, this.$modifier, this.$icon, this.$interactionSource, this.$shape, this.$backgroundColor, this.$contentColor, this.$elevation, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
