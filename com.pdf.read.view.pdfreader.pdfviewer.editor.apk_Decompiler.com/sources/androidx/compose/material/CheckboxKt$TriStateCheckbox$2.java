package androidx.compose.material;

import androidx.compose.ui.state.ToggleableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2547OooO0o;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class CheckboxKt$TriStateCheckbox$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C2547OooO0o $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0933OooO0OO $interactionSource;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function0<Unit> $onClick;
    final /* synthetic */ ToggleableState $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CheckboxKt$TriStateCheckbox$2(ToggleableState toggleableState, Function0<Unit> function0, OooO0O0 oooO0O0, boolean z, C0933OooO0OO oooO0OO, C2547OooO0o oooO0o, int i, int i2) {
        super(2);
        this.$state = toggleableState;
        this.$onClick = function0;
        this.$modifier = oooO0O0;
        this.$enabled = z;
        this.$interactionSource = oooO0OO;
        this.$colors = oooO0o;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        OooO0O0.Wja3o2vx62(this.$state, this.$onClick, this.$modifier, this.$enabled, this.$interactionSource, this.$colors, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
