package oOOO0O0O.oOO00OOo;

import java.math.BigInteger;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

/* renamed from: oOOO0O0O.oOO00OOo.OooO0Oo  reason: case insensitive filesystem */
public final class C8921OooO0Oo extends C8817OooO0o implements C8922OooO0o {
    private C8812OooO id;
    private C8825OooOOO0 parameters;

    public C8921OooO0Oo(int i, int i2, int i3, int i4) {
        this.id = C8922OooO0o.Ooooo00;
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(3);
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) i));
        if (i3 == 0) {
            if (i4 == 0) {
                sJowARcXwM.HISPj7KHQ7(C8922OooO0o.Ooooo0o);
                sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) i2));
            } else {
                throw new IllegalArgumentException("inconsistent k values");
            }
        } else if (i3 <= i2 || i4 <= i3) {
            throw new IllegalArgumentException("inconsistent k values");
        } else {
            sJowARcXwM.HISPj7KHQ7(C8922OooO0o.OooooO0);
            C8875SJowARcXwM sJowARcXwM2 = new C8875SJowARcXwM(3);
            sJowARcXwM2.HISPj7KHQ7(new C8816OooO0Oo((long) i2));
            sJowARcXwM2.HISPj7KHQ7(new C8816OooO0Oo((long) i3));
            sJowARcXwM2.HISPj7KHQ7(new C8816OooO0Oo((long) i4));
            sJowARcXwM.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM2));
        }
        this.parameters = new C8862OoooOoO(sJowARcXwM);
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [java.lang.Object, oOOO0O0O.oOO00OOo.OooO0Oo] */
    public static C8921OooO0Oo OooO0O0(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof C8921OooO0Oo) {
            return (C8921OooO0Oo) cwbn6pumkk;
        }
        if (cwbn6pumkk == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
        ? obj = new Object();
        obj.id = C8812OooO.OooOOOO(OooOOO0.OooOOOO(0));
        obj.parameters = OooOOO0.OooOOOO(1).BsUTWEAMAI();
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(this.id);
        sJowARcXwM.HISPj7KHQ7(this.parameters);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final C8812OooO OooO00o() {
        return this.id;
    }

    public final C8825OooOOO0 OooO0OO() {
        return this.parameters;
    }

    public C8921OooO0Oo(BigInteger bigInteger) {
        this.id = C8922OooO0o.OoooOoo;
        this.parameters = new C8816OooO0Oo(bigInteger);
    }
}
