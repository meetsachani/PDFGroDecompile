package androidx.compose.animation;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OoooOoo.C0803DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.o00oO0o.o00000O;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class AnimatedContentScope$slideOutOfContainer$5 extends Lambda implements Function1<Integer, Integer> {
    final /* synthetic */ Function1<Integer, Integer> $targetOffset;
    final /* synthetic */ C0803DxDJysLV5r this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public AnimatedContentScope$slideOutOfContainer$5(C0803DxDJysLV5r dxDJysLV5r, Function1<? super Integer, Integer> function1) {
        super(1);
        this.this$0 = dxDJysLV5r;
        this.$targetOffset = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }

    public final Integer invoke(int i) {
        long j;
        o00000O o00000o = (o00000O) this.this$0.SJowARcXwM().get(this.this$0.OyIbF7L6XB().OooO0OO());
        if (o00000o != null) {
            j = ((C1488OyIbF7L6XB) o00000o.getValue()).DxDJysLV5r();
        } else {
            j = C1488OyIbF7L6XB.Zero;
        }
        Function1<Integer, Integer> function1 = this.$targetOffset;
        long DxDJysLV5r = C0803DxDJysLV5r.DxDJysLV5r(this.this$0, C9591OooOO0o.eyd3OXAZgV(i, i), j);
        int i2 = C1492cWbN6pumKk.HISPj7KHQ7;
        return function1.invoke(Integer.valueOf((-((int) (DxDJysLV5r & 4294967295L))) + ((int) (j & 4294967295L))));
    }
}
