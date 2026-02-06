package androidx.compose.foundation.lazy;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooO0.C0911OooO0OO;
import oOOO0O0O.OooooOo.C0950OooO0OO;
import oOOO0O0O.OooooOo.C0971OooOoO;
import oOOO0O0O.OooooOo.C0992R7N8DF4OVS;
import oOOO0O0O.o000000o.C1080Wja3o2vx62;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.eyd3OXAZgV;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class LazyListKt$LazyList$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$changed1;
    final /* synthetic */ int $$default;
    final /* synthetic */ Function1<Object, Unit> $content;
    final /* synthetic */ C0971OooOoO $contentPadding;
    final /* synthetic */ C0911OooO0OO $flingBehavior;
    final /* synthetic */ C1080Wja3o2vx62 $horizontalAlignment;
    final /* synthetic */ C0992R7N8DF4OVS $horizontalArrangement;
    final /* synthetic */ boolean $isVertical;
    final /* synthetic */ OooO0O0 $modifier;
    final /* synthetic */ boolean $reverseLayout;
    final /* synthetic */ R7N8DF4OVS $state;
    final /* synthetic */ boolean $userScrollEnabled;
    final /* synthetic */ eyd3OXAZgV $verticalAlignment;
    final /* synthetic */ C0950OooO0OO $verticalArrangement;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyListKt$LazyList$2(OooO0O0 oooO0O0, R7N8DF4OVS r7n8df4ovs, C0971OooOoO oooOoO, boolean z, boolean z2, C0911OooO0OO oooO0OO, boolean z3, C1080Wja3o2vx62 wja3o2vx62, C0950OooO0OO oooO0OO2, eyd3OXAZgV eyd3oxazgv, C0992R7N8DF4OVS r7n8df4ovs2, Function1<Object, Unit> function1, int i, int i2, int i3) {
        super(2);
        this.$modifier = oooO0O0;
        this.$state = r7n8df4ovs;
        this.$contentPadding = oooOoO;
        this.$reverseLayout = z;
        this.$isVertical = z2;
        this.$flingBehavior = oooO0OO;
        this.$userScrollEnabled = z3;
        this.$horizontalAlignment = wja3o2vx62;
        this.$verticalArrangement = oooO0OO2;
        this.$verticalAlignment = eyd3oxazgv;
        this.$horizontalArrangement = r7n8df4ovs2;
        this.$content = function1;
        this.$$changed = i;
        this.$$changed1 = i2;
        this.$$default = i3;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        Wja3o2vx62.Wja3o2vx62(this.$modifier, this.$state, this.$contentPadding, this.$reverseLayout, this.$isVertical, this.$flingBehavior, this.$userScrollEnabled, this.$horizontalAlignment, this.$verticalArrangement, this.$verticalAlignment, this.$horizontalArrangement, this.$content, cwbn6pumkk, this.$$changed | 1, this.$$changed1, this.$$default);
    }
}
