package com.google.common.collect;

import com.google.common.primitives.HISPj7KHQ7;
import java.io.Serializable;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class DiscreteDomain$IntegerDomain extends C4901OooOoO0 implements Serializable {
    /* access modifiers changed from: private */
    public static final DiscreteDomain$IntegerDomain INSTANCE = new DiscreteDomain$IntegerDomain();
    private static final long serialVersionUID = 0;

    public DiscreteDomain$IntegerDomain() {
        super(true);
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "DiscreteDomain.integers()";
    }

    public long distance(Integer num, Integer num2) {
        return ((long) num2.intValue()) - ((long) num.intValue());
    }

    public Integer maxValue() {
        return Integer.MAX_VALUE;
    }

    public Integer minValue() {
        return Integer.MIN_VALUE;
    }

    public Integer next(Integer num) {
        int intValue = num.intValue();
        if (intValue == Integer.MAX_VALUE) {
            return null;
        }
        return Integer.valueOf(intValue + 1);
    }

    public Integer offset(Integer num, long j) {
        C8275HISPj7KHQ7.OooOO0(j);
        return Integer.valueOf(HISPj7KHQ7.Wja3o2vx62(num.longValue() + j));
    }

    public Integer previous(Integer num) {
        int intValue = num.intValue();
        if (intValue == Integer.MIN_VALUE) {
            return null;
        }
        return Integer.valueOf(intValue - 1);
    }
}
