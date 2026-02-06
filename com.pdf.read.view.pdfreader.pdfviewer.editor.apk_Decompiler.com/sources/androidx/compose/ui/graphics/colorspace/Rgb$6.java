package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

final class Rgb$6 extends Lambda implements Function1<Double, Double> {
    final /* synthetic */ double $gamma;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Rgb$6(double d) {
        super(1);
        this.$gamma = d;
    }

    public final Double invoke(double d) {
        if (d < 0.0d) {
            d = 0.0d;
        }
        return Double.valueOf(Math.pow(d, this.$gamma));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).doubleValue());
    }
}
