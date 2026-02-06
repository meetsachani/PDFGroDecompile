package oOOO0O0O.o00oO0o;

import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import oOOO0O0O.o000000.C1068OooO0o0;
import oOOO0O0O.o000000.C1075OooOOoo;
import oOOO0O0O.o000000.OooOo00;
import oOOO0O0O.o000000.SJowARcXwM;

public abstract class o00oO0O extends C1075OooOOoo implements C1068OooO0o0, o00000O, C3036Oooo0oO {
    private C3067o00oO0o next;

    public o00oO0O(float f) {
        C3067o00oO0o o00oo0o = new C3067o00oO0o(f);
        if (eyd3OXAZgV.threadSnapshot.HISPj7KHQ7() != null) {
            C3067o00oO0o o00oo0o2 = new C3067o00oO0o(f);
            o00oo0o2.R7N8DF4OVS(1);
            o00oo0o.BsUTWEAMAI(o00oo0o2);
        }
        this.next = o00oo0o;
    }

    public final OooOo00 BsUTWEAMAI() {
        return this.next;
    }

    public final float OooO00o() {
        return ((C3067o00oO0o) eyd3OXAZgV.OooOo(this.next, this)).cWbN6pumKk();
    }

    public final void OooO0OO(float f) {
        SJowARcXwM OooOOO0;
        C3067o00oO0o o00oo0o = (C3067o00oO0o) eyd3OXAZgV.OooOO0O(this.next);
        if (o00oo0o.cWbN6pumKk() != f) {
            C3067o00oO0o o00oo0o2 = this.next;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                ((C3067o00oO0o) eyd3OXAZgV.OooOOoo(o00oo0o2, this, OooOOO0, o00oo0o)).SJowARcXwM(f);
                Unit unit = Unit.INSTANCE;
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        }
    }

    public final void R7N8DF4OVS(OooOo00 oooOo00) {
        this.next = (C3067o00oO0o) oooOo00;
    }

    public final oo0o0Oo SJowARcXwM() {
        return C3031Oooo00o.o0000Oo;
    }

    public final OooOo00 cWbN6pumKk(OooOo00 oooOo00, OooOo00 oooOo002, OooOo00 oooOo003) {
        if (((C3067o00oO0o) oooOo002).cWbN6pumKk() == ((C3067o00oO0o) oooOo003).cWbN6pumKk()) {
            return oooOo002;
        }
        return null;
    }

    public Object getValue() {
        return Float.valueOf(OooO00o());
    }

    public void setValue(Object obj) {
        OooO0OO(((Number) obj).floatValue());
    }

    public final String toString() {
        return "MutableFloatState(value=" + ((C3067o00oO0o) eyd3OXAZgV.OooOO0O(this.next)).cWbN6pumKk() + ")@" + hashCode();
    }
}
