package oOOO0O0O.o0OoooOO;

import java.math.BigInteger;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o0OoooOO.OooO0OO  reason: case insensitive filesystem */
public abstract class C5482OooO0OO {
    public static final long[] HISPj7KHQ7 = new long[37];
    public static final int[] Wja3o2vx62 = new int[37];
    public static final int[] eyd3OXAZgV = new int[37];

    static {
        BigInteger bigInteger = new BigInteger("10000000000000000", 16);
        for (int i = 2; i <= 36; i++) {
            long j = (long) i;
            HISPj7KHQ7[i] = C8368OooOo0o.OooOo(-1, j);
            Wja3o2vx62[i] = (int) C8368OooOo0o.OoooOOo(-1, j);
            eyd3OXAZgV[i] = bigInteger.toString(i).length() - 1;
        }
    }
}
