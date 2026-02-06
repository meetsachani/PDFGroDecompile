package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00Oo0.OooO00o;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class SelectionContainerKt$SelectionContainer$5 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $children;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<OooO00o, Unit> $onSelectionChange;
    final /* synthetic */ OooO00o $selection;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectionContainerKt$SelectionContainer$5(OooO0O0 oooO0O0, OooO00o oooO00o, Function1<? super OooO00o, Unit> function1, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$selection = oooO00o;
        this.$onSelectionChange = function1;
        this.$children = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        HISPj7KHQ7.eyd3OXAZgV(this.$modifier, this.$selection, this.$onSelectionChange, this.$children, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
