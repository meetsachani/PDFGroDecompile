package androidx.compose.material;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ListItemKt$BaselinesOffsetColumn$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ List<C1482DxDJysLV5r> $offsets;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ListItemKt$BaselinesOffsetColumn$2(List<C1482DxDJysLV5r> list, OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, int i2) {
        super(2);
        this.$offsets = list;
        this.$modifier = oooO0O0;
        this.$content = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r.OyIbF7L6XB(this.$offsets, this.$modifier, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
