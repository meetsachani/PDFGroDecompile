package oOOO0O0O.ooooOOo0;

import java.math.BigInteger;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;

/* renamed from: oOOO0O0O.ooooOOo0.SJowARcXwM  reason: case insensitive filesystem */
public final class C10059SJowARcXwM implements C8949eyd3OXAZgV {
    private BigInteger g;
    private BigInteger p;
    private BigInteger q;
    private C10035OooO0O0 validation;

    public C10059SJowARcXwM(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.g = bigInteger3;
        this.p = bigInteger;
        this.q = bigInteger2;
    }

    public final C10035OooO0O0 DxDJysLV5r() {
        return this.validation;
    }

    public final BigInteger HISPj7KHQ7() {
        return this.g;
    }

    public final BigInteger Wja3o2vx62() {
        return this.p;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10059SJowARcXwM)) {
            return false;
        }
        C10059SJowARcXwM sJowARcXwM = (C10059SJowARcXwM) obj;
        return sJowARcXwM.p.equals(this.p) && sJowARcXwM.q.equals(this.q) && sJowARcXwM.g.equals(this.g);
    }

    public final BigInteger eyd3OXAZgV() {
        return this.q;
    }

    public final int hashCode() {
        return (this.p.hashCode() ^ this.q.hashCode()) ^ this.g.hashCode();
    }

    public C10059SJowARcXwM(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, C10035OooO0O0 oooO0O0) {
        this.g = bigInteger3;
        this.p = bigInteger;
        this.q = bigInteger2;
        this.validation = oooO0O0;
    }
}
