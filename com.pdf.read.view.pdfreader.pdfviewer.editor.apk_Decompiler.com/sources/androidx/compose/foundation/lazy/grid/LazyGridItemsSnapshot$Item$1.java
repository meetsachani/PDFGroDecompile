package androidx.compose.foundation.lazy.grid;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class LazyGridItemsSnapshot$Item$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $index;
    final /* synthetic */ eyd3OXAZgV $tmp0_rcvr;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridItemsSnapshot$Item$1(eyd3OXAZgV eyd3oxazgv, int i, int i2) {
        super(2);
        this.$tmp0_rcvr = eyd3oxazgv;
        this.$index = i;
        this.$$changed = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        this.$tmp0_rcvr.HISPj7KHQ7(cwbn6pumkk, this.$index);
        throw null;
    }
}
