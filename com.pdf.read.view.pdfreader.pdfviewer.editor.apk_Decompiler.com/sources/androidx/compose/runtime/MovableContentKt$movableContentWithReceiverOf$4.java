package androidx.compose.runtime;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3032Oooo0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class MovableContentKt$movableContentWithReceiverOf$4 extends Lambda implements Function6<Object, Object, Object, Object, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ C3032Oooo0O0 $movableContent;

    public MovableContentKt$movableContentWithReceiverOf$4(C3032Oooo0O0 oooo0O0) {
        super(6);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        invoke(obj, obj2, obj3, obj4, (C3061cWbN6pumKk) obj5, ((Number) obj6).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(Object obj, Object obj2, Object obj3, Object obj4, C3061cWbN6pumKk cwbn6pumkk, int i) {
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
        if ((i & 3072) == 0) {
            i2 |= (i & 4096) == 0 ? ((DxDJysLV5r) cwbn6pumkk).OooO0oO(obj4) : ((DxDJysLV5r) cwbn6pumkk).OooO(obj4) ? 2048 : 1024;
        }
        if ((i2 & 9363) == 9362) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        new Pair(new Pair(obj, obj2), new Pair(obj3, obj4));
        ((DxDJysLV5r) cwbn6pumkk).OoooO0O();
        throw null;
    }
}
