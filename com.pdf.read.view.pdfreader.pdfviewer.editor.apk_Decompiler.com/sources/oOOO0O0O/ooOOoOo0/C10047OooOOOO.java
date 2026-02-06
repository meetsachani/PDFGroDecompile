package oOOO0O0O.ooooOOo0;

import java.math.BigInteger;
import oOOO0O0O.oOO00Ooo.C8949eyd3OXAZgV;

/* renamed from: oOOO0O0O.ooooOOo0.OooOOOO  reason: case insensitive filesystem */
public final class C10047OooOOOO implements C8949eyd3OXAZgV {
    private BigInteger a;
    private BigInteger p;
    private BigInteger q;
    private C10049OooOOo validation;

    public C10047OooOOOO(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.p = bigInteger;
        this.q = bigInteger2;
        this.a = bigInteger3;
    }

    public final BigInteger HISPj7KHQ7() {
        return this.a;
    }

    public final BigInteger Wja3o2vx62() {
        return this.p;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C10047OooOOOO)) {
            return false;
        }
        C10047OooOOOO oooOOOO = (C10047OooOOOO) obj;
        return oooOOOO.p.equals(this.p) && oooOOOO.q.equals(this.q) && oooOOOO.a.equals(this.a);
    }

    public final int hashCode() {
        return (this.p.hashCode() ^ this.q.hashCode()) ^ this.a.hashCode();
    }
}
