package oOOO0O0O.oOO00OOO;

import java.util.Enumeration;
import java.util.Hashtable;
import java.util.Vector;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

/* renamed from: oOOO0O0O.oOO00OOO.OooO0Oo  reason: case insensitive filesystem */
public final class C8902OooO0Oo extends C8817OooO0o {
    private Hashtable extensions;
    private Vector ordering;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oOO00OOO.OooO0Oo, java.lang.Object] */
    public static C8902OooO0Oo OooO0Oo(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof C8902OooO0Oo) {
            return (C8902OooO0Oo) cwbn6pumkk;
        }
        if (cwbn6pumkk == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
        ? obj = new Object();
        obj.extensions = new Hashtable();
        obj.ordering = new Vector();
        Enumeration OooOOOo = OooOOO0.OooOOOo();
        while (OooOOOo.hasMoreElements()) {
            OooO0OO OooO0OO = OooO0OO.OooO0OO(OooOOOo.nextElement());
            if (!obj.extensions.containsKey(OooO0OO.OooO00o())) {
                obj.extensions.put(OooO0OO.OooO00o(), OooO0OO);
                obj.ordering.addElement(OooO0OO.OooO00o());
            } else {
                throw new IllegalArgumentException("repeated extension found: " + OooO0OO.OooO00o());
            }
        }
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(this.ordering.size());
        Enumeration elements = this.ordering.elements();
        while (elements.hasMoreElements()) {
            sJowARcXwM.HISPj7KHQ7((OooO0OO) this.extensions.get((C8812OooO) elements.nextElement()));
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final OooO0OO OooO00o(C8812OooO oooO) {
        return (OooO0OO) this.extensions.get(oooO);
    }

    public final C8812OooO[] OooO0O0() {
        Vector vector = this.ordering;
        int size = vector.size();
        C8812OooO[] oooOArr = new C8812OooO[size];
        for (int i = 0; i != size; i++) {
            oooOArr[i] = (C8812OooO) vector.elementAt(i);
        }
        return oooOArr;
    }

    public final C8812OooO[] OooO0OO(boolean z) {
        Vector vector = new Vector();
        for (int i = 0; i != this.ordering.size(); i++) {
            Object elementAt = this.ordering.elementAt(i);
            if (((OooO0OO) this.extensions.get(elementAt)).OooO0o0() == z) {
                vector.addElement(elementAt);
            }
        }
        int size = vector.size();
        C8812OooO[] oooOArr = new C8812OooO[size];
        for (int i2 = 0; i2 != size; i2++) {
            oooOArr[i2] = (C8812OooO) vector.elementAt(i2);
        }
        return oooOArr;
    }

    public final Enumeration OooO0o0() {
        return this.ordering.elements();
    }
}
