package androidx.compose.ui.node;

import androidx.compose.ui.layout.BsUTWEAMAI;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO00o;
import oOOO0O0O.o0000OO.C1180OooOOo;
import oOOO0O0O.o0000OO.C1190OooOoo0;
import oOOO0O0O.o0000OOo.C1215eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LayoutNode$modifier$outerWrapper$1 extends Lambda implements Function2<OooO00o, R7N8DF4OVS, R7N8DF4OVS> {
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LayoutNode$modifier$outerWrapper$1(BsUTWEAMAI bsUTWEAMAI) {
        super(2);
        this.this$0 = bsUTWEAMAI;
    }

    public final R7N8DF4OVS invoke(OooO00o oooO00o, R7N8DF4OVS r7n8df4ovs) {
        C8255OooO0o0.OooOOO0(oooO00o, "mod");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "toWrap");
        if (oooO00o instanceof C1190OooOoo0) {
            ((C1190OooOoo0) oooO00o).OooOO0O(this.this$0);
        }
        C1215eyd3OXAZgV.OyIbF7L6XB(r7n8df4ovs.o00oO0o(), r7n8df4ovs, oooO00o);
        if (oooO00o instanceof C1180OooOOo) {
            this.this$0.Oooo0o().Wja3o2vx62(new Pair(r7n8df4ovs, oooO00o));
        }
        cWbN6pumKk cwbn6pumkk = r7n8df4ovs;
        if (oooO00o instanceof BsUTWEAMAI) {
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) oooO00o;
            cWbN6pumKk OooO0OO = BsUTWEAMAI.OooO0OO(this.this$0, r7n8df4ovs, bsUTWEAMAI);
            if (OooO0OO == null) {
                OooO0OO = new cWbN6pumKk(r7n8df4ovs, bsUTWEAMAI);
            }
            cWbN6pumKk cwbn6pumkk2 = OooO0OO;
            cwbn6pumkk2.o0000oo();
            cwbn6pumkk = cwbn6pumkk2;
        }
        C1215eyd3OXAZgV.SJowARcXwM(cwbn6pumkk.o00oO0o(), cwbn6pumkk, oooO00o);
        return cwbn6pumkk;
    }
}
