package androidx.compose.material;

import androidx.compose.ui.state.ToggleableState;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2547OooO0o;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class CheckboxKt$CheckboxImpl$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ C2547OooO0o $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ ToggleableState $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CheckboxKt$CheckboxImpl$2(boolean z, ToggleableState toggleableState, OooO0O0 oooO0O0, C2547OooO0o oooO0o, int i) {
        super(2);
        this.$enabled = z;
        this.$value = toggleableState;
        this.$modifier = oooO0O0;
        this.$colors = oooO0o;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        OooO0O0.HISPj7KHQ7(this.$enabled, this.$value, this.$modifier, this.$colors, cwbn6pumkk, this.$$changed | 1);
    }
}
