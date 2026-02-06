package com.google.common.collect;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.io.Serializable;
import java.util.Collections;
import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;
import oOOO0O0O.o0Ooo.C5213OooooOO;

final class Sets$UnmodifiableNavigableSet<E> extends C5213OooooOO implements NavigableSet<E>, Serializable {
    private static final long serialVersionUID = 0;
    private final NavigableSet<E> delegate;
    private transient Sets$UnmodifiableNavigableSet<E> descendingSet;
    private final SortedSet<E> unmodifiableDelegate;

    public Sets$UnmodifiableNavigableSet(NavigableSet<E> navigableSet) {
        navigableSet.getClass();
        this.delegate = navigableSet;
        this.unmodifiableDelegate = Collections.unmodifiableSortedSet(navigableSet);
    }

    public E ceiling(E e) {
        return this.delegate.ceiling(e);
    }

    public Iterator<E> descendingIterator() {
        return C6887OooO0oo.OoooOoO(this.delegate.descendingIterator());
    }

    public NavigableSet<E> descendingSet() {
        Sets$UnmodifiableNavigableSet<E> sets$UnmodifiableNavigableSet = this.descendingSet;
        if (sets$UnmodifiableNavigableSet != null) {
            return sets$UnmodifiableNavigableSet;
        }
        Sets$UnmodifiableNavigableSet<E> sets$UnmodifiableNavigableSet2 = new Sets$UnmodifiableNavigableSet<>(this.delegate.descendingSet());
        this.descendingSet = sets$UnmodifiableNavigableSet2;
        sets$UnmodifiableNavigableSet2.descendingSet = this;
        return sets$UnmodifiableNavigableSet2;
    }

    public E floor(E e) {
        return this.delegate.floor(e);
    }

    public NavigableSet<E> headSet(E e, boolean z) {
        return C4924OoooOoO.OooOo0O(this.delegate.headSet(e, z));
    }

    public E higher(E e) {
        return this.delegate.higher(e);
    }

    public E lower(E e) {
        return this.delegate.lower(e);
    }

    public E pollFirst() {
        throw new UnsupportedOperationException();
    }

    public E pollLast() {
        throw new UnsupportedOperationException();
    }

    public NavigableSet<E> subSet(E e, boolean z, E e2, boolean z2) {
        return C4924OoooOoO.OooOo0O(this.delegate.subSet(e, z, e2, z2));
    }

    public NavigableSet<E> tailSet(E e, boolean z) {
        return C4924OoooOoO.OooOo0O(this.delegate.tailSet(e, z));
    }

    public SortedSet<E> delegate() {
        return this.unmodifiableDelegate;
    }
}
