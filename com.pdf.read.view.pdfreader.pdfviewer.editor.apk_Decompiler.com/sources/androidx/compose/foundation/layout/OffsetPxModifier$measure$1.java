package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class OffsetPxModifier$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1186OooOoO $placeable;
    final /* synthetic */ C1179OooOOOo $this_measure;
    final /* synthetic */ C0294OooO0Oo this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OffsetPxModifier$measure$1(C0294OooO0Oo oooO0Oo, C1179OooOOOo oooOOOo, C1186OooOoO oooOoO) {
        super(1);
        this.this$0 = oooO0Oo;
        this.$this_measure = oooOOOo;
        this.$placeable = oooOoO;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        long DxDJysLV5r = ((C1492cWbN6pumKk) this.this$0.R7N8DF4OVS().invoke(this.$this_measure)).DxDJysLV5r();
        if (this.this$0.SJowARcXwM()) {
            C1187OooOoO0.OooO0O0(oooOoO0, this.$placeable, (int) (DxDJysLV5r >> 32), (int) (DxDJysLV5r & 4294967295L));
            return;
        }
        C1187OooOoO0.OooO0OO(oooOoO0, this.$placeable, (int) (DxDJysLV5r >> 32), (int) (DxDJysLV5r & 4294967295L), (Function1) null, 12);
    }
}
