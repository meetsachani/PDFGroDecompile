package androidx.compose.foundation.lazy.grid;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooooo.C1012SJowARcXwM;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class LazyGridKt$ScrollPositionUpdater$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ C1012SJowARcXwM $itemProvider;
    final /* synthetic */ SJowARcXwM $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridKt$ScrollPositionUpdater$1(C1012SJowARcXwM sJowARcXwM, SJowARcXwM sJowARcXwM2, int i) {
        super(2);
        this.$itemProvider = sJowARcXwM;
        this.$state = sJowARcXwM2;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r.Wja3o2vx62(this.$itemProvider, this.$state, cwbn6pumkk, this.$$changed | 1);
    }
}
