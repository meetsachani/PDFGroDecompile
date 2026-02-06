package co.touchlab.stately.collections;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0O0.C2990BsUTWEAMAI;
import oOOO0O0O.o00oO0O0.C2993Wja3o2vx62;

final class ConcurrentMutableSet$block$1 extends Lambda implements Function0<Object> {
    final /* synthetic */ Function1<Set<Object>, Object> $f;
    final /* synthetic */ C2993Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ConcurrentMutableSet$block$1(C2993Wja3o2vx62 wja3o2vx62, Function1<? super Set<Object>, Object> function1) {
        super(0);
        this.$f = function1;
    }

    public final Object invoke() {
        this.this$0.getClass();
        C2990BsUTWEAMAI bsUTWEAMAI = new C2990BsUTWEAMAI((Set) null);
        Object invoke = this.$f.invoke(bsUTWEAMAI);
        bsUTWEAMAI.DxDJysLV5r(new LinkedHashSet());
        return invoke;
    }
}
