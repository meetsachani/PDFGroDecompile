package co.touchlab.stately.collections;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableListIterator$set$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ Object $element;
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableListIterator$set$1(DxDJysLV5r dxDJysLV5r, Object obj) {
        super(0);
        this.this$0 = dxDJysLV5r;
        this.$element = obj;
    }

    public final void invoke() {
        this.this$0.del.set(this.$element);
    }
}
