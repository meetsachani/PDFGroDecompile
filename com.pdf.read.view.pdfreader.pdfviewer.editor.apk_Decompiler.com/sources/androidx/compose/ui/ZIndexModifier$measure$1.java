package androidx.compose.ui;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class ZIndexModifier$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1186OooOoO $placeable;
    final /* synthetic */ eyd3OXAZgV this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ZIndexModifier$measure$1(C1186OooOoO oooOoO, eyd3OXAZgV eyd3oxazgv) {
        super(1);
        this.$placeable = oooOoO;
        this.this$0 = eyd3oxazgv;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1187OooOoO0.R7N8DF4OVS(this.$placeable, 0, 0, this.this$0.zIndex);
    }
}
