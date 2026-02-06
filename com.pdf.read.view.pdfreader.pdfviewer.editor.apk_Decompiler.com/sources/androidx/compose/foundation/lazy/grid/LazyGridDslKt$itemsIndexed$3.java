package androidx.compose.foundation.lazy.grid;

import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooooo.C1015eyd3OXAZgV;
import oOOO0O0O.Oooooo.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LazyGridDslKt$itemsIndexed$3 extends Lambda implements Function2<OooO0O0, Integer, C1015eyd3OXAZgV> {
    final /* synthetic */ List<Object> $items;
    final /* synthetic */ Function3<OooO0O0, Integer, Object, C1015eyd3OXAZgV> $span;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridDslKt$itemsIndexed$3(Function3<? super OooO0O0, ? super Integer, Object, C1015eyd3OXAZgV> function3, List<Object> list) {
        super(2);
        this.$span = function3;
        this.$items = list;
    }

    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return new C1015eyd3OXAZgV(m97invoke_orMbw((OooO0O0) obj, ((Number) obj2).intValue()));
    }

    /* renamed from: invoke-_-orMbw  reason: not valid java name */
    public final long m97invoke_orMbw(OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$null");
        return this.$span.invoke(oooO0O0, Integer.valueOf(i), this.$items.get(i)).HISPj7KHQ7();
    }
}
