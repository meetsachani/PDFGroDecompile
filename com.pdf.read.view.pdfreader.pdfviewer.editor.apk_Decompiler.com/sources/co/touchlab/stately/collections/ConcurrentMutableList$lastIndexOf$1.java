package co.touchlab.stately.collections;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableList$lastIndexOf$1 extends Lambda implements Function0<Integer> {
    final /* synthetic */ Object $element;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableList$lastIndexOf$1(eyd3OXAZgV eyd3oxazgv, Object obj) {
        super(0);
        this.this$0 = eyd3oxazgv;
        this.$element = obj;
    }

    public final Integer invoke() {
        return Integer.valueOf(this.this$0.del.lastIndexOf(this.$element));
    }
}
