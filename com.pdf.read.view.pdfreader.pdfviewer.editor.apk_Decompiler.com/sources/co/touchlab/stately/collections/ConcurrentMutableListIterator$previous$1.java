package co.touchlab.stately.collections;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableListIterator$previous$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableListIterator$previous$1(DxDJysLV5r dxDJysLV5r) {
        super(0);
        this.this$0 = dxDJysLV5r;
    }

    public final Object invoke() {
        return this.this$0.del.previous();
    }
}
