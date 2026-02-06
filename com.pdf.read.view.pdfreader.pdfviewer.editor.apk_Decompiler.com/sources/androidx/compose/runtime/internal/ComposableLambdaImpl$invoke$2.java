package androidx.compose.runtime.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3048Ooooo00;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ComposableLambdaImpl$invoke$2 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $changed;
    final /* synthetic */ Object $p1;
    final /* synthetic */ Object $p2;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ComposableLambdaImpl$invoke$2(HISPj7KHQ7 hISPj7KHQ7, Object obj, Object obj2, int i) {
        super(2);
        this.this$0 = hISPj7KHQ7;
        this.$p1 = obj;
        this.$p2 = obj2;
        this.$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        this.this$0.OooO0oo(this.$p1, this.$p2, cwbn6pumkk, C3048Ooooo00.HISPj7KHQ7(this.$changed) | 1);
    }
}
