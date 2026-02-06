package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o000Ooo.C1488OyIbF7L6XB;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

final class WrapContentModifier$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1186OooOoO $placeable;
    final /* synthetic */ C1179OooOOOo $this_measure;
    final /* synthetic */ int $wrapperHeight;
    final /* synthetic */ int $wrapperWidth;
    final /* synthetic */ OooOOOO this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WrapContentModifier$measure$1(OooOOOO oooOOOO, int i, C1186OooOoO oooOoO, int i2, C1179OooOOOo oooOOOo) {
        super(1);
        this.this$0 = oooOOOO;
        this.$wrapperWidth = i;
        this.$placeable = oooOoO;
        this.$wrapperHeight = i2;
        this.$this_measure = oooOOOo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1187OooOoO0.SJowARcXwM(this.$placeable, ((C1492cWbN6pumKk) this.this$0.alignmentCallback.invoke(new C1488OyIbF7L6XB(C9591OooOO0o.eyd3OXAZgV(this.$wrapperWidth - this.$placeable.OooOoOO(), this.$wrapperHeight - this.$placeable.OooO0oO())), this.$this_measure.getLayoutDirection())).DxDJysLV5r(), 0.0f);
    }
}
