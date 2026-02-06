package co.touchlab.stately.collections;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableCollection$iterator$1 extends Lambda implements Function0<Wja3o2vx62> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableCollection$iterator$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.this$0 = hISPj7KHQ7;
    }

    public final Wja3o2vx62 invoke() {
        return new Wja3o2vx62(this.this$0.DxDJysLV5r(), this.this$0.del.iterator());
    }
}
