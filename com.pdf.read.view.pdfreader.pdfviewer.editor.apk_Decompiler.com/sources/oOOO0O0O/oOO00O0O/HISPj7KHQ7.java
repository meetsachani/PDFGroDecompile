package oOOO0O0O.oOO00O0O;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

public final class HISPj7KHQ7 extends C8817OooO0o {
    private int j;
    private int k;
    private int l;
    private int m;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oOO00O0O.HISPj7KHQ7, java.lang.Object] */
    public static HISPj7KHQ7 OooO00o(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof HISPj7KHQ7) {
            return (HISPj7KHQ7) cwbn6pumkk;
        }
        if (cwbn6pumkk == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(cwbn6pumkk);
        ? obj = new Object();
        obj.m = C8816OooO0Oo.OooOO0O(OooOOO0.OooOOOO(0)).OooOOOo();
        if (OooOOO0.OooOOOO(1) instanceof C8816OooO0Oo) {
            obj.k = ((C8816OooO0Oo) OooOOO0.OooOOOO(1)).OooOOOo();
        } else if (OooOOO0.OooOOOO(1) instanceof C8827OooOOOo) {
            C8827OooOOOo OooOOO02 = C8827OooOOOo.OooOOO0(OooOOO0.OooOOOO(1));
            obj.k = C8816OooO0Oo.OooOO0O(OooOOO02.OooOOOO(0)).OooOOOo();
            obj.j = C8816OooO0Oo.OooOO0O(OooOOO02.OooOOOO(1)).OooOOOo();
            obj.l = C8816OooO0Oo.OooOO0O(OooOOO02.OooOOOO(2)).OooOOOo();
        } else {
            throw new IllegalArgumentException("object parse error");
        }
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(2);
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) this.m));
        if (this.j == 0) {
            sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) this.k));
        } else {
            C8875SJowARcXwM sJowARcXwM2 = new C8875SJowARcXwM(3);
            sJowARcXwM2.HISPj7KHQ7(new C8816OooO0Oo((long) this.k));
            sJowARcXwM2.HISPj7KHQ7(new C8816OooO0Oo((long) this.j));
            sJowARcXwM2.HISPj7KHQ7(new C8816OooO0Oo((long) this.l));
            sJowARcXwM.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM2));
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final int OooO0O0() {
        return this.k;
    }

    public final int OooO0OO() {
        return this.j;
    }

    public final int OooO0Oo() {
        return this.l;
    }

    public final int OooO0o0() {
        return this.m;
    }
}
