package com.ping.comed.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.lang.Comparable;
import java.util.NoSuchElementException;
import oOOO0O0O.oOo00Oo0.o00Oo0;

public abstract class ContiguousSet<C extends Comparable> extends ImmutableSortedSet<C> {
    final C6969OooOOo domain;

    public ContiguousSet(C6969OooOOo oooOOo) {
        super(C7003OooooO0.natural());
        this.domain = oooOOo;
    }

    @Deprecated
    public static <E> o00Oo0 builder() {
        throw new UnsupportedOperationException();
    }

    public static <C extends Comparable> ContiguousSet<C> create(Range<C> range, C6969OooOOo oooOOo) {
        range.getClass();
        oooOOo.getClass();
        try {
            Range<C> intersection = !range.hasLowerBound() ? range.intersection(Range.atLeast(oooOOo.minValue())) : range;
            if (!range.hasUpperBound()) {
                intersection = intersection.intersection(Range.atMost(oooOOo.maxValue()));
            }
            return (intersection.isEmpty() || Range.compareOrThrow(range.lowerBound.leastValueAbove(oooOOo), range.upperBound.greatestValueBelow(oooOOo)) > 0) ? new EmptyContiguousSet(oooOOo) : new RegularContiguousSet(intersection, oooOOo);
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException(e);
        }
    }

    public ContiguousSet<C> headSet(C c) {
        c.getClass();
        return headSetImpl(c, false);
    }

    public abstract ContiguousSet<C> headSetImpl(C c, boolean z);

    public abstract ContiguousSet<C> intersection(ContiguousSet<C> contiguousSet);

    public abstract Range<C> range();

    public abstract Range<C> range(BoundType boundType, BoundType boundType2);

    public ContiguousSet<C> subSet(C c, C c2) {
        c.getClass();
        c2.getClass();
        C6887OooO0oo.OooO(comparator().compare(c, c2) <= 0);
        return subSetImpl(c, true, c2, false);
    }

    public abstract ContiguousSet<C> subSetImpl(C c, boolean z, C c2, boolean z2);

    public ContiguousSet<C> tailSet(C c) {
        c.getClass();
        return tailSetImpl(c, true);
    }

    public abstract ContiguousSet<C> tailSetImpl(C c, boolean z);

    public String toString() {
        return range().toString();
    }

    public ContiguousSet<C> headSet(C c, boolean z) {
        c.getClass();
        return headSetImpl(c, z);
    }

    public ContiguousSet<C> subSet(C c, boolean z, C c2, boolean z2) {
        c.getClass();
        c2.getClass();
        C6887OooO0oo.OooO(comparator().compare(c, c2) <= 0);
        return subSetImpl(c, z, c2, z2);
    }

    public ContiguousSet<C> tailSet(C c, boolean z) {
        c.getClass();
        return tailSetImpl(c, z);
    }
}
