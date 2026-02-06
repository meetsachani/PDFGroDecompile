package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class Transition$updateTarget$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ Object $targetState;
    final /* synthetic */ cWbN6pumKk $tmp0_rcvr;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Transition$updateTarget$2(cWbN6pumKk cwbn6pumkk, Object obj, int i) {
        super(2);
        this.$tmp0_rcvr = cwbn6pumkk;
        this.$targetState = obj;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        this.$tmp0_rcvr.OooOO0o(this.$targetState, cwbn6pumkk, this.$$changed | 1);
    }
}
