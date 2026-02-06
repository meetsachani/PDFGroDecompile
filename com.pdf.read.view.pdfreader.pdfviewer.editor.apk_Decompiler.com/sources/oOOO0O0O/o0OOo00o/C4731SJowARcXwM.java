package oOOO0O0O.o0OoO00O;

import java.security.MessageDigest;
import oOOO0O0O.OoooOo0.C0787OooOOo;
import oOOO0O0O.OoooOo0.C0798eyd3OXAZgV;

/* renamed from: oOOO0O0O.o0OoO00O.SJowARcXwM  reason: case insensitive filesystem */
public final class C4731SJowARcXwM implements C4724BsUTWEAMAI {
    private final C0798eyd3OXAZgV values = new C0787OooOOo();

    public final void BsUTWEAMAI(C4733cWbN6pumKk cwbn6pumkk) {
        this.values.remove(cwbn6pumkk);
    }

    public final void DxDJysLV5r(C4731SJowARcXwM sJowARcXwM) {
        this.values.OyIbF7L6XB(sJowARcXwM.values);
    }

    public final void HISPj7KHQ7(MessageDigest messageDigest) {
        for (int i = 0; i < this.values.size(); i++) {
            ((C4733cWbN6pumKk) this.values.SJowARcXwM(i)).DxDJysLV5r(this.values.OooO0OO(i), messageDigest);
        }
    }

    public final void R7N8DF4OVS(C4733cWbN6pumKk cwbn6pumkk, Object obj) {
        this.values.put(cwbn6pumkk, obj);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C4731SJowARcXwM) {
            return this.values.equals(((C4731SJowARcXwM) obj).values);
        }
        return false;
    }

    public final Object eyd3OXAZgV(C4733cWbN6pumKk cwbn6pumkk) {
        return this.values.containsKey(cwbn6pumkk) ? this.values.get(cwbn6pumkk) : cwbn6pumkk.HISPj7KHQ7();
    }

    public final int hashCode() {
        return this.values.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.values + '}';
    }
}
