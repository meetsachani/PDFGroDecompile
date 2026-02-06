package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o0000oo0.C1385OooOOOo;
import oOOO0O0O.o00O0O.OooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8259OooOO0O;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class HorizontalScrollLayoutModifier$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1186OooOoO $placeable;
    final /* synthetic */ C1179OooOOOo $this_measure;
    final /* synthetic */ int $width;
    final /* synthetic */ OyIbF7L6XB this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HorizontalScrollLayoutModifier$measure$1(C1179OooOOOo oooOOOo, OyIbF7L6XB oyIbF7L6XB, C1186OooOoO oooOoO, int i) {
        super(1);
        this.$this_measure = oooOOOo;
        this.this$0 = oyIbF7L6XB;
        this.$placeable = oooOoO;
        this.$width = i;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1179OooOOOo oooOOOo = this.$this_measure;
        int R7N8DF4OVS = this.this$0.R7N8DF4OVS();
        C1385OooOOOo OooO0Oo = this.this$0.OooO0Oo();
        OooO oooO = (OooO) this.this$0.OooO0O0().invoke();
        this.this$0.SJowARcXwM().SJowARcXwM(Orientation.Horizontal, C8259OooOO0O.R7N8DF4OVS(oooOOOo, R7N8DF4OVS, OooO0Oo, oooO != null ? oooO.cWbN6pumKk() : null, this.$this_measure.getLayoutDirection() == LayoutDirection.Rtl, this.$placeable.OooOoOO()), this.$width, this.$placeable.OooOoOO());
        C1187OooOoO0.OooO00o(oooOoO0, this.$placeable, C8275HISPj7KHQ7.OoooOO0(-this.this$0.SJowARcXwM().eyd3OXAZgV()), 0);
    }
}
