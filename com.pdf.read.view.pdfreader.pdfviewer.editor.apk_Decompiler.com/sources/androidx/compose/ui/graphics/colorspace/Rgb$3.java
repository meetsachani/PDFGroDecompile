package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000o0.OooO0OO;

final class Rgb$3 extends Lambda implements Function1<Double, Double> {
    final /* synthetic */ OooO0OO $function;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Rgb$3(OooO0OO oooO0OO) {
        super(1);
        this.$function = oooO0OO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).doubleValue());
    }

    public final Double invoke(double d) {
        double HISPj7KHQ7 = this.$function.HISPj7KHQ7();
        return Double.valueOf(d >= this.$function.DxDJysLV5r() ? Math.pow((HISPj7KHQ7 * d) + this.$function.Wja3o2vx62(), this.$function.cWbN6pumKk()) : d * this.$function.eyd3OXAZgV());
    }
}
