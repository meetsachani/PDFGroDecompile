package androidx.compose.foundation.lazy;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooO0.C0911OooO0OO;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0992R7N8DF4OVS;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class LazyDslKt$LazyRow$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function1<Object, Unit> $content;
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ C0911OooO0OO $flingBehavior;
    final /* synthetic */ C0992R7N8DF4OVS $horizontalArrangement;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ R7N8DF4OVS $state;
    final /* synthetic */ boolean $userScrollEnabled;
    final /* synthetic */ eyd3OXAZgV $verticalAlignment;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyDslKt$LazyRow$1(OooO0O0 oooO0O0, R7N8DF4OVS r7n8df4ovs, C0971OooOoO oooOoO, boolean z, C0992R7N8DF4OVS r7n8df4ovs2, eyd3OXAZgV eyd3oxazgv, C0911OooO0OO oooO0OO, boolean z2, Function1<Object, Unit> function1, int i, int i2) {
        super(2);
        this.$modifier = oooO0O0;
        this.$state = r7n8df4ovs;
        this.$contentPadding = oooOoO;
        this.$reverseLayout = z;
        this.$horizontalArrangement = r7n8df4ovs2;
        this.$verticalAlignment = eyd3oxazgv;
        this.$flingBehavior = oooO0OO;
        this.$userScrollEnabled = z2;
        this.$content = function1;
        this.$$changed = i;
        this.$$default = i2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Wja3o2vx62.eyd3OXAZgV(this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, this.$horizontalArrangement, this.$verticalAlignment, this.$flingBehavior, this.$userScrollEnabled, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$default);
    }
}
