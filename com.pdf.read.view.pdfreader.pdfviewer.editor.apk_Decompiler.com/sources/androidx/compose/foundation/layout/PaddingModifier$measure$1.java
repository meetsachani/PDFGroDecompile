package androidx.compose.foundation.layout;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class PaddingModifier$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ C1186OooOoO $placeable;
    final /* synthetic */ C1179OooOOOo $this_measure;
    final /* synthetic */ C0295OooO0o0 this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PaddingModifier$measure$1(C0295OooO0o0 oooO0o0, C1186OooOoO oooOoO, C1179OooOOOo oooOOOo) {
        super(1);
        this.this$0 = oooO0o0;
        this.$placeable = oooOoO;
        this.$this_measure = oooOOOo;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        if (this.this$0.R7N8DF4OVS()) {
            C1187OooOoO0.OooO00o(oooOoO0, this.$placeable, this.$this_measure.OooOo00(this.this$0.SJowARcXwM()), this.$this_measure.OooOo00(this.this$0.OooO0O0()));
        } else {
            C1187OooOoO0.R7N8DF4OVS(this.$placeable, this.$this_measure.OooOo00(this.this$0.SJowARcXwM()), this.$this_measure.OooOo00(this.this$0.OooO0O0()), 0.0f);
        }
    }
}
