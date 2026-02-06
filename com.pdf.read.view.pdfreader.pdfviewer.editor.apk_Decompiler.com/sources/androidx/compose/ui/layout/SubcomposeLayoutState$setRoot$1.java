package androidx.compose.ui.layout;

import androidx.compose.ui.node.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class SubcomposeLayoutState$setRoot$1 extends Lambda implements Function2<BsUTWEAMAI, OooO00o, Unit> {
    final /* synthetic */ OooO00o this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SubcomposeLayoutState$setRoot$1(OooO00o oooO00o) {
        super(2);
        this.this$0 = oooO00o;
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((BsUTWEAMAI) obj, (OooO00o) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(BsUTWEAMAI bsUTWEAMAI, OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "$this$null");
        C8255OooO0o0.OooOOO0(oooO00o, "it");
        OooO00o oooO00o2 = this.this$0;
        R7N8DF4OVS OoooO0 = bsUTWEAMAI.OoooO0();
        if (OoooO0 == null) {
            OoooO0 = new R7N8DF4OVS(bsUTWEAMAI, this.this$0.slotReusePolicy);
            bsUTWEAMAI.o00000o0(OoooO0);
        }
        oooO00o2._state = OoooO0;
        this.this$0.R7N8DF4OVS().OooO0o0();
        this.this$0.R7N8DF4OVS().OooO0oo(this.this$0.slotReusePolicy);
    }
}
