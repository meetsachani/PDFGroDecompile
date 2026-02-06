package oOOO0O0O.o0000OOo;

import androidx.compose.ui.node.BsUTWEAMAI;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class SJowARcXwM {
    private static final cWbN6pumKk Companion = new Object();
    @Deprecated
    private static final String NoPolicyError = "Intrinsic size is queried but there is no measure policy in place.";
    private final BsUTWEAMAI layoutNode;
    private C3036Oooo0oO measurePolicyState;
    private OooOOO0 pendingMeasurePolicy;

    public SJowARcXwM(BsUTWEAMAI bsUTWEAMAI) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        this.layoutNode = bsUTWEAMAI;
    }

    public final int BsUTWEAMAI(int i) {
        return eyd3OXAZgV().HISPj7KHQ7(this.layoutNode.Oooo00o(), this.layoutNode.OooOOoo(), i);
    }

    public final int DxDJysLV5r(int i) {
        return eyd3OXAZgV().Wja3o2vx62(this.layoutNode.Oooo00o(), this.layoutNode.OooOOoo(), i);
    }

    public final int HISPj7KHQ7(int i) {
        return eyd3OXAZgV().eyd3OXAZgV(this.layoutNode.Oooo00o(), this.layoutNode.OooOOoo(), i);
    }

    public final void R7N8DF4OVS(OooOOO0 oooOOO0) {
        C8255OooO0o0.OooOOO0(oooOOO0, "measurePolicy");
        C3036Oooo0oO oooo0oO = this.measurePolicyState;
        if (oooo0oO != null) {
            C8255OooO0o0.OooOO0(oooo0oO);
            oooo0oO.setValue(oooOOO0);
            return;
        }
        this.pendingMeasurePolicy = oooOOO0;
    }

    public final int Wja3o2vx62(int i) {
        return eyd3OXAZgV().DxDJysLV5r(this.layoutNode.Oooo00o(), this.layoutNode.OooOOoo(), i);
    }

    public final OooOOO0 eyd3OXAZgV() {
        C3036Oooo0oO oooo0oO = this.measurePolicyState;
        if (oooo0oO == null) {
            OooOOO0 oooOOO0 = this.pendingMeasurePolicy;
            if (oooOOO0 != null) {
                oooo0oO = androidx.compose.runtime.BsUTWEAMAI.cWbN6pumKk(oooOOO0, C3031Oooo00o.o0000Oo);
            } else {
                throw new IllegalStateException(NoPolicyError.toString());
            }
        }
        this.measurePolicyState = oooo0oO;
        return (OooOOO0) oooo0oO.getValue();
    }
}
