package androidx.compose.foundation.lazy;

import androidx.compose.runtime.DxDJysLV5r;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooooo0.C1017DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LazyDslKt$itemsIndexed$4 extends Lambda implements Function4<C1017DxDJysLV5r, Integer, C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ Function5<C1017DxDJysLV5r, Integer, Object, C3061cWbN6pumKk, Integer, Unit> $itemContent;
    final /* synthetic */ List<Object> $items;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyDslKt$itemsIndexed$4(Function5<? super C1017DxDJysLV5r, ? super Integer, Object, ? super C3061cWbN6pumKk, ? super Integer, Unit> function5, List<Object> list) {
        super(4);
        this.$itemContent = function5;
        this.$items = list;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        invoke((C1017DxDJysLV5r) obj, ((Number) obj2).intValue(), (C3061cWbN6pumKk) obj3, ((Number) obj4).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C1017DxDJysLV5r dxDJysLV5r, int i, C3061cWbN6pumKk cwbn6pumkk, int i2) {
        int i3;
        C8255OooO0o0.OooOOO0(dxDJysLV5r, "$this$items");
        if ((i2 & 14) == 0) {
            i3 = (((DxDJysLV5r) cwbn6pumkk).OooO0oO(dxDJysLV5r) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 112) == 0) {
            i3 |= ((DxDJysLV5r) cwbn6pumkk).OooO0o0(i) ? 32 : 16;
        }
        if ((i3 & 731) == 146) {
            DxDJysLV5r dxDJysLV5r2 = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r2.OoooO0()) {
                dxDJysLV5r2.o0OoOo0();
                return;
            }
        }
        this.$itemContent.invoke(dxDJysLV5r, Integer.valueOf(i), this.$items.get(i), cwbn6pumkk, Integer.valueOf(i3 & 126));
    }
}
