package co.touchlab.stately.collections;

import java.util.Collection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class ConcurrentMutableList$addAll$1 extends Lambda implements Function0<Boolean> {
    final /* synthetic */ Collection<Object> $elements;
    final /* synthetic */ int $index;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableList$addAll$1(eyd3OXAZgV eyd3oxazgv, int i, Collection<Object> collection) {
        super(0);
        this.this$0 = eyd3oxazgv;
        this.$index = i;
        this.$elements = collection;
    }

    public final Boolean invoke() {
        return Boolean.valueOf(this.this$0.del.addAll(this.$index, this.$elements));
    }
}
