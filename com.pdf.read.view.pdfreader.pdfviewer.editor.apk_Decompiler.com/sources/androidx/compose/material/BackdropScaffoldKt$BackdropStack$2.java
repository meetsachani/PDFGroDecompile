package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class BackdropScaffoldKt$BackdropStack$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $backLayer;
    final /* synthetic */ Function1<C1483HISPj7KHQ7, C1483HISPj7KHQ7> $calculateBackLayerConstraints;
    final /* synthetic */ Function4<C1483HISPj7KHQ7, Float, C3061cWbN6pumKk, Integer, Unit> $frontLayer;
    final /* synthetic */ OooO0O0 $modifier;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BackdropScaffoldKt$BackdropStack$2(OooO0O0 oooO0O0, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function1<? super C1483HISPj7KHQ7, C1483HISPj7KHQ7> function1, Function4<? super C1483HISPj7KHQ7, ? super Float, ? super C3061cWbN6pumKk, ? super Integer, Unit> function4, int i) {
        super(2);
        this.$modifier = oooO0O0;
        this.$backLayer = function2;
        this.$calculateBackLayerConstraints = function1;
        this.$frontLayer = function4;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        R7N8DF4OVS.Wja3o2vx62(this.$modifier, this.$backLayer, this.$calculateBackLayerConstraints, this.$frontLayer, cwbn6pumkk, this.$$changed | 1);
    }
}
