package com.google.common.collect;

import java.lang.Comparable;
import java.util.NoSuchElementException;
import java.util.Objects;
import oOOO0O0O.o0Ooo.o0Oo0oo;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

public abstract class ContiguousSet<C extends Comparable> extends ImmutableSortedSet<C> {
    final C4901OooOoO0 domain;

    public ContiguousSet(C4901OooOoO0 oooOoO0) {
        super(o0Oo0oo.natural());
        this.domain = oooOoO0;
    }

    @Deprecated
    public static <E> o0Oo0oo builder() {
        throw new UnsupportedOperationException();
    }

    public static ContiguousSet<Integer> closed(int i, int i2) {
        return create(Range.closed(Integer.valueOf(i), Integer.valueOf(i2)), C4901OooOoO0.integers());
    }

    public static ContiguousSet<Integer> closedOpen(int i, int i2) {
        return create(Range.closedOpen(Integer.valueOf(i), Integer.valueOf(i2)), C4901OooOoO0.integers());
    }

    public static <C extends Comparable> ContiguousSet<C> create(Range<C> range, C4901OooOoO0 oooOoO0) {
        range.getClass();
        oooOoO0.getClass();
        try {
            Range<C> intersection = !range.hasLowerBound() ? range.intersection(Range.atLeast(oooOoO0.minValue())) : range;
            if (!range.hasUpperBound()) {
                intersection = intersection.intersection(Range.atMost(oooOoO0.maxValue()));
            }
            if (!intersection.isEmpty()) {
                C leastValueAbove = range.lowerBound.leastValueAbove(oooOoO0);
                Objects.requireNonNull(leastValueAbove);
                C greatestValueBelow = range.upperBound.greatestValueBelow(oooOoO0);
                Objects.requireNonNull(greatestValueBelow);
                if (Range.compareOrThrow((Comparable) leastValueAbove, (Comparable) greatestValueBelow) <= 0) {
                    return new RegularContiguousSet(intersection, oooOoO0);
                }
            }
            return new EmptyContiguousSet(oooOoO0);
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public ImmutableSortedSet<C> createDescendingSet() {
        return new DescendingImmutableSortedSet(this);
    }

    public abstract ContiguousSet<C> headSetImpl(C c, boolean z);

    public abstract ContiguousSet<C> intersection(ContiguousSet<C> contiguousSet);

    public abstract Range<C> range();

    public abstract Range<C> range(BoundType boundType, BoundType boundType2);

    public abstract ContiguousSet<C> subSetImpl(C c, boolean z, C c2, boolean z2);

    public abstract ContiguousSet<C> tailSetImpl(C c, boolean z);

    public String toString() {
        return range().toString();
    }

    public Object writeReplace() {
        return super.writeReplace();
    }

    public static ContiguousSet<Long> closed(long j, long j2) {
        return create(Range.closed(Long.valueOf(j), Long.valueOf(j2)), C4901OooOoO0.longs());
    }

    public static ContiguousSet<Long> closedOpen(long j, long j2) {
        return create(Range.closedOpen(Long.valueOf(j), Long.valueOf(j2)), C4901OooOoO0.longs());
    }

    public ContiguousSet<C> headSet(C c) {
        c.getClass();
        return headSetImpl(c, false);
    }

    public ContiguousSet<C> subSet(C c, C c2) {
        c.getClass();
        c2.getClass();
        C5505OooOOO0.Oooo0o(comparator().compare(c, c2) <= 0);
        return subSetImpl(c, true, c2, false);
    }

    public ContiguousSet<C> tailSet(C c) {
        c.getClass();
        return tailSetImpl(c, true);
    }

    public ContiguousSet<C> headSet(C c, boolean z) {
        c.getClass();
        return headSetImpl(c, z);
    }

    public ContiguousSet<C> tailSet(C c, boolean z) {
        c.getClass();
        return tailSetImpl(c, z);
    }

    public ContiguousSet<C> subSet(C c, boolean z, C c2, boolean z2) {
        c.getClass();
        c2.getClass();
        C5505OooOOO0.Oooo0o(comparator().compare(c, c2) <= 0);
        return subSetImpl(c, z, c2, z2);
    }
}
