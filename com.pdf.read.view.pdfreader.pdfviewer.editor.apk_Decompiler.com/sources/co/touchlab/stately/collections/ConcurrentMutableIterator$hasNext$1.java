package co.touchlab.stately.collections;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableIterator$hasNext$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableIterator$hasNext$1(Wja3o2vx62 wja3o2vx62) {
        super(0);
        this.this$0 = wja3o2vx62;
    }

    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.del.hasNext());
    }
}
