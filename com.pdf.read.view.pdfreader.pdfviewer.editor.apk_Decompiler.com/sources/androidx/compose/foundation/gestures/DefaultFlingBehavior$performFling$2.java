package androidx.compose.foundation.gestures;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref$FloatRef;
import oOOO0O0O.Ooooo00.C0885eyd3OXAZgV;
import oOOO0O0O.OooooO0.C0908OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class DefaultFlingBehavior$performFling$2 extends Lambda implements Function1<C0885eyd3OXAZgV, Unit> {
    final /* synthetic */ Ref$FloatRef $lastValue;
    final /* synthetic */ C0908OooO $this_performFling;
    final /* synthetic */ Ref$FloatRef $velocityLeft;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultFlingBehavior$performFling$2(Ref$FloatRef ref$FloatRef, C0908OooO oooO, Ref$FloatRef ref$FloatRef2) {
        super(1);
        this.$lastValue = ref$FloatRef;
        this.$this_performFling = oooO;
        this.$velocityLeft = ref$FloatRef2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C0885eyd3OXAZgV) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C0885eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "$this$animateDecay");
        float floatValue = ((Number) eyd3oxazgv.BsUTWEAMAI()).floatValue() - this.$lastValue.element;
        float HISPj7KHQ7 = this.$this_performFling.HISPj7KHQ7(floatValue);
        this.$lastValue.element = ((Number) eyd3oxazgv.BsUTWEAMAI()).floatValue();
        this.$velocityLeft.element = ((Number) eyd3oxazgv.R7N8DF4OVS()).floatValue();
        if (Math.abs(floatValue - HISPj7KHQ7) > 0.5f) {
            eyd3oxazgv.HISPj7KHQ7();
        }
    }
}
