package oOOO0O0O.o00oO0o;

import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import oOOO0O0O.o000000.C1068OooO0o0;
import oOOO0O0O.o000000.C1075OooOOoo;
import oOOO0O0O.o000000.OooOo00;
import oOOO0O0O.o000000.SJowARcXwM;

public abstract class o0ooOOo extends C1075OooOOoo implements C1068OooO0o0, o00000O, C3036Oooo0oO {
    private C3069o0ooOO0 next;

    public o0ooOOo(int i) {
        C3069o0ooOO0 o0oooo0 = new C3069o0ooOO0(i);
        if (eyd3OXAZgV.threadSnapshot.HISPj7KHQ7() != null) {
            C3069o0ooOO0 o0oooo02 = new C3069o0ooOO0(i);
            o0oooo02.R7N8DF4OVS(1);
            o0oooo0.BsUTWEAMAI(o0oooo02);
        }
        this.next = o0oooo0;
    }

    public final OooOo00 BsUTWEAMAI() {
        return this.next;
    }

    public final int OooO00o() {
        return ((C3069o0ooOO0) eyd3OXAZgV.OooOo(this.next, this)).cWbN6pumKk();
    }

    public final void OooO0OO(int i) {
        SJowARcXwM OooOOO0;
        C3069o0ooOO0 o0oooo0 = (C3069o0ooOO0) eyd3OXAZgV.OooOO0O(this.next);
        if (o0oooo0.cWbN6pumKk() != i) {
            C3069o0ooOO0 o0oooo02 = this.next;
            synchronized (eyd3OXAZgV.OooOOO()) {
                OooOOO0 = eyd3OXAZgV.OooOOO0();
                ((C3069o0ooOO0) eyd3OXAZgV.OooOOoo(o0oooo02, this, OooOOO0, o0oooo0)).SJowARcXwM(i);
                Unit unit = Unit.INSTANCE;
            }
            eyd3OXAZgV.OooOOo(OooOOO0, this);
        }
    }

    public final void R7N8DF4OVS(OooOo00 oooOo00) {
        this.next = (C3069o0ooOO0) oooOo00;
    }

    public final oo0o0Oo SJowARcXwM() {
        return C3031Oooo00o.o0000Oo;
    }

    public final OooOo00 cWbN6pumKk(OooOo00 oooOo00, OooOo00 oooOo002, OooOo00 oooOo003) {
        if (((C3069o0ooOO0) oooOo002).cWbN6pumKk() == ((C3069o0ooOO0) oooOo003).cWbN6pumKk()) {
            return oooOo002;
        }
        return null;
    }

    public Object getValue() {
        return Integer.valueOf(OooO00o());
    }

    public void setValue(Object obj) {
        OooO0OO(((Number) obj).intValue());
    }

    public final String toString() {
        return "MutableIntState(value=" + ((C3069o0ooOO0) eyd3OXAZgV.OooOO0O(this.next)).cWbN6pumKk() + ")@" + hashCode();
    }
}
