package androidx.compose.foundation.lazy;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooooo0.C1017DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class LazyListItemsSnapshot$Item$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $index;
    final /* synthetic */ C1017DxDJysLV5r $scope;
    final /* synthetic */ BsUTWEAMAI $tmp0_rcvr;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyListItemsSnapshot$Item$1(BsUTWEAMAI bsUTWEAMAI, C1017DxDJysLV5r dxDJysLV5r, int i, int i2) {
        super(2);
        this.$tmp0_rcvr = bsUTWEAMAI;
        this.$scope = dxDJysLV5r;
        this.$index = i;
        this.$$changed = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        this.$tmp0_rcvr.HISPj7KHQ7(this.$scope, this.$index, cwbn6pumkk);
        throw null;
    }
}
