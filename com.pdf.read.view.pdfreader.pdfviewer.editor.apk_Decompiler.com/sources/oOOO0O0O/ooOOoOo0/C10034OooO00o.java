package oOOO0O0O.ooooOOo0;

import java.math.BigInteger;

/* renamed from: oOOO0O0O.ooooOOo0.OooO00o  reason: case insensitive filesystem */
public final class C10034OooO00o extends C10061cWbN6pumKk {
    private static final BigInteger ONE = BigInteger.valueOf(1);
    private static final BigInteger TWO = BigInteger.valueOf(2);
    private BigInteger y;

    public C10034OooO00o(BigInteger bigInteger, C10059SJowARcXwM sJowARcXwM) {
        super(sJowARcXwM);
        if (sJowARcXwM != null) {
            BigInteger bigInteger2 = TWO;
            if (bigInteger2.compareTo(bigInteger) > 0 || sJowARcXwM.Wja3o2vx62().subtract(bigInteger2).compareTo(bigInteger) < 0 || !ONE.equals(bigInteger.modPow(sJowARcXwM.eyd3OXAZgV(), sJowARcXwM.Wja3o2vx62()))) {
                throw new IllegalArgumentException("y value does not appear to be in correct group");
            }
        }
        this.y = bigInteger;
    }

    public final BigInteger Wja3o2vx62() {
        return this.y;
    }
}
