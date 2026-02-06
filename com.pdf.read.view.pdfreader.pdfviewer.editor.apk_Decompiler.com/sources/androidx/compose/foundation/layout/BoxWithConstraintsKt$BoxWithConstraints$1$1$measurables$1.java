package androidx.compose.foundation.layout;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0954OooO0oO;
import oOOO0O0O.OooooOo.C0955OooO0oo;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public final class BoxWithConstraintsKt$BoxWithConstraints$1$1$measurables$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function3<C0954OooO0oO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C0955OooO0oo $scope;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BoxWithConstraintsKt$BoxWithConstraints$1$1$measurables$1(Function3<? super C0954OooO0oO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, C0955OooO0oo oooO0oo, int i) {
        super(2);
        this.$content = function3;
        this.$scope = oooO0oo;
        this.$$dirty = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        this.$content.invoke(this.$scope, cwbn6pumkk, Integer.valueOf((this.$$dirty >> 6) & 112));
    }
}
