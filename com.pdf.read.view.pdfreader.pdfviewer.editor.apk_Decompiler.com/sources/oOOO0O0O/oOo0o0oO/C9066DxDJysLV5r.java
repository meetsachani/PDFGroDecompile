package oOOO0O0O.oOO0o0Oo;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOO0o0Oo.DxDJysLV5r  reason: case insensitive filesystem */
public final class C9066DxDJysLV5r extends C8817OooO0o {
    private final HISPj7KHQ7 digest;
    private final oOOO0O0O.oOOO00Oo.HISPj7KHQ7 g;
    private final int n;
    private final int t;

    public C9066DxDJysLV5r(int i, int i2, oOOO0O0O.oOOO00Oo.HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72) {
        this.n = i;
        this.t = i2;
        this.g = new oOOO0O0O.oOOO00Oo.HISPj7KHQ7(hISPj7KHQ7.HISPj7KHQ7());
        this.digest = hISPj7KHQ72;
    }

    public static C9066DxDJysLV5r OooO0OO(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 != null) {
            return new C9066DxDJysLV5r(C8827OooOOOo.OooOOO0(oooOOO0));
        }
        return null;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) this.n));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) this.t));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.g.HISPj7KHQ7()));
        sJowARcXwM.HISPj7KHQ7(this.digest);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final HISPj7KHQ7 OooO00o() {
        return this.digest;
    }

    public final oOOO0O0O.oOOO00Oo.HISPj7KHQ7 OooO0O0() {
        return this.g;
    }

    public final int OooO0Oo() {
        return this.n;
    }

    public final int OooO0o0() {
        return this.t;
    }

    public C9066DxDJysLV5r(C8827OooOOOo oooOOOo) {
        this.n = ((C8816OooO0Oo) oooOOOo.OooOOOO(0)).OooOOo();
        this.t = ((C8816OooO0Oo) oooOOOo.OooOOOO(1)).OooOOo();
        this.g = new oOOO0O0O.oOOO00Oo.HISPj7KHQ7(((C8821OooOO0) oooOOOo.OooOOOO(2)).o0000OO0);
        this.digest = HISPj7KHQ7.OooO0O0(oooOOOo.OooOOOO(3));
    }
}
