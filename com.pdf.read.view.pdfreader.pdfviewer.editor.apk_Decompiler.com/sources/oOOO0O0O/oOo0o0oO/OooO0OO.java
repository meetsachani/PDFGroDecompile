package oOOO0O0O.oOO0o0Oo;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;

public final class OooO0OO extends C8817OooO0o {
    private final int height;
    private final int layers;
    private final HISPj7KHQ7 treeDigest;
    private final C8816OooO0Oo version;

    public OooO0OO(int i, int i2, HISPj7KHQ7 hISPj7KHQ7) {
        this.version = new C8816OooO0Oo(0);
        this.height = i;
        this.layers = i2;
        this.treeDigest = hISPj7KHQ7;
    }

    public static OooO0OO OooO0O0(C8877cWbN6pumKk cwbn6pumkk) {
        if (cwbn6pumkk instanceof OooO0OO) {
            return (OooO0OO) cwbn6pumkk;
        }
        if (cwbn6pumkk != null) {
            return new OooO0OO(C8827OooOOOo.OooOOO0(cwbn6pumkk));
        }
        return null;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        sJowARcXwM.HISPj7KHQ7(this.version);
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) this.height));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) this.layers));
        sJowARcXwM.HISPj7KHQ7(this.treeDigest);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final int OooO00o() {
        return this.height;
    }

    public final int OooO0OO() {
        return this.layers;
    }

    public final HISPj7KHQ7 OooO0Oo() {
        return this.treeDigest;
    }

    public OooO0OO(C8827OooOOOo oooOOOo) {
        this.version = C8816OooO0Oo.OooOO0O(oooOOOo.OooOOOO(0));
        this.height = C8816OooO0Oo.OooOO0O(oooOOOo.OooOOOO(1)).OooOOo();
        this.layers = C8816OooO0Oo.OooOO0O(oooOOOo.OooOOOO(2)).OooOOo();
        this.treeDigest = HISPj7KHQ7.OooO0O0(oooOOOo.OooOOOO(3));
    }
}
