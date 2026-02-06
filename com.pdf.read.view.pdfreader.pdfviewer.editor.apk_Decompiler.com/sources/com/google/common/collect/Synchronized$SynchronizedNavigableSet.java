package com.google.common.collect;

import java.util.Iterator;
import java.util.NavigableSet;
import java.util.SortedSet;

final class Synchronized$SynchronizedNavigableSet<E> extends Synchronized$SynchronizedSortedSet<E> implements NavigableSet<E> {
    private static final long serialVersionUID = 0;
    transient NavigableSet<E> descendingSet;

    public Synchronized$SynchronizedNavigableSet(NavigableSet<E> navigableSet, Object obj) {
        super(navigableSet, obj);
    }

    public E ceiling(E e) {
        E ceiling;
        synchronized (this.mutex) {
            ceiling = delegate().ceiling(e);
        }
        return ceiling;
    }

    public Iterator<E> descendingIterator() {
        return delegate().descendingIterator();
    }

    public NavigableSet<E> descendingSet() {
        synchronized (this.mutex) {
            try {
                NavigableSet<E> navigableSet = this.descendingSet;
                if (navigableSet != null) {
                    return navigableSet;
                }
                Synchronized$SynchronizedNavigableSet synchronized$SynchronizedNavigableSet = new Synchronized$SynchronizedNavigableSet(delegate().descendingSet(), this.mutex);
                this.descendingSet = synchronized$SynchronizedNavigableSet;
                return synchronized$SynchronizedNavigableSet;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public E floor(E e) {
        E floor;
        synchronized (this.mutex) {
            floor = delegate().floor(e);
        }
        return floor;
    }

    public NavigableSet<E> headSet(E e, boolean z) {
        Synchronized$SynchronizedNavigableSet synchronized$SynchronizedNavigableSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedNavigableSet = new Synchronized$SynchronizedNavigableSet(delegate().headSet(e, z), this.mutex);
        }
        return synchronized$SynchronizedNavigableSet;
    }

    public E higher(E e) {
        E higher;
        synchronized (this.mutex) {
            higher = delegate().higher(e);
        }
        return higher;
    }

    public E lower(E e) {
        E lower;
        synchronized (this.mutex) {
            lower = delegate().lower(e);
        }
        return lower;
    }

    public E pollFirst() {
        E pollFirst;
        synchronized (this.mutex) {
            pollFirst = delegate().pollFirst();
        }
        return pollFirst;
    }

    public E pollLast() {
        E pollLast;
        synchronized (this.mutex) {
            pollLast = delegate().pollLast();
        }
        return pollLast;
    }

    public NavigableSet<E> subSet(E e, boolean z, E e2, boolean z2) {
        Synchronized$SynchronizedNavigableSet synchronized$SynchronizedNavigableSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedNavigableSet = new Synchronized$SynchronizedNavigableSet(delegate().subSet(e, z, e2, z2), this.mutex);
        }
        return synchronized$SynchronizedNavigableSet;
    }

    public NavigableSet<E> tailSet(E e, boolean z) {
        Synchronized$SynchronizedNavigableSet synchronized$SynchronizedNavigableSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedNavigableSet = new Synchronized$SynchronizedNavigableSet(delegate().tailSet(e, z), this.mutex);
        }
        return synchronized$SynchronizedNavigableSet;
    }

    public NavigableSet<E> delegate() {
        return (NavigableSet) super.delegate();
    }

    public SortedSet<E> headSet(E e) {
        return headSet(e, false);
    }

    public SortedSet<E> subSet(E e, E e2) {
        return subSet(e, true, e2, false);
    }

    public SortedSet<E> tailSet(E e) {
        return tailSet(e, true);
    }
}
