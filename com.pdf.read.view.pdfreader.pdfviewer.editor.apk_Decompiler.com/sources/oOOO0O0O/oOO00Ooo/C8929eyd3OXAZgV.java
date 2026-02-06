package oOOO0O0O.oOO00OOo;

import java.math.BigInteger;
import java.util.Enumeration;
import oOOO0O0O.oO0oooOo.C8816OooO0Oo;
import oOOO0O0O.oO0oooOo.C8817OooO0o;
import oOOO0O0O.oO0oooOo.C8825OooOOO0;
import oOOO0O0O.oO0oooOo.C8827OooOOOo;
import oOOO0O0O.oO0oooOo.C8862OoooOoO;
import oOOO0O0O.oO0oooOo.C8875SJowARcXwM;
import oOOO0O0O.oO0oooOo.C8877cWbN6pumKk;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

/* renamed from: oOOO0O0O.oOO00OOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C8929eyd3OXAZgV extends C8817OooO0o {
    private final C8816OooO0Oo g;
    private final C8816OooO0Oo j;
    private final C8816OooO0Oo p;
    private final C8816OooO0Oo q;
    private final C8916DxDJysLV5r validationParams;

    public C8929eyd3OXAZgV(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, BigInteger bigInteger4, C8916DxDJysLV5r dxDJysLV5r) {
        if (bigInteger == null) {
            throw new IllegalArgumentException("'p' cannot be null");
        } else if (bigInteger2 == null) {
            throw new IllegalArgumentException("'g' cannot be null");
        } else if (bigInteger3 != null) {
            this.p = new C8816OooO0Oo(bigInteger);
            this.g = new C8816OooO0Oo(bigInteger2);
            this.q = new C8816OooO0Oo(bigInteger3);
            this.j = bigInteger4 != null ? new C8816OooO0Oo(bigInteger4) : null;
            this.validationParams = dxDJysLV5r;
        } else {
            throw new IllegalArgumentException("'q' cannot be null");
        }
    }

    public final C8825OooOOO0 BsUTWEAMAI() {
        C8875SJowARcXwM sJowARcXwM = new C8875SJowARcXwM(5);
        sJowARcXwM.HISPj7KHQ7(this.p);
        sJowARcXwM.HISPj7KHQ7(this.g);
        sJowARcXwM.HISPj7KHQ7(this.q);
        C8816OooO0Oo oooO0Oo = this.j;
        if (oooO0Oo != null) {
            sJowARcXwM.HISPj7KHQ7(oooO0Oo);
        }
        C8916DxDJysLV5r dxDJysLV5r = this.validationParams;
        if (dxDJysLV5r != null) {
            sJowARcXwM.HISPj7KHQ7(dxDJysLV5r);
        }
        return new C8862OoooOoO(sJowARcXwM);
    }

    public final BigInteger OooO00o() {
        return this.g.OooOO0o();
    }

    public final BigInteger OooO0O0() {
        C8816OooO0Oo oooO0Oo = this.j;
        if (oooO0Oo == null) {
            return null;
        }
        return oooO0Oo.OooOO0o();
    }

    public final BigInteger OooO0OO() {
        return this.p.OooOO0o();
    }

    public final BigInteger OooO0Oo() {
        return this.q.OooOO0o();
    }

    public final C8916DxDJysLV5r OooO0o0() {
        return this.validationParams;
    }

    public C8929eyd3OXAZgV(C8827OooOOOo oooOOOo) {
        if (oooOOOo.size() < 3 || oooOOOo.size() > 5) {
            throw new IllegalArgumentException(C8900eyd3OXAZgV.DxDJysLV5r(oooOOOo, new StringBuilder("Bad sequence size: ")));
        }
        Enumeration OooOOOo = oooOOOo.OooOOOo();
        this.p = C8816OooO0Oo.OooOO0O(OooOOOo.nextElement());
        this.g = C8816OooO0Oo.OooOO0O(OooOOOo.nextElement());
        this.q = C8816OooO0Oo.OooOO0O(OooOOOo.nextElement());
        C8877cWbN6pumKk cwbn6pumkk = OooOOOo.hasMoreElements() ? (C8877cWbN6pumKk) OooOOOo.nextElement() : null;
        if (cwbn6pumkk == null || !(cwbn6pumkk instanceof C8816OooO0Oo)) {
            this.j = null;
        } else {
            this.j = C8816OooO0Oo.OooOO0O(cwbn6pumkk);
            cwbn6pumkk = OooOOOo.hasMoreElements() ? (C8877cWbN6pumKk) OooOOOo.nextElement() : null;
        }
        if (cwbn6pumkk != null) {
            this.validationParams = C8916DxDJysLV5r.OooO00o(cwbn6pumkk.BsUTWEAMAI());
        } else {
            this.validationParams = null;
        }
    }
}
