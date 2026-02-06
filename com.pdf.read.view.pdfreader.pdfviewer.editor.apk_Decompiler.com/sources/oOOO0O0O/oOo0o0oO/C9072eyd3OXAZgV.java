package oOOO0O0O.oOO0o0Oo;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOO00OOO.HISPj7KHQ7;
import oOOO0O0O.oOOO00Oo.BsUTWEAMAI;
import oOOO0O0O.oOOO00Oo.DxDJysLV5r;
import oOOO0O0O.oOOO00Oo.Wja3o2vx62;

/* renamed from: oOOO0O0O.oOO0o0Oo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C9072eyd3OXAZgV extends C8817OooO0o {
    private HISPj7KHQ7 digest;
    private byte[] encField;
    private byte[] encGp;
    private byte[] encP;
    private int k;
    private int n;

    public C9072eyd3OXAZgV(int i, int i2, Wja3o2vx62 wja3o2vx62, BsUTWEAMAI bsUTWEAMAI, DxDJysLV5r dxDJysLV5r, HISPj7KHQ7 hISPj7KHQ7) {
        this.n = i;
        this.k = i2;
        this.encField = wja3o2vx62.eyd3OXAZgV();
        this.encGp = bsUTWEAMAI.SJowARcXwM();
        this.encP = dxDJysLV5r.HISPj7KHQ7();
        this.digest = hISPj7KHQ7;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oOO0o0Oo.eyd3OXAZgV] */
    public static C9072eyd3OXAZgV OooO0Oo(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO0);
        ? obj = new Object();
        obj.n = ((C8816OooO0Oo) OooOOO0.OooOOOO(0)).OooOOo();
        obj.k = ((C8816OooO0Oo) OooOOO0.OooOOOO(1)).OooOOo();
        obj.encField = ((C8821OooOO0) OooOOO0.OooOOOO(2)).o0000OO0;
        obj.encGp = ((C8821OooOO0) OooOOO0.OooOOOO(3)).o0000OO0;
        obj.encP = ((C8821OooOO0) OooOOO0.OooOOOO(4)).o0000OO0;
        obj.digest = HISPj7KHQ7.OooO0O0(OooOOO0.OooOOOO(5));
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) this.n));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) this.k));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.encField));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.encGp));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.encP));
        sJowARcXwM.HISPj7KHQ7(this.digest);
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final HISPj7KHQ7 OooO00o() {
        return this.digest;
    }

    public final Wja3o2vx62 OooO0O0() {
        return new Wja3o2vx62(this.encField);
    }

    public final BsUTWEAMAI OooO0OO() {
        return new BsUTWEAMAI(OooO0O0(), this.encGp);
    }

    public final int OooO0o() {
        return this.n;
    }

    public final int OooO0o0() {
        return this.k;
    }

    public final DxDJysLV5r OooO0oO() {
        return new DxDJysLV5r(this.encP);
    }
}
