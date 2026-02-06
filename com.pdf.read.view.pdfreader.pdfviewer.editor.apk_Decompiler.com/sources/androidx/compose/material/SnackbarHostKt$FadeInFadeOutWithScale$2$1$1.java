package androidx.compose.material;

import androidx.compose.runtime.DxDJysLV5r;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Ooo.C2594Ooooo00;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SnackbarHostKt$FadeInFadeOutWithScale$2$1$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function3<C2594Ooooo00, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ C2594Ooooo00 $item;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnackbarHostKt$FadeInFadeOutWithScale$2$1$1(Function3<? super C2594Ooooo00, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, C2594Ooooo00 ooooo00, int i) {
        super(2);
        this.$content = function3;
        this.$item = ooooo00;
        this.$$dirty = i;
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
        Function3<C2594Ooooo00, C3061cWbN6pumKk, Integer, Unit> function3 = this.$content;
        C2594Ooooo00 ooooo00 = this.$item;
        C8255OooO0o0.OooOO0(ooooo00);
        function3.invoke(ooooo00, cwbn6pumkk, Integer.valueOf((this.$$dirty >> 3) & 112));
    }
}
