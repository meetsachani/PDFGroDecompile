package oOOO0O0O.o0000OOo;

import androidx.compose.ui.node.SJowARcXwM;
import com.google.android.gms.common.internal.ImagesContract;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0000OOO.HISPj7KHQ7;
import oOOO0O0O.o0000OOO.eyd3OXAZgV;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OooOOOO implements Function0 {
    private final BsUTWEAMAI consumers = new BsUTWEAMAI(new SJowARcXwM[16]);
    private boolean isAttached;
    private final androidx.compose.ui.node.BsUTWEAMAI layoutNode;
    private final eyd3OXAZgV modifier;
    private OooOOOO next;
    private OooOOOO prev;

    public OooOOOO(androidx.compose.ui.node.BsUTWEAMAI bsUTWEAMAI, eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(bsUTWEAMAI, "layoutNode");
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "modifier");
        this.layoutNode = bsUTWEAMAI;
        this.modifier = eyd3oxazgv;
    }

    public final BsUTWEAMAI BsUTWEAMAI() {
        return this.consumers;
    }

    public final eyd3OXAZgV DxDJysLV5r(HISPj7KHQ7 hISPj7KHQ7) {
        OooOOOO Oooo0OO;
        eyd3OXAZgV DxDJysLV5r;
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, ImagesContract.LOCAL);
        if (C8255OooO0o0.OooO0o(this.modifier.getKey(), hISPj7KHQ7)) {
            return this.modifier;
        }
        OooOOOO oooOOOO = this.prev;
        if (oooOOOO != null && (DxDJysLV5r = oooOOOO.DxDJysLV5r(hISPj7KHQ7)) != null) {
            return DxDJysLV5r;
        }
        androidx.compose.ui.node.BsUTWEAMAI Oooo = this.layoutNode.Oooo();
        if (Oooo == null || (Oooo0OO = Oooo.Oooo0OO()) == null) {
            return null;
        }
        return Oooo0OO.DxDJysLV5r(hISPj7KHQ7);
    }

    public final void HISPj7KHQ7() {
        this.isAttached = true;
        int i = 0;
        OooO00o(this.modifier.getKey(), false);
        BsUTWEAMAI bsUTWEAMAI = this.consumers;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            do {
                ((SJowARcXwM) OooO0OO[i]).HISPj7KHQ7();
                i++;
            } while (i < OooO0Oo);
        }
    }

    public final void OooO00o(oOOO0O0O.o0000OOO.BsUTWEAMAI bsUTWEAMAI, boolean z) {
        Unit unit;
        BsUTWEAMAI o000oOoO;
        int OooO0Oo;
        if (!z || !C8255OooO0o0.OooO0o(this.modifier.getKey(), bsUTWEAMAI)) {
            BsUTWEAMAI bsUTWEAMAI2 = this.consumers;
            int OooO0Oo2 = bsUTWEAMAI2.OooO0Oo();
            int i = 0;
            if (OooO0Oo2 > 0) {
                Object[] OooO0OO = bsUTWEAMAI2.OooO0OO();
                int i2 = 0;
                do {
                    ((SJowARcXwM) OooO0OO[i2]).BsUTWEAMAI(bsUTWEAMAI);
                    i2++;
                } while (i2 < OooO0Oo2);
            }
            OooOOOO oooOOOO = this.next;
            if (oooOOOO != null) {
                oooOOOO.OooO00o(bsUTWEAMAI, true);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null && (OooO0Oo = o000oOoO.OooO0Oo()) > 0) {
                Object[] OooO0OO2 = (o000oOoO = this.layoutNode.o000oOoO()).OooO0OO();
                do {
                    ((androidx.compose.ui.node.BsUTWEAMAI) OooO0OO2[i]).Oooo0O0().OooO00o(bsUTWEAMAI, true);
                    i++;
                } while (i < OooO0Oo);
            }
        }
    }

    public final void OooO0O0(OooOOOO oooOOOO) {
        this.next = oooOOOO;
    }

    public final void OooO0OO(OooOOOO oooOOOO) {
        this.prev = oooOOOO;
    }

    public final OooOOOO OyIbF7L6XB() {
        return this.prev;
    }

    public final androidx.compose.ui.node.BsUTWEAMAI R7N8DF4OVS() {
        return this.layoutNode;
    }

    public final OooOOOO SJowARcXwM() {
        return this.next;
    }

    public final void Wja3o2vx62() {
        this.isAttached = true;
        C1208OooOo0O Oooo0oo = this.layoutNode.Oooo0oo();
        if (Oooo0oo != null) {
            ((androidx.compose.ui.platform.eyd3OXAZgV) Oooo0oo).OooOooO(this);
        }
        BsUTWEAMAI bsUTWEAMAI = this.consumers;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            int i = 0;
            do {
                ((SJowARcXwM) OooO0OO[i]).Wja3o2vx62();
                i++;
            } while (i < OooO0Oo);
        }
    }

    public final eyd3OXAZgV cWbN6pumKk() {
        return this.modifier;
    }

    public final void eyd3OXAZgV() {
        this.isAttached = false;
        BsUTWEAMAI bsUTWEAMAI = this.consumers;
        int OooO0Oo = bsUTWEAMAI.OooO0Oo();
        if (OooO0Oo > 0) {
            Object[] OooO0OO = bsUTWEAMAI.OooO0OO();
            int i = 0;
            do {
                ((SJowARcXwM) OooO0OO[i]).eyd3OXAZgV();
                i++;
            } while (i < OooO0Oo);
        }
        OooO00o(this.modifier.getKey(), false);
    }

    public final Object invoke() {
        if (this.isAttached) {
            OooO00o(this.modifier.getKey(), false);
        }
        return Unit.INSTANCE;
    }
}
