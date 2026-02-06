package oOOO0O0O.oOOO00oO;

import java.math.BigInteger;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: oOOO0O0O.oOOO00oO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9194Wja3o2vx62 {
    private final BigInteger[] preserve = new BigInteger[8];
    private int preserveCounter = 0;
    private final Map<BigInteger, Boolean> values = new WeakHashMap();

    public final synchronized void HISPj7KHQ7(BigInteger bigInteger) {
        this.values.put(bigInteger, Boolean.TRUE);
        BigInteger[] bigIntegerArr = this.preserve;
        int i = this.preserveCounter;
        bigIntegerArr[i] = bigInteger;
        this.preserveCounter = (i + 1) % bigIntegerArr.length;
    }

    public final synchronized boolean Wja3o2vx62(BigInteger bigInteger) {
        return this.values.containsKey(bigInteger);
    }
}
