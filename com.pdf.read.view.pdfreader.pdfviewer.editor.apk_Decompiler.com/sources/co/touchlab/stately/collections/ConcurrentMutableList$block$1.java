package co.touchlab.stately.collections;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0O0.C2991DxDJysLV5r;

final class ConcurrentMutableList$block$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ Function1<List<Object>, Object> $f;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableList$block$1(eyd3OXAZgV eyd3oxazgv, Function1<? super List<Object>, Object> function1) {
        super(0);
        this.this$0 = eyd3oxazgv;
        this.$f = function1;
    }

    public final Object invoke() {
        C2991DxDJysLV5r dxDJysLV5r = new C2991DxDJysLV5r(this.this$0.del);
        Object invoke = this.$f.invoke(dxDJysLV5r);
        dxDJysLV5r.DxDJysLV5r(new ArrayList());
        return invoke;
    }
}
