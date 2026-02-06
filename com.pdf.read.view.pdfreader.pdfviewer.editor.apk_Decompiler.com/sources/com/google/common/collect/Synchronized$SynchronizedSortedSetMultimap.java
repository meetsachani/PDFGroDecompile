package com.google.common.collect;

import java.util.Comparator;
import java.util.SortedSet;
import oOOO0O0O.o0Ooo.C5279o000oo00;

final class Synchronized$SynchronizedSortedSetMultimap<K, V> extends Synchronized$SynchronizedSetMultimap<K, V> implements C5279o000oo00 {
    private static final long serialVersionUID = 0;

    public Synchronized$SynchronizedSortedSetMultimap(C5279o000oo00 o000oo00, Object obj) {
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

    public C5279o000oo00 delegate() {
        return (C5279o000oo00) super.delegate();
    }
}
