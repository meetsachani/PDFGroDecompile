package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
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

final class VerticalScrollLayoutModifier$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ int $height;
    final /* synthetic */ C1186OooOoO $placeable;
    final /* synthetic */ C1179OooOOOo $this_measure;
    final /* synthetic */ C0302OooO0oo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public VerticalScrollLayoutModifier$measure$1(C1179OooOOOo oooOOOo, C0302OooO0oo oooO0oo, C1186OooOoO oooOoO, int i) {
        super(1);
        this.$this_measure = oooOOOo;
        this.this$0 = oooO0oo;
        this.$placeable = oooOoO;
        this.$height = i;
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
        this.this$0.SJowARcXwM().SJowARcXwM(Orientation.Vertical, C8259OooOO0O.R7N8DF4OVS(oooOOOo, R7N8DF4OVS, OooO0Oo, oooO != null ? oooO.cWbN6pumKk() : null, false, this.$placeable.OooOoOO()), this.$height, this.$placeable.OooO0oO());
        C1187OooOoO0.OooO00o(oooOoO0, this.$placeable, 0, C8275HISPj7KHQ7.OoooOO0(-this.this$0.SJowARcXwM().eyd3OXAZgV()));
    }
}
