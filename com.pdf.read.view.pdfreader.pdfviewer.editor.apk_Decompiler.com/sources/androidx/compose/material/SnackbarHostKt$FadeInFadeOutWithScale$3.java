package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Ooo.C2594Ooooo00;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class SnackbarHostKt$FadeInFadeOutWithScale$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function3<C2594Ooooo00, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C2594Ooooo00 $current;
    final /* synthetic */ OooO0O0 $modifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnackbarHostKt$FadeInFadeOutWithScale$3(C2594Ooooo00 ooooo00, OooO0O0 oooO0O0, Function3<? super C2594Ooooo00, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i, int i2) {
        super(2);
        this.$current = ooooo00;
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
        C0326Oooo0OO.HISPj7KHQ7(this.$current, this.$modifier, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
