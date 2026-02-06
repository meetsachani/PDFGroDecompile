package androidx.compose.runtime;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class MovableContentKt$movableContentWithReceiverOf$movableContent$2 extends Lambda implements Function3<Pair<Object, Object>, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ Function4<Object, Object, C3061cWbN6pumKk, Integer, Unit> $content;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public MovableContentKt$movableContentWithReceiverOf$movableContent$2(Function4<Object, Object, ? super C3061cWbN6pumKk, ? super Integer, Unit> function4) {
        super(3);
        this.$content = function4;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        invoke((Pair<Object, Object>) (Pair) obj, (C3061cWbN6pumKk) obj2, ((Number) obj3).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Pair<Object, Object> pair, C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 6) == 0) {
            i |= (i & 8) == 0 ? ((DxDJysLV5r) cwbn6pumkk).OooO0oO(pair) : ((DxDJysLV5r) cwbn6pumkk).OooO(pair) ? 4 : 2;
        }
        if ((i & 19) == 18) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        this.$content.invoke(pair.getFirst(), pair.getSecond(), cwbn6pumkk, 0);
    }
}
