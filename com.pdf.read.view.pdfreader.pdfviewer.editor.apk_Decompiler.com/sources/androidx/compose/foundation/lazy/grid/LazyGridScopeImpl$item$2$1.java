package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Oooooo.C1015eyd3OXAZgV;
import oOOO0O0O.Oooooo.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LazyGridScopeImpl$item$2$1 extends Lambda implements Function2<OooO0O0, Integer, C1015eyd3OXAZgV> {
    final /* synthetic */ Function1<OooO0O0, C1015eyd3OXAZgV> $span;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyGridScopeImpl$item$2$1(Function1<? super OooO0O0, C1015eyd3OXAZgV> function1) {
        super(2);
        this.$span = function1;
    }

    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        return new C1015eyd3OXAZgV(m104invoke_orMbw((OooO0O0) obj, ((Number) obj2).intValue()));
    }

    /* renamed from: invoke-_-orMbw  reason: not valid java name */
    public final long m104invoke_orMbw(OooO0O0 oooO0O0, int i) {
        C8255OooO0o0.OooOOO0(oooO0O0, "$this$null");
        return this.$span.invoke(oooO0O0).HISPj7KHQ7();
    }
}
