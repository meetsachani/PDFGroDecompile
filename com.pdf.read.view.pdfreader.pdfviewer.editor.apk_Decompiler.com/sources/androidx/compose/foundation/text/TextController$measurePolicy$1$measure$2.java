package androidx.compose.foundation.text;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TextController$measurePolicy$1$measure$2 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ List<Pair<C1186OooOoO, C1492cWbN6pumKk>> $placeables;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextController$measurePolicy$1$measure$2(List<? extends Pair<? extends C1186OooOoO, C1492cWbN6pumKk>> list) {
        super(1);
        this.$placeables = list;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        List<Pair<C1186OooOoO, C1492cWbN6pumKk>> list = this.$placeables;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Pair pair = list.get(i);
            C1187OooOoO0.SJowARcXwM((C1186OooOoO) pair.component1(), ((C1492cWbN6pumKk) pair.component2()).DxDJysLV5r(), 0.0f);
        }
    }
}
