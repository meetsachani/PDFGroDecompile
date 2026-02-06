package androidx.activity.compose;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3048Ooooo00;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ReportDrawnKt$ReportDrawnWhen$fullyDrawnReporter$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function0<Boolean> $predicate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ReportDrawnKt$ReportDrawnWhen$fullyDrawnReporter$1(Function0<Boolean> function0, int i) {
        super(2);
        this.$predicate = function0;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Wja3o2vx62.eyd3OXAZgV(this.$predicate, cwbn6pumkk, C3048Ooooo00.HISPj7KHQ7(this.$$changed | 1));
    }
}
