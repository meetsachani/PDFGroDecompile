package androidx.compose.ui.platform;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ComposeView$Content$1 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $$changed;
    final /* synthetic */ OooO00o $tmp1_rcvr;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ComposeView$Content$1(OooO00o oooO00o, int i) {
        super(2);
        this.$tmp1_rcvr = oooO00o;
        this.$$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        this.$tmp1_rcvr.HISPj7KHQ7(cwbn6pumkk, this.$$changed | 1);
    }
}
