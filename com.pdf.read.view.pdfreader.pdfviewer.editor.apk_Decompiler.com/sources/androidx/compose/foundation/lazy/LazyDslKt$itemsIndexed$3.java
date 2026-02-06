package androidx.compose.foundation.lazy;

import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

public final class LazyDslKt$itemsIndexed$3 extends Lambda implements Function1<Integer, Object> {
    final /* synthetic */ Function2<Integer, Object, Object> $contentType;
    final /* synthetic */ List<Object> $items;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyDslKt$itemsIndexed$3(Function2<? super Integer, Object, ? extends Object> function2, List<Object> list) {
        super(1);
        this.$contentType = function2;
        this.$items = list;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final Object invoke(int i) {
        return this.$contentType.invoke(Integer.valueOf(i), this.$items.get(i));
    }
}
