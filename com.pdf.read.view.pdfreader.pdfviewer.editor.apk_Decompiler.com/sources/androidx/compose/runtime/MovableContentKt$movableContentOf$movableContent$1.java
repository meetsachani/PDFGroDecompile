package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class MovableContentKt$movableContentOf$movableContent$1 extends Lambda implements Function3<Unit, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MovableContentKt$movableContentOf$movableContent$1(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2) {
        super(3);
        this.$content = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((Unit) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Unit unit, C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 17) == 16) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        this.$content.invoke(cwbn6pumkk, 0);
    }
}
