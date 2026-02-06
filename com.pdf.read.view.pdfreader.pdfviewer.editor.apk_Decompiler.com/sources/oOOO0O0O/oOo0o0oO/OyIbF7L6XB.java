package oOOO0O0O.oOO0o0Oo;

import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.oO0oooOo.C8812OooO;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8821OooOO0;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;

public final class OyIbF7L6XB extends C8817OooO0o {
    private byte[][] coeffQuadratic;
    private byte[] coeffScalar;
    private byte[][] coeffSingular;
    private C8816OooO0Oo docLength;
    private C8812OooO oid;
    private C8816OooO0Oo version = new C8816OooO0Oo(0);

    public OyIbF7L6XB(int i, short[][] sArr, short[][] sArr2, short[] sArr3) {
        this.docLength = new C8816OooO0Oo((long) i);
        this.coeffQuadratic = Wja3o2vx62.OooOO0o(sArr);
        this.coeffSingular = Wja3o2vx62.OooOO0o(sArr2);
        this.coeffScalar = Wja3o2vx62.OooOO0(sArr3);
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oOO0o0Oo.OyIbF7L6XB, java.lang.Object] */
    public static OyIbF7L6XB OooO0o0(C8825OooOOO0 oooOOO0) {
        if (oooOOO0 == null) {
            return null;
        }
        C8827OooOOOo OooOOO0 = C8827OooOOOo.OooOOO0(oooOOO0);
        ? obj = new Object();
        if (OooOOO0.OooOOOO(0) instanceof C8816OooO0Oo) {
            obj.version = C8816OooO0Oo.OooOO0O(OooOOO0.OooOOOO(0));
        } else {
            obj.oid = C8812OooO.OooOOOO(OooOOO0.OooOOOO(0));
        }
        obj.docLength = C8816OooO0Oo.OooOO0O(OooOOO0.OooOOOO(1));
        C8827OooOOOo OooOOO02 = C8827OooOOOo.OooOOO0(OooOOO0.OooOOOO(2));
        obj.coeffQuadratic = new byte[OooOOO02.size()][];
        for (int i = 0; i < OooOOO02.size(); i++) {
            obj.coeffQuadratic[i] = C8821OooOO0.OooOO0O(OooOOO02.OooOOOO(i)).o0000OO0;
        }
        C8827OooOOOo oooOOOo = (C8827OooOOOo) OooOOO0.OooOOOO(3);
        obj.coeffSingular = new byte[oooOOOo.size()][];
        for (int i2 = 0; i2 < oooOOOo.size(); i2++) {
            obj.coeffSingular[i2] = C8821OooOO0.OooOO0O(oooOOOo.OooOOOO(i2)).o0000OO0;
        }
        obj.coeffScalar = C8821OooOO0.OooOO0O(((C8827OooOOOo) OooOOO0.OooOOOO(4)).OooOOOO(0)).o0000OO0;
        return obj;
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM();
        C8877cWbN6pumKk cwbn6pumkk = this.version;
        if (cwbn6pumkk == null) {
            cwbn6pumkk = this.oid;
        }
        sJowARcXwM.HISPj7KHQ7(cwbn6pumkk);
        sJowARcXwM.HISPj7KHQ7(this.docLength);
        C8875SJowARcXwM sJowARcXwM2 = new C8875SJowARcXwM();
        for (byte[] oooOO0 : this.coeffQuadratic) {
            sJowARcXwM2.HISPj7KHQ7(new C8821OooOO0(oooOO0));
        }
        sJowARcXwM.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM2));
        C8875SJowARcXwM sJowARcXwM3 = new C8875SJowARcXwM();
        for (byte[] oooOO02 : this.coeffSingular) {
            sJowARcXwM3.HISPj7KHQ7(new C8821OooOO0(oooOO02));
        }
        sJowARcXwM.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM3));
        C8875SJowARcXwM sJowARcXwM4 = new C8875SJowARcXwM();
        sJowARcXwM4.HISPj7KHQ7(new C8821OooOO0(this.coeffScalar));
        sJowARcXwM.HISPj7KHQ7(new C8862OoooOoO(sJowARcXwM4));
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final short[][] OooO00o() {
        return Wja3o2vx62.OooOOO0(this.coeffQuadratic);
    }

    public final short[] OooO0O0() {
        return Wja3o2vx62.OooOO0O(this.coeffScalar);
    }

    public final short[][] OooO0OO() {
        return Wja3o2vx62.OooOOO0(this.coeffSingular);
    }

    public final int OooO0Oo() {
        return this.docLength.OooOOo();
    }
}
