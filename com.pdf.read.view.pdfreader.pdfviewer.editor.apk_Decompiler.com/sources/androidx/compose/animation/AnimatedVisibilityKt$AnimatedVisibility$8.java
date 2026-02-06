package androidx.compose.animation;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0802BsUTWEAMAI;
import oOOO0O0O.OoooOoo.C0807OooO0O0;
import oOOO0O0O.OoooOoo.C0825OyIbF7L6XB;
import oOOO0O0O.Ooooo00.C0853OooOo0;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class AnimatedVisibilityKt$AnimatedVisibility$8 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function3<C0802BsUTWEAMAI, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C0825OyIbF7L6XB $enter;
    final /* synthetic */ C0807OooO0O0 $exit;
    final /* synthetic */ String $label;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ C0853OooOo0 $visibleState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimatedVisibilityKt$AnimatedVisibility$8(C0853OooOo0 oooOo0, OooO0O0 oooO0O0, C0825OyIbF7L6XB oyIbF7L6XB, C0807OooO0O0 oooO0O02, String str, Function3<? super C0802BsUTWEAMAI, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$visibleState = oooOo0;
        this.$modifier = oooO0O0;
        this.$enter = oyIbF7L6XB;
        this.$exit = oooO0O02;
        this.$label = str;
        this.$content = function3;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        HISPj7KHQ7.DxDJysLV5r(this.$visibleState, this.$modifier, this.$enter, this.$exit, this.$label, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
