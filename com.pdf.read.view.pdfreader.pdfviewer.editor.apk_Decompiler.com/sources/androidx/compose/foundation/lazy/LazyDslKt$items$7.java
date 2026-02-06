package androidx.compose.foundation.lazy;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

public final class LazyDslKt$items$7 extends Lambda implements Function1<Integer, Object> {
    final /* synthetic */ Function1<Object, Object> $contentType;
    final /* synthetic */ Object[] $items;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyDslKt$items$7(Function1<Object, ? extends Object> function1, Object[] objArr) {
        super(1);
        this.$contentType = function1;
        this.$items = objArr;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final Object invoke(int i) {
        return this.$contentType.invoke(this.$items[i]);
    }
}
