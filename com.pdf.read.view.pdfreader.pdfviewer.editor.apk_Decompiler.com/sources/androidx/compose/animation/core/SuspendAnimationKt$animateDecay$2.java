package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0881R7N8DF4OVS;
import oOOO0O0O.Ooooo00.C0885eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SuspendAnimationKt$animateDecay$2 extends Lambda implements Function1<C0885eyd3OXAZgV, Unit> {
    final /* synthetic */ Function2<Float, Float, Unit> $block;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SuspendAnimationKt$animateDecay$2(Function2<? super Float, ? super Float, Unit> function2) {
        super(1);
        this.$block = function2;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C0885eyd3OXAZgV) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C0885eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "$this$animate");
        this.$block.invoke(eyd3oxazgv.BsUTWEAMAI(), Float.valueOf(((C0881R7N8DF4OVS) eyd3oxazgv.cWbN6pumKk()).R7N8DF4OVS()));
    }
}
