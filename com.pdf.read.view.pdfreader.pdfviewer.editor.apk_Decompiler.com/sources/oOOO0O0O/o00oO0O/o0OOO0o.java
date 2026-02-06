package oOOO0O0O.o00oO0o;

import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import oOOO0O0O.o000000.C1068OooO0o0;
import oOOO0O0O.o000000.C1075OooOOoo;
import oOOO0O0O.o000000.OooOo00;
import oOOO0O0O.o000000.SJowARcXwM;

public abstract class o0OOO0o extends C1075OooOOoo implements C1068OooO0o0, o00000O, C3036Oooo0oO {
    private C3070o0ooOoO next;

    public o0OOO0o(long j) {
        C3070o0ooOoO o0ooooo = new C3070o0ooOoO(j);
        if (eyd3OXAZgV.threadSnapshot.HISPj7KHQ7() != null) {
            C3070o0ooOoO o0ooooo2 = new C3070o0ooOoO(j);
            o0ooooo2.R7N8DF4OVS(1);
            o0ooooo.BsUTWEAMAI(o0ooooo2);
        }
        this.next = o0ooooo;
    }

    public final OooOo00 BsUTWEAMAI() {
        return this.next;
    }

    public final long OooO00o() {
        return ((C3070o0ooOoO) eyd3OXAZgV.OooOo(this.next, this)).cWbN6pumKk();
    }

    public final void OooO0OO(long j) {
        SJowARcXwM OooOOO0;
        C3070o0ooOoO o0ooooo = (C3070o0ooOoO) eyd3OXAZgV.OooOO0O(this.next);
        if (o0ooooo.cWbN6pumKk() != j) {
            C3070o0ooOoO o0ooooo2 = this.next;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                ((C3070o0ooOoO) eyd3OXAZgV.OooOOoo(o0ooooo2, this, OooOOO0, o0ooooo)).SJowARcXwM(j);
                Unit unit = Unit.INSTANCE;
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        }
    }

    public final void R7N8DF4OVS(OooOo00 oooOo00) {
        this.next = (C3070o0ooOoO) oooOo00;
    }

    public final oo0o0Oo SJowARcXwM() {
        return C3031Oooo00o.o0000Oo;
    }

    public final OooOo00 cWbN6pumKk(OooOo00 oooOo00, OooOo00 oooOo002, OooOo00 oooOo003) {
        if (((C3070o0ooOoO) oooOo002).cWbN6pumKk() == ((C3070o0ooOoO) oooOo003).cWbN6pumKk()) {
            return oooOo002;
        }
        return null;
    }

    public Object getValue() {
        return Long.valueOf(OooO00o());
    }

    public void setValue(Object obj) {
        OooO0OO(((Number) obj).longValue());
    }

    public final String toString() {
        return "MutableLongState(value=" + ((C3070o0ooOoO) eyd3OXAZgV.OooOO0O(this.next)).cWbN6pumKk() + ")@" + hashCode();
    }
}
