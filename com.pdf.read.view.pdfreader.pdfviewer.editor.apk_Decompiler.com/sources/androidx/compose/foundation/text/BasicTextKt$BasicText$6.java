package androidx.compose.foundation.text;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class BasicTextKt$BasicText$6 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ List<eyd3OXAZgV> $inlineComposables;
    final /* synthetic */ DxDJysLV5r $text;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BasicTextKt$BasicText$6(DxDJysLV5r dxDJysLV5r, List<eyd3OXAZgV> list, int i) {
        super(2);
        this.$text = dxDJysLV5r;
        this.$inlineComposables = list;
        this.$$dirty = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        SJowARcXwM.HISPj7KHQ7(this.$text, this.$inlineComposables, cwbn6pumkk, (this.$$dirty & 14) | 64);
    }
}
