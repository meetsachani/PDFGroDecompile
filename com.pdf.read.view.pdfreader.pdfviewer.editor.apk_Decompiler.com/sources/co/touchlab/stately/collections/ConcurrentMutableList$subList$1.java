package co.touchlab.stately.collections;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableList$subList$1 extends Lambda implements Function0<eyd3OXAZgV> {
    final /* synthetic */ int $fromIndex;
    final /* synthetic */ int $toIndex;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableList$subList$1(eyd3OXAZgV eyd3oxazgv, int i, int i2) {
        super(0);
        this.this$0 = eyd3oxazgv;
        this.$fromIndex = i;
        this.$toIndex = i2;
    }

    public final eyd3OXAZgV invoke() {
        eyd3OXAZgV eyd3oxazgv = this.this$0;
        return new eyd3OXAZgV(eyd3oxazgv, eyd3oxazgv.del.subList(this.$fromIndex, this.$toIndex));
    }
}
