package com.ping.comed.collect;

import java.io.Serializable;

final class DiscreteDomain$IntegerDomain extends C6969OooOOo implements Serializable {
    /* access modifiers changed from: private */
    public static final DiscreteDomain$IntegerDomain INSTANCE = new DiscreteDomain$IntegerDomain();
    private static final long serialVersionUID = 0;

    private DiscreteDomain$IntegerDomain() {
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

    public Integer previous(Integer num) {
        int intValue = num.intValue();
        if (intValue == Integer.MIN_VALUE) {
            return null;
        }
        return Integer.valueOf(intValue - 1);
    }
}
