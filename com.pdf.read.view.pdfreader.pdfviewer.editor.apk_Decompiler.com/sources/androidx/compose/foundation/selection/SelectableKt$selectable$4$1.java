package androidx.compose.foundation.selection;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000o0.C1295OooO0Oo;
import oOOO0O0O.o0000o0.OooO0OO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SelectableKt$selectable$4$1 extends Lambda implements Function1<C1295OooO0Oo, Unit> {
    final /* synthetic */ boolean $selected;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SelectableKt$selectable$4$1(boolean z) {
        super(1);
        this.$selected = z;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1295OooO0Oo) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1295OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "$this$semantics");
        OooO0OO.OooOO0(oooO0Oo, this.$selected);
    }
}
