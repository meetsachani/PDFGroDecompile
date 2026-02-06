package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.OooO00o;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooooO.C1049OooO0OO;
import oOOO0O0O.OoooooO.C1056R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class LazyLayoutPrefetcher_androidKt$LazyLayoutPrefetcher$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ C1056R7N8DF4OVS $itemContentFactory;
    final /* synthetic */ C1049OooO0OO $prefetchState;
    final /* synthetic */ OooO00o $subcomposeLayoutState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyLayoutPrefetcher_androidKt$LazyLayoutPrefetcher$2(C1049OooO0OO oooO0OO, C1056R7N8DF4OVS r7n8df4ovs, OooO00o oooO00o, int i) {
        super(2);
        this.$prefetchState = oooO0OO;
        this.$itemContentFactory = r7n8df4ovs;
        this.$subcomposeLayoutState = oooO00o;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        eyd3OXAZgV.HISPj7KHQ7(this.$prefetchState, this.$itemContentFactory, this.$subcomposeLayoutState, cwbn6pumkk, this.$$changed | 1);
    }
}
