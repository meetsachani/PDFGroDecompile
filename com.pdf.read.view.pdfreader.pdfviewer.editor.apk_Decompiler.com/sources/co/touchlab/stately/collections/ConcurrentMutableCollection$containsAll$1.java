package co.touchlab.stately.collections;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableCollection$containsAll$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ Collection<Object> $elements;
    final /* synthetic */ HISPj7KHQ7 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableCollection$containsAll$1(HISPj7KHQ7 hISPj7KHQ7, Collection<Object> collection) {
        super(0);
        this.this$0 = hISPj7KHQ7;
        this.$elements = collection;
    }

    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.del.containsAll(this.$elements));
    }
}
