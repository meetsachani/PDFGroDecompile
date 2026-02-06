package oOOO0O0O.ooooOOo0;

import java.math.BigInteger;

/* renamed from: oOOO0O0O.ooooOOo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C10031DxDJysLV5r extends C10060Wja3o2vx62 {
    private BigInteger x;

    public C10031DxDJysLV5r(BigInteger bigInteger, C10062eyd3OXAZgV eyd3oxazgv) {
        super(true, eyd3oxazgv);
        this.x = bigInteger;
    }

    public final BigInteger Wja3o2vx62() {
        return this.x;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C10031DxDJysLV5r) && ((C10031DxDJysLV5r) obj).x.equals(this.x) && super.equals(obj);
    }

    public final int hashCode() {
        return this.x.hashCode() ^ super.hashCode();
    }
}
