package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.OooOOO;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class TextKt$ProvideTextStyle$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ OooOOO $value;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextKt$ProvideTextStyle$1(OooOOO oooOOO, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i) {
        super(2);
        this.$value = oooOOO;
        this.$content = function2;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        C0341Ooooo00.HISPj7KHQ7(this.$value, this.$content, cwbn6pumkk, this.$$changed | 1);
    }
}
