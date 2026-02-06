package androidx.compose.runtime.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

final class ComposableLambdaImpl$invoke$10 extends Lambda implements Function2<C3061cWbN6pumKk, Integer, Unit> {
    final /* synthetic */ int $changed;
    final /* synthetic */ Object $p1;
    final /* synthetic */ Object $p10;
    final /* synthetic */ Object $p2;
    final /* synthetic */ Object $p3;
    final /* synthetic */ Object $p4;
    final /* synthetic */ Object $p5;
    final /* synthetic */ Object $p6;
    final /* synthetic */ Object $p7;
    final /* synthetic */ Object $p8;
    final /* synthetic */ Object $p9;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ComposableLambdaImpl$invoke$10(HISPj7KHQ7 hISPj7KHQ7, Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, Object obj8, Object obj9, Object obj10, int i) {
        super(2);
        this.this$0 = hISPj7KHQ7;
        this.$p1 = obj;
        this.$p2 = obj2;
        this.$p3 = obj3;
        this.$p4 = obj4;
        this.$p5 = obj5;
        this.$p6 = obj6;
        this.$p7 = obj7;
        this.$p8 = obj8;
        this.$p9 = obj9;
        this.$p10 = obj10;
        this.$changed = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C3061cWbN6pumKk) obj, ((Number) obj2).intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C3061cWbN6pumKk cwbn6pumkk, int i) {
        HISPj7KHQ7 hISPj7KHQ7 = this.this$0;
        Object obj = this.$p1;
        Object obj2 = this.$p2;
        Object obj3 = this.$p3;
        Object obj4 = this.$p4;
        Object obj5 = this.$p5;
        Object obj6 = this.$p6;
        Object obj7 = this.$p7;
        Object obj8 = this.$p8;
        Object obj9 = this.$p9;
        Object obj10 = this.$p10;
        int i2 = this.$changed;
        hISPj7KHQ7.OyIbF7L6XB(obj, obj2, obj3, obj4, obj5, obj6, obj7, obj8, obj9, obj10, cwbn6pumkk, i2 | 1, i2);
    }
}
