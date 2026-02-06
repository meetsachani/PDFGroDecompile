package androidx.window.embedding;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0.C8179OooO0oO;

final class SplitAttributes$SplitType$Companion$ratio$checkedRatio$1 extends Lambda implements Function1<Float, Boolean> {
    final /* synthetic */ float $ratio;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SplitAttributes$SplitType$Companion$ratio$checkedRatio$1(float f) {
        super(1);
        this.$ratio = f;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).floatValue());
    }

    public final Boolean invoke(float f) {
        double d = (double) this.$ratio;
        return Boolean.valueOf(0.0d <= d && d <= 1.0d && !C8179OooO0oO.Ooooo00(new Float[]{Float.valueOf(0.0f), Float.valueOf(1.0f)}, Float.valueOf(this.$ratio)));
    }
}
