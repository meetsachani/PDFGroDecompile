package com.ping.comed.collect;

import java.util.Comparator;
import oOOO0O0O.oOo00Oo0.C9838o000O0o0;

final class ImmutableSortedAsList<E> extends RegularImmutableAsList<E> implements C9838o000O0o0 {
    public ImmutableSortedAsList(ImmutableSortedSet<E> immutableSortedSet, ImmutableList<E> immutableList) {
        super(immutableSortedSet, immutableList);
    }

    public Comparator<? super E> comparator() {
        return delegateCollection().comparator();
    }

    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    public int indexOf(Object obj) {
        int indexOf = delegateCollection().indexOf(obj);
        if (indexOf < 0 || !get(indexOf).equals(obj)) {
            return -1;
        }
        return indexOf;
    }

    public int lastIndexOf(Object obj) {
        return indexOf(obj);
    }

    public ImmutableList<E> subListUnchecked(int i, int i2) {
        return new RegularImmutableSortedSet(super.subListUnchecked(i, i2), comparator()).asList();
    }

    public ImmutableSortedSet<E> delegateCollection() {
        return (ImmutableSortedSet) super.delegateCollection();
    }
}
