package androidx.compose.foundation.lazy;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooooo0.C1023OooO0Oo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class LazyListKt$ScrollPositionUpdater$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ C1023OooO0Oo $itemProvider;
    final /* synthetic */ R7N8DF4OVS $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyListKt$ScrollPositionUpdater$1(C1023OooO0Oo oooO0Oo, R7N8DF4OVS r7n8df4ovs, int i) {
        super(2);
        this.$itemProvider = oooO0Oo;
        this.$state = r7n8df4ovs;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Wja3o2vx62.DxDJysLV5r(this.$itemProvider, this.$state, cwbn6pumkk, this.$$changed | 1);
    }
}
