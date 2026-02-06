package com.ping.comed.collect;

import java.util.Comparator;
import java.util.SortedSet;
import oOOO0O0O.oOo00Oo0.o000OO00;

class Synchronized$SynchronizedSortedSetMultimap<K, V> extends Synchronized$SynchronizedSetMultimap<K, V> implements o000OO00 {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedSortedSetMultimap(o000OO00 o000oo00, Object obj) {
        super(o000oo00, obj);
    }

    public Comparator<? super V> valueComparator() {
        Comparator<? super V> valueComparator;
        synchronized (this.mutex) {
            valueComparator = delegate().valueComparator();
        }
        return valueComparator;
    }

    public SortedSet<V> get(K k) {
        Synchronized$SynchronizedSortedSet synchronized$SynchronizedSortedSet;
        synchronized (this.mutex) {
            synchronized$SynchronizedSortedSet = new Synchronized$SynchronizedSortedSet(delegate().get(k), this.mutex);
        }
        return synchronized$SynchronizedSortedSet;
    }

    public SortedSet<V> removeAll(Object obj) {
        SortedSet<V> removeAll;
        synchronized (this.mutex) {
            removeAll = delegate().removeAll(obj);
        }
        return removeAll;
    }

    public SortedSet<V> replaceValues(K k, Iterable<? extends V> iterable) {
        SortedSet<V> replaceValues;
        synchronized (this.mutex) {
            replaceValues = delegate().replaceValues(k, iterable);
        }
        return replaceValues;
    }

    public o000OO00 delegate() {
        return (o000OO00) super.delegate();
    }
}
