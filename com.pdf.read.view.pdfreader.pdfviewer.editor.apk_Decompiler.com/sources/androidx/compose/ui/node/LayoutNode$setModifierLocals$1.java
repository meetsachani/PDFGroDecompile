package androidx.compose.ui.node;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000000o.OooO00o;
import oOOO0O0O.o0000OOO.Wja3o2vx62;
import oOOO0O0O.o0000OOO.eyd3OXAZgV;
import oOOO0O0O.o0000OOo.OooOOOO;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

final class LayoutNode$setModifierLocals$1 extends Lambda implements Function2<OooOOOO, OooO00o, OooOOOO> {
    final /* synthetic */ BsUTWEAMAI $consumers;
    final /* synthetic */ BsUTWEAMAI this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LayoutNode$setModifierLocals$1(BsUTWEAMAI bsUTWEAMAI, BsUTWEAMAI bsUTWEAMAI2) {
        super(2);
        this.this$0 = bsUTWEAMAI;
        this.$consumers = bsUTWEAMAI2;
    }

    public final OooOOOO invoke(OooOOOO oooOOOO, OooO00o oooO00o) {
        int i;
        SJowARcXwM sJowARcXwM;
        C8255OooO0o0.OooOOO0(oooOOOO, "lastProvider");
        C8255OooO0o0.OooOOO0(oooO00o, "mod");
        if (oooO00o instanceof Wja3o2vx62) {
            BsUTWEAMAI bsUTWEAMAI = this.this$0;
            Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) oooO00o;
            BsUTWEAMAI bsUTWEAMAI2 = this.$consumers;
            int i2 = BsUTWEAMAI.o0000OO0;
            bsUTWEAMAI.getClass();
            int OooO0Oo = bsUTWEAMAI2.OooO0Oo();
            if (OooO0Oo > 0) {
                Object[] OooO0OO = bsUTWEAMAI2.OooO0OO();
                i = 0;
                while (true) {
                    if (((SJowARcXwM) OooO0OO[i]).DxDJysLV5r() == wja3o2vx62) {
                        break;
                    }
                    i++;
                    if (i >= OooO0Oo) {
                        break;
                    }
                }
            } else {
                i = -1;
            }
            if (i < 0) {
                sJowARcXwM = new SJowARcXwM(oooOOOO, wja3o2vx62);
            } else {
                sJowARcXwM = (SJowARcXwM) bsUTWEAMAI2.OooOO0o(i);
                sJowARcXwM.SJowARcXwM(oooOOOO);
            }
            oooOOOO.BsUTWEAMAI().Wja3o2vx62(sJowARcXwM);
        }
        if (!(oooO00o instanceof eyd3OXAZgV)) {
            return oooOOOO;
        }
        BsUTWEAMAI bsUTWEAMAI3 = this.this$0;
        eyd3OXAZgV eyd3oxazgv = (eyd3OXAZgV) oooO00o;
        int i3 = BsUTWEAMAI.o0000OO0;
        bsUTWEAMAI3.getClass();
        OooOOOO SJowARcXwM = oooOOOO.SJowARcXwM();
        while (SJowARcXwM != null && SJowARcXwM.cWbN6pumKk() != eyd3oxazgv) {
            SJowARcXwM = SJowARcXwM.SJowARcXwM();
        }
        if (SJowARcXwM == null) {
            SJowARcXwM = new OooOOOO(bsUTWEAMAI3, eyd3oxazgv);
        } else {
            OooOOOO OyIbF7L6XB = SJowARcXwM.OyIbF7L6XB();
            if (OyIbF7L6XB != null) {
                OyIbF7L6XB.OooO0O0(SJowARcXwM.SJowARcXwM());
            }
            OooOOOO SJowARcXwM2 = SJowARcXwM.SJowARcXwM();
            if (SJowARcXwM2 != null) {
                SJowARcXwM2.OooO0OO(SJowARcXwM.OyIbF7L6XB());
            }
        }
        SJowARcXwM.OooO0O0(oooOOOO.SJowARcXwM());
        OooOOOO SJowARcXwM3 = oooOOOO.SJowARcXwM();
        if (SJowARcXwM3 != null) {
            SJowARcXwM3.OooO0OO(SJowARcXwM);
        }
        oooOOOO.OooO0O0(SJowARcXwM);
        SJowARcXwM.OooO0OO(oooOOOO);
        return SJowARcXwM;
    }
}
