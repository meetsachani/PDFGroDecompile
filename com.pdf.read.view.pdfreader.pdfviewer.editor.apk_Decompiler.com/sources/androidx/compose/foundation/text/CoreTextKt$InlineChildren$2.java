package androidx.compose.foundation.text;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0O.DxDJysLV5r;
import oOOO0O0O.o0000o0O.eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class CoreTextKt$InlineChildren$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ List<eyd3OXAZgV> $inlineContents;
    final /* synthetic */ DxDJysLV5r $text;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CoreTextKt$InlineChildren$2(DxDJysLV5r dxDJysLV5r, List<eyd3OXAZgV> list, int i) {
        super(2);
        this.$text = dxDJysLV5r;
        this.$inlineContents = list;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        SJowARcXwM.HISPj7KHQ7(this.$text, this.$inlineContents, cwbn6pumkk, this.$$changed | 1);
    }
}
