package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class BottomNavigationKt$BottomNavigationItemBaselineLayout$3 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $icon;
    final /* synthetic */ float $iconPositionAnimationProgress;
    final /* synthetic */ Function2<C3061cWbN6pumKk, Integer, Unit> $label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BottomNavigationKt$BottomNavigationItemBaselineLayout$3(Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function2, Function2<? super C3061cWbN6pumKk, ? super Integer, Unit> function22, float f, int i) {
        super(2);
        this.$icon = function2;
        this.$label = function22;
        this.$iconPositionAnimationProgress = f;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        OyIbF7L6XB.Wja3o2vx62(this.$icon, this.$label, this.$iconPositionAnimationProgress, cwbn6pumkk, this.$$changed | 1);
    }
}
