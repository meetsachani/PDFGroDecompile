package co.touchlab.stately.collections;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0O0.C2994eyd3OXAZgV;

final class ConcurrentMutableCollection$blockCollection$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ Function1<Collection<Object>, Object> $f;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableCollection$blockCollection$1(HISPj7KHQ7 hISPj7KHQ7, Function1<? super Collection<Object>, Object> function1) {
        super(0);
        this.this$0 = hISPj7KHQ7;
        this.$f = function1;
    }

    public final Object invoke() {
        C2994eyd3OXAZgV eyd3oxazgv = new C2994eyd3OXAZgV(this.this$0.del);
        Object invoke = this.$f.invoke(eyd3oxazgv);
        eyd3oxazgv.HISPj7KHQ7();
        return invoke;
    }
}
