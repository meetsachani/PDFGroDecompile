package oOOO0O0O.o00oO0o;

import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import oOOO0O0O.o000000.C1068OooO0o0;
import oOOO0O0O.o000000.C1075OooOOoo;
import oOOO0O0O.o000000.OooOo00;
import oOOO0O0O.o000000.SJowARcXwM;

public abstract class o0OO00O extends C1075OooOOoo implements C1068OooO0o0 {
    private o0Oo0oo next;
    private final oo0o0Oo policy;

    public o0OO00O(Object obj, oo0o0Oo oo0o0oo) {
        this.policy = oo0o0oo;
        o0Oo0oo o0oo0oo = new o0Oo0oo(obj);
        if (eyd3OXAZgV.threadSnapshot.HISPj7KHQ7() != null) {
            o0Oo0oo o0oo0oo2 = new o0Oo0oo(obj);
            o0oo0oo2.R7N8DF4OVS(1);
            o0oo0oo.BsUTWEAMAI(o0oo0oo2);
        }
        this.next = o0oo0oo;
    }

    public final OooOo00 BsUTWEAMAI() {
        return this.next;
    }

    public final void R7N8DF4OVS(OooOo00 oooOo00) {
        this.next = (o0Oo0oo) oooOo00;
    }

    public final oo0o0Oo SJowARcXwM() {
        return this.policy;
    }

    public final OooOo00 cWbN6pumKk(OooOo00 oooOo00, OooOo00 oooOo002, OooOo00 oooOo003) {
        o0Oo0oo o0oo0oo = (o0Oo0oo) oooOo00;
        if (this.policy.HISPj7KHQ7(((o0Oo0oo) oooOo002).cWbN6pumKk(), ((o0Oo0oo) oooOo003).cWbN6pumKk())) {
            return oooOo002;
        }
        this.policy.getClass();
        return null;
    }

    public final Object getValue() {
        return ((o0Oo0oo) eyd3OXAZgV.OooOo(this.next, this)).cWbN6pumKk();
    }

    public final void setValue(Object obj) {
        SJowARcXwM OooOOO0;
        o0Oo0oo o0oo0oo = (o0Oo0oo) eyd3OXAZgV.OooOO0O(this.next);
        if (!this.policy.HISPj7KHQ7(o0oo0oo.cWbN6pumKk(), obj)) {
            o0Oo0oo o0oo0oo2 = this.next;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                ((o0Oo0oo) eyd3OXAZgV.OooOOoo(o0oo0oo2, this, OooOOO0, o0oo0oo)).SJowARcXwM(obj);
                Unit unit = Unit.INSTANCE;
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        }
    }

    public final String toString() {
        return "MutableState(value=" + ((o0Oo0oo) eyd3OXAZgV.OooOO0O(this.next)).cWbN6pumKk() + ")@" + hashCode();
    }
}
