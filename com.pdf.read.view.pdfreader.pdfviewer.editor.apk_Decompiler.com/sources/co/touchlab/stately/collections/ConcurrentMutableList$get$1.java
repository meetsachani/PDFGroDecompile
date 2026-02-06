package co.touchlab.stately.collections;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableList$get$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ int $index;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableList$get$1(eyd3OXAZgV eyd3oxazgv, int i) {
        super(0);
        this.this$0 = eyd3oxazgv;
        this.$index = i;
    }

    public final Object invoke() {
        return this.this$0.del.get(this.$index);
    }
}
