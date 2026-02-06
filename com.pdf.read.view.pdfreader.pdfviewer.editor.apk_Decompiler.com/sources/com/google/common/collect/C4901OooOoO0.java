package com.google.common.collect;

import java.util.NoSuchElementException;

/* renamed from: com.google.common.collect.OooOoO0  reason: case insensitive filesystem */
public abstract class C4901OooOoO0 {
    final boolean supportsFastOffset;

    public C4901OooOoO0() {
        this(false);
    }

    public static C4901OooOoO0 bigIntegers() {
        return DiscreteDomain$BigIntegerDomain.INSTANCE;
    }

    public static C4901OooOoO0 integers() {
        return DiscreteDomain$IntegerDomain.INSTANCE;
    }

    public static C4901OooOoO0 longs() {
        return DiscreteDomain$LongDomain.INSTANCE;
    }

    public abstract long distance(Comparable comparable, Comparable comparable2);

    public Comparable maxValue() {
        throw new NoSuchElementException();
    }

    public Comparable minValue() {
        throw new NoSuchElementException();
    }

    public abstract Comparable next(Comparable comparable);

    public abstract Comparable offset(Comparable comparable, long j);

    public abstract Comparable previous(Comparable comparable);

    public C4901OooOoO0(boolean z) {
        this.supportsFastOffset = z;
    }
}
