package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class MovableContentKt$movableContentWithReceiverOf$movableContent$1 extends Lambda implements Function3<Object, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ Function3<Object, C3061cWbN6pumKk, Integer, Unit> $content;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MovableContentKt$movableContentWithReceiverOf$movableContent$1(Function3<Object, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3) {
        super(3);
        this.$content = function3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke(obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Object obj, C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 6) == 0) {
            i |= (i & 8) == 0 ? ((DxDJysLV5r) cwbn6pumkk).OooO0oO(obj) : ((DxDJysLV5r) cwbn6pumkk).OooO(obj) ? 4 : 2;
        }
        if ((i & 19) == 18) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        this.$content.invoke(obj, cwbn6pumkk, Integer.valueOf(i & 14));
    }
}
