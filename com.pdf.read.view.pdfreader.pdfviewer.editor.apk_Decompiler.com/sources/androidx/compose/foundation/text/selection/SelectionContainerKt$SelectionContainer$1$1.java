package androidx.compose.foundation.text.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00Oo0.OooO00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;

final class SelectionContainerKt$SelectionContainer$1$1 extends Lambda implements Function1<OooO00o, Unit> {
    final /* synthetic */ C3036Oooo0oO $selection$delegate;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectionContainerKt$SelectionContainer$1$1(C3036Oooo0oO oooo0oO) {
        super(1);
        this.$selection$delegate = oooo0oO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((OooO00o) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(OooO00o oooO00o) {
        this.$selection$delegate.setValue(oooO00o);
    }
}
