package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class UnspecifiedConstraintsModifier$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1186OooOoO $placeable;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public UnspecifiedConstraintsModifier$measure$1(C1186OooOoO oooOoO) {
        super(1);
        this.$placeable = oooOoO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1187OooOoO0.OooO00o(oooOoO0, this.$placeable, 0, 0);
    }
}
