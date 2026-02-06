package com.google.common.collect;

import java.io.Serializable;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

final class DiscreteDomain$LongDomain extends C4901OooOoO0 implements Serializable {
    /* access modifiers changed from: private */
    public static final DiscreteDomain$LongDomain INSTANCE = new DiscreteDomain$LongDomain();
    private static final long serialVersionUID = 0;

    public DiscreteDomain$LongDomain() {
        super(true);
    }

    private Object readResolve() {
        return INSTANCE;
    }

    public String toString() {
        return "DiscreteDomain.longs()";
    }

    public long distance(Long l, Long l2) {
        long longValue = l2.longValue() - l.longValue();
        if (l2.longValue() > l.longValue() && longValue < 0) {
            return Long.MAX_VALUE;
        }
        if (l2.longValue() >= l.longValue() || longValue <= 0) {
            return longValue;
        }
        return Long.MIN_VALUE;
    }

    public Long maxValue() {
        return Long.MAX_VALUE;
    }

    public Long minValue() {
        return Long.MIN_VALUE;
    }

    public Long next(Long l) {
        long longValue = l.longValue();
        if (longValue == Long.MAX_VALUE) {
            return null;
        }
        return Long.valueOf(longValue + 1);
    }

    public Long offset(Long l, long j) {
        C8275HISPj7KHQ7.OooOO0(j);
        long longValue = l.longValue() + j;
        if (longValue < 0) {
            C5505OooOOO0.Oooo0oO(l.longValue() < 0, "overflow");
        }
        return Long.valueOf(longValue);
    }

    public Long previous(Long l) {
        long longValue = l.longValue();
        if (longValue == Long.MIN_VALUE) {
            return null;
        }
        return Long.valueOf(longValue - 1);
    }
}
