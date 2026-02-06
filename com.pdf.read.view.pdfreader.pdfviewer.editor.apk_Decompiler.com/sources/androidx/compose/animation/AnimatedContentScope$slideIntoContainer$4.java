package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0803DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class AnimatedContentScope$slideIntoContainer$4 extends Lambda implements Function1<Integer, Integer> {
    final /* synthetic */ Function1<Integer, Integer> $initialOffset;
    final /* synthetic */ C0803DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimatedContentScope$slideIntoContainer$4(Function1<? super Integer, Integer> function1, C0803DxDJysLV5r dxDJysLV5r) {
        super(1);
        this.$initialOffset = function1;
        this.this$0 = dxDJysLV5r;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final Integer invoke(int i) {
        Function1<Integer, Integer> function1 = this.$initialOffset;
        long DxDJysLV5r = C0803DxDJysLV5r.DxDJysLV5r(this.this$0, C9591OooOO0o.eyd3OXAZgV(i, i), C0803DxDJysLV5r.BsUTWEAMAI(this.this$0));
        int i2 = C1492cWbN6pumKk.HISPj7KHQ7;
        return function1.invoke(Integer.valueOf(((int) (C0803DxDJysLV5r.BsUTWEAMAI(this.this$0) & 4294967295L)) - ((int) (DxDJysLV5r & 4294967295L))));
    }
}
