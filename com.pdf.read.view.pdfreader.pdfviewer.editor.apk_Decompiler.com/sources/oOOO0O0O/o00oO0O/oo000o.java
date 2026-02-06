package oOOO0O0O.o00oO0o;

import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import oOOO0O0O.o000000.C1068OooO0o0;
import oOOO0O0O.o000000.C1075OooOOoo;
import oOOO0O0O.o000000.OooOo00;
import oOOO0O0O.o000000.SJowARcXwM;

public abstract class oo000o extends C1075OooOOoo implements C1068OooO0o0, o00000O, C3036Oooo0oO {
    private C3068o00ooo next;

    public oo000o(double d) {
        C3068o00ooo o00ooo = new C3068o00ooo(d);
        if (eyd3OXAZgV.threadSnapshot.HISPj7KHQ7() != null) {
            C3068o00ooo o00ooo2 = new C3068o00ooo(d);
            o00ooo2.R7N8DF4OVS(1);
            o00ooo.BsUTWEAMAI(o00ooo2);
        }
        this.next = o00ooo;
    }

    public final OooOo00 BsUTWEAMAI() {
        return this.next;
    }

    public final double OooO00o() {
        return ((C3068o00ooo) eyd3OXAZgV.OooOo(this.next, this)).cWbN6pumKk();
    }

    public final void OooO0OO(double d) {
        SJowARcXwM OooOOO0;
        C3068o00ooo o00ooo = (C3068o00ooo) eyd3OXAZgV.OooOO0O(this.next);
        if (o00ooo.cWbN6pumKk() != d) {
            C3068o00ooo o00ooo2 = this.next;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                ((C3068o00ooo) eyd3OXAZgV.OooOOoo(o00ooo2, this, OooOOO0, o00ooo)).SJowARcXwM(d);
                Unit unit = Unit.INSTANCE;
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        }
    }

    public final void R7N8DF4OVS(OooOo00 oooOo00) {
        this.next = (C3068o00ooo) oooOo00;
    }

    public final oo0o0Oo SJowARcXwM() {
        return C3031Oooo00o.o0000Oo;
    }

    public final OooOo00 cWbN6pumKk(OooOo00 oooOo00, OooOo00 oooOo002, OooOo00 oooOo003) {
        if (((C3068o00ooo) oooOo002).cWbN6pumKk() == ((C3068o00ooo) oooOo003).cWbN6pumKk()) {
            return oooOo002;
        }
        return null;
    }

    public Object getValue() {
        return Double.valueOf(OooO00o());
    }

    public void setValue(Object obj) {
        OooO0OO(((Number) obj).doubleValue());
    }

    public final String toString() {
        return "MutableDoubleState(value=" + ((C3068o00ooo) eyd3OXAZgV.OooOO0O(this.next)).cWbN6pumKk() + ")@" + hashCode();
    }
}
