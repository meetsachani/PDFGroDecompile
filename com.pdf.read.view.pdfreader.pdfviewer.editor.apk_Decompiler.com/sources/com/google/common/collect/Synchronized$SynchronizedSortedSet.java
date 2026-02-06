package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;

class Synchronized$SynchronizedSortedSet<E> extends Synchronized$SynchronizedSet<E> implements SortedSet<E> {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedSortedSet(SortedSet<E> sortedSet, Object obj) {
        super(sortedSet, obj);
    }

    public Comparator<? super E> comparator() {
        Comparator<? super E> comparator;
        synchronized (this.mutex) {
            comparator = delegate().comparator();
        }
        return comparator;
    }

    public E first() {
        E first;
        synchronized (this.mutex) {
            first = delegate().first();
        }
        return first;
    }

    public SortedSet<E> headSet(E e) {
        Synchronized$SynchronizedSortedSet synchronized$SynchronizedSortedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedSet = new Synchronized$SynchronizedSortedSet(delegate().headSet(e), this.mutex);
        }
        return synchronized$SynchronizedSortedSet;
    }

    public E last() {
        E last;
        synchronized (this.mutex) {
            last = delegate().last();
        }
        return last;
    }

    public SortedSet<E> subSet(E e, E e2) {
        Synchronized$SynchronizedSortedSet synchronized$SynchronizedSortedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedSet = new Synchronized$SynchronizedSortedSet(delegate().subSet(e, e2), this.mutex);
        }
        return synchronized$SynchronizedSortedSet;
    }

    public SortedSet<E> tailSet(E e) {
        Synchronized$SynchronizedSortedSet synchronized$SynchronizedSortedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedSet = new Synchronized$SynchronizedSortedSet(delegate().tailSet(e), this.mutex);
        }
        return synchronized$SynchronizedSortedSet;
    }

    public SortedSet<E> delegate() {
        return (SortedSet) super.delegate();
    }
}
