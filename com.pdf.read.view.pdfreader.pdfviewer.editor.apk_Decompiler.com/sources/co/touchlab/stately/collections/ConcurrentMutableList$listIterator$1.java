package co.touchlab.stately.collections;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableList$listIterator$1 extends Lambda implements Function0<DxDJysLV5r> {
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableList$listIterator$1(eyd3OXAZgV eyd3oxazgv) {
        super(0);
        this.this$0 = eyd3oxazgv;
    }

    public final DxDJysLV5r invoke() {
        eyd3OXAZgV eyd3oxazgv = this.this$0;
        return new DxDJysLV5r(eyd3oxazgv, eyd3oxazgv.del.listIterator());
    }
}
