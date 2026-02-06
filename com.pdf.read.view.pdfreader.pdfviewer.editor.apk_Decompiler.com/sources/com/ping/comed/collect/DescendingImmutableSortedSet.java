package com.ping.comed.collect;

import oOOO0O0O.oOo00Oo0.C9852o000OooO;

class DescendingImmutableSortedSet<E> extends ImmutableSortedSet<E> {
    private final ImmutableSortedSet<E> forward;

    public DescendingImmutableSortedSet(ImmutableSortedSet<E> immutableSortedSet) {
        super(C7003OooooO0.from(immutableSortedSet.comparator()).reverse());
        this.forward = immutableSortedSet;
    }

    public E ceiling(E e) {
        return this.forward.floor(e);
    }

    public ImmutableSortedSet<E> createDescendingSet() {
        throw new AssertionError("should never be called");
    }

    public C9852o000OooO descendingIterator() {
        return this.forward.iterator();
    }

    public ImmutableSortedSet<E> descendingSet() {
        return this.forward;
    }

    public E floor(E e) {
        return this.forward.ceiling(e);
    }

    public ImmutableSortedSet<E> headSetImpl(E e, boolean z) {
        return this.forward.tailSet(e, z).descendingSet();
    }

    public E higher(E e) {
        return this.forward.lower(e);
    }

    public int indexOf(Object obj) {
        int indexOf = this.forward.indexOf(obj);
        return indexOf == -1 ? indexOf : (size() - 1) - indexOf;
    }

    public boolean isPartialView() {
        return this.forward.isPartialView();
    }

    public E lower(E e) {
        return this.forward.higher(e);
    }

    public int size() {
        return this.forward.size();
    }

    public ImmutableSortedSet<E> subSetImpl(E e, boolean z, E e2, boolean z2) {
        return this.forward.subSet(e2, z2, e, z).descendingSet();
    }

    public ImmutableSortedSet<E> tailSetImpl(E e, boolean z) {
        return this.forward.headSet(e, z).descendingSet();
    }

    public C9852o000OooO iterator() {
        return this.forward.descendingIterator();
    }
}
