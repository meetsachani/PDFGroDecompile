package androidx.compose.material;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;

public final class TextFieldImplKt$CommonDecorationBox$3$1$1 extends Lambda implements Function1<R7N8DF4OVS, Unit> {
    final /* synthetic */ float $labelProgress;
    final /* synthetic */ C3036Oooo0oO $labelSize;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TextFieldImplKt$CommonDecorationBox$3$1$1(float f, C3036Oooo0oO oooo0oO) {
        super(1);
        this.$labelProgress = f;
        this.$labelSize = oooo0oO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m183invokeuvyYCjk(((R7N8DF4OVS) obj).OooO00o());
        return Unit.INSTANCE;
    }

    /* renamed from: invoke-uvyYCjk  reason: not valid java name */
    public final void m183invokeuvyYCjk(long j) {
        float cWbN6pumKk = R7N8DF4OVS.cWbN6pumKk(j) * this.$labelProgress;
        float BsUTWEAMAI = R7N8DF4OVS.BsUTWEAMAI(j) * this.$labelProgress;
        if (R7N8DF4OVS.cWbN6pumKk(((R7N8DF4OVS) this.$labelSize.getValue()).OooO00o()) != cWbN6pumKk || R7N8DF4OVS.BsUTWEAMAI(((R7N8DF4OVS) this.$labelSize.getValue()).OooO00o()) != BsUTWEAMAI) {
            this.$labelSize.setValue(new R7N8DF4OVS(HISPj7KHQ7.SJowARcXwM(cWbN6pumKk, BsUTWEAMAI)));
        }
    }
}
