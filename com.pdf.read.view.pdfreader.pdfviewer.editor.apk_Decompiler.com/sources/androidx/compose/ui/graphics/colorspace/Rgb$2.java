package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000o0.OooO0OO;

final class Rgb$2 extends Lambda implements Function1<Double, Double> {
    final /* synthetic */ OooO0OO $function;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Rgb$2(OooO0OO oooO0OO) {
        super(1);
        this.$function = oooO0OO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).doubleValue());
    }

    public final Double invoke(double d) {
        double HISPj7KHQ7 = this.$function.HISPj7KHQ7();
        double Wja3o2vx62 = this.$function.Wja3o2vx62();
        double eyd3OXAZgV = this.$function.eyd3OXAZgV();
        return Double.valueOf(d >= this.$function.DxDJysLV5r() * eyd3OXAZgV ? (Math.pow(d - this.$function.BsUTWEAMAI(), 1.0d / this.$function.cWbN6pumKk()) - Wja3o2vx62) / HISPj7KHQ7 : (d - this.$function.R7N8DF4OVS()) / eyd3OXAZgV);
    }
}
