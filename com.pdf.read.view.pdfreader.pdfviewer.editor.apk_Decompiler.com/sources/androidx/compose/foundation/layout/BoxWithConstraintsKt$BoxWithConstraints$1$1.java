package androidx.compose.foundation.layout;

import androidx.compose.runtime.internal.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0954OooO0oO;
import oOOO0O0O.OooooOo.C0955OooO0oo;
import oOOO0O0O.o0000OO.C1192OooOooo;
import oOOO0O0O.o0000OO.OooO;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class BoxWithConstraintsKt$BoxWithConstraints$1$1 extends Lambda implements Function2<C1192OooOooo, C1483HISPj7KHQ7, OooOOO> {
    final /* synthetic */ int $$dirty;
    final /* synthetic */ Function3<C0954OooO0oO, C3061cWbN6pumKk, Integer, Unit> $content;
    final /* synthetic */ OooOOO0 $measurePolicy;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BoxWithConstraintsKt$BoxWithConstraints$1$1(OooOOO0 oooOOO0, Function3<? super C0954OooO0oO, ? super C3061cWbN6pumKk, ? super Integer, Unit> function3, int i) {
        super(2);
        this.$measurePolicy = oooOOO0;
        this.$content = function3;
        this.$$dirty = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return m90invoke0kLqBqw((C1192OooOooo) obj, ((C1483HISPj7KHQ7) obj2).OooO0Oo());
    }

    /* renamed from: invoke-0kLqBqw  reason: not valid java name */
    public final OooOOO m90invoke0kLqBqw(C1192OooOooo oooOooo, long j) {
        C8255OooO0o0.OooOOO0(oooOooo, "$this$SubcomposeLayout");
        C0955OooO0oo oooO0oo = new C0955OooO0oo(oooOooo, j);
        return this.$measurePolicy.BsUTWEAMAI(oooOooo, ((OooO) oooOooo).DxDJysLV5r(Unit.INSTANCE, new HISPj7KHQ7(-1945019079, new BoxWithConstraintsKt$BoxWithConstraints$1$1$measurables$1(this.$content, oooO0oo, this.$$dirty), true)), j);
    }
}
