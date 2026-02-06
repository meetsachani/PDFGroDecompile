package androidx.compose.ui.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000OO.C1192OooOooo;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class SubcomposeLayoutKt$SubcomposeLayout$6 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function2<C1192OooOooo, C1483HISPj7KHQ7, OooOOO> $measurePolicy;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ OooO00o $state;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubcomposeLayoutKt$SubcomposeLayout$6(OooO00o oooO00o, OooO0O0 oooO0O0, Function2<? super C1192OooOooo, ? super C1483HISPj7KHQ7, ? extends OooOOO> function2, int i, int i2) {
        super(2);
        this.$state = oooO00o;
        this.$modifier = oooO0O0;
        this.$measurePolicy = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        DxDJysLV5r.HISPj7KHQ7(this.$state, this.$modifier, this.$measurePolicy, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
