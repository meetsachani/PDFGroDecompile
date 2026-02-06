package androidx.compose.foundation.lazy.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooooO.C1049OooO0OO;
import oOOO0O0O.OoooooO.C1055OyIbF7L6XB;
import oOOO0O0O.OoooooO.C1059cWbN6pumKk;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class LazyLayoutKt$LazyLayout$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ C1059cWbN6pumKk $itemProvider;
    final /* synthetic */ Function2<C1055OyIbF7L6XB, C1483HISPj7KHQ7, OooOOO> $measurePolicy;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ C1049OooO0OO $prefetchState;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyLayoutKt$LazyLayout$3(C1059cWbN6pumKk cwbn6pumkk, OooO0O0 oooO0O0, C1049OooO0OO oooO0OO, Function2<? super C1055OyIbF7L6XB, ? super C1483HISPj7KHQ7, ? extends OooOOO> function2, int i, int i2) {
        super(2);
        this.$itemProvider = cwbn6pumkk;
        this.$modifier = oooO0O0;
        this.$prefetchState = oooO0OO;
        this.$measurePolicy = function2;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Wja3o2vx62.HISPj7KHQ7(this.$itemProvider, this.$modifier, this.$prefetchState, this.$measurePolicy, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
