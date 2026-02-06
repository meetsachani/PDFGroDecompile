package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ThreeLine$ListItem$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $icon;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $overlineText;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $secondaryText;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $text;
    final /* synthetic */ C0342Ooooo0o $tmp0_rcvr;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $trailing;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ThreeLine$ListItem$2(C0342Ooooo0o ooooo0o, OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function23, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function24, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function25, int i, int i2) {
        super(2);
        this.$tmp0_rcvr = ooooo0o;
        this.$modifier = oooO0O0;
        this.$icon = function2;
        this.$text = function22;
        this.$secondaryText = function23;
        this.$overlineText = function24;
        this.$trailing = function25;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        this.$tmp0_rcvr.HISPj7KHQ7(this.$modifier, this.$icon, this.$text, this.$secondaryText, this.$overlineText, this.$trailing, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
