package androidx.compose.foundation.lazy.layout;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooooO.C1047OooO00o;
import oOOO0O0O.OoooooO.C1055OyIbF7L6XB;
import oOOO0O0O.OoooooO.C1056R7N8DF4OVS;
import oOOO0O0O.o0000OO.C1192OooOooo;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LazyLayoutKt$LazyLayout$2$1 extends Lambda implements Function2<C1192OooOooo, C1483HISPj7KHQ7, OooOOO> {
    final /* synthetic */ C1056R7N8DF4OVS $itemContentFactory;
    final /* synthetic */ Function2<C1055OyIbF7L6XB, C1483HISPj7KHQ7, OooOOO> $measurePolicy;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LazyLayoutKt$LazyLayout$2$1(C1056R7N8DF4OVS r7n8df4ovs, Function2<? super C1055OyIbF7L6XB, ? super C1483HISPj7KHQ7, ? extends OooOOO> function2) {
        super(2);
        this.$itemContentFactory = r7n8df4ovs;
        this.$measurePolicy = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m107invoke0kLqBqw((C1192OooOooo) obj, ((C1483HISPj7KHQ7) obj2).OooO0Oo());
    }

    /* renamed from: invoke-0kLqBqw  reason: not valid java name */
    public final OooOOO m107invoke0kLqBqw(C1192OooOooo oooOooo, long j) {
        C8255OooO0o0.OooOOO0(oooOooo, "$this$null");
        this.$itemContentFactory.eyd3OXAZgV(oooOooo, j);
        return this.$measurePolicy.invoke(new C1047OooO00o(this.$itemContentFactory, oooOooo), new C1483HISPj7KHQ7(j));
    }
}
