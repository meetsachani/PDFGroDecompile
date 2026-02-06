package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

final class LazyGridStateKt$rememberLazyGridState$1 extends Lambda implements Function0<SJowARcXwM> {
    final /* synthetic */ int $initialFirstVisibleItemIndex;
    final /* synthetic */ int $initialFirstVisibleItemScrollOffset;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridStateKt$rememberLazyGridState$1(int i, int i2) {
        super(0);
        this.$initialFirstVisibleItemIndex = i;
        this.$initialFirstVisibleItemScrollOffset = i2;
    }

    public final SJowARcXwM invoke() {
        return new SJowARcXwM(this.$initialFirstVisibleItemIndex, this.$initialFirstVisibleItemScrollOffset);
    }
}
