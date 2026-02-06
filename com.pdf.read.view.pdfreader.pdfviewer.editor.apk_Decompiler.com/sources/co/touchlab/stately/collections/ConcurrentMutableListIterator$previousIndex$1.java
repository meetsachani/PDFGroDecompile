package co.touchlab.stately.collections;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableListIterator$previousIndex$1 extends Lambda implements Function0<Integer> {
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableListIterator$previousIndex$1(DxDJysLV5r dxDJysLV5r) {
        super(0);
        this.this$0 = dxDJysLV5r;
    }

    public final Integer invoke() {
        return Integer.valueOf(this.this$0.del.previousIndex());
    }
}
