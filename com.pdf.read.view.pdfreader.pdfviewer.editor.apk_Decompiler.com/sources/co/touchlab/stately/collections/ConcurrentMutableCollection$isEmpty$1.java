package co.touchlab.stately.collections;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableCollection$isEmpty$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableCollection$isEmpty$1(HISPj7KHQ7 hISPj7KHQ7) {
        super(0);
        this.this$0 = hISPj7KHQ7;
    }

    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.del.isEmpty());
    }
}
