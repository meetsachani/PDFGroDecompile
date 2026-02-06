package co.touchlab.stately.collections;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableList$add$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Object $element;
    final /* synthetic */ int $index;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableList$add$1(eyd3OXAZgV eyd3oxazgv, int i, Object obj) {
        super(0);
        this.this$0 = eyd3oxazgv;
        this.$index = i;
        this.$element = obj;
    }

    public final void invoke() {
        this.this$0.del.add(this.$index, this.$element);
    }
}
