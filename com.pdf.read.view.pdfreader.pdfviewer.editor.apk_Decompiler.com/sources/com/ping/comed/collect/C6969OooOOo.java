package com.ping.comed.collect;

import java.util.NoSuchElementException;

/* renamed from: com.ping.comed.collect.OooOOo  reason: case insensitive filesystem */
public abstract class C6969OooOOo {
    public static C6969OooOOo bigIntegers() {
        return DiscreteDomain$BigIntegerDomain.INSTANCE;
    }

    public static C6969OooOOo integers() {
        return DiscreteDomain$IntegerDomain.INSTANCE;
    }

    public static C6969OooOOo longs() {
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

    public abstract Comparable previous(Comparable comparable);
}
