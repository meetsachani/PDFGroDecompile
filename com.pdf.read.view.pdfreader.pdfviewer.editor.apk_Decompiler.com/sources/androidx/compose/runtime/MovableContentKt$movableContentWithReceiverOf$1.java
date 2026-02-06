package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3032Oooo0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class MovableContentKt$movableContentWithReceiverOf$1 extends Lambda implements Function3<Object, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ C3032Oooo0O0 $movableContent;

    public MovableContentKt$movableContentWithReceiverOf$1(C3032Oooo0O0 oooo0O0) {
        super(3);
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
        ((DxDJysLV5r) cwbn6pumkk).OoooO0O();
        throw null;
    }
}
