package com.ping.comed.collect;

import oOOO0O0O.oOo00Oo0.C9836o0000ooO;

final class DescendingImmutableSortedMultiset<E> extends ImmutableSortedMultiset<E> {
    private final transient ImmutableSortedMultiset<E> forward;

    public DescendingImmutableSortedMultiset(ImmutableSortedMultiset<E> immutableSortedMultiset) {
        this.forward = immutableSortedMultiset;
    }

    public int count(Object obj) {
        return this.forward.count(obj);
    }

    public ImmutableSortedMultiset<E> descendingMultiset() {
        return this.forward;
    }

    public ImmutableSortedSet<E> elementSet() {
        return this.forward.elementSet().descendingSet();
    }

    public C9836o0000ooO firstEntry() {
        return this.forward.lastEntry();
    }

    public C9836o0000ooO getEntry(int i) {
        return this.forward.entrySet().asList().reverse().get(i);
    }

    public ImmutableSortedMultiset<E> headMultiset(E e, BoundType boundType) {
        return this.forward.tailMultiset(e, boundType).descendingMultiset();
    }

    public boolean isPartialView() {
        return this.forward.isPartialView();
    }

    public C9836o0000ooO lastEntry() {
        return this.forward.firstEntry();
    }

    public int size() {
        return this.forward.size();
    }

    public ImmutableSortedMultiset<E> tailMultiset(E e, BoundType boundType) {
        return this.forward.headMultiset(e, boundType).descendingMultiset();
    }
}
