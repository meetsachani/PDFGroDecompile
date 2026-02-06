package androidx.compose.animation;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.o0000OO.C1187OooOoO0;
import oOOO0O0O.o000Ooo.C1492cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SlideModifier$measure$1 extends Lambda implements Function1<C1187OooOoO0, Unit> {
    final /* synthetic */ long $measuredSize;
    final /* synthetic */ C1186OooOoO $placeable;
    final /* synthetic */ OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SlideModifier$measure$1(OooO00o oooO00o, C1186OooOoO oooOoO, long j) {
        super(1);
        this.this$0 = oooO00o;
        this.$placeable = oooOoO;
        this.$measuredSize = j;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((C1187OooOoO0) obj);
        return Unit.INSTANCE;
    }

    public final void invoke(C1187OooOoO0 oooOoO0) {
        C8255OooO0o0.OooOOO0(oooOoO0, "$this$layout");
        C1187OooOoO0.OooO0o0(oooOoO0, this.$placeable, ((C1492cWbN6pumKk) this.this$0.R7N8DF4OVS().HISPj7KHQ7(this.this$0.OooO0Oo(), new SlideModifier$measure$1$slideOffset$1(this.this$0, this.$measuredSize)).getValue()).DxDJysLV5r());
    }
}
