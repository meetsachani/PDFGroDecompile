package androidx.compose.ui.layout;

import androidx.compose.ui.node.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1194Oooo00o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class TestModifierUpdaterKt$TestModifierUpdaterLayout$1$1 extends Lambda implements Function1<BsUTWEAMAI, Unit> {
    final /* synthetic */ Function1<C1194Oooo00o, Unit> $onAttached;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public TestModifierUpdaterKt$TestModifierUpdaterLayout$1$1(Function1<? super C1194Oooo00o, Unit> function1) {
        super(1);
        this.$onAttached = function1;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((BsUTWEAMAI) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$init");
        this.$onAttached.invoke(new C1194Oooo00o(bsUTWEAMAI));
    }
}
