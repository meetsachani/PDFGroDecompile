package androidx.compose.foundation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class CanvasKt$Canvas$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ Function1<C1286SJowARcXwM, Unit> $onDraw;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CanvasKt$Canvas$1(OooO0O0 oooO0O0, Function1<? super C1286SJowARcXwM, Unit> function1, int i) {
        super(2);
        this.$modifier = oooO0O0;
        this.$onDraw = function1;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        eyd3OXAZgV.HISPj7KHQ7(this.$modifier, this.$onDraw, cwbn6pumkk, this.$$changed | 1);
    }
}
