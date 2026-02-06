package androidx.compose.runtime;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3032Oooo0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class MovableContentKt$movableContentWithReceiverOf$3 extends Lambda implements Function5<Object, Object, Object, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ C3032Oooo0O0 $movableContent;

    public MovableContentKt$movableContentWithReceiverOf$3(C3032Oooo0O0 oooo0O0) {
        super(5);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        invoke(obj, obj2, obj3, (C3061cWbN6pumKk) obj4, ((Number) obj5).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Object obj, Object obj2, Object obj3, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? ((DxDJysLV5r) cwbn6pumkk).OooO0oO(obj) : ((DxDJysLV5r) cwbn6pumkk).OooO(obj) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= (i & 64) == 0 ? ((DxDJysLV5r) cwbn6pumkk).OooO0oO(obj2) : ((DxDJysLV5r) cwbn6pumkk).OooO(obj2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? ((DxDJysLV5r) cwbn6pumkk).OooO0oO(obj3) : ((DxDJysLV5r) cwbn6pumkk).OooO(obj3) ? 256 : 128;
        }
        if ((i2 & 1171) == 1170) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        new Pair(new Pair(obj, obj2), obj3);
        ((DxDJysLV5r) cwbn6pumkk).OoooO0O();
        throw null;
    }
}
