package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOO.C0932OooO0O0;
import oOOO0O0O.OooooOo.C0953OooO0o0;
import oOOO0O0O.o00Ooo.C2602Ooooooo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;

final class SwitchKt$SwitchImpl$4 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ boolean $checked;
    final /* synthetic */ C2602Ooooooo $colors;
    final /* synthetic */ boolean $enabled;
    final /* synthetic */ C0932OooO0O0 $interactionSource;
    final /* synthetic */ C0953OooO0o0 $this_SwitchImpl;
    final /* synthetic */ o00000O $thumbValue;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SwitchKt$SwitchImpl$4(C0953OooO0o0 oooO0o0, boolean z, boolean z2, C2602Ooooooo ooooooo, o00000O o00000o, C0932OooO0O0 oooO0O0, int i) {
        super(2);
        this.$this_SwitchImpl = oooO0o0;
        this.$checked = z;
        this.$enabled = z2;
        this.$colors = ooooooo;
        this.$thumbValue = o00000o;
        this.$interactionSource = oooO0O0;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0332OoooO0.Wja3o2vx62(this.$this_SwitchImpl, this.$checked, this.$enabled, this.$colors, this.$thumbValue, this.$interactionSource, cwbn6pumkk, this.$$changed | 1);
    }
}
