package com.ping.comed.collect;

import java.util.Collection;
import java.util.Comparator;
import oOOO0O0O.oOo00Oo0.C9836o0000ooO;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.o000;
import oOOO0O0O.oOo00Oo0.o0OOO0o;

final class EmptyImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {
    private final ImmutableSortedSet<E> elementSet;

    public EmptyImmutableSortedMultiset(Comparator<? super E> comparator) {
        this.elementSet = ImmutableSortedSet.emptySet(comparator);
    }

    public ImmutableList<E> asList() {
        return ImmutableList.of();
    }

    public boolean containsAll(Collection<?> collection) {
        return collection.isEmpty();
    }

    public int copyIntoArray(Object[] objArr, int i) {
        return i;
    }

    public int count(Object obj) {
        return 0;
    }

    public ImmutableSortedSet<E> elementSet() {
        return this.elementSet;
    }

    public boolean equals(Object obj) {
        if (obj instanceof o000) {
            return ((o000) obj).isEmpty();
        }
        return false;
    }

    public C9836o0000ooO firstEntry() {
        return null;
    }

    public C9836o0000ooO getEntry(int i) {
        throw new AssertionError("should never be called");
    }

    public ImmutableSortedMultiset<E> headMultiset(E e, BoundType boundType) {
        e.getClass();
        boundType.getClass();
        return this;
    }

    public boolean isPartialView() {
        return false;
    }

    public C9836o0000ooO lastEntry() {
        return null;
    }

    public int size() {
        return 0;
    }

    public ImmutableSortedMultiset<E> tailMultiset(E e, BoundType boundType) {
        e.getClass();
        boundType.getClass();
        return this;
    }

    public C9852o000OooO iterator() {
        return o0OOO0o.HISPj7KHQ7;
    }
}
