package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TwoLine$ListItem$1$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $secondaryText;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $text;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TwoLine$ListItem$1$3(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, int i, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22) {
        super(2);
        this.$text = function2;
        this.$$dirty = i;
        this.$secondaryText = function22;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        if ((i & 11) == 2) {
            DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
            if (dxDJysLV5r.OoooO0()) {
                dxDJysLV5r.o0OoOo0();
                return;
            }
        }
        this.$text.invoke(cwbn6pumkk, Integer.valueOf((this.$$dirty >> 6) & 14));
        Function2<C3061cWbN6pumKk, Integer, Unit> function2 = this.$secondaryText;
        C8255OooO0o0.OooOO0(function2);
        function2.invoke(cwbn6pumkk, 0);
    }
}
