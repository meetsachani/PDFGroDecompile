package androidx.compose.animation.core;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.Ooooo00.C0867Oooo0O0;
import oOOO0O0O.Ooooo00.C0885eyd3OXAZgV;
import oOOO0O0O.Ooooo00.Oooo0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SuspendAnimationKt$animate$3 extends Lambda implements Function1<C0885eyd3OXAZgV, Unit> {
    final /* synthetic */ Function2<Object, Object, Unit> $block;
    final /* synthetic */ Oooo0 $typeConverter;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SuspendAnimationKt$animate$3(Function2<Object, Object, Unit> function2, Oooo0 oooo0) {
        super(1);
        this.$block = function2;
        this.$typeConverter = oooo0;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C0885eyd3OXAZgV) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C0885eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "$this$animate");
        this.$block.invoke(eyd3oxazgv.BsUTWEAMAI(), ((C0867Oooo0O0) this.$typeConverter).HISPj7KHQ7().invoke(eyd3oxazgv.cWbN6pumKk()));
    }
}
