package com.google.common.collect;

import java.io.Serializable;
import java.math.BigInteger;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class DiscreteDomain$BigIntegerDomain extends C4901OooOoO0 implements Serializable {
    /* access modifiers changed from: private */
    public static final DiscreteDomain$BigIntegerDomain INSTANCE = new DiscreteDomain$BigIntegerDomain();
    private static final BigInteger MAX_LONG = BigInteger.valueOf(Long.MAX_VALUE);
    private static final BigInteger MIN_LONG = BigInteger.valueOf(Long.MIN_VALUE);
    private static final long serialVersionUID = 0;

    public DiscreteDomain$BigIntegerDomain() {
        super(true);
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "DiscreteDomain.bigIntegers()";
    }

    public long distance(BigInteger bigInteger, BigInteger bigInteger2) {
        return bigInteger2.subtract(bigInteger).max(MIN_LONG).min(MAX_LONG).longValue();
    }

    public BigInteger next(BigInteger bigInteger) {
        return bigInteger.add(BigInteger.ONE);
    }

    public BigInteger offset(BigInteger bigInteger, long j) {
        C8275HISPj7KHQ7.OooOO0(j);
        return bigInteger.add(BigInteger.valueOf(j));
    }

    public BigInteger previous(BigInteger bigInteger) {
        return bigInteger.subtract(BigInteger.ONE);
    }
}
