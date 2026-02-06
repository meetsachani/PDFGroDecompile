package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0853OooOo0;
import oOOO0O0O.OooooOo.C0947OooO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class MenuKt$DropdownMenuContent$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function3<C0947OooO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C0853OooOo0 $expandedStates;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ C3036Oooo0oO $transformOriginState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MenuKt$DropdownMenuContent$3(C0853OooOo0 oooOo0, C3036Oooo0oO oooo0oO, OooO0O0 oooO0O0, Function3<? super C0947OooO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$expandedStates = oooOo0;
        this.$transformOriginState = oooo0oO;
        this.$modifier = oooO0O0;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0314OooOo0o.HISPj7KHQ7(this.$expandedStates, this.$transformOriginState, this.$modifier, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
