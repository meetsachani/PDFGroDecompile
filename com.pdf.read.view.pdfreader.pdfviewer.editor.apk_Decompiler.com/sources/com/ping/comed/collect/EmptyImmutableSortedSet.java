package com.ping.comed.collect;

import java.util.Collection;
import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Set;
import oOOO0O0O.oOo00Oo0.C9852o000OooO;
import oOOO0O0O.oOo00Oo0.o0OOO0o;
import okhttp3.HttpUrl;

class EmptyImmutableSortedSet<E> extends ImmutableSortedSet<E> {
    public EmptyImmutableSortedSet(Comparator<? super E> comparator) {
        super(comparator);
    }

    public ImmutableList<E> asList() {
        return ImmutableList.of();
    }

    public boolean contains(Object obj) {
        return false;
    }

    public boolean containsAll(Collection<?> collection) {
        return collection.isEmpty();
    }

    public int copyIntoArray(Object[] objArr, int i) {
        return i;
    }

    public ImmutableSortedSet<E> createDescendingSet() {
        return new EmptyImmutableSortedSet(C7003OooooO0.from(this.comparator).reverse());
    }

    public C9852o000OooO descendingIterator() {
        return o0OOO0o.HISPj7KHQ7;
    }

    public boolean equals(Object obj) {
        if (obj instanceof Set) {
            return ((Set) obj).isEmpty();
        }
        return false;
    }

    public E first() {
        throw new NoSuchElementException();
    }

    public int hashCode() {
        return 0;
    }

    public ImmutableSortedSet<E> headSetImpl(E e, boolean z) {
        return this;
    }

    public int indexOf(Object obj) {
        return -1;
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean isPartialView() {
        return false;
    }

    public E last() {
        throw new NoSuchElementException();
    }

    public int size() {
        return 0;
    }

    public ImmutableSortedSet<E> subSetImpl(E e, boolean z, E e2, boolean z2) {
        return this;
    }

    public ImmutableSortedSet<E> tailSetImpl(E e, boolean z) {
        return this;
    }

    public String toString() {
        return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
    }

    public C9852o000OooO iterator() {
        return o0OOO0o.HISPj7KHQ7;
    }
}
