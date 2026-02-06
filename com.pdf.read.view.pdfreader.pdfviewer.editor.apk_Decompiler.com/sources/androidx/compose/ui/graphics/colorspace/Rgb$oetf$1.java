package androidx.compose.ui.graphics.colorspace;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

final class Rgb$oetf$1 extends Lambda implements Function1<Double, Double> {
    final /* synthetic */ Wja3o2vx62 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Rgb$oetf$1(Wja3o2vx62 wja3o2vx62) {
        super(1);
        this.this$0 = wja3o2vx62;
    }

    public final Double invoke(double d) {
        return Double.valueOf(C6676OooO0o.Oooo0oo(((Number) this.this$0.OooO0oO().invoke(Double.valueOf(d))).doubleValue(), (double) this.this$0.min, (double) this.this$0.max));
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).doubleValue());
    }
}
