package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.OooooOo.C0973OooOoOO;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class PaddingValuesModifier$measure$2 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1186OooOoO $placeable;
    final /* synthetic */ C1179OooOOOo $this_measure;
    final /* synthetic */ OooO0o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PaddingValuesModifier$measure$2(C1186OooOoO oooOoO, C1179OooOOOo oooOOOo, OooO0o oooO0o) {
        super(1);
        this.$placeable = oooOoO;
        this.$this_measure = oooOOOo;
        this.this$0 = oooO0o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1187OooOoO0.R7N8DF4OVS(this.$placeable, this.$this_measure.OooOo00(((C0973OooOoOO) this.this$0.R7N8DF4OVS()).Wja3o2vx62(this.$this_measure.getLayoutDirection())), this.$this_measure.OooOo00(((C0973OooOoOO) this.this$0.R7N8DF4OVS()).DxDJysLV5r()), 0.0f);
    }
}
