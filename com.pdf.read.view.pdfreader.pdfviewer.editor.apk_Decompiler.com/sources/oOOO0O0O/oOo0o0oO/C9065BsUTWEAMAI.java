package oOOO0O0O.oOO0o0Oo;

import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oOOO00Oo.BsUTWEAMAI;
import oOOO0O0O.oOOO00Oo.DxDJysLV5r;
import oOOO0O0O.oOOO00Oo.HISPj7KHQ7;
import oOOO0O0O.oOOO00Oo.Wja3o2vx62;

/* renamed from: oOOO0O0O.oOO0o0Oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C9065BsUTWEAMAI extends C8817OooO0o {
    private byte[] encField;
    private byte[] encGp;
    private byte[] encP1;
    private byte[] encP2;
    private byte[] encSInv;
    private int k;
    private int n;

    public C9065BsUTWEAMAI(int i, int i2, Wja3o2vx62 wja3o2vx62, BsUTWEAMAI bsUTWEAMAI, DxDJysLV5r dxDJysLV5r, DxDJysLV5r dxDJysLV5r2, HISPj7KHQ7 hISPj7KHQ7) {
        this.n = i;
        this.k = i2;
        this.encField = wja3o2vx62.eyd3OXAZgV();
        this.encGp = bsUTWEAMAI.SJowARcXwM();
        this.encSInv = hISPj7KHQ7.HISPj7KHQ7();
        this.encP1 = dxDJysLV5r.HISPj7KHQ7();
        this.encP2 = dxDJysLV5r2.HISPj7KHQ7();
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [java.lang.Object, oOOO0O0O.oOO0o0Oo.BsUTWEAMAI] */
    public static C9065BsUTWEAMAI OooO0OO(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO0);
        ? obj = new Object();
        obj.n = ((C8816OooO0Oo) OooOOO0.OooOOOO(0)).OooOOo();
        obj.k = ((C8816OooO0Oo) OooOOO0.OooOOOO(1)).OooOOo();
        obj.encField = ((C8821OooOO0) OooOOO0.OooOOOO(2)).o0000OO0;
        obj.encGp = ((C8821OooOO0) OooOOO0.OooOOOO(3)).o0000OO0;
        obj.encP1 = ((C8821OooOO0) OooOOO0.OooOOOO(4)).o0000OO0;
        obj.encP2 = ((C8821OooOO0) OooOOO0.OooOOOO(5)).o0000OO0;
        obj.encSInv = ((C8821OooOO0) OooOOO0.OooOOOO(6)).o0000OO0;
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) this.n));
        sJowARcXwM.HISPj7KHQ7(new C8816OooO0Oo((long) this.k));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.encField));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.encGp));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.encP1));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.encP2));
        sJowARcXwM.HISPj7KHQ7(new C8821OooOO0(this.encSInv));
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final Wja3o2vx62 OooO00o() {
        return new Wja3o2vx62(this.encField);
    }

    public final BsUTWEAMAI OooO0O0() {
        return new BsUTWEAMAI(OooO00o(), this.encGp);
    }

    public final int OooO0Oo() {
        return this.k;
    }

    public final DxDJysLV5r OooO0o() {
        return new DxDJysLV5r(this.encP1);
    }

    public final int OooO0o0() {
        return this.n;
    }

    public final DxDJysLV5r OooO0oO() {
        return new DxDJysLV5r(this.encP2);
    }

    public final HISPj7KHQ7 OooO0oo() {
        return new HISPj7KHQ7(this.encSInv);
    }
}
