package androidx.compose.runtime;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3032Oooo0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class MovableContentKt$movableContentWithReceiverOf$2 extends Lambda implements Function4<Object, Object, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ C3032Oooo0O0 $movableContent;

    public MovableContentKt$movableContentWithReceiverOf$2(C3032Oooo0O0 oooo0O0) {
        super(4);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke(obj, obj2, (C3061cWbN6pumKk) obj3, ((Number) obj4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Object obj, Object obj2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ((DxDJysLV5r) cwbn6pumkk).OooO0oO(obj) : ((DxDJysLV5r) cwbn6pumkk).OooO(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ((DxDJysLV5r) cwbn6pumkk).OooO0oO(obj2) : ((DxDJysLV5r) cwbn6pumkk).OooO(obj2) ? 32 : 16;
        }
        if ((i2 & 147) == 146) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        new Pair(obj, obj2);
        ((DxDJysLV5r) cwbn6pumkk).OoooO0O();
        throw null;
    }
}
