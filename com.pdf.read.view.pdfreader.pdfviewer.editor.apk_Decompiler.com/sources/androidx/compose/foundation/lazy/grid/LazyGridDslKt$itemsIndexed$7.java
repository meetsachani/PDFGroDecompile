package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

public final class LazyGridDslKt$itemsIndexed$7 extends Lambda implements Function1<Integer, Object> {
    final /* synthetic */ Object[] $items;
    final /* synthetic */ Function2<Integer, Object, Object> $key;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridDslKt$itemsIndexed$7(Function2<? super Integer, Object, ? extends Object> function2, Object[] objArr) {
        super(1);
        this.$key = function2;
        this.$items = objArr;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final Object invoke(int i) {
        return this.$key.invoke(Integer.valueOf(i), this.$items[i]);
    }
}
